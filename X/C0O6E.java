package X;

import android.util.SparseArray;
import android.view.View;
import com.ss.android.ugc.aweme.widget.flowlayout.FlowLayout;
import java.util.HashSet;
import java.util.List;

/* renamed from: X.0O6E, reason: invalid class name */
/* loaded from: classes7.dex */
public abstract class C0O6E<T> {
    public final List<T> LIZ;
    public C0O6I LIZJ;
    public final SparseArray<C616060NzF> LIZIZ = new SparseArray<>();
    public final HashSet<Integer> LIZLLL = new HashSet<>();

    public abstract View LIZ(FlowLayout flowLayout, int i, T t2);

    public C0O6E(List<T> list) {
        this.LIZ = list;
    }
}
