package com.bytedance.android.live.revlink.impl.multianchor.presenter;

import X.C1615610s2G;
import X.C20872616fJ;
import X.C21120817eF;
import X.InterfaceC1638720sdX;
import Y.AObjectS345S0200000_43;
import com.bytedance.android.livesdk.link.model.ILinkerMessage;
import com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public /* synthetic */ class MultiLinkAudienceControlPresenter$attach$2 extends FunctionReferenceImpl implements Function1<InterfaceC1638720sdX, Unit> {
    public MultiLinkAudienceControlPresenter$attach$2(Object obj) {
        super(1, obj, MultiLinkAudienceControlPresenter.class, "onMessage", "onMessage(Lcom/bytedance/live/kmp/message/KmpImMessage;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1638720sdX interfaceC1638720sdX) {
        invoke2(interfaceC1638720sdX);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(InterfaceC1638720sdX p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        MultiLinkAudienceControlPresenter multiLinkAudienceControlPresenter = (MultiLinkAudienceControlPresenter) this.receiver;
        multiLinkAudienceControlPresenter.getClass();
        if (p0 instanceof ILinkerMessageBridge) {
            ILinkerMessage iLinkerMessage = (ILinkerMessage) ((FlexModel) p0).castTo(ILinkerMessage.class);
            if (((int) C20872616fJ.LIZIZ(iLinkerMessage)) == 7) {
                Intrinsics.checkNotNullParameter(iLinkerMessage, "<this>");
                if (((int) iLinkerMessage.getType()) == 6) {
                    C1615610s2G c1615610s2G = C1615610s2G.LIZ;
                    c1615610s2G.getClass();
                    if (((Boolean) C1615610s2G.LIZJ.getValue(c1615610s2G, C1615610s2G.LIZIZ[0])).booleanValue()) {
                        C21120817eF.LIZ(0L, false, false, new AObjectS345S0200000_43(multiLinkAudienceControlPresenter, iLinkerMessage, 11), 7);
                    } else {
                        multiLinkAudienceControlPresenter.LIZIZ(iLinkerMessage);
                    }
                }
            }
        }
    }
}
