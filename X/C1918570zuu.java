package X;

import com.ss.android.ugc.aweme.shortvideo.exclude.Friend;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zuu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1918570zuu implements Comparable<C1918570zuu> {
    public final Friend a;

    public C1918570zuu(Friend friend) {
        Intrinsics.checkNotNullParameter(friend, "friend");
        this.a = friend;
    }

    @Override // java.lang.Comparable
    public final int compareTo(C1918570zuu c1918570zuu) {
        C1918570zuu other = c1918570zuu;
        Intrinsics.checkNotNullParameter(other, "other");
        if (this.a.getUnReadVideoCount() == 0 || other.a.getUnReadVideoCount() != 0) {
            if (this.a.getUnReadVideoCount() == 0 && other.a.getUnReadVideoCount() != 0) {
                return 1;
            }
            if (this.a.getUnReadVideoCount() != 0 && other.a.getUnReadVideoCount() != 0) {
                if (this.a.getUnReadLastTime().longValue() > other.a.getUnReadLastTime().longValue()) {
                    return -1;
                }
                return 1;
            }
            if (this.a.getFinalName() != null && other.a.getFinalName() != null) {
                String sortLetters = this.a.getSortLetters();
                if (sortLetters == null) {
                    return 1;
                }
                String sortLetters2 = other.a.getSortLetters();
                if (sortLetters2 == null) {
                    sortLetters2 = "";
                }
                return sortLetters.compareTo(sortLetters2);
            }
            if (this.a.getFinalName() == null) {
                return 1;
            }
        }
        return -1;
    }
}
