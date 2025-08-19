package com.bytedance.android.live.revlink.impl.multianchor.connect;

import X.C20881316gi;
import X.C20887516hi;
import X.C20900316jm;
import X.C20901916k2;
import X.C20934516pI;
import X.C20939316q4;
import X.C20950916rw;
import X.C263050ACm;
import X.InterfaceC1616790s4A;
import X.InterfaceC1638720sdX;
import com.bytedance.android.livesdk.link.model.IBattleLinkerInviteMessageExtra;
import com.bytedance.android.livesdk.link.model.ILinkerMessage;
import com.bytedance.android.livesdk.link.model.ILinkerReplyContent;
import com.bytedance.android.livesdk.link.model.ILinkerSwitchChannelInviteContent;
import com.bytedance.android.livesdk.link.model.ILinkerSwitchChannelReplyContent;
import com.bytedance.android.livesdk.link.model.IMultiChannelInfo;
import com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes39.dex */
public /* synthetic */ class RelinkBackendService$1$1 extends FunctionReferenceImpl implements Function1<InterfaceC1638720sdX, Unit> {
    public RelinkBackendService$1$1(Object obj) {
        super(1, obj, RelinkBackendService.class, "onMessage", "onMessage(Lcom/bytedance/live/kmp/message/KmpImMessage;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1638720sdX interfaceC1638720sdX) {
        invoke2(interfaceC1638720sdX);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(InterfaceC1638720sdX p0) {
        ILinkerReplyContent replyContent;
        String strLIZ;
        Intrinsics.checkNotNullParameter(p0, "p0");
        RelinkBackendService relinkBackendService = (RelinkBackendService) this.receiver;
        relinkBackendService.getClass();
        if (p0 instanceof ILinkerMessageBridge) {
            ILinkerMessage iLinkerMessage = (ILinkerMessage) ((ILinkerMessageBridge) p0).castTo(ILinkerMessage.class);
            switch ((int) iLinkerMessage.getType()) {
                case 60:
                    C20934516pI c20934516pILJJJJZ = C20901916k2.LJJJJZ();
                    if (c20934516pILJJJJZ != null) {
                        JSONObject jSONObject = new JSONObject();
                        ILinkerSwitchChannelInviteContent switchChannelInviteContent = iLinkerMessage.getSwitchChannelInviteContent();
                        if (switchChannelInviteContent != null) {
                            switchChannelInviteContent.getInviteContent();
                        }
                        IBattleLinkerInviteMessageExtra iBattleLinkerInviteMessageExtraLIZ = C20887516hi.LIZ(iLinkerMessage);
                        if (iBattleLinkerInviteMessageExtraLIZ != null) {
                            C20881316gi.LIZLLL(jSONObject, "match_type", String.valueOf(iBattleLinkerInviteMessageExtraLIZ.getMatchType()));
                            C20881316gi.LIZLLL(jSONObject, "invite_type", String.valueOf(iBattleLinkerInviteMessageExtraLIZ.getInviteType()));
                        }
                        C20900316jm.LJJJJI(c20934516pILJJJJZ).getClass();
                        C20939316q4.LJIIL(iLinkerMessage, jSONObject);
                        c20934516pILJJJJZ.LIZJ(jSONObject);
                        C20900316jm.LJJJJI(c20934516pILJJJJZ).LJJJJJ("receive_switch_channel_invite_msg", jSONObject, false);
                    }
                    C20950916rw c20950916rw = relinkBackendService.c;
                    ((InterfaceC1616790s4A) c20950916rw.d.LIZ(c20950916rw, C20950916rw.f4329m[1])).LIZ(iLinkerMessage);
                    break;
                case 61:
                    C20934516pI c20934516pILJJJJZ2 = C20901916k2.LJJJJZ();
                    if (c20934516pILJJJJZ2 != null) {
                        JSONObject jSONObject2 = new JSONObject();
                        ILinkerSwitchChannelReplyContent switchChannelReplyContent = iLinkerMessage.getSwitchChannelReplyContent();
                        if (switchChannelReplyContent != null && (replyContent = switchChannelReplyContent.getReplyContent()) != null) {
                            C20881316gi.LIZLLL(jSONObject2, "reply_status", String.valueOf(replyContent.getReplyStatus()));
                            String fromUid = replyContent.getFromUid();
                            String str = "";
                            if (fromUid == null) {
                                fromUid = "";
                            }
                            C20881316gi.LIZLLL(jSONObject2, "from_user", fromUid);
                            C20881316gi.LIZJ(jSONObject2, "from_room", replyContent.getFromRoomId());
                            C20881316gi.LIZLLL(jSONObject2, "match_type", String.valueOf(replyContent.getMatchType()));
                            String toUid = replyContent.getToUid();
                            if (toUid != null) {
                                str = toUid;
                            }
                            C20881316gi.LIZLLL(jSONObject2, "to_user", str);
                            IMultiChannelInfo multiChannelInfo = replyContent.getMultiChannelInfo();
                            if (multiChannelInfo != null) {
                                strLIZ = C263050ACm.LIZ(multiChannelInfo);
                            } else {
                                strLIZ = null;
                            }
                            C20881316gi.LIZLLL(jSONObject2, "multi_channel_info", strLIZ);
                            C20881316gi.LIZLLL(jSONObject2, "multi_channel_version", String.valueOf(replyContent.getVersion()));
                        }
                        C20900316jm.LJJJJI(c20934516pILJJJJZ2).getClass();
                        C20939316q4.LJIIL(iLinkerMessage, jSONObject2);
                        c20934516pILJJJJZ2.LIZJ(jSONObject2);
                        C20900316jm.LJJJJI(c20934516pILJJJJZ2).LJJJJJ("receive_switch_channel_reply_msg", jSONObject2, false);
                    }
                    C20950916rw c20950916rw2 = relinkBackendService.c;
                    ((InterfaceC1616790s4A) c20950916rw2.e.LIZ(c20950916rw2, C20950916rw.f4329m[2])).LIZ(iLinkerMessage);
                    break;
                case BaseNotice.CREATOR /* 62 */:
                    C20934516pI c20934516pILJJJJZ3 = C20901916k2.LJJJJZ();
                    if (c20934516pILJJJJZ3 != null) {
                        JSONObject jSONObject3 = new JSONObject();
                        C20900316jm.LJJJJI(c20934516pILJJJJZ3).getClass();
                        C20939316q4.LJIIL(iLinkerMessage, jSONObject3);
                        C20900316jm.LJJJJI(c20934516pILJJJJZ3).LJJJJJ("receive_switch_channel_cancel_msg", jSONObject3, false);
                    }
                    C20950916rw c20950916rw3 = relinkBackendService.c;
                    ((InterfaceC1616790s4A) c20950916rw3.f.LIZ(c20950916rw3, C20950916rw.f4329m[3])).LIZ(iLinkerMessage);
                    break;
            }
        }
    }
}
