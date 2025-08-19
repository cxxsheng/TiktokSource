package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic;

import X.C078W;
import X.C1813906wo;
import X.C1888507Lc;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public /* synthetic */ class ToolbarOperateManager$realInvokeFunc$1$getBehaviorFunc$1 extends FunctionReferenceImpl implements Function3<C1888507Lc, Boolean, Boolean, C078W> {
    public ToolbarOperateManager$realInvokeFunc$1$getBehaviorFunc$1(Object obj) {
        super(3, obj, C1813906wo.class, "getOrCreateBehavior", "getOrCreateBehavior(Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/dynamic/NewToolbarModel;ZZ)Lcom/bytedance/android/livesdk/chatroom/viewmodule/toolbar/IToolbarManager$IToolbarBehavior;", 0);
    }

    public final C078W invoke(C1888507Lc p0, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return ((C1813906wo) this.receiver).LIZIZ(p0, z, z2);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ C078W invoke(C1888507Lc c1888507Lc, Boolean bool, Boolean bool2) {
        return invoke(c1888507Lc, bool.booleanValue(), bool2.booleanValue());
    }
}
