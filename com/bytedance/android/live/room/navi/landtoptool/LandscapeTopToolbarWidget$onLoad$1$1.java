package com.bytedance.android.live.room.navi.landtoptool;

import X.C1625106Hu;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public /* synthetic */ class LandscapeTopToolbarWidget$onLoad$1$1 extends FunctionReferenceImpl implements Function1<C1625106Hu, Unit> {
    public LandscapeTopToolbarWidget$onLoad$1$1(Object obj) {
        super(1, obj, LandscapeTopToolbarWidget.class, "onEvent", "onEvent(Lcom/bytedance/android/livesdk/chatroom/event/LandscapeRootViewChangeEvent;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(C1625106Hu c1625106Hu) {
        invoke2(c1625106Hu);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(C1625106Hu p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((LandscapeTopToolbarWidget) this.receiver).onEvent(p0);
    }
}
