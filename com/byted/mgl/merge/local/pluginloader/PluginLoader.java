package com.byted.mgl.merge.local.pluginloader;

import com.byted.mgl.merge.local.BuildConfig;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.xiaomi.mipush.sdk.Constants;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.zip.ZipException;
import java.util.zip.ZipInputStream;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public class PluginLoader {
    public static String dirPath;
    public static final MediaType JSON = MediaType.parse("application/json; charset=utf-8");
    public static String errorMessage = "please try again or contact manager";
    public static String hostName = "mgl_plugin_loader";

    public enum DownloadResult {
        CONNECTION_FAILURE,
        RESPONSE_FAILURE,
        UNZIP_FAILURE,
        IO_FAILURE,
        SUCCESS
    }

    /* loaded from: classes13.dex */
    public enum Md5CheckResult {
        ERROR,
        FAILURE,
        SUCCESS
    }

    public static native void loadCallback(String str, long j);

    static {
        BdpLogger.i(PluginLogger.TAG, "Init so load start");
        Library library = Library.INSTANCE;
        library.loadByName("napi");
        library.loadByName("mgl_plugin_loader");
        BdpLogger.i(PluginLogger.TAG, "Init so load end");
    }

    public enum ConnectResult {
        URL_BUILDING_FAILURE,
        CONNECTION_FAILURE,
        RESPONSE_FAILURE,
        WRONG_RESPONSE_CONTENT,
        SUCCESS,
        PARAMETER_ERROR,
        SERVER_ERROR,
        NO_FIND_RULE,
        LOGIN_ERROR,
        UNAUTHORIZED,
        NO_MATCH_RULE,
        NONE;

        public static ConnectResult getEnum(int i) {
            ConnectResult connectResult = NONE;
            if (i > connectResult.ordinal()) {
                return connectResult;
            }
            return values()[i];
        }
    }

    public static void sendConnectionStart(String str) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("plugin_name", str);
            PluginLogger.sendEventV3("mp_so_plugin_connect_server_start", jSONObject);
        } catch (Exception e) {
            PluginLogger.logException(e);
        }
    }

    public static void sendDownloadingStart(String str) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("plugin_name", str);
            PluginLogger.sendEventV3("mp_so_plugin_download_start", jSONObject);
        } catch (Exception e) {
            PluginLogger.logException(e);
        }
    }

    public static void setFilePath(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("hemods");
        dirPath = StringBuilderCache.release(sb);
    }

    public static String bytesToHexString(byte[] bArr) {
        StringBuilder sb = new StringBuilder("");
        if (bArr != null && bArr.length > 0) {
            for (byte b : bArr) {
                String hexString = Integer.toHexString(b & 255);
                if (hexString.length() < 2) {
                    sb.append(0);
                }
                sb.append(hexString);
            }
            return sb.toString();
        }
        return null;
    }

    public static String getFileMD5(File file) throws NoSuchAlgorithmException, IOException {
        if (!file.isFile()) {
            return null;
        }
        byte[] bArr = new byte[1024];
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            FileInputStream fileInputStream = new FileInputStream(file);
            while (true) {
                int i = fileInputStream.read(bArr, 0, 1024);
                if (i != -1) {
                    messageDigest.update(bArr, 0, i);
                } else {
                    fileInputStream.close();
                    return bytesToHexString(messageDigest.digest());
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static class ConnectServerCallback implements Callback {
        public String arch;
        public long callback;
        public String name;
        public long start;

        @Override // okhttp3.Callback
        public void onFailure(Call call, IOException iOException) throws JSONException {
            PluginLoader.sendConnectionResult(this.name, ConnectResult.CONNECTION_FAILURE, (int) (System.currentTimeMillis() - this.start));
            PluginLoader.loadCallback("Failed to connect rule server, please check your network", this.callback);
        }

        @Override // okhttp3.Callback
        public void onResponse(Call call, Response response) throws JSONException, NumberFormatException {
            int iCurrentTimeMillis = (int) (System.currentTimeMillis() - this.start);
            if (!response.isSuccessful()) {
                PluginLoader.sendConnectionResult(this.name, ConnectResult.RESPONSE_FAILURE, iCurrentTimeMillis);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Failed to connect rule server,");
                sb.append(PluginLoader.errorMessage);
                PluginLoader.loadCallback(StringBuilderCache.release(sb), this.callback);
                return;
            }
            PluginLoader.AddressConnectServerResponse(response, this.name, this.callback, iCurrentTimeMillis);
            response.close();
        }

        public ConnectServerCallback(String str, String str2, long j, long j2) {
            this.arch = str;
            this.name = str2;
            this.callback = j;
            this.start = j2;
        }
    }

    public static class DownloadModCallback implements Callback {
        public long callback;
        public File file;
        public String md5;
        public String name;
        public boolean needToCreateFile;
        public long start;

        @Override // okhttp3.Callback
        public void onFailure(Call call, IOException iOException) throws JSONException {
            PluginLoader.sendDownloadingResult(this.name, DownloadResult.CONNECTION_FAILURE, (int) (System.currentTimeMillis() - this.start));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Failed to download mod");
            sb.append(PluginLoader.errorMessage);
            PluginLoader.loadCallback(StringBuilderCache.release(sb), this.callback);
        }

        @Override // okhttp3.Callback
        public void onResponse(Call call, Response response) throws Exception {
            int iCurrentTimeMillis = (int) (System.currentTimeMillis() - this.start);
            if (!response.isSuccessful()) {
                PluginLoader.sendDownloadingResult(this.name, DownloadResult.RESPONSE_FAILURE, iCurrentTimeMillis);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Failed to download mod");
                sb.append(PluginLoader.errorMessage);
                PluginLoader.loadCallback(StringBuilderCache.release(sb), this.callback);
                return;
            }
            PluginLoader.AddressDownloadFile(this.name, response, this.file, this.md5, this.needToCreateFile, this.callback, iCurrentTimeMillis);
            response.close();
        }

        public DownloadModCallback(String str, File file, boolean z, String str2, long j, long j2) {
            this.needToCreateFile = z;
            this.file = file;
            this.md5 = str2;
            this.callback = j;
            this.name = str;
            this.start = j2;
        }
    }

    public static boolean checkMd5(String str, File file, String str2) throws JSONException, NoSuchAlgorithmException, IOException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        String fileMD5 = getFileMD5(file);
        if (fileMD5 != null) {
            boolean zEquals = fileMD5.equals(str2);
            int iCurrentTimeMillis = (int) (System.currentTimeMillis() - jCurrentTimeMillis);
            if (zEquals) {
                sendMd5Check(str, Md5CheckResult.SUCCESS, iCurrentTimeMillis);
                return true;
            }
            sendMd5Check(str, Md5CheckResult.FAILURE, iCurrentTimeMillis);
            return false;
        }
        sendMd5Check(str, Md5CheckResult.ERROR, 0);
        return false;
    }

    public static void sendConnectionResult(String str, ConnectResult connectResult, int i) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("plugin_name", str);
            jSONObject.put("result", connectResult.toString());
            jSONObject.put("duration", i);
            PluginLogger.sendEventV3("mp_so_plugin_connect_server_result", jSONObject);
        } catch (Exception e) {
            PluginLogger.logException(e);
        }
    }

    public static void sendDownloadingResult(String str, DownloadResult downloadResult, int i) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("plugin_name", str);
            jSONObject.put("result", downloadResult.toString());
            jSONObject.put("duration", i);
            PluginLogger.sendEventV3("mp_so_plugin_download_result", jSONObject);
        } catch (Exception e) {
            PluginLogger.logException(e);
        }
    }

    public static void sendMd5Check(String str, Md5CheckResult md5CheckResult, int i) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("plugin_name", str);
            jSONObject.put("result", md5CheckResult.toString());
            jSONObject.put("duration", i);
            PluginLogger.sendEventV3("mp_so_plugin_check_md5", jSONObject);
        } catch (Exception e) {
            PluginLogger.logException(e);
        }
    }

    public static void AddressConnectServerResponse(Response response, String str, long j, int i) throws JSONException, NumberFormatException {
        boolean z;
        try {
            try {
                JSONObject jSONObject = new JSONObject(response.body().string());
                String string = JSONObjectProtectorUtils.getString(jSONObject, "status_code");
                int i2 = Integer.parseInt(string);
                if (i2 > 0) {
                    sendConnectionResult(str, ConnectResult.getEnum((ConnectResult.SUCCESS.ordinal() + i2) - 90000), i);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Some error happened, error code:");
                    sb.append(string);
                    loadCallback(StringBuilderCache.release(sb), j);
                    return;
                }
                JSONObject jSONObject2 = JSONObjectProtectorUtils.getJSONObject(jSONObject, "data");
                String string2 = JSONObjectProtectorUtils.getString(jSONObject2, "md5");
                String string3 = JSONObjectProtectorUtils.getString(jSONObject2, "url");
                sendConnectionResult(str, ConnectResult.SUCCESS, i);
                try {
                    File file = new File(dirPath);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(dirPath);
                    sb2.append("/lib");
                    sb2.append(str);
                    sb2.append(".hemod");
                    File file2 = new File(StringBuilderCache.release(sb2));
                    if (!file.exists()) {
                        file.mkdir();
                    } else {
                        if (file2.exists()) {
                            if (checkMd5(str, file2, string2)) {
                                String str2 = PluginLogger.TAG;
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("loadByPath:");
                                sb3.append(file2.getAbsolutePath());
                                BdpLogger.i(str2, StringBuilderCache.release(sb3));
                                Library.INSTANCE.loadByPath(file2.getAbsolutePath());
                                String str3 = PluginLogger.TAG;
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("loadByPath end:");
                                sb4.append(file2.getAbsolutePath());
                                BdpLogger.i(str3, StringBuilderCache.release(sb4));
                                loadCallback(null, j);
                                return;
                            }
                            z = false;
                        }
                        OkHttpClient okHttpClient = new OkHttpClient();
                        Request.Builder builder = new Request.Builder();
                        builder.get();
                        builder.url(string3);
                        Request requestBuild = builder.build();
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        sendDownloadingStart(str);
                        okHttpClient.newCall(requestBuild).enqueue(new DownloadModCallback(str, file2, z, string2, j, jCurrentTimeMillis));
                    }
                    z = true;
                    OkHttpClient okHttpClient2 = new OkHttpClient();
                    Request.Builder builder2 = new Request.Builder();
                    builder2.get();
                    builder2.url(string3);
                    Request requestBuild2 = builder2.build();
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    sendDownloadingStart(str);
                    okHttpClient2.newCall(requestBuild2).enqueue(new DownloadModCallback(str, file2, z, string2, j, jCurrentTimeMillis2));
                } catch (Exception unused) {
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("Failed to load module,");
                    sb5.append(errorMessage);
                    loadCallback(StringBuilderCache.release(sb5), j);
                }
            } catch (JSONException unused2) {
                sendConnectionResult(str, ConnectResult.WRONG_RESPONSE_CONTENT, i);
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("Failed to get mod address,");
                sb6.append(errorMessage);
                loadCallback(StringBuilderCache.release(sb6), j);
            }
        } catch (IOException unused3) {
            sendConnectionResult(str, ConnectResult.WRONG_RESPONSE_CONTENT, i);
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append("Failed to connect to server,");
            sb7.append(errorMessage);
            loadCallback(StringBuilderCache.release(sb7), j);
        }
    }

    public static void load(String str, String str2, String str3, boolean z, long j) throws JSONException {
        String str4;
        if (z) {
            str4 = "armeabi-v7a";
        } else {
            str4 = "arm64-v8a";
        }
        String strValueOf = String.valueOf(BuildConfig.VERSION_CODE);
        String str5 = hostName;
        String deviceId = HostAppInfoUtil.getInstance().getDeviceId();
        OkHttpClient okHttpClient = new OkHttpClient();
        try {
            HttpUrl.Builder builderNewBuilder = HttpUrl.parse("https://i.snssdk.com/native-dynamic/rule/get-rule").newBuilder();
            builderNewBuilder.addQueryParameter("name", str);
            builderNewBuilder.addQueryParameter("arch", str4);
            builderNewBuilder.addQueryParameter("host_name", str5);
            builderNewBuilder.addQueryParameter("host_version", strValueOf);
            builderNewBuilder.addQueryParameter(Constants.APP_ID, str2);
            builderNewBuilder.addQueryParameter("access_token", str3);
            builderNewBuilder.addQueryParameter("device_id", deviceId);
            Request.Builder builder = new Request.Builder();
            builder.get();
            builder.url(builderNewBuilder.build());
            Call callNewCall = okHttpClient.newCall(builder.build());
            sendConnectionStart(str);
            callNewCall.enqueue(new ConnectServerCallback(str4, str, j, System.currentTimeMillis()));
        } catch (Exception unused) {
            sendConnectionResult(str, ConnectResult.URL_BUILDING_FAILURE, 0);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Failed to connect server,");
            sb.append("please try again or contact the administrator");
            loadCallback(StringBuilderCache.release(sb), j);
        }
    }

    public static void AddressDownloadFile(String str, Response response, File file, String str2, boolean z, long j, int i) throws Exception {
        try {
            InputStream inputStreamByteStream = response.body().byteStream();
            ZipInputStream zipInputStream = new ZipInputStream(inputStreamByteStream);
            if (zipInputStream.getNextEntry() != null) {
                if (z) {
                    file.createNewFile();
                }
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(fileOutputStream);
                byte[] bArr = new byte[4096];
                for (int i2 = zipInputStream.read(bArr); i2 != -1; i2 = zipInputStream.read(bArr)) {
                    bufferedOutputStream.write(bArr, 0, i2);
                }
                bufferedOutputStream.close();
                fileOutputStream.close();
                zipInputStream.close();
                inputStreamByteStream.close();
                sendDownloadingResult(str, DownloadResult.SUCCESS, i);
                try {
                    if (checkMd5(str, file, str2)) {
                        String str3 = PluginLogger.TAG;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("loadByPath:");
                        sb.append(file.getAbsolutePath());
                        BdpLogger.i(str3, StringBuilderCache.release(sb));
                        Library.INSTANCE.loadByPath(file.getAbsolutePath());
                        String str4 = PluginLogger.TAG;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("loadByPath end:");
                        sb2.append(file.getAbsolutePath());
                        BdpLogger.i(str4, StringBuilderCache.release(sb2));
                        loadCallback(null, j);
                        return;
                    }
                    throw new Exception();
                } catch (Exception unused) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("Verification failed，");
                    sb3.append(errorMessage);
                    loadCallback(StringBuilderCache.release(sb3), j);
                    return;
                }
            }
            throw new ZipException();
        } catch (ZipException unused2) {
            sendDownloadingResult(str, DownloadResult.UNZIP_FAILURE, i);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("Failed to decompress module,");
            sb4.append(errorMessage);
            loadCallback(StringBuilderCache.release(sb4), j);
        } catch (IOException unused3) {
            sendDownloadingResult(str, DownloadResult.IO_FAILURE, i);
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("Failed to download module,");
            sb5.append(errorMessage);
            loadCallback(StringBuilderCache.release(sb5), j);
        }
    }
}
