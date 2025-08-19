package com.bytedance.android.livesdk.announcement.highlight;

import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes48.dex */
public /* synthetic */ class AnnouncementHighlightAnchorWidgetOpt$customDragView$2 extends FunctionReferenceImpl implements Function1<View, Unit> {
    public AnnouncementHighlightAnchorWidgetOpt$customDragView$2(Object obj) {
        super(1, obj, AnnouncementHighlightAnchorWidgetOpt.class, "cancelHighlight", "cancelHighlight(Landroid/view/View;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(View view) {
        invoke2(view);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(View view) {
        ((AnnouncementHighlightAnchorWidgetOpt) this.receiver).Dh(view);
    }
}
