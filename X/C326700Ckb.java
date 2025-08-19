package X;

import Y.ACListenerS20S0200000_7;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.ECFrescoHelper;
import com.bytedance.android.ec.core.utils.ResourceHelper;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.response.anchorv3.CountryItemStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionCrossBorderStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductBaseStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductExtraStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ckb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C326700Ckb extends RelativeLayout implements InterfaceC339800DDr {
    public final SimpleDraweeView a;
    public final TextView b;
    public final SimpleDraweeView c;

    @Override // X.InterfaceC339800DDr
    public final void onRecycled() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C326700Ckb(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        View viewLIZ = C2162908Sq.LIZ(context, R.layout.__res_0x7f0d0c99, this, true);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZ, R.id.eie);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.c = (SimpleDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZ, R.id.eix);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.b = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZ, R.id.eid);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.a = (SimpleDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.de.w.AnchorV3CrossborderInfoLayout", "com_bytedance_android_shopping_anchorv3_detail_widget_AnchorV3CrossborderInfoLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(PromotionProductStruct promotionProductStruct) {
        LinearLayout.LayoutParams layoutParams;
        int iLIZIZ;
        PromotionCrossBorderStruct crossborderInfo;
        CountryItemStruct brandCountry;
        PromotionProductExtraStruct extraInfo = promotionProductStruct.getExtraInfo();
        int iLIZIZ2 = 0;
        if (extraInfo != null && (crossborderInfo = extraInfo.getCrossborderInfo()) != null && (brandCountry = crossborderInfo.getBrandCountry()) != null) {
            TextView textView = this.b;
            ResourceHelper.Companion companion = ResourceHelper.Companion;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            textView.setText(companion.getString(context, R.string.__res_0x7f111928, brandCountry.getCnName()));
            ECUrlModel icon = brandCountry.getIcon();
            if (icon != null) {
                this.a.setVisibility(0);
                ECFrescoHelper.bindImage(this.a, icon, icon.getWidth(), icon.getHeight());
            } else {
                this.a.setVisibility(8);
            }
        }
        PromotionProductBaseStruct baseInfo = promotionProductStruct.getBaseInfo();
        if (baseInfo != null) {
            this.c.setVisibility(0);
            ViewGroup.LayoutParams layoutParams2 = this.c.getLayoutParams();
            if ((layoutParams2 instanceof LinearLayout.LayoutParams) && (layoutParams = (LinearLayout.LayoutParams) layoutParams2) != null) {
                ECUrlModel productIcon = baseInfo.getProductIcon();
                if (productIcon != null) {
                    iLIZIZ = C357840Dtj.LIZIZ(Integer.valueOf(productIcon.getWidth()));
                } else {
                    iLIZIZ = 0;
                }
                layoutParams.width = iLIZIZ;
                ECUrlModel productIcon2 = baseInfo.getProductIcon();
                if (productIcon2 != null) {
                    iLIZIZ2 = C357840Dtj.LIZIZ(Integer.valueOf(productIcon2.getHeight()));
                }
                layoutParams.height = iLIZIZ2;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.c, layoutParams);
            }
            ECFrescoHelper.bindImage(this.c, baseInfo.getProductIcon());
            if (C337620D5h.LIZJ(baseInfo.getProductIconLink())) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.c, new ACListenerS20S0200000_7(baseInfo, this, 5));
                return;
            }
            return;
        }
        this.c.setVisibility(8);
    }
}
