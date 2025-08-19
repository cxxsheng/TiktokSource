package X;

import com.bytedance.im.core.model.Attachment;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.proto.MessageStatus;
import com.bytedance.im.core.proto.ReferenceInfo;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyAttachment;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessage;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessageStatus;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyRefMsgInfo;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14ry, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20441514ry implements IMProxyMessage {
    public final Message LIZ;

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessage
    public final long getConversationShortId() {
        return this.LIZ.getConversationShortId();
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessage
    public final int getConversationType() {
        return this.LIZ.getConversationType();
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessage
    public final long getCreateAt() {
        return this.LIZ.getCreatedAt();
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessage
    public final long getIndex() {
        return this.LIZ.getIndex();
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessage
    public final long getIndexV2() {
        return this.LIZ.getIndexInConversationV2();
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessage
    public final long getMsgId() {
        return this.LIZ.getMsgId();
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessage
    public final int getMsgStatus() {
        return this.LIZ.getMsgStatus();
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessage
    public final int getMsgType() {
        return this.LIZ.getMsgType();
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessage
    public final long getOrderIndex() {
        return this.LIZ.getOrderIndex();
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessage
    public final long getSender() {
        return this.LIZ.getSender();
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessage
    public final long getSubConversationShortId() {
        return this.LIZ.getSubConversationShortId();
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessage
    public final int getSvrStatus() {
        return this.LIZ.getSvrStatus();
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessage
    public final boolean isSelf() {
        return this.LIZ.isSelf();
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessage
    public final String getContent() {
        String content = this.LIZ.getContent();
        if (content == null) {
            return "";
        }
        return content;
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessage
    public final String getConversationId() {
        String conversationId = this.LIZ.getConversationId();
        Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
        return conversationId;
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessage
    public final Map<String, String> getExt() {
        Map<String, String> ext = this.LIZ.getExt();
        Intrinsics.checkNotNullExpressionValue(ext, "getExt(...)");
        return ext;
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessage
    public final Map<String, String> getLocalExt() {
        Map<String, String> localExt = this.LIZ.getLocalExt();
        Intrinsics.checkNotNullExpressionValue(localExt, "getLocalExt(...)");
        return localExt;
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessage
    public final String getUUID() {
        String uuid = this.LIZ.getUuid();
        Intrinsics.checkNotNullExpressionValue(uuid, "getUuid(...)");
        return uuid;
    }

    public final String toString() {
        String string = this.LIZ.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessage
    public final IMProxyMessage clone() {
        Message messageM589clone = this.LIZ.m589clone();
        Intrinsics.checkNotNullExpressionValue(messageM589clone, "clone(...)");
        return new C20441514ry(messageM589clone);
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessage
    public final List<IMProxyAttachment> getAttachmentList() {
        List<Attachment> attachments = this.LIZ.getAttachments();
        Intrinsics.checkNotNullExpressionValue(attachments, "getAttachments(...)");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(attachments, 10));
        for (Attachment attachment : attachments) {
            Intrinsics.checkNotNull(attachment);
            arrayList.add(new C20449414tF(attachment));
        }
        return arrayList;
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessage
    public final IMProxyRefMsgInfo getRefMsgInfo() {
        IMProxyMessageStatus iMProxyMessageStatus;
        long jLongValue;
        ReferenceInfo referenceInfo = this.LIZ.getReferenceInfo();
        if (referenceInfo == null) {
            return null;
        }
        IMProxyRefMsgInfo iMProxyRefMsgInfo = new IMProxyRefMsgInfo();
        iMProxyRefMsgInfo.setHint(referenceInfo.hint);
        Long referenced_message_id = referenceInfo.referenced_message_id;
        Intrinsics.checkNotNullExpressionValue(referenced_message_id, "referenced_message_id");
        iMProxyRefMsgInfo.setReferencedMessageId(referenced_message_id.longValue());
        MessageStatus referenced_message_status = referenceInfo.referenced_message_status;
        Intrinsics.checkNotNullExpressionValue(referenced_message_status, "referenced_message_status");
        int i = C20441614rz.LIZIZ[referenced_message_status.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i == 5) {
                            iMProxyMessageStatus = IMProxyMessageStatus.RECALLED;
                        } else {
                            throw new NoWhenBranchMatchedException();
                        }
                    } else {
                        iMProxyMessageStatus = IMProxyMessageStatus.DELETED;
                    }
                } else {
                    iMProxyMessageStatus = IMProxyMessageStatus.INVISIBLE;
                }
            } else {
                iMProxyMessageStatus = IMProxyMessageStatus.NOT_EXIST;
            }
        } else {
            iMProxyMessageStatus = IMProxyMessageStatus.AVAILABLE;
        }
        iMProxyRefMsgInfo.setReferencedMessageStatus(iMProxyMessageStatus);
        Long ref_message_type = referenceInfo.ref_message_type;
        Intrinsics.checkNotNullExpressionValue(ref_message_type, "ref_message_type");
        iMProxyRefMsgInfo.setReferencedMessageType(ref_message_type.longValue());
        Long l = referenceInfo.root_message_id;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        iMProxyRefMsgInfo.setRootMessageId(jLongValue);
        return iMProxyRefMsgInfo;
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessage
    public final void setConversationId(String str) {
        this.LIZ.setConversationId(str);
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessage
    public final void setConversationType(int i) {
        this.LIZ.setConversationType(i);
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessage
    public final void setCreatedAt(long j) {
        this.LIZ.setCreatedAt(j);
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessage
    public final void setIndex(long j) {
        this.LIZ.setIndex(j);
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessage
    public final void setMsgId(long j) {
        this.LIZ.setMsgId(j);
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessage
    public final void setMsgStatus(int i) {
        this.LIZ.setMsgStatus(i);
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessage
    public final void setMsgType(int i) {
        this.LIZ.setMsgType(i);
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessage
    public final void setSender(long j) {
        this.LIZ.setSender(j);
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessage
    public final void setSubConversationShortId(long j) {
        this.LIZ.setSubConversationShortId(j);
    }

    public C20441514ry(Message message) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.LIZ = message;
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessage
    public final void putExt(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        this.LIZ.putExt(map);
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessage
    public final void setContent(String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        this.LIZ.setContent(content);
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessage
    public final void setExt(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        this.LIZ.setExt(map);
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessage
    public final void setUUID(String uuid) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        this.LIZ.setUuid(uuid);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C20441514ry) {
            return Intrinsics.areEqual(this.LIZ, ((C20441514ry) obj).LIZ);
        }
        return false;
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessage
    public final void setAttachmentList(List<? extends IMProxyAttachment> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        Message message = this.LIZ;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        for (IMProxyAttachment iMProxyAttachment : list) {
            Intrinsics.checkNotNull(iMProxyAttachment, "null cannot be cast to non-null type com.ss.android.ecom.pigeon.imcloudproxy.impl.multi.internal.IMProxyAttachmentImpl");
            arrayList.add(((C20449414tF) iMProxyAttachment).LIZ);
        }
        message.setAttachments(arrayList);
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessage
    public final void LIZ(IMProxyRefMsgInfo iMProxyRefMsgInfo) {
        MessageStatus messageStatus;
        if (iMProxyRefMsgInfo == null) {
            this.LIZ.setRefMsg(null);
            return;
        }
        ReferenceInfo.Builder builder = new ReferenceInfo.Builder();
        builder.root_message_id(Long.valueOf(iMProxyRefMsgInfo.LIZ()));
        builder.ref_message_type(Long.valueOf(iMProxyRefMsgInfo.getReferencedMessageType()));
        int i = C20441614rz.LIZ[iMProxyRefMsgInfo.getReferencedMessageStatus().ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i == 5) {
                            messageStatus = MessageStatus.RECALLED;
                        } else {
                            throw new NoWhenBranchMatchedException();
                        }
                    } else {
                        messageStatus = MessageStatus.DELETED;
                    }
                } else {
                    messageStatus = MessageStatus.INVISIBLE;
                }
            } else {
                messageStatus = MessageStatus.NOT_EXIST;
            }
        } else {
            messageStatus = MessageStatus.AVAILABLE;
        }
        builder.referenced_message_status(messageStatus);
        builder.referenced_message_id(Long.valueOf(iMProxyRefMsgInfo.getReferencedMessageId()));
        builder.hint(iMProxyRefMsgInfo.getHint());
        this.LIZ.setRefMsg(builder.build());
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessage
    public final void addExt(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.LIZ.addExt(key, value);
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessage
    public final void addLocalExt(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.LIZ.addLocalExt(key, value);
    }
}
