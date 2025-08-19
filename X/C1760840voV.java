package X;

import android.content.Context;
import android.graphics.Paint;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.editSticker.text.bean.InnerEffectTextShadowConfig;
import com.ss.android.ugc.aweme.editSticker.text.bean.InnerEffectTextStrokeConfig;
import com.ss.android.ugc.aweme.editSticker.text.bean.OuterEffectTextShadowConfig;
import com.ss.android.ugc.aweme.editSticker.text.bean.OuterEffectTextStrokeConfig;
import com.ss.android.ugc.tools.utils.UIUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0voV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1760840voV {
    public static final Paint.Style LJ(int i) {
        if (i == Paint.Style.FILL.ordinal()) {
            return Paint.Style.FILL;
        }
        if (i == Paint.Style.STROKE.ordinal()) {
            return Paint.Style.STROKE;
        }
        if (i == Paint.Style.FILL_AND_STROKE.ordinal()) {
            return Paint.Style.FILL_AND_STROKE;
        }
        return Paint.Style.FILL;
    }

    public static final int LIZLLL(Context context, int i) {
        return (int) UIUtils.dip2Px(context, i);
    }

    public static final InnerEffectTextShadowConfig LIZIZ(OuterEffectTextShadowConfig outerEffectTextShadowConfig, Context context) {
        Intrinsics.checkNotNullParameter(outerEffectTextShadowConfig, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        return new InnerEffectTextShadowConfig(UIUtils.dip2Px(context, outerEffectTextShadowConfig.getRadius()), UIUtils.dip2Px(context, outerEffectTextShadowConfig.getOffsetX()), UIUtils.dip2Px(context, outerEffectTextShadowConfig.getOffsetY()), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(outerEffectTextShadowConfig.getColor()));
    }

    public static final InnerEffectTextStrokeConfig LIZJ(OuterEffectTextStrokeConfig outerEffectTextStrokeConfig, Context context) {
        Paint.Join join;
        Intrinsics.checkNotNullParameter(outerEffectTextStrokeConfig, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        float fDip2Px = UIUtils.dip2Px(context, outerEffectTextStrokeConfig.getStrokeWidth());
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(outerEffectTextStrokeConfig.getStrokeColor());
        int strokeJoin = outerEffectTextStrokeConfig.getStrokeJoin();
        if (strokeJoin == Paint.Join.ROUND.ordinal()) {
            join = Paint.Join.ROUND;
        } else if (strokeJoin == Paint.Join.BEVEL.ordinal()) {
            join = Paint.Join.BEVEL;
        } else if (strokeJoin == Paint.Join.MITER.ordinal()) {
            join = Paint.Join.MITER;
        } else {
            join = Paint.Join.ROUND;
        }
        return new InnerEffectTextStrokeConfig(fDip2Px, iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor, join);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0302  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.ss.android.ugc.aweme.editSticker.text.bean.InnerEffectTextLayoutConfig LIZ(com.ss.android.ugc.aweme.editSticker.text.bean.OuterEffectTextLayoutConfig r46, java.lang.String r47, java.util.List<kotlin.Pair<java.lang.String, java.lang.String>> r48) {
        /*
            Method dump skipped, instructions count: 846
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1760840voV.LIZ(com.ss.android.ugc.aweme.editSticker.text.bean.OuterEffectTextLayoutConfig, java.lang.String, java.util.List):com.ss.android.ugc.aweme.editSticker.text.bean.InnerEffectTextLayoutConfig");
    }
}
