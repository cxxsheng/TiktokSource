package X;

import android.content.Context;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.internal.Primitives;
import com.google.gson.stream.JsonReader;
import com.lynx.canvas.Krypton;
import com.lynx.canvas.KryptonApp;
import com.lynx.canvas.KryptonEffectConfigService;
import com.lynx.canvas.KryptonLLog;
import com.lynx.canvas.KryptonLoaderService;
import com.lynx.canvas.effect.EffectNetworkTTNetImpl;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.effectmanager.DownloadableModelConfig;
import com.ss.android.ugc.effectmanager.DownloadableModelSupport;
import com.ss.android.ugc.effectmanager.EffectConfiguration;
import com.ss.android.ugc.effectmanager.EffectManager;
import com.ss.android.ugc.effectmanager.common.listener.IJsonConverter;
import com.ss.android.ugc.effectmanager.link.model.host.Host;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.Executor;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.1Fgc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public class C2317391Fgc {
    public static String LJIIJ = "";
    public final InterfaceC2317591Fgw LIZ;
    public EffectManager LIZIZ;
    public DownloadableModelSupport LIZJ;
    public String[] LIZLLL;
    public KryptonEffectConfigService LJ;
    public KryptonLoaderService LJFF;
    public final HashMap<String, Object> LJI = new HashMap<>();
    public final HashMap<String, Long> LJII = new HashMap<>();
    public Method LJIIIIZZ;
    public Method LJIIIZ;

    public static Context LIZIZ() {
        return Krypton.inst().LIZJ;
    }

    public C2317391Fgc(InterfaceC2317591Fgw interfaceC2317591Fgw) {
        this.LIZ = interfaceC2317591Fgw;
        try {
            LJIIJ = interfaceC2317591Fgw.getEffectSDKVersion();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("EffectResourceDownloader: SDKVersion = ");
            sb.append(LJIIJ);
            KryptonLLog.d("EffectDownloaderHelper", StringBuilderCache.release(sb));
        } catch (Exception e) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("EffectResourceDownloader: ");
            sb2.append(e);
            KryptonLLog.e("EffectDownloaderHelper", StringBuilderCache.release(sb2));
        }
    }

    public final void LIZ(KryptonApp kryptonApp) {
        KryptonEffectConfigService kryptonEffectConfigService = (KryptonEffectConfigService) kryptonApp.LIZIZ(KryptonEffectConfigService.class);
        this.LJ = kryptonEffectConfigService;
        if (kryptonEffectConfigService == null) {
            this.LJ = (KryptonEffectConfigService) C1792140wcz.LIZIZ().LIZ(KryptonEffectConfigService.class);
        }
        this.LJFF = (KryptonLoaderService) kryptonApp.LIZIZ(KryptonLoaderService.class);
        if (this.LIZJ != null) {
            KryptonLLog.e("EffectDownloaderHelper", "Effect Manager and DMS has already been initted before");
            return;
        }
        Context contextLIZIZ = LIZIZ();
        if (contextLIZIZ == null) {
            KryptonLLog.e("EffectDownloaderHelper", "Context must not be null");
            return;
        }
        KryptonEffectConfigService kryptonEffectConfigService2 = this.LJ;
        if (kryptonEffectConfigService2 == null) {
            KryptonLLog.e("EffectDownloaderHelper", "mEffectConfigService must not be null");
            return;
        }
        String strAppID = kryptonEffectConfigService2.appID();
        String strAccessKey = this.LJ.accessKey();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("appId: ");
        sb.append(strAppID);
        sb.append(" key ");
        sb.append(strAccessKey);
        KryptonLLog.i("EffectDownloaderHelper", StringBuilderCache.release(sb));
        ArrayList arrayList = new ArrayList();
        String strEffectHost = this.LJ.effectHost();
        if (strEffectHost == null) {
            KryptonLLog.e("EffectDownloaderHelper", "mEffectConfigService.effectHost() must not be null");
            return;
        }
        if (strEffectHost.endsWith("/")) {
            strEffectHost = strEffectHost.substring(0, strEffectHost.length() - 1);
        }
        if (strEffectHost.length() > 0) {
            arrayList.add(new Host(strEffectHost));
            DownloadableModelConfig.Builder builder = new DownloadableModelConfig.Builder();
            builder.setAssetManager(contextLIZIZ.getAssets());
            builder.setJsonConverter(new IJsonConverter() { // from class: X.0jH8
                @Override // com.ss.android.ugc.effectmanager.common.listener.IJsonConverter
                public final <T> String convertObjToJson(T t2) {
                    return GsonProtectorUtils.toJson(new Gson(), t2);
                }

                @Override // com.ss.android.ugc.effectmanager.common.listener.IJsonConverter
                public final <T> T convertJsonToObj(InputStream inputStream, Class<T> cls) throws IOException {
                    Gson gson = new Gson();
                    try {
                        JsonReader jsonReader = new JsonReader(new InputStreamReader(inputStream, "UTF-8"));
                        T t2 = (T) Primitives.wrap(cls).cast(gson.fromJson(jsonReader, cls));
                        jsonReader.close();
                        inputStream.close();
                        return t2;
                    } catch (Exception e) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        return null;
                    }
                }
            });
            builder.setAppId(strAppID);
            builder.setAccessKey(strAccessKey);
            builder.setDeviceType(Build.MODEL);
            builder.setHosts(arrayList);
            builder.setSdkVersion(LJIIJ);
            builder.setWorkspace(new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(contextLIZIZ.getApplicationContext()), "model").toString());
            builder.setEffectNetWorker(new EffectNetworkTTNetImpl());
            builder.setExecutor(new Executor() { // from class: X.12mI
                @Override // java.util.concurrent.Executor
                public final void execute(Runnable runnable) {
                    runnable.run();
                }
            });
            builder.setContext(contextLIZIZ.getApplicationContext());
            DownloadableModelConfig downloadableModelConfigBuild = builder.build();
            if (!DownloadableModelSupport.isInitialized()) {
                try {
                    DownloadableModelSupport.initialize(downloadableModelConfigBuild);
                } catch (Throwable th) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("Failed to initialize DownloadableModelSupport ");
                    sb2.append(th.toString());
                    KryptonLLog.e("EffectDownloaderHelper", StringBuilderCache.release(sb2));
                }
            }
            DownloadableModelSupport downloadableModelSupport = DownloadableModelSupport.getInstance();
            this.LIZJ = downloadableModelSupport;
            if (downloadableModelSupport == null) {
                KryptonLLog.e("EffectDownloaderHelper", "download model support must not be null");
                return;
            }
            EffectConfiguration.Builder builder2 = new EffectConfiguration.Builder();
            builder2.region("cn");
            builder2.effectDir(new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(contextLIZIZ.getApplicationContext()), "effect"));
            builder2.accessKey(strAccessKey);
            builder2.channel("local_test");
            builder2.sdkVersion(LJIIJ);
            builder2.appVersion("14.5.0");
            builder2.platform("android");
            builder2.deviceType(Build.MODEL);
            builder2.deviceId("0");
            builder2.JsonConverter(new IJsonConverter() { // from class: X.0jH8
                @Override // com.ss.android.ugc.effectmanager.common.listener.IJsonConverter
                public final <T> String convertObjToJson(T t2) {
                    return GsonProtectorUtils.toJson(new Gson(), t2);
                }

                @Override // com.ss.android.ugc.effectmanager.common.listener.IJsonConverter
                public final <T> T convertJsonToObj(InputStream inputStream, Class<T> cls) throws IOException {
                    Gson gson = new Gson();
                    try {
                        JsonReader jsonReader = new JsonReader(new InputStreamReader(inputStream, "UTF-8"));
                        T t2 = (T) Primitives.wrap(cls).cast(gson.fromJson(jsonReader, cls));
                        jsonReader.close();
                        inputStream.close();
                        return t2;
                    } catch (Exception e) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        return null;
                    }
                }
            });
            builder2.effectNetWorker(new EffectNetworkTTNetImpl());
            builder2.hosts(arrayList);
            builder2.context(contextLIZIZ.getApplicationContext());
            builder2.retryCount(3);
            builder2.effectFetcher(this.LIZJ.getEffectFetcher());
            EffectConfiguration effectConfigurationBuild = builder2.build();
            EffectManager effectManager = new EffectManager();
            this.LIZIZ = effectManager;
            if (effectManager.init(effectConfigurationBuild)) {
                return;
            }
            KryptonLLog.e("EffectDownloaderHelper", "Init Effect Manager Error");
            return;
        }
        KryptonLLog.e("EffectDownloaderHelper", "host must not be empty");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r15v2, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r15v8 */
    public static void LIZLLL(String str, InterfaceC2317671Fh4 interfaceC2317671Fh4) throws Throwable {
        ZipFile zipFile;
        FileOutputStream fileOutputStream;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start unzip file ");
        sb.append((String) str);
        KryptonLLog.i("EffectDownloaderHelper", StringBuilderCache.release(sb));
        File file = new File((String) str);
        if (!file.exists()) {
            KryptonLLog.e("EffectDownloaderHelper", "file not exits");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("zip file not exits, path ");
            sb2.append((String) str);
            interfaceC2317671Fh4.onFailed(StringBuilderCache.release(sb2));
            return;
        }
        String strSubstring = str.substring(0, str.lastIndexOf("/"));
        InputStream inputStream = null;
        try {
            try {
                zipFile = new ZipFile((String) str);
            } catch (Throwable th) {
                th = th;
            }
            try {
                Enumeration<? extends ZipEntry> enumerationEntries = zipFile.entries();
                fileOutputStream = null;
                while (enumerationEntries.hasMoreElements()) {
                    try {
                        ZipEntry zipEntryNextElement = enumerationEntries.nextElement();
                        if (!zipEntryNextElement.getName().contains("../")) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append(strSubstring);
                            String str2 = File.separator;
                            sb3.append(str2);
                            String strRelease = StringBuilderCache.release(sb3);
                            if (new File(strRelease, zipEntryNextElement.getName()).getCanonicalPath().startsWith(new File(strRelease).getCanonicalPath())) {
                                if (zipEntryNextElement.isDirectory()) {
                                    new File(new String(zipEntryNextElement.getName().getBytes("8859_1"), "GB2312")).mkdir();
                                } else {
                                    inputStream = zipFile.getInputStream(zipEntryNextElement);
                                    StringBuilder sb4 = StringBuilderCache.get();
                                    sb4.append(strSubstring);
                                    sb4.append(str2);
                                    sb4.append(zipEntryNextElement.getName());
                                    File file2 = new File(new String(StringBuilderCache.release(sb4).getBytes("8859_1"), "GB2312"));
                                    if (!file2.exists()) {
                                        File parentFile = file2.getParentFile();
                                        if (!parentFile.exists()) {
                                            parentFile.mkdirs();
                                        }
                                        file2.createNewFile();
                                    }
                                    FileOutputStream fileOutputStream2 = new FileOutputStream(file2);
                                    try {
                                        StringBuilder sb5 = StringBuilderCache.get();
                                        sb5.append("unzip file ");
                                        sb5.append(file2.getPath());
                                        KryptonLLog.i("EffectDownloaderHelper", StringBuilderCache.release(sb5));
                                        byte[] bArr = new byte[2048];
                                        while (true) {
                                            int i = inputStream.read(bArr);
                                            if (i <= 0) {
                                                break;
                                            } else {
                                                fileOutputStream2.write(bArr, 0, i);
                                            }
                                        }
                                        inputStream.close();
                                        fileOutputStream2.close();
                                        fileOutputStream = fileOutputStream2;
                                    } catch (IOException e) {
                                        e = e;
                                        fileOutputStream = fileOutputStream2;
                                        KryptonLLog.e("EffectDownloaderHelper", "zip file is corrupted");
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                                        StringBuilder sb6 = StringBuilderCache.get();
                                        sb6.append("unzip file failed ");
                                        sb6.append(e);
                                        interfaceC2317671Fh4.onFailed(StringBuilderCache.release(sb6));
                                        if (inputStream != null) {
                                            try {
                                                inputStream.close();
                                            } catch (IOException e2) {
                                                StringBuilder sb7 = StringBuilderCache.get();
                                                sb7.append("io stream close throw exception ");
                                                sb7.append(e2.toString());
                                                KryptonLLog.e("EffectDownloaderHelper", StringBuilderCache.release(sb7));
                                            }
                                        }
                                        if (fileOutputStream != null) {
                                            try {
                                                fileOutputStream.close();
                                            } catch (IOException e3) {
                                                StringBuilder sb8 = StringBuilderCache.get();
                                                sb8.append("io stream close throw exception ");
                                                sb8.append(e3.toString());
                                                KryptonLLog.e("EffectDownloaderHelper", StringBuilderCache.release(sb8));
                                            }
                                        }
                                        if (zipFile == null) {
                                            return;
                                        }
                                        zipFile.close();
                                    } catch (Throwable th2) {
                                        th = th2;
                                        str = fileOutputStream2;
                                        if (inputStream != null) {
                                            try {
                                                inputStream.close();
                                            } catch (IOException e4) {
                                                StringBuilder sb9 = StringBuilderCache.get();
                                                sb9.append("io stream close throw exception ");
                                                sb9.append(e4.toString());
                                                KryptonLLog.e("EffectDownloaderHelper", StringBuilderCache.release(sb9));
                                            }
                                        }
                                        if (str != 0) {
                                            try {
                                                str.close();
                                            } catch (IOException e5) {
                                                StringBuilder sb10 = StringBuilderCache.get();
                                                sb10.append("io stream close throw exception ");
                                                sb10.append(e5.toString());
                                                KryptonLLog.e("EffectDownloaderHelper", StringBuilderCache.release(sb10));
                                            }
                                        }
                                        if (zipFile == null) {
                                            throw th;
                                        }
                                        try {
                                            zipFile.close();
                                            throw th;
                                        } catch (IOException e6) {
                                            StringBuilder sb11 = StringBuilderCache.get();
                                            sb11.append("zipFile close throw exception ");
                                            sb11.append(e6.toString());
                                            KryptonLLog.e("EffectDownloaderHelper", StringBuilderCache.release(sb11));
                                            throw th;
                                        }
                                    }
                                }
                            } else {
                                throw new SecurityException("unzip slip");
                            }
                        }
                    } catch (IOException e7) {
                        e = e7;
                    }
                }
                interfaceC2317671Fh4.onFinish();
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (IOException e8) {
                        StringBuilder sb12 = StringBuilderCache.get();
                        sb12.append("io stream close throw exception ");
                        sb12.append(e8.toString());
                        KryptonLLog.e("EffectDownloaderHelper", StringBuilderCache.release(sb12));
                    }
                }
                if (fileOutputStream != null) {
                    try {
                        fileOutputStream.close();
                    } catch (IOException e9) {
                        StringBuilder sb13 = StringBuilderCache.get();
                        sb13.append("io stream close throw exception ");
                        sb13.append(e9.toString());
                        KryptonLLog.e("EffectDownloaderHelper", StringBuilderCache.release(sb13));
                    }
                }
            } catch (IOException e10) {
                e = e10;
                fileOutputStream = null;
            } catch (Throwable th3) {
                th = th3;
                zipFile.close();
                throw th;
            }
        } catch (IOException e11) {
            e = e11;
            zipFile = null;
            fileOutputStream = null;
        } catch (Throwable th4) {
            throw th4;
        }
        try {
            zipFile.close();
        } catch (IOException e12) {
            StringBuilder sb14 = StringBuilderCache.get();
            sb14.append("zipFile close throw exception ");
            sb14.append(e12.toString());
            KryptonLLog.e("EffectDownloaderHelper", StringBuilderCache.release(sb14));
        }
    }

    public final void LIZJ(long j, String str, String[] strArr) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        HashMap map = new HashMap();
        if (str != null && !str.isEmpty()) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    JSONArray jSONArray = JSONObjectProtectorUtils.getJSONArray(jSONObject, next);
                    ArrayList arrayList = new ArrayList();
                    for (int i = 0; i < jSONArray.length(); i++) {
                        arrayList.add(JSONArrayProtectorUtils.getString(jSONArray, i));
                    }
                    map.put(next, arrayList);
                }
            } catch (Exception unused) {
                KryptonLLog.e("EffectDownloaderHelper", "Model names json decode error");
            }
        }
        ThreadMethodProxy.start(new TransmitThread(new RunnableC2317441Fgh(this, strArr, map, jCurrentTimeMillis, j)));
    }
}
