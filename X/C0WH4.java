package X;

import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WH4, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WH4 {
    public final Context LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final int LJ;
    public final C463070Hz4[] LJFF;
    public final boolean LJI;
    public final boolean LJII;
    public final Function1<String, Unit> LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0WH4)) {
            return false;
        }
        C0WH4 c0wh4 = (C0WH4) obj;
        return Intrinsics.areEqual(this.LIZ, c0wh4.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0wh4.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0wh4.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0wh4.LIZLLL) && this.LJ == c0wh4.LJ && Intrinsics.areEqual(this.LJFF, c0wh4.LJFF) && this.LJI == c0wh4.LJI && this.LJII == c0wh4.LJII && Intrinsics.areEqual(this.LJIIIIZZ, c0wh4.LJIIIIZZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int hashCode() {
        int iHashCode = ((((((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ) * 31) + Arrays.hashCode(this.LJFF)) * 31;
        boolean z = this.LJI;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        int i2 = (((iHashCode + i) * 31) + (this.LJII ? 1 : 0)) * 31;
        Function1<String, Unit> function1 = this.LJIIIIZZ;
        return i2 + (function1 == null ? 0 : function1.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DialogConfig(context=");
        sb.append(this.LIZ);
        sb.append(", title=");
        sb.append(this.LIZIZ);
        sb.append(", description=");
        sb.append(this.LIZJ);
        sb.append(", description_h2=");
        sb.append(this.LIZLLL);
        sb.append(", image=");
        sb.append(this.LJ);
        sb.append(", buttons=");
        sb.append(Arrays.toString(this.LJFF));
        sb.append(", canceledOnTouchOutSide=");
        sb.append(this.LJI);
        sb.append(", disableBackBtn=");
        sb.append(this.LJII);
        sb.append(", dismissCallback=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0WH4(Context context, String title, String description, String description_h2, int i, C463070Hz4[] buttons, boolean z, boolean z2, Function1<? super String, Unit> function1) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(description_h2, "description_h2");
        Intrinsics.checkNotNullParameter(buttons, "buttons");
        this.LIZ = context;
        this.LIZIZ = title;
        this.LIZJ = description;
        this.LIZLLL = description_h2;
        this.LJ = i;
        this.LJFF = buttons;
        this.LJI = z;
        this.LJII = z2;
        this.LJIIIIZZ = function1;
    }
}
