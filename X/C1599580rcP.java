package X;

import android.content.Context;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.bytedance.android.live.base.model.message.DisplayItem;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rcP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1599580rcP extends FrameLayout implements InterfaceC1599800rcl {
    public final Function0<Unit> a;
    public InterfaceC1599930rcy b;

    @Override // X.InterfaceC1599800rcl
    public final void LIZLLL(DisplayItem displayItem, InterfaceC1599790rck interfaceC1599790rck) {
    }

    @Override // android.view.ViewGroup
    public final int getChildDrawingOrder(int i, int i2) {
        return (i - 1) - i2;
    }

    public final InterfaceC1599930rcy getOnSchemaHandleListener() {
        return this.b;
    }

    public final Function0<Unit> getRenderCallback() {
        return this.a;
    }

    public final void setOnSchemaHandleListener(InterfaceC1599930rcy interfaceC1599930rcy) {
        this.b = interfaceC1599930rcy;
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.com.combinedtext.DisplayImageListView", "com_bytedance_android_livesdk_interactivity_common_combinedtext_DisplayImageListView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1599580rcP(Context context, Function0 renderCallback) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(renderCallback, "renderCallback");
        this.a = renderCallback;
        setChildrenDrawingOrderEnabled(true);
    }

    @Override // X.InterfaceC1599800rcl
    public final void LJIIZILJ(DisplayItem comboItem, InterfaceC1599790rck comboListener, boolean z) {
        Intrinsics.checkNotNullParameter(comboItem, "comboItem");
        Intrinsics.checkNotNullParameter(comboListener, "comboListener");
        if (comboItem.getImagesItem() == null) {
            return;
        }
        final C1599760rch c1599760rch = (C1599760rch) comboListener;
        C1599620rcT.LIZ(this, new InterfaceC1599780rcj() { // from class: X.0rcd
            @Override // X.InterfaceC1599780rcj
            public final void LIZ() {
                c1599760rch.LIZ();
            }

            @Override // X.InterfaceC1599780rcj
            public final void LIZIZ() {
                c1599760rch.LIZIZ();
            }
        }).start();
    }
}
