package com.bytedance.android.livesdk.chatroom.tetris.portrait;

import X.C1483980obx;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final /* synthetic */ class PortraitRightBottomBannerTetris$initEvent$1 extends FunctionReferenceImpl implements Function1<C1483980obx, Unit> {
    public PortraitRightBottomBannerTetris$initEvent$1(Object obj) {
        super(1, obj, PortraitRightBottomBannerTetris.class, "onWelfareProjectCardLoadEvent", "onWelfareProjectCardLoadEvent(Lcom/bytedance/android/livesdk/chatroom/viewmodule/welfare/WelfareProjectCardLoadEvent;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(C1483980obx c1483980obx) {
        invoke2(c1483980obx);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(C1483980obx p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((PortraitRightBottomBannerTetris) this.receiver).onWelfareProjectCardLoadEvent(p0);
    }
}
