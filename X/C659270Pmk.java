package X;

import androidx.recyclerview.widget.RecyclerView;

/* renamed from: X.0Pmk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C659270Pmk {
    public final RecyclerView LIZ;

    public C659270Pmk(RecyclerView recyclerView) {
        this.LIZ = recyclerView;
    }

    public final C659260Pmj LIZ(int i) {
        Object objFindViewHolderForAdapterPosition;
        C663830Pu6 c663830Pu6LJJJJJL;
        RecyclerView recyclerView = this.LIZ;
        if (recyclerView != null) {
            objFindViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(i);
        } else {
            objFindViewHolderForAdapterPosition = null;
        }
        if (!(objFindViewHolderForAdapterPosition instanceof InterfaceC659280Pml) || (c663830Pu6LJJJJJL = ((InterfaceC659280Pml) objFindViewHolderForAdapterPosition).LJJJJJL()) == null) {
            return null;
        }
        return c663830Pu6LJJJJJL.LJI();
    }
}
