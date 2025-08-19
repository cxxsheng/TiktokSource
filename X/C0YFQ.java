package X;

import Y.ACListenerS16S0200000_2;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.lighten.loader.SmartImageView;
import com.facebook.drawee.generic.RoundingParams;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder;
import com.ss.android.ugc.aweme.discover.model.SearchCommodityAwemeExtra;
import com.ss.android.ugc.aweme.widget.PriceWithExtraInfoTextView;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YFQ, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YFQ extends AbsSearchViewHolder {
    public static final /* synthetic */ int n = 0;
    public final View h;
    public final SmartImageView i;
    public final SmartImageView j;
    public final PriceWithExtraInfoTextView k;
    public SearchCommodityAwemeExtra l;

    /* renamed from: m, reason: collision with root package name */
    public int f2565m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0YFQ(View itemView, Function2<? super Integer, ? super SearchCommodityAwemeExtra, Unit> onClick, C408500FtF c408500FtF) {
        Float f;
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.jwr);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.h = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ejo);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        SmartImageView smartImageView = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.i = smartImageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ejv);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.j = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.qgn);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        PriceWithExtraInfoTextView priceWithExtraInfoTextView = (PriceWithExtraInfoTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.k = priceWithExtraInfoTextView;
        this.f2565m = -1;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS16S0200000_2(this, onClick, 420));
        float fLIZ = C938603ev.LIZ(1);
        priceWithExtraInfoTextView.LIZJ(fLIZ, fLIZ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#40000000"));
        if (c408500FtF != null && (f = c408500FtF.LIZ) != null) {
            float fFloatValue = f.floatValue();
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.w56);
            Drawable background = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 != null ? viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5.getBackground() : null;
            GradientDrawable gradientDrawable = (!(background instanceof GradientDrawable) || (gradientDrawable = (GradientDrawable) background) == null) ? new GradientDrawable() : gradientDrawable;
            gradientDrawable.setCornerRadius(DuxUnitExtensionKt.dp2px(fFloatValue));
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5.setBackground(gradientDrawable);
            }
            RoundingParams roundingParams = smartImageView.getHierarchy().getRoundingParams();
            if (roundingParams != null) {
                roundingParams.setCornersRadius(DuxUnitExtensionKt.dp2px(fFloatValue));
            }
            smartImageView.getHierarchy().setRoundingParams(roundingParams);
        }
    }
}
