package X;

import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Qp6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C686210Qp6 {
    public final int LIZ;
    public final View LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public C686210Qp6 LJ;
    public Object LJFF;
    public Object LJI;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BottomTabIndexChangeEvent{fromTag=");
        sb.append(this.LJFF);
        sb.append(", toTag=");
        sb.append(this.LJI);
        sb.append(", isInitial:");
        sb.append(this.LIZJ);
        sb.append(", isComplex:");
        sb.append(this.LIZLLL);
        sb.append(", upstream:");
        sb.append(this.LJ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C686210Qp6(Object obj, Object tag, int i, View view) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.LIZ = i;
        this.LIZIZ = view;
        this.LJFF = obj;
        this.LJI = tag;
    }
}
