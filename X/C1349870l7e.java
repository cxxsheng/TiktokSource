package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0l7e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1349870l7e implements InterfaceC1349940l7l {
    @Override // X.InterfaceC1349940l7l
    public final boolean LIZ(View itemView, RecyclerView parent, int i) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(parent, "parent");
        int height = parent.getHeight();
        if (itemView.getTop() >= 0 && itemView.getBottom() <= height) {
            return true;
        }
        return false;
    }
}
