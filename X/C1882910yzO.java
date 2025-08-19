package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__IndentKt;

/* renamed from: X.0yzO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1882910yzO {
    public final String LIZ;
    public final long LIZIZ;
    public final long LIZJ;
    public final long LIZLLL;
    public final long LJ;
    public final long LJFF;
    public final long LJI;
    public final long LJII;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("\n            componentName: ");
        sb.append(this.LIZ);
        sb.append("\n            initDuration: ");
        sb.append(this.LIZIZ);
        sb.append("\n            createDuration: ");
        sb.append(this.LIZJ);
        sb.append("\n            startDuration: ");
        sb.append(this.LIZLLL);
        sb.append("\n            resumeDuration: ");
        sb.append(this.LJ);
        sb.append("\n            pauseDuration: ");
        sb.append(this.LJFF);
        sb.append("\n            stopDuration: ");
        sb.append(this.LJI);
        sb.append("\n            destroyDuration: ");
        sb.append(this.LJII);
        sb.append("\n        ");
        return StringsKt__IndentKt.trimIndent(StringBuilderCache.release(sb));
    }

    public C1882910yzO(String componentName, long j, long j2, long j3, long j4, long j5, long j6, long j7) {
        Intrinsics.checkNotNullParameter(componentName, "componentName");
        this.LIZ = componentName;
        this.LIZIZ = j;
        this.LIZJ = j2;
        this.LIZLLL = j3;
        this.LJ = j4;
        this.LJFF = j5;
        this.LJI = j6;
        this.LJII = j7;
    }
}
