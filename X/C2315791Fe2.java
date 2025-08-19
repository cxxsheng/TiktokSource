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
import com.ss.ugc.effectplatform.download.DownloadType;
import com.ss.ugc.effectplatform.exception.CurrentEditingException;
import com.ss.ugc.effectplatform.exception.MD5Exception;
import com.ss.ugc.effectplatform.exception.NetException;
import com.ss.ugc.effectplatform.exception.UnzipException;
import com.ss.ugc.effectplatform.exception.UrlNotExistException;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.1Fe2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2315791Fe2 {
    public final INetworkClient LIZ;
    public final InterfaceC2316061FeT LIZIZ;
    public final InterfaceC2316341Fev LIZJ;
    public final DownloadType LIZLLL;
    public final String LJ;

    public final NetResponse LIZIZ(C2314551Fc2 downloadConfig) {
        NetResponse netResponseFetchFromNetwork;
        Intrinsics.checkNotNullParameter(downloadConfig, "downloadConfig");
        C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[DownloadManager][Start][URL: ");
        sb.append(downloadConfig.LIZ);
        sb.append(']');
        String strRelease = StringBuilderCache.release(sb);
        c2318031Fhe.getClass();
        C2318031Fhe.LIZ("DownloadManager", strRelease);
        C2315911FeE c2315911FeE = new C2315911FeE();
        long jCurrentTimeMillis = System.currentTimeMillis();
        String str = downloadConfig.LIZLLL;
        if (str == null) {
            str = this.LJ;
        }
        if ((!C1020003s3.LIZIZ(downloadConfig.LIZ)) && !C1020003s3.LIZIZ(str)) {
            InterfaceC2316021FeP interfaceC2316021FeP = downloadConfig.LJ;
            if (interfaceC2316021FeP != null) {
                interfaceC2316021FeP.onStart();
            }
            NetRequest netRequest = new NetRequest(downloadConfig.LIZ, downloadConfig.LIZIZ, HTTPMethod.GET, null, null, null, null, 184);
            Regex regex = C2315251FdA.LJIJJLI;
            String strLJI = C2315281FdD.LJI(str);
            Intrinsics.checkNotNull(strLJI);
            String strLIZJ = C2315291FdE.LIZJ(strLJI);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append((Object) C2315281FdD.LJIIIIZZ(str));
            FileManager.LIZ.getClass();
            sb2.append(FileManager.LJFF);
            sb2.append(strLIZJ);
            String strRelease2 = StringBuilderCache.release(sb2);
            try {
                INetworkClient iNetworkClient = this.LIZ;
                if (iNetworkClient instanceof InterfaceC2315931FeG) {
                    netResponseFetchFromNetwork = ((InterfaceC2315931FeG) iNetworkClient).LIZ(netRequest, strRelease2, downloadConfig.LIZJ, downloadConfig.LJ);
                } else {
                    netResponseFetchFromNetwork = iNetworkClient.fetchFromNetwork(netRequest);
                }
                if (netResponseFetchFromNetwork != null) {
                    if (netResponseFetchFromNetwork.LIZ == 206 || netResponseFetchFromNetwork.LIZ == 600) {
                        return netResponseFetchFromNetwork;
                    }
                    if (netResponseFetchFromNetwork.LIZ == 200) {
                        c2315911FeE.LIZIZ = System.currentTimeMillis() - jCurrentTimeMillis;
                        LIZLLL(c2315911FeE.LIZIZ, Intrinsics.stringPlus("fetchInputStream success! url: ", downloadConfig.LIZ));
                        try {
                            try {
                                this.LIZIZ.LIZ(new C2315921FeF(netResponseFetchFromNetwork.LIZIZ), netResponseFetchFromNetwork.LIZJ, downloadConfig.LJ);
                                String strLJIIIIZZ = C2315281FdD.LJIIIIZZ(netResponseFetchFromNetwork.LJ);
                                if (strLJIIIIZZ != null && strLJIIIIZZ.length() > 0 && !Intrinsics.areEqual(strLJIIIIZZ, C2315281FdD.LJIIIIZZ(str)) && StringsKt__StringsKt.contains$default((CharSequence) strLJIIIIZZ, (CharSequence) "effectpreload", false, 2, (Object) null)) {
                                    C2315281FdD.LJ(netResponseFetchFromNetwork.LJ);
                                }
                                c2315911FeE.LJ = C2315281FdD.LJII(strRelease2);
                                c2315911FeE.LIZJ = System.currentTimeMillis() - jCurrentTimeMillis;
                                LIZLLL(c2315911FeE.LIZJ, Intrinsics.stringPlus("writeToDisk success! url: ", downloadConfig.LIZ));
                                InterfaceC2316341Fev interfaceC2316341Fev = this.LIZJ;
                                if (interfaceC2316341Fev == null) {
                                    long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                                    c2315911FeE.LIZ = jCurrentTimeMillis2;
                                    LIZLLL(jCurrentTimeMillis2, "unnecessary to unzip, download success");
                                    InterfaceC2316021FeP interfaceC2316021FeP2 = downloadConfig.LJ;
                                    if (interfaceC2316021FeP2 != null) {
                                        interfaceC2316021FeP2.LIZ(c2315911FeE);
                                    }
                                    return netResponseFetchFromNetwork;
                                }
                                long jCurrentTimeMillis3 = System.currentTimeMillis();
                                try {
                                    boolean zLIZ = interfaceC2316341Fev.LIZ(strRelease2);
                                    FileManager.LIZ.getClass();
                                    FileManager.LJIILJJIL(strRelease2);
                                    c2315911FeE.LIZLLL = System.currentTimeMillis() - jCurrentTimeMillis3;
                                    c2315911FeE.LIZ = System.currentTimeMillis() - jCurrentTimeMillis;
                                    if (zLIZ) {
                                        LIZLLL(c2315911FeE.LIZLLL, Intrinsics.stringPlus("unzip success! url: ", downloadConfig.LIZ));
                                        LIZLLL(c2315911FeE.LIZ, Intrinsics.stringPlus("download success! url: ", downloadConfig.LIZ));
                                        InterfaceC2316021FeP interfaceC2316021FeP3 = downloadConfig.LJ;
                                        if (interfaceC2316021FeP3 != null) {
                                            interfaceC2316021FeP3.LIZ(c2315911FeE);
                                        }
                                        return netResponseFetchFromNetwork;
                                    }
                                    c2315911FeE.LJFF = new UnzipException("unzip file failed!");
                                    LIZLLL(c2315911FeE.LIZLLL, Intrinsics.stringPlus("unzip failed! url: ", downloadConfig.LIZ));
                                    LIZLLL(c2315911FeE.LIZ, Intrinsics.stringPlus("download failed! url: ", downloadConfig.LIZ));
                                    InterfaceC2316021FeP interfaceC2316021FeP4 = downloadConfig.LJ;
                                    if (interfaceC2316021FeP4 != null) {
                                        interfaceC2316021FeP4.LIZ(c2315911FeE);
                                    }
                                    netResponseFetchFromNetwork.LIZJ = -1L;
                                    return netResponseFetchFromNetwork;
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.u.eff1.do.dow20", "download2", "java/lang/Exception", ProfileManager.VERSION);
                                    if (!(e instanceof MD5Exception) && !(e instanceof CurrentEditingException) && !(e instanceof IOException) && !(e instanceof UnzipException)) {
                                        StringBuilder sb3 = StringBuilderCache.get();
                                        sb3.append((Object) Reflection.getOrCreateKotlinClass(e.getClass()).getQualifiedName());
                                        sb3.append(':');
                                        sb3.append((Object) e.getMessage());
                                        throw new UnzipException(StringBuilderCache.release(sb3));
                                    }
                                    throw e;
                                }
                            } catch (Exception e2) {
                                e = e2;
                                CatcherTrace.reportThrowable(e, "c.s.u.eff1.do.dow20", "download2", "java/lang/Exception", ProfileManager.VERSION);
                                if (!(e instanceof MD5Exception) && !(e instanceof CurrentEditingException) && !(e instanceof IOException)) {
                                    StringBuilder sb4 = StringBuilderCache.get();
                                    sb4.append((Object) Reflection.getOrCreateKotlinClass(e.getClass()).getQualifiedName());
                                    sb4.append(':');
                                    sb4.append((Object) e.getMessage());
                                    throw new IOException(StringBuilderCache.release(sb4));
                                }
                                throw e;
                            }
                        } catch (Exception e3) {
                            e = e3;
                        }
                    }
                }
            } catch (Exception e4) {
                CatcherTrace.reportThrowable(e4, "c.s.u.eff1.do.dow20", "download2", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append((Object) Reflection.getOrCreateKotlinClass(e4.getClass()).getQualifiedName());
                sb5.append(':');
                sb5.append((Object) e4.getMessage());
                c2315911FeE.LJFF = new NetException(400, StringBuilderCache.release(sb5));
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
            LIZLLL(c2315911FeE.LIZ, Intrinsics.stringPlus("fetchFromNetwork failed! url: ", downloadConfig.LIZ));
            InterfaceC2316021FeP interfaceC2316021FeP5 = downloadConfig.LJ;
            if (interfaceC2316021FeP5 != null) {
                interfaceC2316021FeP5.LIZ(c2315911FeE);
            }
            if (netResponseFetchFromNetwork == null) {
                return new NetResponse(-1, new EmptyByteReadStream(), -1L, null);
            }
            return netResponseFetchFromNetwork;
        }
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("[DownloadManager][错误][下载][下载链接:");
        sb6.append(downloadConfig.LIZ);
        sb6.append("][下载文件地址:");
        sb6.append((Object) str);
        sb6.append(']');
        C2318031Fhe.LIZIZ("JKL", StringBuilderCache.release(sb6), null);
        c2315911FeE.LIZ = System.currentTimeMillis() - jCurrentTimeMillis;
        c2315911FeE.LJFF = new UrlNotExistException("invalid url");
        LIZLLL(c2315911FeE.LIZ, Intrinsics.stringPlus("download failed! url: ", downloadConfig.LIZ));
        InterfaceC2316021FeP interfaceC2316021FeP6 = downloadConfig.LJ;
        if (interfaceC2316021FeP6 != null) {
            interfaceC2316021FeP6.LIZ(c2315911FeE);
        }
        return new NetResponse(-1, new EmptyByteReadStream(), -1L, null);
    }

    public final void LIZLLL(long j, String str) {
        String strName;
        C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[DownloadManager][");
        DownloadType downloadType = this.LIZLLL;
        if (downloadType == null) {
            strName = null;
        } else {
            strName = downloadType.name();
        }
        sb.append((Object) strName);
        sb.append("]-->");
        sb.append(str);
        sb.append(" , cost ");
        sb.append(j);
        sb.append(" mills.");
        String strRelease = StringBuilderCache.release(sb);
        c2318031Fhe.getClass();
        C2318031Fhe.LIZ("DownloadManager", strRelease);
    }

    public final long LIZ(String downloadUrl, InterfaceC2316021FeP interfaceC2316021FeP) {
        NetResponse netResponseFetchFromNetwork;
        Intrinsics.checkNotNullParameter(downloadUrl, "downloadUrl");
        C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[DownloadManager][Start][URL: ");
        sb.append(downloadUrl);
        sb.append(']');
        String strRelease = StringBuilderCache.release(sb);
        c2318031Fhe.getClass();
        C2318031Fhe.LIZ("DownloadManager", strRelease);
        C2315911FeE c2315911FeE = new C2315911FeE();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!C1020003s3.LIZIZ(downloadUrl)) {
            interfaceC2316021FeP.onStart();
            try {
                netResponseFetchFromNetwork = this.LIZ.fetchFromNetwork(new NetRequest(downloadUrl, null, HTTPMethod.GET, null, null, null, null, 186));
                if (netResponseFetchFromNetwork != null && netResponseFetchFromNetwork.LIZ == 200) {
                    c2315911FeE.LIZIZ = System.currentTimeMillis() - jCurrentTimeMillis;
                    LIZLLL(c2315911FeE.LIZIZ, Intrinsics.stringPlus("fetchInputStream success! url: ", downloadUrl));
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    try {
                        String strLIZ = this.LIZIZ.LIZ(new C2315921FeF(netResponseFetchFromNetwork.LIZIZ), netResponseFetchFromNetwork.LIZJ, interfaceC2316021FeP);
                        if (strLIZ == null) {
                            return -1L;
                        }
                        long jLJII = C2315281FdD.LJII(strLIZ);
                        c2315911FeE.LJ = jLJII;
                        c2315911FeE.LIZJ = System.currentTimeMillis() - jCurrentTimeMillis2;
                        if (jLJII > 0) {
                            LIZLLL(c2315911FeE.LIZJ, Intrinsics.stringPlus("writeToDisk success! url: ", downloadUrl));
                            InterfaceC2316341Fev interfaceC2316341Fev = this.LIZJ;
                            if (interfaceC2316341Fev == null) {
                                long jCurrentTimeMillis3 = System.currentTimeMillis() - jCurrentTimeMillis;
                                c2315911FeE.LIZ = jCurrentTimeMillis3;
                                LIZLLL(jCurrentTimeMillis3, "unnecessary to unzip, download success");
                                interfaceC2316021FeP.LIZ(c2315911FeE);
                                return jLJII;
                            }
                            long jCurrentTimeMillis4 = System.currentTimeMillis();
                            try {
                                boolean zLIZ = interfaceC2316341Fev.LIZ(strLIZ);
                                c2315911FeE.LIZLLL = System.currentTimeMillis() - jCurrentTimeMillis4;
                                c2315911FeE.LIZ = System.currentTimeMillis() - jCurrentTimeMillis;
                                if (zLIZ) {
                                    LIZLLL(c2315911FeE.LIZLLL, Intrinsics.stringPlus("unzip success! url: ", downloadUrl));
                                    LIZLLL(c2315911FeE.LIZ, Intrinsics.stringPlus("download success! url: ", downloadUrl));
                                    interfaceC2316021FeP.LIZ(c2315911FeE);
                                    return jLJII;
                                }
                                c2315911FeE.LJFF = new UnzipException("unzip file failed!");
                                LIZLLL(c2315911FeE.LIZLLL, Intrinsics.stringPlus("unzip failed! url: ", downloadUrl));
                                LIZLLL(c2315911FeE.LIZ, Intrinsics.stringPlus("download failed! url: ", downloadUrl));
                                interfaceC2316021FeP.LIZ(c2315911FeE);
                                return -1L;
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.u.eff1.do.dow20", "dow", "java/lang/Exception", ProfileManager.VERSION);
                                if (!(e instanceof MD5Exception) && !(e instanceof CurrentEditingException) && !(e instanceof IOException) && !(e instanceof UnzipException)) {
                                    StringBuilder sb2 = new StringBuilder();
                                    sb2.append((Object) Reflection.getOrCreateKotlinClass(e.getClass()).getQualifiedName());
                                    sb2.append(':');
                                    sb2.append((Object) e.getMessage());
                                    throw new UnzipException(sb2.toString());
                                }
                                throw e;
                            }
                        }
                        LIZLLL(c2315911FeE.LIZJ, Intrinsics.stringPlus("writeToDisk failed! url: ", downloadUrl));
                        c2315911FeE.LIZ = System.currentTimeMillis() - jCurrentTimeMillis;
                        c2315911FeE.LJFF = new IOException("write file to disk failed!");
                        interfaceC2316021FeP.LIZ(c2315911FeE);
                        return jLJII;
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.u.eff1.do.dow20", "dow", "java/lang/Exception", ProfileManager.VERSION);
                        if (!(e2 instanceof MD5Exception) && !(e2 instanceof CurrentEditingException) && !(e2 instanceof IOException)) {
                            StringBuilder sb3 = new StringBuilder();
                            sb3.append((Object) Reflection.getOrCreateKotlinClass(e2.getClass()).getQualifiedName());
                            sb3.append(':');
                            sb3.append((Object) e2.getMessage());
                            throw new IOException(sb3.toString());
                        }
                        throw e2;
                    }
                }
            } catch (Exception e3) {
                CatcherTrace.reportThrowable(e3, "c.s.u.eff1.do.dow20", "dow", "java/lang/Exception", ProfileManager.VERSION);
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
            LIZLLL(c2315911FeE.LIZ, Intrinsics.stringPlus("fetchFromNetwork failed! url: ", downloadUrl));
            interfaceC2316021FeP.LIZ(c2315911FeE);
            return -1L;
        }
        c2315911FeE.LIZ = System.currentTimeMillis() - jCurrentTimeMillis;
        c2315911FeE.LJFF = new UrlNotExistException("invalid url");
        LIZLLL(c2315911FeE.LIZ, Intrinsics.stringPlus("download failed! url: ", downloadUrl));
        interfaceC2316021FeP.LIZ(c2315911FeE);
        return -1L;
    }

    public C2315791Fe2(INetworkClient iNetworkClient, InterfaceC2316061FeT interfaceC2316061FeT, InterfaceC2316341Fev interfaceC2316341Fev, DownloadType downloadType, String str) {
        this.LIZ = iNetworkClient;
        this.LIZIZ = interfaceC2316061FeT;
        this.LIZJ = interfaceC2316341Fev;
        this.LIZLLL = downloadType;
        this.LJ = str;
    }

    public final NetResponse LIZJ(String downloadUrl, String str, List<String> backupUrl, String tag, InterfaceC2316021FeP interfaceC2316021FeP) {
        Intrinsics.checkNotNullParameter(downloadUrl, "downloadUrl");
        Intrinsics.checkNotNullParameter(backupUrl, "backupUrl");
        Intrinsics.checkNotNullParameter(tag, "tag");
        C2314551Fc2 c2314551Fc2 = new C2314551Fc2(downloadUrl, backupUrl, tag);
        c2314551Fc2.LIZLLL = str;
        c2314551Fc2.LJ = interfaceC2316021FeP;
        return LIZIZ(c2314551Fc2);
    }
}
