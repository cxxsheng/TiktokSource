package X;

import android.util.SparseBooleanArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aE5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C931020aE5 implements InterfaceC931090aEC {
    public final InterfaceC931070aEA LIZ;
    public InterfaceC923340a1h LIZIZ;
    public final SparseBooleanArray LIZJ;
    public final SparseBooleanArray LIZLLL;
    public boolean LJ;

    public C931020aE5(C930980aE1 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ = callback;
        this.LIZJ = new SparseBooleanArray();
        this.LIZLLL = new SparseBooleanArray();
    }

    @Override // X.InterfaceC931090aEC
    public final void LIZIZ(RecyclerView parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (parent.getChildCount() > 0 && !this.LJ) {
            this.LIZ.LIZJ();
            this.LJ = true;
        }
    }

    @Override // X.InterfaceC931090aEC
    public final void LIZ(RecyclerView parent) {
        int childAdapterPosition;
        boolean z;
        Intrinsics.checkNotNullParameter(parent, "parent");
        int childCount = parent.getChildCount();
        if (childCount >= 0) {
            int i = 0;
            while (true) {
                View childAt = parent.getChildAt(i);
                if (childAt != null && (childAdapterPosition = parent.getChildAdapterPosition(childAt)) >= 0) {
                    InterfaceC923340a1h interfaceC923340a1h = this.LIZIZ;
                    if (interfaceC923340a1h != null && interfaceC923340a1h.LIZ(childAt, parent)) {
                        z = true;
                        if (!this.LIZJ.get(childAdapterPosition)) {
                            this.LIZJ.put(childAdapterPosition, true);
                            this.LIZ.LIZ(childAdapterPosition);
                        }
                    } else {
                        z = false;
                    }
                    if (this.LIZLLL.get(childAdapterPosition) != z) {
                        this.LIZLLL.put(childAdapterPosition, z);
                        this.LIZ.LIZIZ(childAdapterPosition, z);
                    }
                }
                if (i != childCount) {
                    i++;
                } else {
                    return;
                }
            }
        }
    }
}
