package X;

import android.content.pm.PackageInfo;
import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.reflect.JavaCalls;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.user.engagement.common.service.SettingsServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Hpc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C457210Hpc {
    public static final /* synthetic */ int LIZ = 0;

    public static C453080Hix LIZ() {
        return SettingsServiceImpl.LIZ.LIZIZ().LJJJJLI();
    }

    public static boolean LIZIZ() {
        boolean zLJ = SettingsServiceImpl.LIZ.LIZIZ().LJZI().LJ();
        C463080Hz5.LIZ("OppoSuggestionAdapter", Intrinsics.stringPlus("isCloudSuggestionEnable:", Boolean.valueOf(zLJ)));
        return zLJ;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZLLL() {
        /*
            boolean r0 = LIZIZ()
            java.lang.String r3 = "OppoSuggestionAdapter"
            if (r0 != 0) goto L34
            com.bytedance.user.engagement.common.service.SettingsServiceImpl r0 = com.bytedance.user.engagement.common.service.SettingsServiceImpl.LIZ
            com.bytedance.user.engagement.common.settings.OnlineSettings r0 = r0.LIZIZ()
            X.0Hzc r0 = r0.LJZI()
            boolean r2 = r0.LIZJ()
            java.lang.String r1 = "isClientSuggestionEnable:"
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r2)
            java.lang.String r0 = kotlin.jvm.internal.Intrinsics.stringPlus(r1, r0)
            X.C463080Hz5.LIZ(r3, r0)
            if (r2 != 0) goto L34
            r2 = 0
        L26:
            java.lang.String r1 = "isSettingsEnable:"
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r2)
            java.lang.String r0 = kotlin.jvm.internal.Intrinsics.stringPlus(r1, r0)
            X.C463080Hz5.LIZ(r3, r0)
            return r2
        L34:
            r2 = 1
            goto L26
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C457210Hpc.LIZLLL():boolean");
    }

    public static boolean LIZJ() {
        int i;
        Boolean boolValueOf;
        boolean z = true;
        if (!C457200Hpb.LIZ()) {
            C463080Hz5.LJ("OppoSuggestionAdapter", "[isColorOsValid]not available because cur is not isColorOS");
        } else {
            try {
                i = Integer.parseInt((String) JavaCalls.callStaticMethod("android.os.SystemProperties", FetchV3Method.METHOD_GET, "ro.build.version.sdk", ""));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.us.eng1.ut.RomVersionHelper", "getSDKVersion", "java/lang/Throwable", ProfileManager.VERSION);
                i = -1;
            }
            C463080Hz5.LIZ("OppoSuggestionAdapter", Intrinsics.stringPlus("[isColorOsValid] oppo version:", Integer.valueOf(i)));
            if (i < LIZ().LIZLLL()) {
                C463080Hz5.LJ("OppoSuggestionAdapter", Intrinsics.stringPlus("[isColorOsValid]not available because version is lower than ", Integer.valueOf(LIZ().LIZLLL())));
            } else {
                C463080Hz5.LJ("OppoSuggestionAdapter", "[isColorOsValid] true");
                try {
                    C463210HzI c463210HzI = C463110Hz8.LIZIZ;
                    Intrinsics.checkNotNull(c463210HzI);
                    InterfaceC457220Hpd interfaceC457220Hpd = c463210HzI.LJIIIIZZ;
                    if (interfaceC457220Hpd == null) {
                        boolValueOf = null;
                    } else {
                        boolValueOf = Boolean.valueOf(interfaceC457220Hpd.isUserAgreePrivacyPolicy());
                    }
                    if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                        C463080Hz5.LIZIZ("OppoSuggestionAdapter", "isUserAgree true, call getPackageInfo");
                        PackageInfo packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(C463110Hz8.LIZIZ().getPackageManager(), "com.oplus.metis", 0);
                        C463080Hz5.LIZ("OppoSuggestionAdapter", Intrinsics.stringPlus("com.oplus.metis install and version code is:", Integer.valueOf(packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.versionCode)));
                        int i2 = packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.versionCode;
                        if (i2 < 15000000) {
                            if (i2 >= 14000000) {
                                if (i2 >= LIZ().LIZIZ()) {
                                }
                            } else if (i2 < 13000000 || i2 < LIZ().LIZ()) {
                            }
                        }
                    } else {
                        C463080Hz5.LIZIZ("OppoSuggestionAdapter", "isUserAgree false, not call getPackageInfo");
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.us.eng1.sys6.sug.opp.car.uti.OppoCardStatusChecker", "isMetisValid", "java/lang/Exception", ProfileManager.VERSION);
                    C463080Hz5.LIZIZ("OppoSuggestionAdapter", "com.oplus.metis not install");
                    C463080Hz5.LIZ("OppoSuggestionAdapter", Intrinsics.stringPlus("isMetisValid:", Boolean.FALSE));
                }
                C463080Hz5.LIZ("OppoSuggestionAdapter", Intrinsics.stringPlus("isOppoCardEnable:", Boolean.valueOf(z)));
                return z;
            }
        }
        z = false;
        C463080Hz5.LIZ("OppoSuggestionAdapter", Intrinsics.stringPlus("isOppoCardEnable:", Boolean.valueOf(z)));
        return z;
    }
}
