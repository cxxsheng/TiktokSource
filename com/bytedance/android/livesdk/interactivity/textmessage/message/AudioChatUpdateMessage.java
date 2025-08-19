package com.bytedance.android.livesdk.interactivity.textmessage.message;

import X.AbstractC1576840r1j;
import X.C21248617yr;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.base.model.message.IAudioChatMessage;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdkapi.message.IPublicAreaCommon;
import com.bytedance.android.livesdkapi.message.MessageIdentity;

/* loaded from: classes27.dex */
public class AudioChatUpdateMessage extends AbstractC1576840r1j implements IAudioChatMessage {
    public long audioDuration;
    public String audioPath;
    public String audioUrl;
    public String content;
    public boolean isResend;
    public MessageIdentity messageIdentity;
    public transient String msgId;
    public IPublicAreaCommon publicAreaCommon;
    public int readStatus;
    public IText rtfContent;
    public int sendStatus;
    public int updateField;
    public String updatePath;
    public IBaseUser userInfo;

    @Override // com.bytedance.android.live.base.model.message.IAudioChatMessage, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IAudioChatMessage>> R castTo(Class<R> cls) {
        return null;
    }

    @Override // com.bytedance.android.live.base.model.message.IAudioChatMessage, com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public <R extends InterfaceC21248217yn<IAudioChatMessage>> R castToOrNull(Class<R> cls) {
        return null;
    }

    @Override // com.bytedance.android.live.base.model.message.IBaseLiveMessage
    public byte[] getRawPayload() {
        return null;
    }

    @Override // com.bytedance.android.live.base.model.message.IPublicScreenMessage
    public IBaseUser getUserInMessage() {
        return null;
    }

    @Override // com.bytedance.android.live.base.model.message.IAudioChatMessage
    public void isAnchorAsrResult(boolean z) {
    }

    @Override // com.bytedance.android.live.base.model.message.IAudioChatMessage
    public boolean isAnchorAsrResult() {
        return false;
    }

    @Override // com.bytedance.android.live.base.model.message.IAudioChatMessage
    public long getAudioDuration() {
        return this.audioDuration;
    }

    @Override // com.bytedance.android.live.base.model.message.IAudioChatMessage
    public String getAudioPath() {
        return this.audioPath;
    }

    @Override // com.bytedance.android.live.base.model.message.IAudioChatMessage
    public String getAudioUrl() {
        return this.audioUrl;
    }

    @Override // com.bytedance.android.live.base.model.message.IAudioChatMessage
    public String getChatContent() {
        return this.content;
    }

    @Override // com.bytedance.android.live.base.model.message.IAudioChatMessage
    public String getContent() {
        return this.content;
    }

    @Override // com.bytedance.android.live.base.model.message.IBaseInteractivityMessage
    public MessageIdentity getMessageIdentity() {
        return this.messageIdentity;
    }

    @Override // com.bytedance.android.live.base.model.message.IAudioChatMessage
    public String getMsgId() {
        return this.msgId;
    }

    @Override // com.bytedance.android.live.base.model.message.IAudioChatMessage
    public int getReadStatus() {
        return this.readStatus;
    }

    @Override // com.bytedance.android.live.base.model.message.IAudioChatMessage
    public IText getRtfContent() {
        return this.rtfContent;
    }

    @Override // com.bytedance.android.live.base.model.message.IAudioChatMessage
    public int getSendStatus() {
        return this.sendStatus;
    }

    @Override // com.bytedance.android.live.base.model.message.IAudioChatMessage
    public IBaseUser getUserInfo() {
        return this.userInfo;
    }

    public AudioChatUpdateMessage() {
        setMessageMethod("WebcastAudioChatMessage");
    }

    @Override // com.bytedance.android.live.base.model.message.IPublicScreenMessage
    public IPublicAreaCommon getOrInitPublicAreaCommon() {
        if (this.publicAreaCommon == null) {
            this.publicAreaCommon = (IPublicAreaCommon) C21248617yr.LIZLLL(IPublicAreaCommon.class);
        }
        return this.publicAreaCommon;
    }

    @Override // com.bytedance.android.live.base.model.message.IAudioChatMessage
    public void setAudioDuration(long j) {
        this.audioDuration = j;
    }

    @Override // com.bytedance.android.live.base.model.message.IAudioChatMessage
    public void setAudioPath(String str) {
        this.audioPath = str;
    }

    @Override // com.bytedance.android.live.base.model.message.IAudioChatMessage
    public void setAudioUrl(String str) {
        this.audioUrl = str;
    }

    @Override // com.bytedance.android.live.base.model.message.IAudioChatMessage
    public void setContent(String str) {
        this.content = str;
    }

    @Override // com.bytedance.android.live.base.model.message.IBaseInteractivityMessage
    public void setMessageIdentity(MessageIdentity messageIdentity) {
        this.messageIdentity = messageIdentity;
    }

    @Override // com.bytedance.android.live.base.model.message.IAudioChatMessage
    public void setMsgId(String str) {
        this.msgId = str;
    }

    @Override // com.bytedance.android.live.base.model.message.IAudioChatMessage
    public void setReadStatus(int i) {
        this.readStatus = i;
    }

    @Override // com.bytedance.android.live.base.model.message.IAudioChatMessage
    public void setRtfContent(IText iText) {
        this.rtfContent = iText;
    }

    @Override // com.bytedance.android.live.base.model.message.IAudioChatMessage
    public void setSendStatus(int i) {
        this.sendStatus = i;
    }

    @Override // com.bytedance.android.live.base.model.message.IAudioChatMessage
    public void setUserInfo(IBaseUser iBaseUser) {
        this.userInfo = iBaseUser;
    }
}
