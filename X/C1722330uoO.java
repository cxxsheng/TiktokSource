package X;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0uoO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1722330uoO {
    public static boolean LIZ;
    public static boolean LIZIZ;

    @JvmStatic
    public static final GradientDrawable LIZLLL() {
        int[] iArr;
        if (PlatformAbility.LIZIZ.getApplication().isNightMode()) {
            iArr = new int[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#00ffffff"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#26ffffff")};
        } else {
            iArr = new int[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#00000000"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#26000000")};
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColors(iArr);
        gradientDrawable.setGradientType(0);
        gradientDrawable.setOrientation(GradientDrawable.Orientation.TOP_BOTTOM);
        return gradientDrawable;
    }

    @JvmStatic
    public static final GradientDrawable LJI() {
        int[] iArr;
        if (PlatformAbility.LIZIZ.getApplication().isNightMode()) {
            iArr = new int[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#26000000"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#1A000000"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#00000000")};
        } else {
            iArr = new int[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#59ffffff"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#40ffffff"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#00ffffff")};
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setColors(iArr);
        gradientDrawable.setGradientCenter(0.5f, 0.57f);
        gradientDrawable.setGradientType(0);
        gradientDrawable.setOrientation(GradientDrawable.Orientation.TOP_BOTTOM);
        return gradientDrawable;
    }

    @JvmStatic
    public static final int LJ(Context context) {
        float f;
        Intrinsics.checkNotNullParameter(context, "context");
        AhaUtil.Companion.getClass();
        int statusBarHeight = UIUtils.getStatusBarHeight(context);
        C966270b8w.LIZ.getClass();
        String str = Build.MODEL;
        if (IMExtensionsKt.isNonNullOrEmpty(str)) {
            SettingsManager settingsManager = SettingsManager.getInstance();
            String[] strArr = C966270b8w.LIZIZ;
            String[] strArr2 = (String[]) settingsManager.getValueSafely("im_chat_full_bg_status_bar_height_fix", String[].class, strArr);
            if (strArr2 != null) {
                strArr = strArr2;
            }
            for (String str2 : strArr) {
                if (str2 != null) {
                    Intrinsics.checkNotNull(str);
                    if (StringsKt__StringsJVMKt.startsWith(str, str2, true)) {
                        f = 1.0f;
                        break;
                    }
                }
            }
            f = 0.0f;
        } else {
            f = 0.0f;
        }
        return statusBarHeight + ((int) UIUtils.dip2Px(C1740710vI2.LIZJ(), f));
    }

    @JvmStatic
    public static final boolean LIZ(Boolean bool, String str) {
        if (!Intrinsics.areEqual(bool, Boolean.TRUE) && C558280LoF.LJFF(str)) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final int LJFF(Context context, SessionInfo sessionInfo) {
        String conversationId;
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(context, "context");
        Boolean boolValueOf2 = null;
        if (sessionInfo != null) {
            conversationId = sessionInfo.getConversationId();
            boolValueOf = Boolean.valueOf(sessionInfo.getFromHalfScreen());
            boolValueOf2 = Boolean.valueOf(sessionInfo.getChatWallpaperSet());
        } else {
            conversationId = null;
            boolValueOf = null;
        }
        if (LIZJ(boolValueOf, boolValueOf2, conversationId)) {
            if (LIZ) {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060097);
            }
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.TextReverse3);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060198);
    }

    @JvmStatic
    public static final boolean LIZJ(Boolean bool, Boolean bool2, String str) {
        Boolean bool3 = Boolean.TRUE;
        if (!Intrinsics.areEqual(bool, bool3)) {
            if (Intrinsics.areEqual(bool2, bool3) || C558280LoF.LJII(str)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @JvmStatic
    public static final void LJII(TextView textView, Boolean bool, C1702080uHj c1702080uHj) {
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        if (textView != null) {
            if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), R.color.__res_0x7f060097);
            } else {
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), R.color.TextReverse3);
            }
            if (c1702080uHj != null) {
                c1702080uHj.LJJIFFI = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
            }
            textView.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        }
    }
}
