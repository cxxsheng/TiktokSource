package X;

import bytekn.foundation.io.file.FileManager;
import bytekn.foundation.io.file.IOException;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ugc.effectplatform.bridge.network.EmptyByteReadStream;
import com.ss.ugc.effectplatform.bridge.network.HTTPMethod;
import com.ss.ugc.effectplatform.bridge.network.INetworkClient;
import com.ss.ugc.effectplatform.bridge.network.NetRequest;
import com.ss.ugc.effectplatform.bridge.network.NetResponse;
import com.ss.ugc.effectplatform.exception.CurrentEditingException;
import com.ss.ugc.effectplatform.exception.MD5Exception;
import com.ss.ugc.effectplatform.exception.NetException;
import com.ss.ugc.effectplatform.exception.UnzipException;
import com.ss.ugc.effectplatform.exception.UrlNotExistException;
import com.ss.ugc.effectplatform.preload.DownloadType;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.1Fe3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2315801Fe3 {
    public final INetworkClient LIZ;
    public final InterfaceC2316061FeT LIZIZ;
    public final InterfaceC2316341Fev LIZJ;
    public final DownloadType LIZLLL;

    public final void LIZIZ(long j, String str) {
        String strName;
        C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        DownloadType downloadType = this.LIZLLL;
        if (downloadType == null) {
            strName = null;
        } else {
            strName = downloadType.name();
        }
        sb.append((Object) strName);
        sb.append("-->");
        sb.append(str);
        sb.append(" , cost ");
        sb.append(j);
        sb.append(" mills.");
        String strRelease = StringBuilderCache.release(sb);
        c2318031Fhe.getClass();
        C2318031Fhe.LIZ("DownloadManager", strRelease);
    }

    public C2315801Fe3(INetworkClient iNetworkClient, InterfaceC2316061FeT interfaceC2316061FeT, InterfaceC2316341Fev interfaceC2316341Fev, DownloadType downloadType) {
        this.LIZ = iNetworkClient;
        this.LIZIZ = interfaceC2316061FeT;
        this.LIZJ = interfaceC2316341Fev;
        this.LIZLLL = downloadType;
    }

    public final void LIZ(String downloadUrl, String filePath, List backupUrl, long j, String tag, C2314691FcG c2314691FcG) throws Exception {
        NetResponse netResponseFetchFromNetwork;
        Intrinsics.checkNotNullParameter(downloadUrl, "downloadUrl");
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(backupUrl, "backupUrl");
        Intrinsics.checkNotNullParameter(tag, "tag");
        C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("downloadUrl=");
        sb.append(downloadUrl);
        sb.append(" start");
        String strRelease = StringBuilderCache.release(sb);
        c2318031Fhe.getClass();
        C2318031Fhe.LIZ("DownloadManager", strRelease);
        C2315911FeE c2315911FeE = new C2315911FeE();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if ((!C1020003s3.LIZIZ(downloadUrl)) && !C1020003s3.LIZIZ(filePath)) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("ParamsNetLimit", Long.valueOf(j));
            NetRequest netRequest = new NetRequest(downloadUrl, backupUrl, HTTPMethod.GET, null, null, null, linkedHashMap, 56);
            try {
                INetworkClient iNetworkClient = this.LIZ;
                if (iNetworkClient instanceof InterfaceC2315931FeG) {
                    netResponseFetchFromNetwork = ((InterfaceC2315931FeG) iNetworkClient).LIZ(netRequest, filePath, tag, c2314691FcG);
                } else {
                    netResponseFetchFromNetwork = iNetworkClient.fetchFromNetwork(netRequest);
                }
                if (netResponseFetchFromNetwork != null) {
                    if (netResponseFetchFromNetwork.LIZ == 206) {
                        c2315911FeE.LJFF = new NetException(10019, "Pause download");
                        c2315911FeE.LJ = -2L;
                        c2314691FcG.LIZ(c2315911FeE);
                        return;
                    }
                    if (netResponseFetchFromNetwork.LIZ == 600) {
                        c2315911FeE.LJFF = new NetException(10001, "Cancel download");
                        c2315911FeE.LJ = -3L;
                        c2314691FcG.LIZ(c2315911FeE);
                        return;
                    }
                    if (netResponseFetchFromNetwork.LIZ == 200) {
                        c2315911FeE.LIZIZ = System.currentTimeMillis() - jCurrentTimeMillis;
                        LIZIZ(c2315911FeE.LIZIZ, Intrinsics.stringPlus("fetchInputStream success! url: ", downloadUrl));
                        try {
                            this.LIZIZ.LIZ(new C2315921FeF(netResponseFetchFromNetwork.LIZIZ), netResponseFetchFromNetwork.LIZJ, null);
                            c2315911FeE.LJ = C2315281FdD.LJII(filePath);
                            c2315911FeE.LIZJ = System.currentTimeMillis() - jCurrentTimeMillis;
                            LIZIZ(c2315911FeE.LIZJ, Intrinsics.stringPlus("writeToDisk success! url: ", downloadUrl));
                            InterfaceC2316341Fev interfaceC2316341Fev = this.LIZJ;
                            if (interfaceC2316341Fev == null) {
                                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                                c2315911FeE.LIZ = jCurrentTimeMillis2;
                                LIZIZ(jCurrentTimeMillis2, "unnecessary to unzip, download success");
                                c2314691FcG.LIZ(c2315911FeE);
                                return;
                            }
                            long jCurrentTimeMillis3 = System.currentTimeMillis();
                            try {
                                boolean zLIZ = interfaceC2316341Fev.LIZ(filePath);
                                FileManager.LIZ.getClass();
                                FileManager.LJIILJJIL(filePath);
                                c2315911FeE.LIZLLL = System.currentTimeMillis() - jCurrentTimeMillis3;
                                c2315911FeE.LIZ = System.currentTimeMillis() - jCurrentTimeMillis;
                                if (zLIZ) {
                                    LIZIZ(c2315911FeE.LIZLLL, Intrinsics.stringPlus("unzip success! url: ", downloadUrl));
                                    LIZIZ(c2315911FeE.LIZ, Intrinsics.stringPlus("download success! url: ", downloadUrl));
                                    c2314691FcG.LIZ(c2315911FeE);
                                    return;
                                }
                                c2315911FeE.LJFF = new UnzipException("unzip file failed!");
                                LIZIZ(c2315911FeE.LIZLLL, Intrinsics.stringPlus("unzip failed! url: ", downloadUrl));
                                LIZIZ(c2315911FeE.LIZ, Intrinsics.stringPlus("download failed! url: ", downloadUrl));
                                c2314691FcG.LIZ(c2315911FeE);
                                netResponseFetchFromNetwork.LIZJ = -1L;
                                return;
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.u.eff1.pre1.PreloadDownloadManager", "download2", "java/lang/Exception", ProfileManager.VERSION);
                                if (!(e instanceof MD5Exception) && !(e instanceof CurrentEditingException) && !(e instanceof IOException) && !(e instanceof UnzipException)) {
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append((Object) Reflection.getOrCreateKotlinClass(e.getClass()).getQualifiedName());
                                    sb2.append(':');
                                    sb2.append((Object) e.getMessage());
                                    throw new UnzipException(StringBuilderCache.release(sb2));
                                }
                                throw e;
                            }
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.s.u.eff1.pre1.PreloadDownloadManager", "download2", "java/lang/Exception", ProfileManager.VERSION);
                            if (!(e2 instanceof MD5Exception) && !(e2 instanceof CurrentEditingException) && !(e2 instanceof IOException)) {
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append((Object) Reflection.getOrCreateKotlinClass(e2.getClass()).getQualifiedName());
                                sb3.append(':');
                                sb3.append((Object) e2.getMessage());
                                throw new IOException(StringBuilderCache.release(sb3));
                            }
                            throw e2;
                        }
                    }
                }
            } catch (Exception e3) {
                CatcherTrace.reportThrowable(e3, "c.s.u.eff1.pre1.PreloadDownloadManager", "download2", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append((Object) Reflection.getOrCreateKotlinClass(e3.getClass()).getQualifiedName());
                sb4.append(':');
                sb4.append((Object) e3.getMessage());
                c2315911FeE.LJFF = new NetException(400, StringBuilderCache.release(sb4));
                netResponseFetchFromNetwork = null;
            }
            c2315911FeE.LIZ = System.currentTimeMillis() - jCurrentTimeMillis;
            if (netResponseFetchFromNetwork != null) {
                int i = netResponseFetchFromNetwork.LIZ;
                String strStringPlus = netResponseFetchFromNetwork.LIZLLL;
                if (strStringPlus == null) {
                    strStringPlus = Intrinsics.stringPlus("status code is ", Integer.valueOf(i));
                }
                c2315911FeE.LJFF = new NetException(i, strStringPlus);
            }
            LIZIZ(c2315911FeE.LIZ, Intrinsics.stringPlus("fetchFromNetwork failed! url: ", downloadUrl));
            c2314691FcG.LIZ(c2315911FeE);
            if (netResponseFetchFromNetwork == null) {
                new NetResponse(-1, new EmptyByteReadStream(), -1L, null);
                return;
            }
            return;
        }
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("[错误][下载][下载链接:");
        sb5.append(downloadUrl);
        sb5.append("][下载文件地址:");
        sb5.append(filePath);
        sb5.append(']');
        C2318031Fhe.LIZIZ("JKL", StringBuilderCache.release(sb5), null);
        c2315911FeE.LIZ = System.currentTimeMillis() - jCurrentTimeMillis;
        c2315911FeE.LJFF = new UrlNotExistException("invalid url");
        LIZIZ(c2315911FeE.LIZ, Intrinsics.stringPlus("download failed! url: ", downloadUrl));
        c2314691FcG.LIZ(c2315911FeE);
        new NetResponse(-1, new EmptyByteReadStream(), -1L, null);
    }
}
