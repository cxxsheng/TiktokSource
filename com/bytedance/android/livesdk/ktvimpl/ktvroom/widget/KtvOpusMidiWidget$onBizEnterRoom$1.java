package com.bytedance.android.livesdk.ktvimpl.ktvroom.widget;

import X.AbstractSurfaceHolderCallbackC657340Pjd;
import X.C0PXB;
import android.view.View;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.view.KtvMidiSurfaceView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes8.dex */
public /* synthetic */ class KtvOpusMidiWidget$onBizEnterRoom$1 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    public KtvOpusMidiWidget$onBizEnterRoom$1(Object obj) {
        super(1, obj, KtvOpusMidiWidget.class, "onPreviewCardShown", "onPreviewCardShown(Z)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z) {
        AbstractSurfaceHolderCallbackC657340Pjd abstractSurfaceHolderCallbackC657340Pjd;
        View viewAsView;
        KtvOpusMidiWidget ktvOpusMidiWidget = (KtvOpusMidiWidget) this.receiver;
        if (z) {
            C0PXB c0pxb = ktvOpusMidiWidget.g;
            if (c0pxb != null && (viewAsView = c0pxb.asView()) != null) {
                viewAsView.setVisibility(8);
            }
            Object obj = ktvOpusMidiWidget.g;
            if ((obj instanceof KtvMidiSurfaceView) && (abstractSurfaceHolderCallbackC657340Pjd = (AbstractSurfaceHolderCallbackC657340Pjd) obj) != null) {
                abstractSurfaceHolderCallbackC657340Pjd.setBusinessVisible(8);
                return;
            }
            return;
        }
        ktvOpusMidiWidget.getClass();
    }
}
