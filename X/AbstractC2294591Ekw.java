package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ekw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public abstract class AbstractC2294591Ekw<T> extends RecyclerView.ViewHolder implements InterfaceC2294611Eky {
    public void LLJILJIL() {
    }

    public void h2(T t2, List<Object> payloads) {
        Intrinsics.checkNotNullParameter(payloads, "payloads");
    }

    public abstract void onBind(T t2);

    public void onDetached() {
    }

    @Override // X.InterfaceC2294611Eky
    public int LJIIL() {
        return C047S.LIZ(8);
    }

    @Override // X.InterfaceC2294611Eky
    public int LJJZ() {
        return C047S.LIZ(8);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ViewHolder
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BaseViewHolder: ");
        sb.append(getItemViewType());
        sb.append(' ');
        sb.append(super.toString());
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC2294591Ekw(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
    }
}
