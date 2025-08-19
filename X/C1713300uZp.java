package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.inputtips.idletips.smartassistant.model.ws.RecommendQuickReply;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.inputtips.idletips.smartassistant.model.ws.SuggestMsg;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uZp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1713300uZp {
    public final List<SuggestMsg> LIZ;
    public final Long LIZIZ;
    public final String LIZJ;
    public final List<RecommendQuickReply> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1713300uZp)) {
            return false;
        }
        C1713300uZp c1713300uZp = (C1713300uZp) obj;
        return Intrinsics.areEqual(this.LIZ, c1713300uZp.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1713300uZp.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1713300uZp.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1713300uZp.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        Long l = this.LIZIZ;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        String str = this.LIZJ;
        return ((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31) + this.LIZLLL.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SmartAssistantCombinedUpdateEvent(suggestMsgList=");
        sb.append(this.LIZ);
        sb.append(", recommendId=");
        sb.append(this.LIZIZ);
        sb.append(", toUserId=");
        sb.append(this.LIZJ);
        sb.append(", quickReplyList=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1713300uZp(Long l, String str, List suggestMsgList, List quickReplyList) {
        Intrinsics.checkNotNullParameter(suggestMsgList, "suggestMsgList");
        Intrinsics.checkNotNullParameter(quickReplyList, "quickReplyList");
        this.LIZ = suggestMsgList;
        this.LIZIZ = l;
        this.LIZJ = str;
        this.LIZLLL = quickReplyList;
    }
}
