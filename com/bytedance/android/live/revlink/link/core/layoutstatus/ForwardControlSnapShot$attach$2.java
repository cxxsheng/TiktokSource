package com.bytedance.android.live.revlink.link.core.layoutstatus;

import com.bytedance.android.livesdk.link.model.IMultiChannelInfo;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes39.dex */
public /* synthetic */ class ForwardControlSnapShot$attach$2 extends FunctionReferenceImpl implements Function1<IMultiChannelInfo, Unit> {
    public ForwardControlSnapShot$attach$2(Object obj) {
        super(1, obj, ForwardControlSnapShot.class, "onMultiChannelDataUpdate", "onMultiChannelDataUpdate(Lcom/bytedance/android/livesdk/link/model/IMultiChannelInfo;)V", 0);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(IMultiChannelInfo iMultiChannelInfo) {
        ((ForwardControlSnapShot) this.receiver).LIZ(iMultiChannelInfo);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(IMultiChannelInfo iMultiChannelInfo) {
        invoke2(iMultiChannelInfo);
        return Unit.INSTANCE;
    }
}
