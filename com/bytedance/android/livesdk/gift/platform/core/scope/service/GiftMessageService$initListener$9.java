package com.bytedance.android.livesdk.gift.platform.core.scope.service;

import X.C1640580sgX;
import X.InterfaceC1638720sdX;
import android.content.res.Resources;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes27.dex */
public final /* synthetic */ class GiftMessageService$initListener$9 extends FunctionReferenceImpl implements Function1<InterfaceC1638720sdX, Unit> {
    public GiftMessageService$initListener$9(Object obj) {
        super(1, obj, C1640580sgX.class, "onMessage", "onMessage(Lcom/bytedance/live/kmp/message/KmpImMessage;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1638720sdX interfaceC1638720sdX) throws JSONException, Resources.NotFoundException {
        invoke2(interfaceC1638720sdX);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(InterfaceC1638720sdX p0) throws JSONException, Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((C1640580sgX) this.receiver).LJII(p0);
    }
}
