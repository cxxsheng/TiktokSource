package X;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Crg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public abstract class AbstractC331090Crg extends RecyclerView {
    public static final int b;
    public InterfaceC331080Crf a;

    public abstract boolean LJIJJLI();

    public final InterfaceC331080Crf getInterceptHandler() {
        return this.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0010  */
    static {
        /*
            int r0 = com.bytedance.android.ec.core.abtest.ECExperiments.LJI()
            r1 = 1
            if (r0 != r1) goto L10
            boolean r0 = X.C335350CyY.LIZ
            int r0 = X.C335350CyY.LIZIZ
            if (r0 != r1) goto L10
        Ld:
            X.AbstractC331090Crg.b = r1
            return
        L10:
            r1 = 0
            goto Ld
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC331090Crg.<clinit>():void");
    }

    public final void setInterceptHandler(InterfaceC331080Crf interfaceC331080Crf) {
        this.a = interfaceC331080Crf;
    }

    public boolean LJJ(MotionEvent motionEvent) {
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.w.BasePdpRecyclerView", "com_bytedance_android_shopping_anchorv3_widget_BasePdpRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        InterfaceC331080Crf interfaceC331080Crf = this.a;
        boolean zLJJ = false;
        if (interfaceC331080Crf == null || !interfaceC331080Crf.LJIILJJIL(motionEvent)) {
            zLJJ = LJJ(motionEvent);
        }
        Boolean boolValueOf = Boolean.valueOf(zLJJ);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.w.BasePdpRecyclerView", "com_bytedance_android_shopping_anchorv3_widget_BasePdpRecyclerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AbstractC331090Crg(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC331090Crg(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        if (b == 1) {
            setClipChildren(true);
        }
    }
}
