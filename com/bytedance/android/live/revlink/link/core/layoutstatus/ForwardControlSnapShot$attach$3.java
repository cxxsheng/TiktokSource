package com.bytedance.android.live.revlink.link.core.layoutstatus;

import X.C20900316jm;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.revlink.impl.plantform.RevLinkMultiChannelDataContext;
import com.bytedance.android.livesdk.link.model.IMultiChannelInfo;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes39.dex */
public /* synthetic */ class ForwardControlSnapShot$attach$3 extends FunctionReferenceImpl implements Function0<Unit> {
    public ForwardControlSnapShot$attach$3(Object obj) {
        super(0, obj, ForwardControlSnapShot.class, "onOnlineListChange", "onOnlineListChange()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        MutableLiveData mutableLiveData;
        IMultiChannelInfo iMultiChannelInfo;
        ForwardControlSnapShot forwardControlSnapShot = (ForwardControlSnapShot) this.receiver;
        forwardControlSnapShot.getClass();
        RevLinkMultiChannelDataContext revLinkMultiChannelDataContextLJJLIIJ = C20900316jm.LJJLIIJ(forwardControlSnapShot);
        if (revLinkMultiChannelDataContextLJJLIIJ != null && (mutableLiveData = revLinkMultiChannelDataContextLJJLIIJ.e) != null && (iMultiChannelInfo = (IMultiChannelInfo) mutableLiveData.getValue()) != null) {
            forwardControlSnapShot.LIZ(iMultiChannelInfo);
        }
    }
}
