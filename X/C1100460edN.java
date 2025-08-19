package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ecom.pigeon.base.api.IOperationCallback;
import com.ss.android.ecom.pigeon.base.api.conversation.IMParticipant;
import com.ss.android.ecom.pigeon.conv.dto.HintContentModel;
import com.ss.android.ecom.pigeon.conv.model.IConversationBCModel;
import com.ss.android.ecom.pigeon.conv.model.impl.PigeonUnreadCountModel;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversation;
import com.ss.android.ecom.pigeon.message.datasource.IMessageDataSource;
import com.ss.android.ecom.pigeon.message.model.IMessageBCModel;
import com.ss.android.ecom.pigeon.message.model.IMessageModel;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0edN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1100460edN implements IConversationBCModel {
    @Override // com.ss.android.ecom.pigeon.conv.model.IConversationModel
    public final IMessageDataSource<?, ?> createMessageDataSource() {
        throw null;
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.IConversationModel
    public final void deleteConversation(IOperationCallback<? super String> iOperationCallback) {
        throw null;
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.IConversationModel
    public final String getBizConversationId() {
        throw null;
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.IConversationModel
    public final String getBizExtValue(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        throw null;
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.IConversationBCModel
    public final String getBizStatus() {
        throw null;
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.IConversationBCModel
    public final IMParticipant getBuyer() {
        throw null;
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.IConversationModel
    public final String getConGroupId() {
        throw null;
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.IConversationModel
    public final StringBuilder getConversationDebugInfo() {
        throw null;
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.IConversationModel
    public final String getConversationIdIMCloud() {
        throw null;
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.IConversationModel
    public final long getConversationShortId() {
        throw null;
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.IConversationModel
    public final Map<String, String> getCopyOfBizExtMap() {
        throw null;
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.IConversationModel
    public final Map<String, String> getCopyOfOriginExt() {
        throw null;
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.IConversationModel
    public final String getDraftText() {
        throw null;
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.IConversationModel
    public final long getDraftTime() {
        throw null;
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.IConversationModel
    public final boolean getHasMore() {
        throw null;
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.IConversationModel
    public final int getInboxType() {
        throw null;
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.IConversationBCModel
    public final IMParticipant getLastServer() {
        throw null;
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.IConversationModel
    public final Map<String, String> getLocalExtMap() {
        throw null;
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.IConversationModel
    public final String getOriginExtValue(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        throw null;
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.IConversationModel
    public final List<IMParticipant> getOtherParticipants() {
        throw null;
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.IConversationModel
    public final String getPigeonBizType() {
        throw null;
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.IConversationBCModel
    public final String getPigeonShopId() {
        throw null;
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.IConversationBCModel
    public final String getPigeonUserId() {
        throw null;
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.IConversationModel
    public final long getReadIndex() {
        throw null;
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.IConversationModel
    public final long getStickOnTopTimestamp() {
        throw null;
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.IConversationBCModel
    public final String getTalkId() {
        throw null;
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.IConversationModel
    public final long getUnreadCount() {
        throw null;
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.IConversationModel
    public final PigeonUnreadCountModel getUnreadCountBeanWithType(int i) {
        throw null;
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.IConversationModel
    public final long getUpdateTime() {
        throw null;
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.IConversationModel
    public final Map<Integer, HintContentModel> hintContentMap() {
        throw null;
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.IConversationBCModel
    public final boolean isCurrentConversation() {
        throw null;
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.IConversationModel
    public final boolean isMessageRead(IMessageModel imMessage) {
        Intrinsics.checkNotNullParameter(imMessage, "imMessage");
        throw null;
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.IConversationModel
    public final boolean isMuted() {
        throw null;
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.IConversationModel
    public final boolean isStickOnTop() {
        throw null;
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.IConversationModel
    public final void markConversationRead(IMessageModel iMessageModel) {
        throw null;
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.IConversationBCModel
    public final void queryReadIndex(boolean z) {
        throw null;
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.IConversationModel
    public final void reloadWithModel(IMProxyConversation proxyConv) {
        Intrinsics.checkNotNullParameter(proxyConv, "proxyConv");
        throw null;
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.IConversationModel
    public final void saveDraft(String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        throw null;
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.IConversationModel
    public final void saveLocalExt(Map<String, String> localExt) {
        Intrinsics.checkNotNullParameter(localExt, "localExt");
        throw null;
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.IConversationModel
    public final void setLocalExtValue(String key, String str) {
        Intrinsics.checkNotNullParameter(key, "key");
        throw null;
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.IConversationModel
    public final void setMute(boolean z, IOperationCallback<? super String> iOperationCallback) {
        throw null;
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.IConversationModel
    public final void setStickOnTop(boolean z, IOperationCallback<? super String> iOperationCallback) {
        throw null;
    }

    @Override // com.ss.android.ecom.pigeon.conv.model.IConversationBCModel
    public final IMessageBCModel getLastMessage() {
        throw null;
    }

    public final int hashCode() {
        throw null;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PigeonConversation(");
        sb.append((Object) null);
        sb.append(")}");
        return StringBuilderCache.release(sb);
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(C1100460edN.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ecom.pigeon.forb.conv.PigeonConversation");
        throw null;
    }
}
