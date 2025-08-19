package com.bytedance.android.livesdk.dslservice.slice.action;

import X.C2323661Fqj;
import android.view.View;
import com.bytedance.android.ecom.arch.slice.action.IAction;
import com.bytedance.android.ecom.arch.slice.render.ISlcActionHandler;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class EmptyActionHandler implements ISlcActionHandler {
    public static final EmptyActionHandler a = new EmptyActionHandler();

    @Override // com.bytedance.android.ecom.arch.slice.render.ISlcActionHandler
    public final void handleAction(IAction action, View targetView) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(targetView, "targetView");
        C2323661Fqj c2323661Fqj = C2323661Fqj.LIZLLL;
        AFLambdaS377S0000000_19 initBlock = AFLambdaS377S0000000_19.get$arr$(77);
        c2323661Fqj.getClass();
        Intrinsics.checkNotNullParameter(initBlock, "initBlock");
        c2323661Fqj.LJ(2, initBlock);
    }
}
