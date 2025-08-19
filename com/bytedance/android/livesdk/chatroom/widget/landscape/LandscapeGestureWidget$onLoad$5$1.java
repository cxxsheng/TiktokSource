package com.bytedance.android.livesdk.chatroom.widget.landscape;

import X.C1625106Hu;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.Widget;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public /* synthetic */ class LandscapeGestureWidget$onLoad$5$1 extends FunctionReferenceImpl implements Function1<C1625106Hu, Unit> {
    public LandscapeGestureWidget$onLoad$5$1(Object obj) {
        super(1, obj, LandscapeGestureWidget.class, "handleViewChange", "handleViewChange(Lcom/bytedance/android/livesdk/chatroom/event/LandscapeRootViewChangeEvent;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(C1625106Hu c1625106Hu) {
        invoke2(c1625106Hu);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(C1625106Hu p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        UIUtils.updateLayoutMargin(((Widget) this.receiver).contentView, -p0.LIZJ, -3, -p0.LIZLLL, -3);
    }
}
