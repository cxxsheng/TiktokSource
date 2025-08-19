package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14v0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20460314v0 {
    public static final C20460314v0 LJIIIIZZ;
    public final int LIZ;
    public final String LIZIZ;
    public final long LIZJ;
    public final String LIZLLL;
    public String LJ;
    public String LJFF;
    public String LJI;
    public String LJII;

    static {
        new C20461214v9();
        LJIIIIZZ = new C20460314v0(-1, -1L, "empty", "");
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GeneralNoticeStorageModel(groupId=");
        sb.append(this.LIZ);
        sb.append(", nid='");
        sb.append(this.LIZIZ);
        sb.append("', noticeCreateTime=");
        sb.append(this.LIZJ);
        sb.append(", showContent='");
        sb.append(this.LIZLLL);
        sb.append("', name=");
        sb.append(this.LJ);
        sb.append(", icon=");
        sb.append(this.LJFF);
        sb.append(", highlight=");
        sb.append(this.LJI);
        sb.append(", schema=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C20460314v0(int i, long j, String nid, String showContent) {
        Intrinsics.checkNotNullParameter(nid, "nid");
        Intrinsics.checkNotNullParameter(showContent, "showContent");
        this.LIZ = i;
        this.LIZIZ = nid;
        this.LIZJ = j;
        this.LIZLLL = showContent;
    }
}
