package com.bytedance.android.live.base.model.message;

import X.InterfaceC21248217yn;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface ILinkChannelMessage extends FlexModel<ILinkChannelMessage>, IBaseLiveMessage {
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    @Override // com.bytedance.android.live.base.model.message.IBaseLiveMessage
    /* synthetic */ boolean currUserIsAnchor();

    IChannelLinkerApplyContent getApplyContent();

    @Override // com.bytedance.android.live.base.model.message.IBaseLiveMessage
    /* synthetic */ ICommonMessageData getBaseMessage();

    IChannelLinkerCloseContent getCloseContent();

    IChannelLinkerCreateContent getCreateContent();

    IChannelLinkerEnterContent getEnterContent();

    IChannelLinkerInviteContent getInviteContent();

    IChannelLinkerKickOutContent getKickOutContent();

    IChannelLinkerLeaveContent getLeaveContent();

    IChannelLinkerLinkedListChangeContent getLinkedListChangeContent();

    long getLinkerId();

    long getMessageType();

    IChannelLinkerPermitContent getPermitContent();

    @Override // com.bytedance.android.live.base.model.message.IBaseLiveMessage
    /* synthetic */ byte[] getRawPayload();

    @Override // com.bytedance.android.live.base.model.message.IBaseLiveMessage
    /* synthetic */ long getReceiveTime();

    IChannelLinkerReplyContent getReplyContent();

    long getScene();

    IChannelLinkerSilenceContent getSilenceContent();

    /* synthetic */ void setBaseMessage(ICommonMessageData iCommonMessageData);

    @Override // com.bytedance.android.live.base.model.message.IBaseLiveMessage
    /* synthetic */ boolean supportDisplayText();

    /* loaded from: classes27.dex */
    public enum LinkChannelMessageType {
        TYPE_LINKER_CHANNEL_UNKNOWN(0),
        TYPE_LINKER_CHANNEL_CREATE(1),
        TYPE_LINKER_CHANNEL_CLOSE(2),
        TYPE_LINKER_CHANNEL_INVITE(3),
        TYPE_LINKER_CHANNEL_REPLY(4),
        TYPE_LINKER_CHANNEL_PERMIT(5),
        TPYE_LINKER_CHANNEL_ENTER(6),
        TPYE_LINKER_CHANNEL_LEAVE(7),
        TPYE_LINKER_CHANNEL_KICK_OUT(8),
        TYPE_LINKER_CHANNEL_LINKER_LINKED_LIST_CHANGE(9),
        TYPE_LINKER_CHANNEL_SILENCE_STATUS(10),
        TYPE_LINKER_CHANNEL_APPLY(11);

        public final int value;

        public final int getValue() {
            return this.value;
        }

        LinkChannelMessageType(int i) {
            this.value = i;
        }
    }
}
