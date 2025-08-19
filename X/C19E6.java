package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19E6, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19E6 {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final int LJ;
    public final Integer LJFF;
    public final String LJI;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("missionId : ");
        sb.append(this.LIZ);
        sb.append(", requirementId: ");
        sb.append(this.LIZIZ);
        sb.append(", authorId: ");
        sb.append(this.LIZJ);
        sb.append(" itemId: ");
        sb.append(this.LIZLLL);
        sb.append(" itemSource: ");
        sb.append(this.LJ);
        return StringBuilderCache.release(sb);
    }

    public C19E6(int i, String missionId, String str, String authorId, String itemId, String str2, Integer num) {
        Intrinsics.checkNotNullParameter(missionId, "missionId");
        Intrinsics.checkNotNullParameter(authorId, "authorId");
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        this.LIZ = missionId;
        this.LIZIZ = str;
        this.LIZJ = authorId;
        this.LIZLLL = itemId;
        this.LJ = i;
        this.LJFF = num;
        this.LJI = str2;
    }
}
