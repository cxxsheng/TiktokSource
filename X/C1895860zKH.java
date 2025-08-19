package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.ecom.arch.slice.action.IAction;
import com.bytedance.android.ecom.arch.slice.action.IActionKt;
import com.bytedance.android.ecom.arch.slice.debug.SlcDebug;
import com.bytedance.android.ecom.arch.slice.render.context.SlcTemplateContext;
import com.bytedance.android.ecom.arch.slice.render.elements.flexbox.SlcFlexElementViewManager;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS868S0100000_37;

/* renamed from: X.0zKH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1895860zKH extends SlcFlexElementViewManager {
    public final C1895870zKI M4;
    public boolean N4;
    public long O4;
    public long P4;
    public IAction Q4;
    public IAction R4;
    public C1896110zKg S4;

    public final boolean LJJ() {
        if ((!isHidden()) && this.O4 > 0) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.flexbox.SlcFlexElementViewManager, com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
    public final /* bridge */ /* synthetic */ void onAfterCreateView(View view) {
        onAfterCreateView((C283300Awn) view);
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.flexbox.SlcFlexElementViewManager, com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
    public final /* bridge */ /* synthetic */ View onCreateView(Context context) {
        return onCreateView(context);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0zKI] */
    public C1895860zKH(final SlcTemplateContext slcTemplateContext) {
        super(slcTemplateContext);
        this.M4 = new InterfaceC1895910zKM() { // from class: X.0zKI
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r2v0, types: [android.view.View] */
            /* JADX WARN: Type inference failed for: r2v1, types: [android.view.View] */
            @Override // X.InterfaceC1895910zKM
            public final void LIZ() {
                C1895860zKH c1895860zKH = this.LIZ;
                IAction iAction = c1895860zKH.Q4;
                if (iAction != null && c1895860zKH.LJJ()) {
                    C1895860zKH c1895860zKH2 = this.LIZ;
                    c1895860zKH2.getTemplateContext().dispatchAction(iAction, c1895860zKH2.getView(), c1895860zKH2.getDataCtx(), null);
                }
                slcTemplateContext.blockLayoutLogOnce$slice_render_release();
                boolean z = this.LIZ.N4;
                C1895860zKH c1895860zKH3 = this.LIZ;
                c1895860zKH3.bindData(c1895860zKH3.getDataCtx());
                double dLIZ = C1895900zKL.LIZ(slcTemplateContext.getRenderContext().getExprContext().getExprEnv());
                C1895860zKH c1895860zKH4 = this.LIZ;
                if (dLIZ >= c1895860zKH4.O4 || c1895860zKH4.N4) {
                    C1896110zKg c1896110zKg = c1895860zKH4.S4;
                    if (c1896110zKg != null) {
                        c1896110zKg.LIZIZ(c1895860zKH4.M4);
                    }
                    if (!z && this.LIZ.LJJ()) {
                        C1895860zKH c1895860zKH5 = this.LIZ;
                        c1895860zKH5.N4 = true;
                        IAction iAction2 = c1895860zKH5.R4;
                        if (iAction2 != null) {
                            c1895860zKH5.getTemplateContext().dispatchAction(iAction2, c1895860zKH5.getView(), c1895860zKH5.getDataCtx(), null);
                        }
                    }
                }
            }
        };
        this.P4 = 1000L;
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.flexbox.SlcFlexElementViewManager
    /* renamed from: LJIL */
    public final void onAfterCreateView(C283300Awn c283300Awn) {
        super.onAfterCreateView(c283300Awn);
        c283300Awn.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0zKJ
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View view) {
                C1895860zKH c1895860zKH = this.a;
                C1896110zKg c1896110zKg = c1895860zKH.S4;
                if (c1896110zKg != null) {
                    c1896110zKg.LIZIZ(c1895860zKH.M4);
                }
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View view) {
                C1895860zKH c1895860zKH = this.a;
                if (!c1895860zKH.N4 && c1895860zKH.LJJ()) {
                    this.a.getTemplateContext().blockLayoutLogOnce$slice_render_release();
                    C1895860zKH c1895860zKH2 = this.a;
                    c1895860zKH2.bindData(c1895860zKH2.getDataCtx());
                    C1895860zKH c1895860zKH3 = this.a;
                    C1896110zKg c1896110zKg = c1895860zKH3.S4;
                    if (c1896110zKg == null) {
                        SlcDebug.assertNotPossible(null, new ALambdaS868S0100000_37(c1895860zKH3, 12));
                    } else {
                        c1896110zKg.LIZ(c1895860zKH3.M4);
                    }
                }
            }
        });
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.flexbox.SlcFlexElementViewManager, com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
    public final C283300Awn onCreateView(final Context context) {
        return new C283300Awn(context) { // from class: X.0Awk
            @Override // X.C283300Awn, com.bytedance.android.ecom.arch.slice.render.widget.yoga.SlcYogaLayout, android.view.View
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
                        CatcherTrace.reportThrowable(e, "c.b.a.eco.arc.sl.ren.ele.xelements.cou5.SlcCountdownElementView", "com_bytedance_android_ecom_arch_slice_render_elements_xelements_countdown_SlcCountdownElementView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        };
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
    public final void onUpdateAction(Map<String, ? extends Object> map) {
        super.onUpdateAction(map);
        this.Q4 = IActionKt.asSlcAction(map.get("on_tick"));
        this.R4 = IActionKt.asSlcAction(map.get("on_finish"));
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [android.view.View] */
    @Override // com.bytedance.android.ecom.arch.slice.render.elements.flexbox.SlcFlexElementViewManager, com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
    public final void onUpdateProp(Map<String, ? extends Object> map) {
        boolean z;
        super.onUpdateProp(map);
        long j = this.P4;
        loop0: while (true) {
            z = false;
            for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
                String key = entry.getKey();
                int iHashCode = key.hashCode();
                if (iHashCode != -673660814) {
                    if (iHashCode != 503634520) {
                        if (iHashCode == 570418373 && key.equals("interval")) {
                            long jLIZJ = (long) (C0DZ4.LIZJ(1.0f, entry.getValue()) * 1000);
                            this.P4 = jLIZJ;
                            if (j != jLIZJ) {
                                z = true;
                            }
                        }
                    } else if (key.equals("deadline")) {
                        this.O4 = C0DZ4.LJIIJ(0L, entry.getValue());
                    }
                } else if (key.equals("finished")) {
                    this.N4 = C0DZ4.LIZ(entry.getValue());
                }
            }
        }
        if (!this.N4 && getView().isAttachedToWindow() && LJJ()) {
            C1896110zKg c1896110zKg = this.S4;
            if (c1896110zKg == null) {
                this.S4 = getTemplateContext().getRenderContext().getTimer$slice_render_release(this.P4);
            } else if (z) {
                c1896110zKg.LIZIZ(this.M4);
                this.S4 = getTemplateContext().getRenderContext().getTimer$slice_render_release(this.P4);
            }
            C1896110zKg c1896110zKg2 = this.S4;
            if (c1896110zKg2 == null) {
                SlcDebug.assertNotPossible(null, new ALambdaS868S0100000_37(this, 12));
            } else {
                c1896110zKg2.LIZ(this.M4);
            }
        }
    }
}
