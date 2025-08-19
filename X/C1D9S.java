package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1D9S, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1D9S {
    public static final /* synthetic */ int LJIIJ = 0;
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public int LJFF;
    public boolean LJI;
    public String LJII;
    public long LJIIIIZZ;
    public Integer LJIIIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoRecordAweme(aid=");
        sb.append(this.LIZ);
        sb.append(", enterFrom=");
        sb.append(this.LIZIZ);
        sb.append(", isStory=");
        sb.append(this.LIZJ);
        sb.append(", isCloseFriendsMoment=");
        sb.append(this.LIZLLL);
        sb.append(", isMask=");
        sb.append(this.LJ);
        sb.append(", cacheType=");
        sb.append(this.LJFF);
        sb.append(", isFriends=");
        sb.append(this.LJI);
        sb.append(", autherUid=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2 = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        if (str != null) {
            iHashCode = str.hashCode();
        } else {
            iHashCode = 0;
        }
        return iHashCode2 + iHashCode;
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(C1D9S.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.familiar.repetition.data.model.VideoRecordAweme");
        C1D9S c1d9s = (C1D9S) obj;
        if (Intrinsics.areEqual(this.LIZ, c1d9s.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1d9s.LIZIZ)) {
            return true;
        }
        return false;
    }

    public C1D9S(String aid, String str, String isStory, boolean z, boolean z2, int i) {
        String str2;
        z = (i & 8) != 0 ? false : z;
        z2 = (i & 16) != 0 ? false : z2;
        if ((i & 128) != 0) {
            str2 = "";
        } else {
            str2 = null;
        }
        Intrinsics.checkNotNullParameter(aid, "aid");
        Intrinsics.checkNotNullParameter(isStory, "isStory");
        this.LIZ = aid;
        this.LIZIZ = str;
        this.LIZJ = isStory;
        this.LIZLLL = z;
        this.LJ = z2;
        this.LJFF = 0;
        this.LJI = false;
        this.LJII = str2;
        this.LJIIIIZZ = System.currentTimeMillis();
    }
}
