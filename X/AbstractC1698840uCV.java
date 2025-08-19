package X;

import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uCV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public abstract class AbstractC1698840uCV extends BaseAdapter<Aweme> implements InterfaceC1698850uCW {
    public InterfaceC1697870uAw x;

    @Override // X.InterfaceC1698850uCW
    public final void LLJILJIL(C1701980uHZ preload) {
        Intrinsics.checkNotNullParameter(preload, "preload");
        this.x = preload;
    }

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        InterfaceC1697870uAw interfaceC1697870uAw = this.x;
        if (interfaceC1697870uAw != null) {
            interfaceC1697870uAw.LIZ(holder);
        }
    }

    public final Aweme LLLLZIL(int i) {
        List<T> list = this.mItems;
        if (list == 0 || i < 0 || i >= list.size()) {
            return null;
        }
        return (Aweme) this.mItems.get(i);
    }
}
