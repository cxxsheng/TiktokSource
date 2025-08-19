package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.alibaba.gaiax.api.IGXTemplateEngine;
import com.alibaba.gaiax.template.GXMeasureSize;
import com.alibaba.gaiax.template.GXTemplateItem;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.live.dsl.LiveLocalLifeDSLEngine;
import com.bytedance.locallife.live.util.LiveLifeSaaSUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FmI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2320911FmI extends FrameLayout {
    public final String a;
    public View b;

    public final String getTemplateVersion() {
        return this.a;
    }

    public final View getTemplateView() {
        return this.b;
    }

    public final void setTemplateView(View view) {
        this.b = view;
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
                CatcherTrace.reportThrowable(e, "c.b.lo.l.dsl.car.LiveLocalLifeDSLCardView", "com_bytedance_locallife_live_dsl_card_LiveLocalLifeDSLCardView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2320911FmI(Context context, String templateVersion) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(templateVersion, "templateVersion");
        this.a = templateVersion;
        boolean z = LiveLocalLifeDSLEngine.LIZ;
        GXTemplateItem gXTemplateItem = new GXTemplateItem(context, "live_life_templates", C1FAI.LIZ("live_life_expound_card"));
        gXTemplateItem.setTemplateVersion(templateVersion);
        GXMeasureSize gXMeasureSize = new GXMeasureSize(Float.valueOf(C2321321Fmx.LIZIZ(112.0f)), Float.valueOf(C2321321Fmx.LIZIZ(175.0f)));
        IGXTemplateEngine iGXTemplateEngine = LiveLocalLifeDSLEngine.LIZIZ;
        View viewCreateView = iGXTemplateEngine != null ? iGXTemplateEngine.createView(gXTemplateItem, gXMeasureSize) : null;
        this.b = viewCreateView;
        if (viewCreateView != null) {
            addView(viewCreateView, 0);
            if (LiveLifeSaaSUtil.LJIIIIZZ()) {
                TextView textView = new TextView(context);
                textView.setText("dsl");
                textView.setTextColor(-65536);
                addView(textView);
                textView.setGravity(17);
                return;
            }
            return;
        }
        C2340411Gce.LIZ("live_life_dsl_expound_card_error", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("error_code", "-91")), false);
    }
}
