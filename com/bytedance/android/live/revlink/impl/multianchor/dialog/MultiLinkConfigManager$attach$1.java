package com.bytedance.android.live.revlink.impl.multianchor.dialog;

import X.C20872616fJ;
import X.C20876516fw;
import X.InterfaceC1162204Zt;
import X.InterfaceC1638720sdX;
import X.InterfaceC20901816k1;
import com.bytedance.android.livesdk.link.model.IAnchorUpdateLinkmicConfigContent;
import com.bytedance.android.livesdk.link.model.ILinkerMessage;
import com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public /* synthetic */ class MultiLinkConfigManager$attach$1 extends FunctionReferenceImpl implements Function1<InterfaceC1638720sdX, Unit> {
    public MultiLinkConfigManager$attach$1(Object obj) {
        super(1, obj, MultiLinkConfigManager.class, "onMessage", "onMessage(Lcom/bytedance/live/kmp/message/KmpImMessage;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1638720sdX interfaceC1638720sdX) {
        invoke2(interfaceC1638720sdX);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(InterfaceC1638720sdX p0) {
        boolean z;
        InterfaceC20901816k1 interfaceC20901816k1;
        C20876516fw c20876516fwD1;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtBl1;
        C20876516fw c20876516fwD12;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtBl12;
        InterfaceC20901816k1 interfaceC20901816k12;
        C20876516fw c20876516fwD13;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtCl1;
        C20876516fw c20876516fwD14;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtCl12;
        Intrinsics.checkNotNullParameter(p0, "p0");
        MultiLinkConfigManager multiLinkConfigManager = (MultiLinkConfigManager) this.receiver;
        multiLinkConfigManager.getClass();
        if (p0 instanceof ILinkerMessageBridge) {
            ILinkerMessage iLinkerMessage = (ILinkerMessage) ((FlexModel) p0).castTo(ILinkerMessage.class);
            if (((int) C20872616fJ.LIZJ(iLinkerMessage)) == 50) {
                IAnchorUpdateLinkmicConfigContent anchorUpdateLinkMicConfigContent = iLinkerMessage.getAnchorUpdateLinkMicConfigContent();
                boolean z2 = true;
                if (anchorUpdateLinkMicConfigContent != null) {
                    boolean forbidInviteByGeneral = anchorUpdateLinkMicConfigContent.getForbidInviteByGeneral();
                    InterfaceC20901816k1 interfaceC20901816k13 = multiLinkConfigManager.LIZIZ;
                    if (interfaceC20901816k13 != null && (c20876516fwD14 = interfaceC20901816k13.d1()) != null && (interfaceC1162204ZtCl12 = c20876516fwD14.cl1()) != null && interfaceC1162204ZtCl12.getValue().booleanValue()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z != forbidInviteByGeneral && (interfaceC20901816k12 = multiLinkConfigManager.LIZIZ) != null && (c20876516fwD13 = interfaceC20901816k12.d1()) != null && (interfaceC1162204ZtCl1 = c20876516fwD13.cl1()) != null) {
                        interfaceC1162204ZtCl1.setValue(Boolean.valueOf(forbidInviteByGeneral));
                    }
                    boolean forbidApplyFromOther = anchorUpdateLinkMicConfigContent.getForbidApplyFromOther();
                    InterfaceC20901816k1 interfaceC20901816k14 = multiLinkConfigManager.LIZIZ;
                    if (interfaceC20901816k14 == null || (c20876516fwD12 = interfaceC20901816k14.d1()) == null || (interfaceC1162204ZtBl12 = c20876516fwD12.bl1()) == null || !interfaceC1162204ZtBl12.getValue().booleanValue()) {
                        z2 = false;
                    }
                    if (z2 != forbidApplyFromOther && (interfaceC20901816k1 = multiLinkConfigManager.LIZIZ) != null && (c20876516fwD1 = interfaceC20901816k1.d1()) != null && (interfaceC1162204ZtBl1 = c20876516fwD1.bl1()) != null) {
                        interfaceC1162204ZtBl1.setValue(Boolean.valueOf(forbidApplyFromOther));
                    }
                }
            }
        }
    }
}
