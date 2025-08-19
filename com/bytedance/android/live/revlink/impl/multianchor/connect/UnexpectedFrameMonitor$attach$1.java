package com.bytedance.android.live.revlink.impl.multianchor.connect;

import X.C20901916k2;
import X.InterfaceC1638720sdX;
import X.InterfaceC20938316pu;
import X.InterfaceC20941316qO;
import Y.AObjectS104S1100000_43;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUser;
import com.bytedance.android.livesdk.link.model.ICrossRoomRTCInfoContent;
import com.bytedance.android.livesdk.link.model.ILinkerLeaveContent;
import com.bytedance.android.livesdk.link.model.ILinkerMessage;
import com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge;
import com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkerLeaveContentBridge;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public /* synthetic */ class UnexpectedFrameMonitor$attach$1 extends FunctionReferenceImpl implements Function1<InterfaceC1638720sdX, Unit> {
    public UnexpectedFrameMonitor$attach$1(Object obj) {
        super(1, obj, UnexpectedFrameMonitor.class, "onMessage", "onMessage(Lcom/bytedance/live/kmp/message/KmpImMessage;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1638720sdX interfaceC1638720sdX) {
        invoke2(interfaceC1638720sdX);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(InterfaceC1638720sdX interfaceC1638720sdX) {
        InterfaceC20938316pu interfaceC20938316puLIZIZ;
        ILinkerLeaveContent iLinkerLeaveContent;
        String linkMicIdStr;
        ICrossRoomRTCInfoContent crossRoomRTCInfoContent;
        UnexpectedFrameMonitor unexpectedFrameMonitor = (UnexpectedFrameMonitor) this.receiver;
        unexpectedFrameMonitor.getClass();
        if (interfaceC1638720sdX instanceof ILinkerMessageBridge) {
            ILinkerMessage iLinkerMessage = (ILinkerMessage) ((ILinkerMessageBridge) interfaceC1638720sdX).castTo(ILinkerMessage.class);
            InterfaceC20938316pu interfaceC20938316puLIZIZ2 = C20901916k2.LIZIZ();
            if (interfaceC20938316puLIZIZ2 != null && iLinkerMessage.getLinkerId() == interfaceC20938316puLIZIZ2.getChannelId() && (interfaceC20938316puLIZIZ = C20901916k2.LIZIZ()) != null && interfaceC20938316puLIZIZ.U1() && ((int) iLinkerMessage.getScene()) == 7) {
                int type = (int) iLinkerMessage.getType();
                if (type != 7) {
                    if (type == 49) {
                        InterfaceC20938316pu interfaceC20938316puLIZIZ3 = C20901916k2.LIZIZ();
                        if ((interfaceC20938316puLIZIZ3 != null && interfaceC20938316puLIZIZ3.S1()) || (crossRoomRTCInfoContent = iLinkerMessage.getCrossRoomRTCInfoContent()) == null) {
                            return;
                        }
                        unexpectedFrameMonitor.LJIJI(crossRoomRTCInfoContent.getPreRtcInfo());
                        return;
                    }
                    return;
                }
                ILinkerLeaveContentBridge leave = iLinkerMessage.getLeave();
                if (leave == null || (iLinkerLeaveContent = (ILinkerLeaveContent) leave.castTo(ILinkerLeaveContent.class)) == null) {
                    return;
                }
                unexpectedFrameMonitor.LJIJI(iLinkerLeaveContent.getPreRtcInfo());
                InterfaceC20941316qO interfaceC20941316qOLJ = C20901916k2.LJ();
                if (interfaceC20941316qOLJ == null) {
                    return;
                }
                String userId = iLinkerLeaveContent.getUserId();
                String linkMicId = null;
                IAnchorLinkUser guestInfo = interfaceC20941316qOLJ.getGuestInfo(userId, null);
                if (guestInfo == null || (linkMicIdStr = guestInfo.getLinkMicIdStr()) == null) {
                    return;
                }
                InterfaceC20938316pu interfaceC20938316puLIZIZ4 = C20901916k2.LIZIZ();
                if (interfaceC20938316puLIZIZ4 != null) {
                    linkMicId = interfaceC20938316puLIZIZ4.getLinkMicId();
                }
                if (Intrinsics.areEqual(linkMicId, linkMicIdStr)) {
                    return;
                }
                UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, true, new AObjectS104S1100000_43(unexpectedFrameMonitor, linkMicIdStr, 5));
            }
        }
    }
}
