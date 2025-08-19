package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.1CjX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2242761CjX {

    @SerializedName("text_type")
    public final int LIZ;

    @SerializedName("start")
    public final int LIZIZ;

    @SerializedName("end")
    public final int LIZJ;

    @SerializedName("text_size")
    public final int LIZLLL;

    @SerializedName("text_color_light")
    public final String LJ;

    @SerializedName("text_color_dark")
    public final String LJFF;

    @SerializedName("background_color_light")
    public final String LJI;

    @SerializedName("background_color_dark")
    public final String LJII;

    public final int LIZJ() {
        return this.LIZJ;
    }

    public final int LIZLLL() {
        return this.LIZIZ;
    }

    public final int LJII() {
        return this.LIZ;
    }

    public final int LJI() {
        int i = this.LIZLLL;
        if (i <= 0) {
            return 12;
        }
        return i;
    }

    public final int LIZIZ() {
        if (TiktokSkinHelper.isNightMode()) {
            return LJIIIIZZ(this.LJII, "#26FFFFFF");
        }
        return LJIIIIZZ(this.LJI, "#0D161823");
    }

    public final int LJFF() {
        if (TiktokSkinHelper.isNightMode()) {
            return LJIIIIZZ(this.LJFF, "#C0FFFFFF");
        }
        return LJIIIIZZ(this.LJ, "#C0161823");
    }

    public final boolean LIZ(int i) {
        int i2 = this.LIZJ;
        int i3 = this.LIZIZ;
        if (i3 >= 0 && i3 < i2 && i2 <= i) {
            return true;
        }
        return false;
    }

    public final String LJ(String srcText) {
        Intrinsics.checkNotNullParameter(srcText, "srcText");
        if (LIZ(srcText.length())) {
            return StringsKt__StringsKt.substring(srcText, RangesKt___RangesKt.until(this.LIZIZ, this.LIZJ));
        }
        return null;
    }

    public static int LJIIIIZZ(String str, String str2) {
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.soc.be.gen.con109", "pacol", "java/lang/Exception", ProfileManager.VERSION);
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str2);
        }
    }
}
