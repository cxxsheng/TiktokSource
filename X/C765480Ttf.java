package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ttf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C765480Ttf {
    public final int LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final Integer LJI;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("anchorType=");
        sb.append(this.LIZ);
        sb.append(", anchorId=");
        sb.append(this.LIZIZ);
        sb.append(", fromScene=");
        sb.append(this.LIZJ);
        sb.append(", bizData=");
        sb.append(this.LIZLLL);
        sb.append(", openPlatformKey=");
        sb.append(this.LJ);
        sb.append(", uploadOrigin=");
        sb.append(this.LJFF);
        sb.append(", commerceIntention=");
        sb.append(this.LJI);
        return StringBuilderCache.release(sb);
    }

    public C765480Ttf(int i, String str, String fromScene, String bizData, String str2, String str3, Integer num) {
        Intrinsics.checkNotNullParameter(fromScene, "fromScene");
        Intrinsics.checkNotNullParameter(bizData, "bizData");
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = fromScene;
        this.LIZLLL = bizData;
        this.LJ = str2;
        this.LJFF = str3;
        this.LJI = num;
    }
}
