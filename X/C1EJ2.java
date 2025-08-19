package X;

import androidx.core.util.Pools;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: X.1EJ2, reason: invalid class name */
/* loaded from: classes46.dex */
public class C1EJ2 {
    public static final Pools.SimplePool LIZLLL = new Pools.SimplePool(20);
    public int LIZ;
    public RecyclerView.ItemAnimator.ItemHolderInfo LIZIZ;
    public RecyclerView.ItemAnimator.ItemHolderInfo LIZJ;

    public static C1EJ2 LIZ() {
        C1EJ2 c1ej2 = (C1EJ2) LIZLLL.acquire();
        if (c1ej2 == null) {
            return new C1EJ2();
        }
        return c1ej2;
    }
}
