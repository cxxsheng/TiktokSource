package com.bytedance.android.live.revlink.link.biz.audiencecomponent;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes39.dex */
public /* synthetic */ class MultiAudienceSeiComponent$attach$5 extends FunctionReferenceImpl implements Function1<String, Unit> {
    public MultiAudienceSeiComponent$attach$5(Object obj) {
        super(1, obj, MultiAudienceSeiComponent.class, "notifySeiForMonitor", "notifySeiForMonitor(Ljava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(String str) {
        invoke2(str);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(String str) {
        ((MultiAudienceSeiComponent) this.receiver).h.LIZJ(str);
    }
}
