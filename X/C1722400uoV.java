package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uoV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1722400uoV {
    public static final C1722400uoV LIZJ = new C1722400uoV("#FFEFEFEF", "#FF161616");
    public static final C1722400uoV LIZLLL = new C1722400uoV("#FFFFFFFF", "#08FFFFFF");

    @SerializedName("light")
    public final String LIZ;

    @SerializedName("dark")
    public final String LIZIZ;

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final int LIZ() {
        Object objCreateFailure;
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        try {
            if (TiktokSkinHelper.isNightMode()) {
                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(this.LIZIZ);
            } else {
                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(this.LIZ);
            }
            objCreateFailure = Integer.valueOf(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.ab.ABIMExperienceOptPart1$Color", "g", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        Integer num = (Integer) objCreateFailure;
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public C1722400uoV(String light, String dark) {
        Intrinsics.checkNotNullParameter(light, "light");
        Intrinsics.checkNotNullParameter(dark, "dark");
        this.LIZ = light;
        this.LIZIZ = dark;
    }
}
