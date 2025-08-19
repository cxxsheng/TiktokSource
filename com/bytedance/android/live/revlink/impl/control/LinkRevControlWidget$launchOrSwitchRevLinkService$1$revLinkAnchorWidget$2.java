package com.bytedance.android.live.revlink.impl.control;

import X.InterfaceC20862416df;
import X.InterfaceC20938716py;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes39.dex */
public /* synthetic */ class LinkRevControlWidget$launchOrSwitchRevLinkService$1$revLinkAnchorWidget$2 extends FunctionReferenceImpl implements Function0<InterfaceC20938716py> {
    public LinkRevControlWidget$launchOrSwitchRevLinkService$1$revLinkAnchorWidget$2(Object obj) {
        super(0, obj, InterfaceC20862416df.class, "getLiveVideoClientFactory", "getLiveVideoClientFactory()Lcom/bytedance/android/livesdk/revenue/service/livecore/ILiveVideoClientFactory;", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final InterfaceC20938716py invoke() {
        return ((InterfaceC20862416df) this.receiver).getLiveVideoClientFactory();
    }
}
