package X;

import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yNV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public abstract class AbstractC1859420yNV {
    public final Context LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;

    public Set<C1753490vce> LIZ() {
        return null;
    }

    public abstract void LIZIZ(int i, Function1<? super CharSequence, Unit> function1);

    public void LIZLLL() {
    }

    public abstract int LJ();

    public boolean LJII() {
        return true;
    }

    public boolean LIZJ() {
        return this.LIZIZ;
    }

    public void LJFF() {
        LJI(false);
        this.LIZJ = false;
        this.LIZLLL = false;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("(mDownwardList=");
        sb.append(LIZ());
        sb.append(", mBeenGet=");
        sb.append(LIZJ());
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public void LJI(boolean z) {
        this.LIZIZ = z;
    }

    public AbstractC1859420yNV(Context mContext) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        this.LIZ = mContext;
    }
}
