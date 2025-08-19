package X;

import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncCacheInflater;
import com.bytedance.android.ec.core.utils.ECFrescoHelper;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductLogisticsStruct;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import defpackage.v2;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0D4v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C337500D4v extends FrameLayout implements InterfaceC339800DDr {
    public final ECDraweeView a;
    public final TextView b;

    @Override // X.InterfaceC339800DDr
    public final void onRecycled() {
    }

    public final void setTextColor(int i) {
        this.b.setTextColor(i);
    }

    public final void setFontWeight(int i) {
        TextView textView = this.b;
        C337470D4s.LJFF(textView, textView.getPaint(), LivePhotoEditExperiments.DEFAULT);
    }

    public final void LIZ(PromotionProductLogisticsStruct promotionProductLogisticsStruct) {
        String str;
        if (promotionProductLogisticsStruct == null) {
            return;
        }
        List<String> logisticText = promotionProductLogisticsStruct.getLogisticText();
        if (logisticText != null) {
            str = logisticText.get(0);
        } else {
            str = null;
        }
        if (!TextUtils.isEmpty(str)) {
            this.b.setText(str);
            ECUrlModel prefixIcon = promotionProductLogisticsStruct.getPrefixIcon();
            if (prefixIcon != null) {
                this.a.setVisibility(0);
                ECFrescoHelper.bindImage(this.a, prefixIcon);
            }
        }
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.de.w.AnchorV3LogisticsLayout", "com_bytedance_android_shopping_anchorv3_detail_widget_AnchorV3LogisticsLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C337500D4v(Context context) {
        View viewLIZ;
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        if (C337190D3q.LIZ()) {
            viewLIZ = ShoppingAsyncCacheInflater.Companion.get(context).getView(R.layout.__res_0x7f0d0cad, this, true);
        } else {
            viewLIZ = C2162908Sq.LIZ(context, R.layout.__res_0x7f0d0cad, this, true);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZ, R.id.aoy);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (ECDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZ, R.id.aoz);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.b = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
    }
}
