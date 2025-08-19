package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior;

import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes27.dex */
public /* synthetic */ class ToolbarGroupPurchaseAudienceBehavior$initAnchorView$3 extends FunctionReferenceImpl implements Function3<Boolean, String, String, Unit> {
    public ToolbarGroupPurchaseAudienceBehavior$initAnchorView$3(Object obj) {
        super(3, obj, ToolbarGroupPurchaseAudienceBehavior.class, "openUrl", "openUrl(ZLjava/lang/String;Ljava/lang/String;)V", 0);
    }

    public final void invoke(boolean z, String str, String str2) {
        ((ToolbarGroupPurchaseAudienceBehavior) this.receiver).LJIIIZ(str, str2, z);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, String str, String str2) {
        invoke(bool.booleanValue(), str, str2);
        return Unit.INSTANCE;
    }
}
