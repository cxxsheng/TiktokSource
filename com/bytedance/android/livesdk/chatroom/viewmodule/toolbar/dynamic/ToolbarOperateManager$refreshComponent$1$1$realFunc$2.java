package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic;

import X.C078V;
import X.C078W;
import X.C1888507Lc;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public /* synthetic */ class ToolbarOperateManager$refreshComponent$1$1$realFunc$2 extends FunctionReferenceImpl implements Function2<C1888507Lc, C078W, Unit> {
    public ToolbarOperateManager$refreshComponent$1$1$realFunc$2(Object obj) {
        super(2, obj, C078V.class, "unloadNetButton", "unloadNetButton(Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/dynamic/NewToolbarModel;Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/IToolbarManager$IToolbarBehavior;)V", 0);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(C1888507Lc p0, C078W c078w) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((C078V) this.receiver).LJJIIZ(p0, c078w);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(C1888507Lc c1888507Lc, C078W c078w) {
        invoke2(c1888507Lc, c078w);
        return Unit.INSTANCE;
    }
}
