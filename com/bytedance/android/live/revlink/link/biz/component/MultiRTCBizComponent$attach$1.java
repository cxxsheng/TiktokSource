package com.bytedance.android.live.revlink.link.biz.component;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes39.dex */
public /* synthetic */ class MultiRTCBizComponent$attach$1 extends FunctionReferenceImpl implements Function1<String, Unit> {
    public MultiRTCBizComponent$attach$1(Object obj) {
        super(1, obj, MultiRTCBizComponent.class, "onInteractAnchorParamChange", "onInteractAnchorParamChange(Ljava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(String str) {
        invoke2(str);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(String str) {
        MultiRTCBizComponent multiRTCBizComponent = (MultiRTCBizComponent) this.receiver;
        if (str == null) {
            multiRTCBizComponent.getClass();
        } else {
            multiRTCBizComponent.c.sendSdkControlMsg(str);
        }
    }
}
