package X;

import com.bytedance.im.core.model.Member;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMember;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14mQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20407114mQ implements IMProxyMember {
    public final Member LIZ;

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMember
    public final int getConversationType() {
        return this.LIZ.getConversationType();
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMember
    public final int getRoleId() {
        return this.LIZ.getRole();
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMember
    public final long getUid() {
        return this.LIZ.getUid();
    }

    public final String toString() {
        return this.LIZ.toString();
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMember
    public final String getAlias() {
        String alias = this.LIZ.getAlias();
        if (alias == null) {
            return "";
        }
        return alias;
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMember
    public final String getBizRole() {
        String bizRole = this.LIZ.getBizRole();
        if (bizRole == null) {
            return "";
        }
        return bizRole;
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMember
    public final String getConversationId() {
        String conversationId = this.LIZ.getConversationId();
        if (conversationId == null) {
            return "";
        }
        return conversationId;
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMember
    public final String getGroupSymbol() {
        String groupSymbol = this.LIZ.getGroupSymbol();
        if (groupSymbol == null) {
            return "";
        }
        return groupSymbol;
    }

    public C20407114mQ(Member member) {
        Intrinsics.checkNotNullParameter(member, "member");
        this.LIZ = member;
    }
}
