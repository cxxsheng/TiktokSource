package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.ResourceHelper;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductActivitiesStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductPriceStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductPrivilegesStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionSeckillPrice;
import com.bytedance.android.ec.model.response.anchorv3.SeckillInfo;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.widget.PriceView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.text.SimpleDateFormat;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0D9F, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0D9F extends LinearLayout implements InterfaceC339800DDr {
    public final TextView a;
    public final PriceView b;

    @Override // X.InterfaceC339800DDr
    public final void onRecycled() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0D9F(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        View viewLIZ = C2162908Sq.LIZ(context, R.layout.__res_0x7f0d0cae, this, true);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZ, R.id.ee_);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZ, R.id.ee__res_0x7f0a2139);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.b = (PriceView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.de.w.AnchorV3PreSecKillLayout", "com_bytedance_android_shopping_anchorv3_detail_widget_AnchorV3PreSecKillLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setSecKillInfo(PromotionProductStruct promotionProductStruct) {
        PromotionProductPrivilegesStruct privilegeInfo;
        PromotionProductActivitiesStruct activities;
        SeckillInfo secKillActivity;
        long jLongValue;
        PromotionSeckillPrice seckillPrice;
        Long seckillMaxPrice;
        PromotionSeckillPrice seckillPrice2;
        Long seckillMinPrice;
        if (promotionProductStruct != null && (privilegeInfo = promotionProductStruct.getPrivilegeInfo()) != null && (activities = privilegeInfo.getActivities()) != null && (secKillActivity = activities.getSecKillActivity()) != null) {
            setVisibility(0);
            TextView textView = this.a;
            long beginTime = secKillActivity.getBeginTime();
            ResourceHelper.Companion companion = ResourceHelper.Companion;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            String str = new SimpleDateFormat(companion.getString(context, R.string.__res_0x7f1118b4, new Object[0]), Locale.getDefault()).format(Long.valueOf(beginTime * 1000));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            textView.setText(str);
            PromotionProductPriceStruct productPrice = promotionProductStruct.getProductPrice();
            if (productPrice != null && (seckillPrice2 = productPrice.getSeckillPrice()) != null && (seckillMinPrice = seckillPrice2.getSeckillMinPrice()) != null) {
                jLongValue = seckillMinPrice.longValue();
            } else {
                jLongValue = 0;
            }
            PromotionProductPriceStruct productPrice2 = promotionProductStruct.getProductPrice();
            if (productPrice2 != null && (seckillPrice = productPrice2.getSeckillPrice()) != null && (seckillMaxPrice = seckillPrice.getSeckillMaxPrice()) != null && seckillMaxPrice.longValue() != jLongValue) {
                this.b.setExtraText(getResources().getString(R.string.__res_0x7f11193c));
            }
            this.b.setPriceText(C347140DcT.LJ(jLongValue));
            return;
        }
        setVisibility(8);
    }
}
