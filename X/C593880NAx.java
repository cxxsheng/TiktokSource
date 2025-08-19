package X;

import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NAx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C593880NAx {
    public final Context LIZ;
    public final String LIZIZ;
    public final List<Object> LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;
    public final boolean LJI;
    public final int LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C593880NAx)) {
            return false;
        }
        C593880NAx c593880NAx = (C593880NAx) obj;
        return Intrinsics.areEqual(this.LIZ, c593880NAx.LIZ) && Intrinsics.areEqual(this.LIZIZ, c593880NAx.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c593880NAx.LIZJ) && this.LIZLLL == c593880NAx.LIZLLL && this.LJ == c593880NAx.LJ && this.LJFF == c593880NAx.LJFF && this.LJI == c593880NAx.LJI && this.LJII == c593880NAx.LJII;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        return ((((((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.LIZJ.hashCode()) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + (this.LJ ? 1231 : 1237)) * 31) + (this.LJFF ? 1231 : 1237)) * 31) + (this.LJI ? 1231 : 1237)) * 31) + this.LJII;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AnnieXPreCreateParams(context=");
        sb.append(this.LIZ);
        sb.append(", initData=");
        sb.append(this.LIZIZ);
        sb.append(", behaviors=");
        sb.append(this.LIZJ);
        sb.append(", enableJSRuntime=");
        sb.append(this.LIZLLL);
        sb.append(", enableLoopAsync=");
        sb.append(this.LJ);
        sb.append(", enableStrictMode=");
        sb.append(this.LJFF);
        sb.append(", enableSyncFlush=");
        sb.append(this.LJI);
        sb.append(", lynxThreadStrategy=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C593880NAx(Context context, String str, List<? extends Object> behaviors, boolean z, boolean z2, boolean z3, boolean z4, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(behaviors, "behaviors");
        this.LIZ = context;
        this.LIZIZ = str;
        this.LIZJ = behaviors;
        this.LIZLLL = z;
        this.LJ = z2;
        this.LJFF = z3;
        this.LJI = z4;
        this.LJII = i;
    }
}
