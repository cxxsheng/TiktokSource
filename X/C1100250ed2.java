package X;

import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMember;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ed2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1100250ed2 {
    public static C1100260ed3 LIZ(IMProxyMember proxyMember, String str) {
        String conversationId;
        String conversationId2 = str;
        Intrinsics.checkNotNullParameter(proxyMember, "proxyMember");
        String strValueOf = String.valueOf(proxyMember.getUid());
        if (conversationId2 == null) {
            conversationId = proxyMember.getConversationId();
            conversationId2 = proxyMember.getConversationId();
        } else {
            conversationId = conversationId2;
        }
        return new C1100260ed3(proxyMember.getConversationType(), Integer.valueOf(proxyMember.getRoleId()), strValueOf, conversationId, conversationId2, proxyMember.getBizRole(), proxyMember.getAlias(), proxyMember.getGroupSymbol());
    }
}
