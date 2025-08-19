package com.bytedance.android.live.revlink.link.biz.audiencecomponent;

import X.C20900316jm;
import X.InterfaceC20887716hk;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes39.dex */
public /* synthetic */ class MultiAudienceOtherComponent$attach$3 extends FunctionReferenceImpl implements Function0<Unit> {
    public MultiAudienceOtherComponent$attach$3(Object obj) {
        super(0, obj, MultiAudienceOtherComponent.class, "onChannelIDChange", "onChannelIDChange()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        boolean z;
        MultiAudienceOtherComponent multiAudienceOtherComponent = (MultiAudienceOtherComponent) this.receiver;
        multiAudienceOtherComponent.getClass();
        InterfaceC20887716hk interfaceC20887716hkLJJIFFI = C20900316jm.LJJIFFI(multiAudienceOtherComponent);
        if (interfaceC20887716hkLJJIFFI != null && interfaceC20887716hkLJJIFFI.ka()) {
            z = true;
        } else {
            z = false;
        }
        if (z && multiAudienceOtherComponent.n > 0) {
            multiAudienceOtherComponent.o += System.currentTimeMillis() - multiAudienceOtherComponent.n;
            multiAudienceOtherComponent.n = 0L;
        }
        multiAudienceOtherComponent.LIZ(multiAudienceOtherComponent.o, "2");
        C20900316jm.LJIILL(multiAudienceOtherComponent).LIZIZ(7, Long.valueOf(multiAudienceOtherComponent.a.getChannelID()), multiAudienceOtherComponent.c.Al0().getValue());
        C20900316jm.LJIILL(multiAudienceOtherComponent).LJ = System.currentTimeMillis();
        multiAudienceOtherComponent.o = 0L;
        multiAudienceOtherComponent.n = 0L;
        InterfaceC20887716hk interfaceC20887716hkLJJIFFI2 = C20900316jm.LJJIFFI(multiAudienceOtherComponent);
        if (interfaceC20887716hkLJJIFFI2 != null && interfaceC20887716hkLJJIFFI2.ka()) {
            multiAudienceOtherComponent.n = System.currentTimeMillis();
        }
    }
}
