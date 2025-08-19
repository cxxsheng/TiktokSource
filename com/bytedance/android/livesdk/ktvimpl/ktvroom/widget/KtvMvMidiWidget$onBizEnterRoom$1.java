package com.bytedance.android.livesdk.ktvimpl.ktvroom.widget;

import X.C0PX2;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes8.dex */
public /* synthetic */ class KtvMvMidiWidget$onBizEnterRoom$1 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    public KtvMvMidiWidget$onBizEnterRoom$1(Object obj) {
        super(1, obj, KtvMvMidiWidget.class, "onPreviewCardShown", "onPreviewCardShown(Z)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z) {
        KtvMvMidiWidget ktvMvMidiWidget = (KtvMvMidiWidget) this.receiver;
        if (z) {
            C0PX2 c0px2 = ktvMvMidiWidget.g;
            if (c0px2 != null) {
                c0px2.setVisibility(8);
                return;
            }
            return;
        }
        ktvMvMidiWidget.getClass();
    }
}
