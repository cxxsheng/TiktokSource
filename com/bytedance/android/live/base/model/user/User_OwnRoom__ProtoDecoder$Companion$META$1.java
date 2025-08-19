package com.bytedance.android.live.base.model.user;

import X.C0AGU;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes51.dex */
public /* synthetic */ class User_OwnRoom__ProtoDecoder$Companion$META$1 extends FunctionReferenceImpl implements Function1 {
    public User_OwnRoom__ProtoDecoder$Companion$META$1(Object obj) {
        super(1, obj, C0AGU.class, "createInstanceWith", "createInstanceWith(Lcom/bytedance/tools/kcp/modelx/runtime/FlexDataNode;)Lcom/bytedance/android/live/base/model/user/User$OwnRoom;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        this.receiver.getClass();
        return C0AGU.LIZ((FlexDataNode) obj);
    }
}
