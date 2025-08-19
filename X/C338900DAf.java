package X;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.imagex.ImageHelper;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DAf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C338900DAf extends FrameLayout {
    public final ECDraweeView a;
    public final TextView b;
    public C338950DAk c;
    public C339620DCz d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C338900DAf(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        C2162908Sq.LIZ(context, R.layout.__res_0x7f0d0de6, this, true);
        this.a = (ECDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ls4);
        this.b = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ls5);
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.f.ful.v.abi9.inf79", "com_bytedance_android_shopping_feed_fullproductinflow_view_abilityview_InflowFullCommonAbilityView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public static void LIZ(ECDraweeView eCDraweeView, ECUrlModel eCUrlModel) {
        ImageHelper.LIZIZ(eCDraweeView, eCUrlModel, new C1886380z4z("ec_goods_feed", "ec_goods_feed_ability"), null, null, null, null);
    }
}
