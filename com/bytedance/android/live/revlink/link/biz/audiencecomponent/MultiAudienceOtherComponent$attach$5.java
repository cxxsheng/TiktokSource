package com.bytedance.android.live.revlink.link.biz.audiencecomponent;

import com.bytedance.android.live.revlink.impl.mergepk.pkbase.PkBaseDataContext;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes39.dex */
public /* synthetic */ class MultiAudienceOtherComponent$attach$5 extends FunctionReferenceImpl implements Function0<Unit> {
    public MultiAudienceOtherComponent$attach$5(Object obj) {
        super(0, obj, MultiAudienceOtherComponent.class, "onPause", "onPause()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        MultiAudienceOtherComponent multiAudienceOtherComponent = (MultiAudienceOtherComponent) this.receiver;
        if (multiAudienceOtherComponent.a.getRoom().getStreamType() != LiveMode.SCREEN_RECORD) {
            multiAudienceOtherComponent.n = System.currentTimeMillis();
            PkBaseDataContext pkBaseDataContext = multiAudienceOtherComponent.h.h.i;
            pkBaseDataContext.y1 = true;
            if (pkBaseDataContext.cl1().LIZ()) {
                pkBaseDataContext.C1 = System.currentTimeMillis();
            }
        }
    }
}
