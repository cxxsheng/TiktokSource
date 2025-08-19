package X;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView;
import com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.basicmodule.shark.impl.ui.SharkContainerView;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import defpackage.v2;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bq5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C993020bq5 extends BaseDitoView<C928703dK> {
    public C992540bpJ v;
    public SharkContainerView w;
    public long x;

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void LJJJJJL() {
        super.LJJJJJL();
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void onDestroy() {
        super.onDestroy();
        SharkContainerView sharkContainerView = this.w;
        if (sharkContainerView != null) {
            sharkContainerView.onDestroy();
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void onCreate() {
        super.onCreate();
        ALambdaS907S0100000_23 aLambdaS907S0100000_23 = new ALambdaS907S0100000_23(this, 188);
        C992540bpJ c992540bpJ = new C992540bpJ();
        aLambdaS907S0100000_23.invoke(c992540bpJ);
        this.v = c992540bpJ;
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void LJJJJI() {
        Object objLIZJ;
        C993030bq6 c993030bq6;
        String strLIZJ;
        String strLIZIZ;
        String str;
        super.LJJJJI();
        BaseDitoModel model = getModel();
        if (model != null) {
            objLIZJ = model.LIZJ();
        } else {
            objLIZJ = null;
        }
        String.valueOf(objLIZJ);
        BaseDitoModel model2 = getModel();
        if (model2 != null) {
            c993030bq6 = (C993030bq6) model2.LIZJ();
            if (c993030bq6 != null && (strLIZJ = c993030bq6.LIZJ()) != null && strLIZJ.length() != 0 && (strLIZIZ = c993030bq6.LIZIZ()) != null && strLIZIZ.length() != 0) {
                if (this.v == null) {
                    ALambdaS907S0100000_23 aLambdaS907S0100000_23 = new ALambdaS907S0100000_23(this, 188);
                    C992540bpJ c992540bpJ = new C992540bpJ();
                    aLambdaS907S0100000_23.invoke(c992540bpJ);
                    this.v = c992540bpJ;
                }
                C992540bpJ c992540bpJ2 = this.v;
                if (c992540bpJ2 == null) {
                    return;
                }
                String strLIZJ2 = c993030bq6.LIZJ();
                Intrinsics.checkNotNullParameter(strLIZJ2, "<set-?>");
                c992540bpJ2.LIZIZ = strLIZJ2;
                String strLIZIZ2 = c993030bq6.LIZIZ();
                Intrinsics.checkNotNullParameter(strLIZIZ2, "<set-?>");
                c992540bpJ2.LIZJ = strLIZIZ2;
                BaseDitoModel model3 = getModel();
                if (model3 == null || (str = model3.LIZIZ.LIZIZ) == null) {
                    str = "shark_dito";
                }
                c992540bpJ2.LIZ = str;
                this.x = System.currentTimeMillis();
                SharkContainerView sharkContainerView = this.w;
                if (sharkContainerView != null) {
                    C992540bpJ config = sharkContainerView.getConfig();
                    if (config != null) {
                        String str2 = c992540bpJ2.LIZIZ;
                        Intrinsics.checkNotNullParameter(str2, "<set-?>");
                        config.LIZIZ = str2;
                    }
                    SharkContainerView sharkContainerView2 = this.w;
                    if (sharkContainerView2 != null) {
                        sharkContainerView2.LJI(c992540bpJ2.LIZJ, null);
                        return;
                    }
                    return;
                }
                c992540bpJ2.LIZLLL = null;
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                AbstractC992620bpR abstractC992620bpR = new AbstractC992620bpR() { // from class: X.0bqY
                };
                String str3 = c992540bpJ2.LIZ;
                Intrinsics.checkNotNullParameter(str3, "<set-?>");
                abstractC992620bpR.LIZ = str3;
                SharkContainerView sharkContainerViewLIZ = c992540bpJ2.LIZ(context, abstractC992620bpR);
                this.w = sharkContainerViewLIZ;
                addView(sharkContainerViewLIZ);
                SharkContainerView sharkContainerView3 = this.w;
                if (sharkContainerView3 == null) {
                    return;
                }
                sharkContainerView3.LIZLLL(c992540bpJ2.LIZIZ, c992540bpJ2.LIZJ, true);
                return;
            }
        } else {
            c993030bq6 = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onBindData null ");
        sb.append(c993030bq6);
        CrashlyticsWrapper.log("Dito:Shark", StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView, com.bytedance.ies.ugc.aweme.dito.baseview.RoundFrameLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bas2.sha1.ada.dit.SharkDitoView", "com_ss_android_ugc_aweme_basicmodule_shark_adapter_dito_SharkDitoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C993020bq5(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.x = System.currentTimeMillis();
    }
}
