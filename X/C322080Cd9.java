package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv4.dto.base.Radius;
import com.bytedance.android.shopping.anchorv4.voavhs.base.components.KolGridComponentView;
import com.bytedance.android.shopping.anchorv4.voavhs.base.components.LongContentLabelComponentView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cd9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C322080Cd9 extends LinearLayout {
    public final LongContentLabelComponentView a;
    public final KolGridComponentView b;
    public final LinearLayout c;
    public final C337460D4r d;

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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.vo.kol1.AnchorV4KolEvaluationView", "com_bytedance_android_shopping_anchorv4_voavhs_kolevaluation_AnchorV4KolEvaluationView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C322080Cd9(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        C337460D4r c337460D4r = new C337460D4r(this);
        this.d = c337460D4r;
        View viewInflate = PluginResourcesKt.inflate(context, R.layout.__res_0x7f0d0d54, this, true);
        this.a = (LongContentLabelComponentView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.atp);
        this.b = (KolGridComponentView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.atn);
        this.c = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ato);
        c337460D4r.LJFF(new Radius(8, 8, 8, 8));
        setBackgroundColor(-1);
    }
}
