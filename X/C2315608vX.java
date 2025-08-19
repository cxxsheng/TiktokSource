package X;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.ChapterInfo;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08vX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2315608vX {
    public final FragmentActivity LIZ;
    public final Aweme LIZIZ;
    public final List<ChapterInfo> LIZJ;
    public final InterfaceC21590319Us LIZLLL;
    public final boolean LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2315608vX)) {
            return false;
        }
        C2315608vX c2315608vX = (C2315608vX) obj;
        return Intrinsics.areEqual(this.LIZ, c2315608vX.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2315608vX.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2315608vX.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2315608vX.LIZLLL) && this.LJ == c2315608vX.LJ;
    }

    public final int hashCode() {
        FragmentActivity fragmentActivity = this.LIZ;
        int iHashCode = (fragmentActivity == null ? 0 : fragmentActivity.hashCode()) * 31;
        Aweme aweme = this.LIZIZ;
        int iHashCode2 = (iHashCode + (aweme == null ? 0 : aweme.hashCode())) * 31;
        List<ChapterInfo> list = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        InterfaceC21590319Us interfaceC21590319Us = this.LIZLLL;
        return ((iHashCode3 + (interfaceC21590319Us != null ? interfaceC21590319Us.hashCode() : 0)) * 31) + (this.LJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NavigateParams(context=");
        sb.append(this.LIZ);
        sb.append(", aweme=");
        sb.append(this.LIZIZ);
        sb.append(", chapterList=");
        sb.append(this.LIZJ);
        sb.append(", callback=");
        sb.append(this.LIZLLL);
        sb.append(", isLandscape=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C2315608vX(FragmentActivity fragmentActivity, Aweme aweme, List<? extends ChapterInfo> list, InterfaceC21590319Us interfaceC21590319Us, boolean z) {
        this.LIZ = fragmentActivity;
        this.LIZIZ = aweme;
        this.LIZJ = list;
        this.LIZLLL = interfaceC21590319Us;
        this.LJ = z;
    }
}
