package com.bytedance.android.livesdk.ktvimpl.ktvroom.widget;

import android.view.View;
import android.widget.TextView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final /* synthetic */ class KtvMvControlAreaWidget$onRoomContextInit$1 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    public KtvMvControlAreaWidget$onRoomContextInit$1(Object obj) {
        super(1, obj, KtvMvControlAreaWidget.class, "onKtvPreviewSongsShown", "onKtvPreviewSongsShown(Z)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z) {
        KtvMvControlAreaWidget ktvMvControlAreaWidget = (KtvMvControlAreaWidget) this.receiver;
        View view = null;
        if (z) {
            TextView textView = ktvMvControlAreaWidget.g;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mWelcomeTextView");
                textView = null;
            }
            textView.setVisibility(0);
            View view2 = ktvMvControlAreaWidget.d;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mSeparator");
            } else {
                view = view2;
            }
            view.setVisibility(0);
            return;
        }
        TextView textView2 = ktvMvControlAreaWidget.g;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mWelcomeTextView");
            textView2 = null;
        }
        textView2.setVisibility(8);
        View view3 = ktvMvControlAreaWidget.d;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSeparator");
        } else {
            view = view3;
        }
        view.setVisibility(8);
    }
}
