package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.model.HalfFastReplyInfo;
import com.ss.android.ugc.aweme.rips.State;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ufr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1717040ufr implements State {
    public final boolean a;
    public final HalfFastReplyInfo b;
    public final boolean c;
    public final boolean d;
    public final String e;
    public final String f;

    public C1717040ufr() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1717040ufr)) {
            return false;
        }
        C1717040ufr c1717040ufr = (C1717040ufr) obj;
        return this.a == c1717040ufr.a && Intrinsics.areEqual(this.b, c1717040ufr.b) && this.c == c1717040ufr.c && this.d == c1717040ufr.d && Intrinsics.areEqual(this.e, c1717040ufr.e) && Intrinsics.areEqual(this.f, c1717040ufr.f);
    }

    public final int hashCode() {
        int i = (this.a ? 1231 : 1237) * 31;
        HalfFastReplyInfo halfFastReplyInfo = this.b;
        int iHashCode = (((((i + (halfFastReplyInfo == null ? 0 : halfFastReplyInfo.hashCode())) * 31) + (this.c ? 1231 : 1237)) * 31) + (this.d ? 1231 : 1237)) * 31;
        String str = this.e;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("QuickReplyState(haveQuickReply=");
        sb.append(this.a);
        sb.append(", quickReplyInfo=");
        sb.append(this.b);
        sb.append(", stayWithVoiceInput=");
        sb.append(this.c);
        sb.append(", showKeyboard=");
        sb.append(this.d);
        sb.append(", mentionNickName=");
        sb.append(this.e);
        sb.append(", mentionUid=");
        sb.append(this.f);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C1717040ufr(int i) {
        this(false, null, false, false, null, null);
    }

    public C1717040ufr(boolean z, HalfFastReplyInfo halfFastReplyInfo, boolean z2, boolean z3, String str, String str2) {
        this.a = z;
        this.b = halfFastReplyInfo;
        this.c = z2;
        this.d = z3;
        this.e = str;
        this.f = str2;
    }
}
