package com.bytedance.android.live.revlink.link.biz.doubleaudiencecomponent;

import X.C20886616hZ;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes39.dex */
public /* synthetic */ class DoubleAudienceSeiComponent$attach$4 extends FunctionReferenceImpl implements Function1<String, Unit> {
    public DoubleAudienceSeiComponent$attach$4(Object obj) {
        super(1, obj, DoubleAudienceSeiComponent.class, "notifySeiForMonitor", "notifySeiForMonitor(Ljava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(String str) {
        invoke2(str);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(String str) {
        C20886616hZ c20886616hZ = ((DoubleAudienceSeiComponent) this.receiver).g;
        if (c20886616hZ != null) {
            c20886616hZ.LIZJ(str);
        }
    }
}
