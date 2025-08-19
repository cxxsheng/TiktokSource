package com.benchmark.network;

import X.C0IJ2;
import X.C1784050wPw;
import X.C2267981Dj7;
import X.C2295331Em8;
import X.InterfaceC19515211Gp;
import X.InterfaceC2295341Em9;
import com.benchmark.netUtils.BytebenchAPI;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.mime.TypedInput;
import com.bytedance.ttnet.utils.RetrofitUtils;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes46.dex */
public class BXNetWorkController {
    public static InterfaceC2295341Em9 mNetWorker;

    public static String getNetworkClassify() {
        return C0IJ2.LIZ();
    }

    public static void init() {
        if (mNetWorker == null) {
            mNetWorker = new C2295331Em8();
        }
    }

    public static void setNetWorkImp(InterfaceC2295341Em9 interfaceC2295341Em9) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setNetWorkImp: ");
        sb.append(interfaceC2295341Em9.toString());
        StringBuilderCache.release(sb);
        C1784050wPw.LIZJ("BXNetWorkController");
        mNetWorker = interfaceC2295341Em9;
    }

    public static ByteBenchResponse execute(ByteBenchRequest byteBenchRequest) throws IOException {
        Map<String, String> mapLIZ;
        ByteBenchResponse byteBenchResponse = new ByteBenchResponse();
        if (mNetWorker != null) {
            ByteArrayOutputStream byteArrayOutputStreamLIZ = null;
            try {
                try {
                    HashMap<String, String> map = byteBenchRequest.mHeaders;
                    InterfaceC19515211Gp interfaceC19515211Gp = C2267981Dj7.LIZ;
                    if (interfaceC19515211Gp != null && (mapLIZ = interfaceC19515211Gp.LIZ()) != null && map != null) {
                        map.putAll(mapLIZ);
                    }
                    byteArrayOutputStreamLIZ = ((C2295331Em8) mNetWorker).LIZ(byteBenchRequest, byteBenchResponse);
                } catch (Throwable th) {
                    if (0 != 0) {
                        try {
                            byteArrayOutputStreamLIZ.close();
                        } catch (Exception unused) {
                        }
                    }
                    throw th;
                }
            } catch (IOException e) {
                byteBenchResponse.mMessage = e.getMessage();
                byteBenchResponse.mErrorCode = -1;
                if (0 != 0) {
                }
            }
            if (byteArrayOutputStreamLIZ == null) {
                byteBenchResponse.mErrorCode = -1;
                return byteBenchResponse;
            }
            byteBenchResponse.mData = byteArrayOutputStreamLIZ.toString();
            byteBenchResponse.mErrorCode = 0;
            try {
                byteArrayOutputStreamLIZ.close();
                return byteBenchResponse;
            } catch (Exception unused2) {
            }
        } else {
            byteBenchResponse.mErrorCode = -1;
        }
        return byteBenchResponse;
    }

    public static boolean downloadFile(String str, String str2, String str3) throws Throwable {
        if (mNetWorker == null) {
            return false;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        HashMap map = new HashMap();
        BufferedOutputStream bufferedOutputStream = null;
        try {
            try {
                File file = new File(str2);
                if (!file.exists()) {
                    file.mkdir();
                }
                SsResponse<TypedInput> ssResponseExecute = ((BytebenchAPI) RetrofitUtils.getSsRetrofit(str).create(BytebenchAPI.class)).downloadFile("", linkedHashMap, map).execute();
                if (!ssResponseExecute.isSuccessful()) {
                    return false;
                }
                BufferedInputStream bufferedInputStream = new BufferedInputStream(ssResponseExecute.body().in());
                try {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(str2);
                    sb.append("/");
                    sb.append(str3);
                    BufferedOutputStream bufferedOutputStream2 = new BufferedOutputStream(new FileOutputStream(new File(StringBuilderCache.release(sb))));
                    try {
                        byte[] bArr = new byte[1024];
                        while (true) {
                            int i = bufferedInputStream.read(bArr, 0, 1024);
                            if (i == -1) {
                                break;
                            }
                            bufferedOutputStream2.write(bArr, 0, i);
                        }
                        bufferedOutputStream2.flush();
                        try {
                            bufferedInputStream.close();
                            bufferedOutputStream2.close();
                        } catch (Exception unused) {
                        }
                        C1784050wPw.LIZ("ByteBenchNetWorkImp");
                        return true;
                    } catch (Exception unused2) {
                        bufferedOutputStream = bufferedOutputStream2;
                        bufferedInputStream.close();
                        if (bufferedOutputStream == null) {
                            return false;
                        }
                        bufferedOutputStream.close();
                        return false;
                    } catch (Throwable th) {
                        th = th;
                        bufferedOutputStream = bufferedOutputStream2;
                        try {
                            bufferedInputStream.close();
                            if (bufferedOutputStream != null) {
                                bufferedOutputStream.close();
                                throw th;
                            }
                            throw th;
                        } catch (Exception unused3) {
                            throw th;
                        }
                    }
                } catch (Exception unused4) {
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        } catch (Exception unused5) {
            return false;
        }
    }
}
