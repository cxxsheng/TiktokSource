package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncCacheInflater;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0D4u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C337490D4u extends FrameLayout implements InterfaceC339800DDr {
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.inf6.v.InflowAnchorV3LogisticsLayout", "com_bytedance_android_shopping_inflow_view_InflowAnchorV3LogisticsLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C337490D4u(Context context) {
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
        ECDraweeView eCDraweeView = (ECDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.a = eCDraweeView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZ, R.id.aoz);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.b = textView;
        C0D55.LIZJ(textView, 2, 14.0f);
        C0D55.LIZIZ(eCDraweeView);
    }
}
