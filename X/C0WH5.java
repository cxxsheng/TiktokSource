package X;

import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WH5, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WH5 {
    public final Context LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final C453150Hj4[] LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;
    public final Function1<String, Unit> LJI;

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C0WH5) {
                C0WH5 c0wh5 = (C0WH5) obj;
                if (!Intrinsics.areEqual(this.LIZ, c0wh5.LIZ) || !Intrinsics.areEqual(this.LIZIZ, c0wh5.LIZIZ) || !Intrinsics.areEqual(this.LIZJ, c0wh5.LIZJ) || !Intrinsics.areEqual(this.LIZLLL, c0wh5.LIZLLL) || this.LJ != c0wh5.LJ || this.LJFF != c0wh5.LJFF || !Intrinsics.areEqual(this.LJI, c0wh5.LJI)) {
                }
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int hashCode() {
        Context context = this.LIZ;
        int iHashCode = (context != null ? context.hashCode() : 0) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        C453150Hj4[] c453150Hj4Arr = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (c453150Hj4Arr != null ? Arrays.hashCode(c453150Hj4Arr) : 0)) * 31;
        boolean z = this.LJ;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        int i2 = (((iHashCode4 + i) * 31) + (this.LJFF ? 1 : 0)) * 31;
        Function1<String, Unit> function1 = this.LJI;
        return i2 + (function1 != null ? function1.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DialogConfig(context=");
        sb.append(this.LIZ);
        sb.append(", title=");
        sb.append(this.LIZIZ);
        sb.append(", description=");
        sb.append(this.LIZJ);
        sb.append(", buttons=");
        sb.append(Arrays.toString(this.LIZLLL));
        sb.append(", canceledOnTouchOutSide=");
        sb.append(this.LJ);
        sb.append(", disableBackBtn=");
        sb.append(this.LJFF);
        sb.append(", dismissCallback=");
        sb.append(this.LJI);
        sb.append(")");
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0WH5(Context context, String str, String str2, C453150Hj4[] c453150Hj4Arr, boolean z, boolean z2, Function1<? super String, Unit> function1) {
        this.LIZ = context;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = c453150Hj4Arr;
        this.LJ = z;
        this.LJFF = z2;
        this.LJI = function1;
    }
}
