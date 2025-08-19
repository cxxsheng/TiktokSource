package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.common.utils.UtilsKt;
import com.bytedance.android.gamecp.host_api.model.GameImageBundler;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11nk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19650911nk {
    public static final /* synthetic */ int LJFF = 0;

    @SerializedName("header_bg_image")
    public GameImageBundler LIZ;

    @SerializedName("header_bg_color")
    public String LIZIZ;

    @SerializedName("header_bg_color_style")
    public Integer LIZJ;

    @SerializedName("placeholder_image_strategy")
    public Integer LIZLLL;

    @SerializedName("is_new_head_image_size")
    public Boolean LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19650911nk)) {
            return false;
        }
        C19650911nk c19650911nk = (C19650911nk) obj;
        return Intrinsics.areEqual(this.LIZ, c19650911nk.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19650911nk.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19650911nk.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c19650911nk.LIZLLL) && Intrinsics.areEqual(this.LJ, c19650911nk.LJ);
    }

    public final int hashCode() {
        GameImageBundler gameImageBundler = this.LIZ;
        int iHashCode = (gameImageBundler == null ? 0 : gameImageBundler.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Boolean bool = this.LJ;
        return iHashCode4 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GameDetailCommonStyleHeaderInfo(headerImageInfo=");
        sb.append(this.LIZ);
        sb.append(", headerBgColor=");
        sb.append(this.LIZIZ);
        sb.append(", headerBgColorStyle=");
        sb.append(this.LIZJ);
        sb.append(", placeholderImageStrategy=");
        sb.append(this.LIZLLL);
        sb.append(", isUseNewHeadImageSize=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final GameImageBundler LIZIZ() {
        return this.LIZ;
    }

    public final Boolean LJFF() {
        return this.LJ;
    }

    public final void LIZLLL() {
        TextUtils.isEmpty(this.LIZIZ);
    }

    public final boolean LJ() {
        if (this.LIZ == null && LIZJ() != 3) {
            return false;
        }
        return true;
    }

    public C19650911nk() {
        this(null, null, 0, 0, Boolean.FALSE);
    }

    public final int LIZJ() {
        Integer num;
        Integer num2;
        Integer num3;
        if (this.LIZ != null) {
            return 4;
        }
        Integer num4 = this.LIZJ;
        if (num4 != null && num4.intValue() == 0 && (num3 = this.LIZLLL) != null && num3.intValue() == 1) {
            return 1;
        }
        Integer num5 = this.LIZJ;
        if (num5 != null && num5.intValue() == 1 && (num2 = this.LIZLLL) != null && num2.intValue() == 2) {
            return 2;
        }
        Integer num6 = this.LIZJ;
        if (num6 != null && num6.intValue() == 1 && (num = this.LIZLLL) != null && num.intValue() == 3) {
            return 3;
        }
        return 0;
    }

    public final int LIZ(int i) {
        String str = this.LIZIZ;
        if (str != null && str.length() > 0) {
            String strLIZIZ = C0PLE.LIZIZ(str);
            if (UtilsKt.LIZIZ(strLIZIZ)) {
                try {
                    return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strLIZIZ);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.g.bu.gam2.ba.mo.GameDetailCommonStyleHeaderInfo", "getHasAtmosphereHeadBgColor", "java/lang/Exception", ProfileManager.VERSION);
                    GameCPLogger.LIZIZ("GameDetailCommonStyleHeaderInfo", "rgbAToArgb error, localHeaderBgColor: ".concat(str));
                    return C826900WPd.LIZJ(i);
                }
            }
            GameCPLogger.LIZIZ("GameDetailCommonStyleHeaderInfo", "rgbAToArgb error, localHeaderBgColor: ".concat(str));
            return C826900WPd.LIZJ(i);
        }
        return C826900WPd.LIZJ(i);
    }

    public C19650911nk(GameImageBundler gameImageBundler, String str, Integer num, Integer num2, Boolean bool) {
        this.LIZ = gameImageBundler;
        this.LIZIZ = str;
        this.LIZJ = num;
        this.LIZLLL = num2;
        this.LJ = bool;
    }
}
