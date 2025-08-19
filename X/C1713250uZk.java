package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.inputtips.idletips.smartassistant.model.ws.SuggestMsg;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uZk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1713250uZk {
    public final List<SuggestMsg> LIZ;
    public final Long LIZIZ;
    public final String LIZJ;
    public final boolean LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1713250uZk)) {
            return false;
        }
        C1713250uZk c1713250uZk = (C1713250uZk) obj;
        return Intrinsics.areEqual(this.LIZ, c1713250uZk.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1713250uZk.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1713250uZk.LIZJ) && this.LIZLLL == c1713250uZk.LIZLLL;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        Long l = this.LIZIZ;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        String str = this.LIZJ;
        return ((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31) + (this.LIZLLL ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SmartAssistantSuggestMsgUpdateEvent(suggestMsgList=");
        sb.append(this.LIZ);
        sb.append(", recommendId=");
        sb.append(this.LIZIZ);
        sb.append(", toUserId=");
        sb.append(this.LIZJ);
        sb.append(", isRealTime=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1713250uZk(List<SuggestMsg> suggestMsgList, Long l, String str, boolean z) {
        Intrinsics.checkNotNullParameter(suggestMsgList, "suggestMsgList");
        this.LIZ = suggestMsgList;
        this.LIZIZ = l;
        this.LIZJ = str;
        this.LIZLLL = z;
    }
}
