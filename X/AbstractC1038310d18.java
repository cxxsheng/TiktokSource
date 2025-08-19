package X;

import X.InterfaceC961310b0w;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.base.ElementComponentType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d18, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public abstract class AbstractC1038310d18<S extends InterfaceC961310b0w> extends AbstractC1040350d4Q<S> {
    public View LJJ(View itemView, RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(holder, "holder");
        return null;
    }

    public abstract ElementComponentType LJJI();

    @Override // X.AbstractC1040350d4Q
    public final S LJIJJ(Object obj, Object obj2) {
        return LJIJI(obj);
    }

    @Override // X.AbstractC1040350d4Q
    public final void LJIILJJIL(View itemView, RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.LJIILJJIL(itemView, holder);
    }
}
