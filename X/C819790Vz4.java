package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.compliance.api.services.parentalplatform.IParentalPlatformService;
import com.ss.android.ugc.aweme.compliance_protection_common_api.common.ComplianceSetting;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Vz4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C819790Vz4 {
    public static final C819790Vz4 LIZ = new C819790Vz4();
    public static ComplianceSetting LIZIZ;
    public static final Keva LIZJ;
    public static final Keva LIZLLL;
    public static ComplianceSetting LJ;
    public static volatile Boolean LJFF;
    public static volatile String LJI;

    static {
        Keva repo = Keva.getRepo("compliance_setting");
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        LIZJ = repo;
        LIZLLL = Keva.getRepo("privacy_dialog_repo");
    }

    public static IParentalPlatformService.Role LIZIZ() {
        if (AccountProxyService.userService().isLogin() && LIZ() != null) {
            return LIZJ(LIZ());
        }
        return IParentalPlatformService.Role.CLOSE;
    }

    public static ComplianceSetting LIZ() {
        ComplianceSetting complianceSetting = LJ;
        if (complianceSetting == null) {
            ComplianceSetting complianceSetting2 = LIZIZ;
            if (complianceSetting2 == null) {
                String string = LIZJ.getString("cached_setting", "");
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                if (!TextUtils.isEmpty(string)) {
                    try {
                        LIZIZ = (ComplianceSetting) new Gson().fromJson(string, ComplianceSetting.class);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.com.kev.com231", "loca", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
                return LIZIZ;
            }
            return complianceSetting2;
        }
        return complianceSetting;
    }

    public static void LIZLLL(ComplianceSetting complianceSetting) {
        LJ = complianceSetting;
        LIZIZ = complianceSetting;
        if (complianceSetting == null) {
            LIZJ.clear();
        } else {
            LIZJ.storeString("cached_setting", GsonProtectorUtils.toJson(new Gson(), complianceSetting));
        }
    }

    public static IParentalPlatformService.Role LIZJ(ComplianceSetting complianceSetting) {
        if (complianceSetting == null) {
            return IParentalPlatformService.Role.CLOSE;
        }
        Integer parentalGuardianMode = complianceSetting.getParentalGuardianMode();
        if (parentalGuardianMode != null) {
            if (parentalGuardianMode.intValue() == 0) {
                return IParentalPlatformService.Role.CLOSE;
            }
            if (parentalGuardianMode.intValue() == 1) {
                return IParentalPlatformService.Role.NONE;
            }
            if (parentalGuardianMode.intValue() == 2) {
                return IParentalPlatformService.Role.CHILD;
            }
            if (parentalGuardianMode.intValue() == 3) {
                return IParentalPlatformService.Role.PARENT;
            }
            if (parentalGuardianMode.intValue() == 4) {
                return IParentalPlatformService.Role.UNLINK_LOCKED;
            }
        }
        return IParentalPlatformService.Role.CLOSE;
    }
}
