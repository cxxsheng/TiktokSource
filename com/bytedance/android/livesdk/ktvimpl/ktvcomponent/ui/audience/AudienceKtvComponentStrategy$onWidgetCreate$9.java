package com.bytedance.android.livesdk.ktvimpl.ktvcomponent.ui.audience;

import X.C0C5T;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.utility.ServiceManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public /* synthetic */ class AudienceKtvComponentStrategy$onWidgetCreate$9 extends FunctionReferenceImpl implements Function1<C0C5T, Unit> {
    public AudienceKtvComponentStrategy$onWidgetCreate$9(Object obj) {
        super(1, obj, AudienceKtvComponentStrategy.class, "onAudienceInteractChange", "onAudienceInteractChange(Lcom/bytedance/android/livesdk/chatroom/event/AudienceInteractChangedEvent;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(C0C5T c0c5t) {
        invoke2(c0c5t);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(C0C5T p0) {
        Integer num;
        Integer num2;
        Integer num3;
        Intrinsics.checkNotNullParameter(p0, "p0");
        AudienceKtvComponentStrategy audienceKtvComponentStrategy = (AudienceKtvComponentStrategy) this.receiver;
        audienceKtvComponentStrategy.getClass();
        boolean z = true;
        if (p0.LIZ == 1) {
            num = 0;
            num2 = 4;
        } else {
            num = 4;
            num2 = 0;
        }
        int iIntValue = num2.intValue();
        num.intValue();
        int currentUiLayout = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentUiLayout();
        audienceKtvComponentStrategy.LJIIL(num, Integer.valueOf(currentUiLayout));
        audienceKtvComponentStrategy.LJIIJJI(num2, Integer.valueOf(currentUiLayout));
        audienceKtvComponentStrategy.p = Integer.valueOf(iIntValue);
        audienceKtvComponentStrategy.q = Integer.valueOf(currentUiLayout);
        Integer num4 = audienceKtvComponentStrategy.p;
        if (num4 == null || num4.intValue() != 8 || (num3 = audienceKtvComponentStrategy.q) == null || num3.intValue() != 7 || !((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).dynamicFromAudience()) {
            z = false;
        }
        audienceKtvComponentStrategy.r = z;
    }
}
