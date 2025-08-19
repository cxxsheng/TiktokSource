package X;

import android.view.ViewGroup;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Map;

/* renamed from: X.0BHe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public abstract class AbstractC289750BHe<T> extends C1ENT<T> {
    public final Map<Integer, C0B4K> r;
    public Object[] s;

    public AbstractC289750BHe(DiffUtil.ItemCallback<T> itemCallback, Map<Integer, C0B4K> map) {
        super(itemCallback);
        this.r = map;
    }

    @Override // X.C1ENT
    public final RecyclerView.ViewHolder LLLLLLLZIL(int i, ViewGroup viewGroup) {
        C0B4K c0b4k = this.r.get(Integer.valueOf(i));
        if (c0b4k == null) {
            return new C05BX(viewGroup);
        }
        return c0b4k.LIZ(viewGroup, this.s);
    }
}
