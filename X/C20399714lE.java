package X;

import com.bytedance.im.core.db.model.ConversationSubInfo;
import com.bytedance.im.core.model.Member;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversationSubInfo;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMember;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14lE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20399714lE implements IMProxyConversationSubInfo {
    public final ConversationSubInfo LIZ;

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversationSubInfo
    public final String getBizStatus() {
        return this.LIZ.getBizStatus();
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversationSubInfo
    public final int getConversationType() {
        return this.LIZ.getConversationType();
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversationSubInfo
    public final long getShortId() {
        return this.LIZ.getShortId();
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversationSubInfo
    public final int getStatus() {
        return this.LIZ.getStatus();
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversationSubInfo
    public final Map<String, String> getExtra() {
        Map<String, String> extra = this.LIZ.getExtra();
        Intrinsics.checkNotNullExpressionValue(extra, "getExtra(...)");
        return extra;
    }

    public final String toString() {
        String string = this.LIZ.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyConversationSubInfo
    public final List<IMProxyMember> getMemberList() {
        List<Member> memberList = this.LIZ.getMemberList();
        if (memberList != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(memberList, 10));
            for (Member member : memberList) {
                Intrinsics.checkNotNull(member);
                arrayList.add(new C20407114mQ(member));
            }
            return arrayList;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public C20399714lE(ConversationSubInfo subInfo) {
        Intrinsics.checkNotNullParameter(subInfo, "subInfo");
        this.LIZ = subInfo;
    }
}
