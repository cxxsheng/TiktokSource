package X;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dvB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1073060dvB {
    public final Aweme LIZ;
    public final FragmentActivity LIZIZ;
    public final String LIZJ;
    public final Integer LIZLLL;
    public final String LJ;
    public final int LJFF;
    public final Function1<C1051150dLq, Unit> LJI;

    public C1073060dvB() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1073060dvB)) {
            return false;
        }
        C1073060dvB c1073060dvB = (C1073060dvB) obj;
        return Intrinsics.areEqual(this.LIZ, c1073060dvB.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1073060dvB.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1073060dvB.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1073060dvB.LIZLLL) && Intrinsics.areEqual(this.LJ, c1073060dvB.LJ) && this.LJFF == c1073060dvB.LJFF && Intrinsics.areEqual(this.LJI, c1073060dvB.LJI);
    }

    public final int hashCode() {
        Aweme aweme = this.LIZ;
        int iHashCode = (aweme == null ? 0 : aweme.hashCode()) * 31;
        FragmentActivity fragmentActivity = this.LIZIZ;
        int iHashCode2 = (iHashCode + (fragmentActivity == null ? 0 : fragmentActivity.hashCode())) * 31;
        String str = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.LJ;
        int iHashCode5 = (((iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.LJFF) * 31;
        Function1<C1051150dLq, Unit> function1 = this.LJI;
        return iHashCode5 + (function1 != null ? function1.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UnReadMentionShowCommentListParam(aweme=");
        sb.append(this.LIZ);
        sb.append(", activity=");
        sb.append(this.LIZIZ);
        sb.append(", eventType=");
        sb.append(this.LIZJ);
        sb.append(", pageType=");
        sb.append(this.LIZLLL);
        sb.append(", firstCommentId=");
        sb.append(this.LJ);
        sb.append(", fromScene=");
        sb.append(this.LJFF);
        sb.append(", commentSuccessCallback=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1073060dvB(Aweme aweme, FragmentActivity fragmentActivity, String str, Integer num, String str2) {
        this.LIZ = aweme;
        this.LIZIZ = fragmentActivity;
        this.LIZJ = str;
        this.LIZLLL = num;
        this.LJ = str2;
        this.LJFF = 0;
        this.LJI = null;
    }
}
