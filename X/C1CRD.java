package X;

import android.content.Context;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.widget.CommonItemViewX2C;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CRD, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1CRD {
    public static String LIZ(Context context, C2234351CQk type) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(type, "type");
        if (type instanceof C2234371CQm) {
            String value = type.LIZ;
            Intrinsics.checkNotNullExpressionValue(value, "value");
            return value;
        }
        if ((type instanceof C2234361CQl) && Intrinsics.areEqual(((C2234361CQl) type).LIZIZ, "string")) {
            String value2 = type.LIZ;
            Intrinsics.checkNotNullExpressionValue(value2, "value");
            String string = context.getString(Integer.parseInt(value2));
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getString: unsupported ParamsType type: ");
        sb.append(type.LIZ);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    public static void LIZIZ(CommonItemViewX2C view, ViewGroup.LayoutParams layoutParams) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(layoutParams, "layoutParams");
        Context context = view.getContext();
        if (view.getResRight() == 0) {
            view.setResRight(R.drawable.__res_0x7f0873c6);
        }
        if (view.getColorLeft() == 0) {
            view.setColorLeft(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.TextPrimary));
        }
        if (view.getColorRight() == 0) {
            view.setColorRight(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f060198));
        }
        if (view.getColorDesc() == 0) {
            view.setColorDesc(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f060198));
        }
        view.LIZJ();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static void LIZJ(String key, C2234351CQk value, CommonItemViewX2C view, ViewGroup.LayoutParams layoutParams) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(layoutParams, "layoutParams");
        Context context = view.getContext();
        String strLJFF = C2234381CQn.LJFF(key);
        if (Intrinsics.areEqual(strLJFF, "left_icon")) {
            Intrinsics.checkNotNull(context);
            view.setResLeft(C2234381CQn.LJ(context, value));
            return;
        }
        if (Intrinsics.areEqual(strLJFF, "right_icon")) {
            Intrinsics.checkNotNull(context);
            view.setResRight(C2234381CQn.LJ(context, value));
            return;
        }
        if (Intrinsics.areEqual(strLJFF, "left_icon_tint")) {
            Intrinsics.checkNotNull(context);
            view.setLeftIconTint(C2234381CQn.LIZIZ(context, value));
            return;
        }
        if (Intrinsics.areEqual(strLJFF, "right_icon_tint")) {
            Intrinsics.checkNotNull(context);
            view.setRightIconTint(C2234381CQn.LIZIZ(context, value));
            return;
        }
        if (Intrinsics.areEqual(strLJFF, "left_text")) {
            Intrinsics.checkNotNull(context);
            view.setTextLeft(LIZ(context, value));
            return;
        }
        if (Intrinsics.areEqual(strLJFF, "right_text")) {
            Intrinsics.checkNotNull(context);
            view.setTextRight(LIZ(context, value));
            return;
        }
        if (Intrinsics.areEqual(strLJFF, "hide_right_icon")) {
            view.setHideRightIcon(C2234381CQn.LIZ(value));
            return;
        }
        if (Intrinsics.areEqual(strLJFF, "style_in_slide_setting")) {
            view.setSlideSettingStyle(C2234381CQn.LIZ(value));
            return;
        }
        if (Intrinsics.areEqual(strLJFF, "style_fit_large_font_mode")) {
            view.setStyleInLargeFontMode(C2234381CQn.LIZ(value));
            return;
        }
        if (Intrinsics.areEqual(strLJFF, "left_text_color")) {
            Intrinsics.checkNotNull(context);
            view.setColorLeft(C2234381CQn.LIZIZ(context, value));
            return;
        }
        if (Intrinsics.areEqual(strLJFF, "right_text_color")) {
            Intrinsics.checkNotNull(context);
            view.setColorRight(C2234381CQn.LIZIZ(context, value));
            return;
        }
        if (Intrinsics.areEqual(strLJFF, "desc_text_color")) {
            Intrinsics.checkNotNull(context);
            view.setColorRight(C2234381CQn.LIZIZ(context, value));
            return;
        }
        if (Intrinsics.areEqual(strLJFF, "use_item_default_padding")) {
            view.setUseItemDefaultPadding(C2234381CQn.LIZ(value));
            return;
        }
        if (Intrinsics.areEqual(strLJFF, "use_item_default_background")) {
            view.setUseItemDefaultBackground(C2234381CQn.LIZ(value));
            return;
        }
        if (Intrinsics.areEqual(strLJFF, "show_yellow_dot")) {
            view.setShowYellowDot(C2234381CQn.LIZ(value));
            return;
        }
        if (Intrinsics.areEqual(strLJFF, "desc")) {
            Intrinsics.checkNotNull(context);
            view.setTextDesc(LIZ(context, value));
            return;
        }
        int i = 0;
        if (Intrinsics.areEqual(strLJFF, "right_ui_mode")) {
            String str = value.LIZ;
            if (!Intrinsics.areEqual(str, "image") && Intrinsics.areEqual(str, "on_off")) {
                i = 1;
            }
            view.setRightUIModeNotUpdateUI(i);
            return;
        }
        if (Intrinsics.areEqual(strLJFF, "yellow_dot_mode")) {
            String str2 = value.LIZ;
            if (str2 != null) {
                switch (str2.hashCode()) {
                    case -1568783182:
                        if (str2.equals("right_top")) {
                            i = 2;
                            break;
                        }
                        break;
                    case -1494981747:
                        if (str2.equals("left_center")) {
                            i = 1;
                            break;
                        }
                        break;
                    case 1718464472:
                        if (str2.equals("right_center")) {
                            i = 3;
                            break;
                        }
                        break;
                    case 1718760733:
                        str2.equals("left_top");
                        break;
                }
            }
            view.setYellowDotMode(i);
            return;
        }
        Context context2 = view.getContext();
        String simpleName = C1CRD.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        C2234381CQn.LJI(context2, simpleName, key);
        throw null;
    }
}
