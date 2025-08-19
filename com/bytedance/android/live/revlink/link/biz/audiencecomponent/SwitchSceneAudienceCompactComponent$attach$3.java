package com.bytedance.android.live.revlink.link.biz.audiencecomponent;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes39.dex */
public /* synthetic */ class SwitchSceneAudienceCompactComponent$attach$3 extends FunctionReferenceImpl implements Function0<Unit> {
    public SwitchSceneAudienceCompactComponent$attach$3(Object obj) {
        super(0, obj, SwitchSceneAudienceCompactComponent.class, "refreshClassicScene", "refreshClassicScene()V", 0);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        ((SwitchSceneAudienceCompactComponent) this.receiver).LIZJ();
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }
}
