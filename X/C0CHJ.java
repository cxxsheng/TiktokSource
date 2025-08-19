package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;

/* renamed from: X.0CHJ, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0CHJ {
    public final boolean LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final Integer LIZLLL;
    public final Integer LJ;
    public final String LJFF;
    public final List<Long> LJI;
    public long LJII;
    public int LJIIIIZZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LinkMicGameState(isOpen=");
        sb.append(this.LIZ);
        sb.append(", gameId=");
        sb.append(this.LIZIZ);
        sb.append(", gameCategory=");
        sb.append(this.LIZJ);
        sb.append(", runningType=");
        sb.append(this.LIZLLL);
        sb.append(", publicStreamType=");
        sb.append(this.LJ);
        sb.append(", audienceToast=");
        sb.append(this.LJFF);
        sb.append(", kickOutUserIds=");
        sb.append(this.LJI);
        sb.append(", targetUiLayout=");
        sb.append(this.LJII);
        sb.append(", source=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0CHJ(boolean z, String str, String str2, Integer num, Integer num2, String str3, List<Long> list, long j, int i) {
        this.LIZ = z;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = num;
        this.LJ = num2;
        this.LJFF = str3;
        this.LJI = list;
        this.LJII = j;
        this.LJIIIIZZ = i;
    }
}
