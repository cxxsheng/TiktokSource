package X;

import android.content.Context;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.seat.adapter.KtvRoomSeatListAdapter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Pmp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C659320Pmp extends RecyclerView.ViewHolder implements InterfaceC659280Pml<C664550PvG> {
    public final C663830Pu6<C664550PvG> a;

    @Override // X.InterfaceC659280Pml
    public final C663830Pu6<C664550PvG> LJJJJJL() {
        return this.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C659320Pmp(C663830Pu6<C664550PvG> layer) {
        ViewGroup.LayoutParams layoutParams;
        super(layer.LJJJJJL());
        Intrinsics.checkNotNullParameter(layer, "layer");
        this.a = layer;
        ViewGroup viewGroup = layer.c;
        if (viewGroup != null) {
            layoutParams = viewGroup.getLayoutParams();
        } else {
            layoutParams = null;
        }
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        int i = KtvRoomSeatListAdapter.f;
        int iLJJI = C1621630sBy.LJJI();
        int i2 = KtvRoomSeatListAdapter.f;
        if ((iLJJI - i2) - (KtvRoomSeatListAdapter.i * 5) > KtvRoomSeatListAdapter.g) {
            marginLayoutParams.width = ((C1621630sBy.LJJI() - i2) - KtvRoomSeatListAdapter.h) / 5;
        } else {
            int iLIZJ = C1621630sBy.LIZJ(52.0f);
            marginLayoutParams.width = iLIZJ;
            marginLayoutParams.height = iLIZJ;
        }
        Context context = layer.a.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        layer.LIZJ(context);
    }
}
