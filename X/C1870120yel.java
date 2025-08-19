package X;

import android.content.Context;
import com.bytedance.locallife.tempo2.engine.PreCreateViewMode;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yel, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1870120yel {
    public final Context LIZ;
    public final InterfaceC1870250yey LIZIZ;
    public final PreCreateViewMode LIZJ;
    public final Map<String, Integer> LIZLLL;
    public final C1869890yeO LJ;
    public final C1758870vlK LJFF;
    public final C1870150yeo LJI;
    public final C1870180yer LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1870120yel)) {
            return false;
        }
        C1870120yel c1870120yel = (C1870120yel) obj;
        return Intrinsics.areEqual(this.LIZ, c1870120yel.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1870120yel.LIZIZ) && this.LIZJ == c1870120yel.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1870120yel.LIZLLL) && Intrinsics.areEqual(this.LJ, c1870120yel.LJ) && Intrinsics.areEqual(this.LJFF, c1870120yel.LJFF) && Intrinsics.areEqual(this.LJI, c1870120yel.LJI) && Intrinsics.areEqual(this.LJII, c1870120yel.LJII);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        InterfaceC1870250yey interfaceC1870250yey = this.LIZIZ;
        int iHashCode2 = (((iHashCode + (interfaceC1870250yey == null ? 0 : interfaceC1870250yey.hashCode())) * 31) + this.LIZJ.hashCode()) * 31;
        Map<String, Integer> map = this.LIZLLL;
        return ((((((((iHashCode2 + (map != null ? map.hashCode() : 0)) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode()) * 31) + this.LJI.hashCode()) * 31) + this.LJII.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TempoEngineOptions(context=");
        sb.append(this.LIZ);
        sb.append(", tempoLazyInit=");
        sb.append(this.LIZIZ);
        sb.append(", preCreateViewMode=");
        sb.append(this.LIZJ);
        sb.append(", customPreCreateView=");
        sb.append(this.LIZLLL);
        sb.append(", preloadOptions=");
        sb.append(this.LJ);
        sb.append(", imageOptions=");
        sb.append(this.LJFF);
        sb.append(", viewTreeOptions=");
        sb.append(this.LJI);
        sb.append(", textOptions=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1870120yel(Context context, PreCreateViewMode preCreateViewMode, Map map, C1869890yeO preloadOptions, C1758870vlK imageOptions, C1870150yeo viewTreeOptions, C1870180yer textOptions) {
        C1870130yem c1870130yem = C1870130yem.LIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(preCreateViewMode, "preCreateViewMode");
        Intrinsics.checkNotNullParameter(preloadOptions, "preloadOptions");
        Intrinsics.checkNotNullParameter(imageOptions, "imageOptions");
        Intrinsics.checkNotNullParameter(viewTreeOptions, "viewTreeOptions");
        Intrinsics.checkNotNullParameter(textOptions, "textOptions");
        this.LIZ = context;
        this.LIZIZ = c1870130yem;
        this.LIZJ = preCreateViewMode;
        this.LIZLLL = map;
        this.LJ = preloadOptions;
        this.LJFF = imageOptions;
        this.LJI = viewTreeOptions;
        this.LJII = textOptions;
    }
}
