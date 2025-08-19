package X;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.Space;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.utility.UIUtils;

/* renamed from: X.0XMe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C851610XMe<DATA> extends AbstractC851600XMd<DATA, C851630XMg> {
    public static final int LIZIZ = AbstractC851600XMd.LIZ.incrementAndGet();

    @Override // X.AbstractC851600XMd
    public final Object LIZ() {
        return Object.class;
    }

    @Override // X.AbstractC851600XMd
    public final int LIZIZ() {
        return LIZIZ;
    }

    @Override // X.AbstractC851600XMd
    public final void LIZJ(Object obj, RecyclerView.ViewHolder viewHolder) {
        UIUtils.setViewVisibility(viewHolder.itemView, 8);
    }

    @Override // X.AbstractC851600XMd
    public final RecyclerView.ViewHolder LIZLLL(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        final Space space = new Space(layoutInflater.getContext());
        return new RecyclerView.ViewHolder(space) { // from class: X.0XMg
        };
    }
}
