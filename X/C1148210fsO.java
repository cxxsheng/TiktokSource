package X;

import O.O;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.geckox.GeckoGlobalManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.utils.gecko.loader.GeckoLoader;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.utils.GeckoUtils;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0fsO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1148210fsO {
    public static void LIZLLL(String channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        String strLIZ = C1532150pre.LJ.LIZ();
        String str = GeckoGlobalManager.inst().getAccessKeyDirs().get(strLIZ);
        if (str != null && str.length() != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(File.separator);
            sb.append(strLIZ);
            C1540760q5X c1540760q5X = new C1540760q5X(strLIZ, StringBuilderCache.release(sb), channel);
            try {
                try {
                    c1540760q5X.LIZIZ(LIZIZ(channel, "/empty.png"));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.fu.fee3.ut.ge.gec3", "remblali", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("removeBlackList: ");
                    sb2.append(e.getMessage());
                    CrashlyticsWrapper.log("GeckoResourceLoader", StringBuilderCache.release(sb2));
                }
                try {
                    c1540760q5X.LJFF();
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.bi.fu.fee3.ut.ge.gec3", "remblali", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("release error: ");
                    sb3.append(e2.getMessage());
                    CrashlyticsWrapper.log("GeckoResourceLoader", StringBuilderCache.release(sb3));
                }
            } catch (Throwable th) {
                try {
                    c1540760q5X.LJFF();
                    throw th;
                } catch (Exception e3) {
                    CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.bi.fu.fee3.ut.ge.gec3", "remblali", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("release error: ");
                    sb4.append(e3.getMessage());
                    CrashlyticsWrapper.log("GeckoResourceLoader", StringBuilderCache.release(sb4));
                    throw th;
                }
            }
        }
    }

    public static InterfaceC1148070fsA LIZ(int i, final String str) {
        if (i == 1) {
            return new InterfaceC1148070fsA(str) { // from class: X.0fsN
                public final String LIZ;
                public boolean LIZIZ;

                @Override // X.InterfaceC1148070fsA
                public final void release() {
                }

                {
                    Intrinsics.checkNotNullParameter(str, "mChannel");
                    this.LIZ = str;
                }

                @Override // X.InterfaceC1148070fsA
                public final boolean LIZ(String relativePath) {
                    Intrinsics.checkNotNullParameter(relativePath, "relativePath");
                    boolean zCheckIsExists = GeckoUtils.checkIsExists(this.LIZ);
                    if (!zCheckIsExists && !this.LIZIZ) {
                        C1148210fsO.LIZLLL(this.LIZ);
                        this.LIZIZ = true;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("exist ");
                    sb.append(zCheckIsExists);
                    sb.append(" for file ");
                    sb.append(relativePath);
                    CrashlyticsWrapper.log("FilePathAccessLoader", StringBuilderCache.release(sb));
                    return zCheckIsExists;
                }

                @Override // X.InterfaceC1148070fsA
                public final String LIZIZ(String relativePath) {
                    String str2;
                    Intrinsics.checkNotNullParameter(relativePath, "relativePath");
                    String strRelease = null;
                    if (LIZ(this.LIZ)) {
                        String anywhereChannelPath = GeckoUtils.getAnywhereChannelPath(this.LIZ);
                        if (StringsKt__StringsJVMKt.startsWith$default(relativePath, "/", false, 2, null)) {
                            str2 = "";
                        } else {
                            str2 = File.separator;
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(anywhereChannelPath);
                        sb.append(str2);
                        sb.append(relativePath);
                        strRelease = StringBuilderCache.release(sb);
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("getAbsolutePath path: ");
                    sb2.append(strRelease);
                    CrashlyticsWrapper.log("FilePathAccessLoader", StringBuilderCache.release(sb2));
                    return strRelease;
                }
            };
        }
        return new GeckoLoader(str);
    }

    public static String LIZIZ(String channel, String relativePath) {
        String str;
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(relativePath, "relativePath");
        if (StringsKt__StringsJVMKt.startsWith$default(relativePath, "/", false, 2, null)) {
            str = "";
        } else {
            str = File.separator;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(channel);
        sb.append(str);
        sb.append(relativePath);
        return StringBuilderCache.release(sb);
    }

    public static String LIZJ(int i, String channel, String relativePath) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(relativePath, "relativePath");
        InterfaceC1148070fsA interfaceC1148070fsALIZ = LIZ(i, channel);
        try {
            try {
                return interfaceC1148070fsALIZ.LIZIZ(relativePath);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.fu.fee3.ut.ge.gec3", "gfiabs1pat", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.log("GeckoResourceLoader", O.C("getFilePath fail path: ", relativePath));
                interfaceC1148070fsALIZ.release();
                return null;
            }
        } finally {
            interfaceC1148070fsALIZ.release();
        }
    }
}
