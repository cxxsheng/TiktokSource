package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.model.GroupNoticeContent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MkB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C581240MkB {
    public final String LIZ;
    public final String LIZIZ;
    public final GroupNoticeContent LIZJ;
    public final int LIZLLL;
    public final String LJ;
    public final int LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C581240MkB)) {
            return false;
        }
        C581240MkB c581240MkB = (C581240MkB) obj;
        return Intrinsics.areEqual(this.LIZ, c581240MkB.LIZ) && Intrinsics.areEqual(this.LIZIZ, c581240MkB.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c581240MkB.LIZJ) && this.LIZLLL == c581240MkB.LIZLLL && Intrinsics.areEqual(this.LJ, c581240MkB.LJ) && this.LJFF == c581240MkB.LJFF;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL) * 31;
        String str2 = this.LJ;
        return ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.LJFF;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GroupNoticeData(noticeText=");
        sb.append(this.LIZ);
        sb.append(", keyword=");
        sb.append(this.LIZIZ);
        sb.append(", content=");
        sb.append(this.LIZJ);
        sb.append(", type=");
        sb.append(this.LIZLLL);
        sb.append(", conversationId=");
        sb.append(this.LJ);
        sb.append(", textColor=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C581240MkB(String noticeText, String str, GroupNoticeContent content, int i, String str2, int i2) {
        Intrinsics.checkNotNullParameter(noticeText, "noticeText");
        Intrinsics.checkNotNullParameter(content, "content");
        this.LIZ = noticeText;
        this.LIZIZ = str;
        this.LIZJ = content;
        this.LIZLLL = i;
        this.LJ = str2;
        this.LJFF = i2;
    }
}
