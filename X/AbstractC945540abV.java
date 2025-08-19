package X;

import android.text.TextUtils;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.discover.model.HotSearchItem;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0abV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public abstract class AbstractC945540abV extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final HotSearchItem a;
    public final CopyOnWriteArrayList<HotSearchItem> b;
    public final CopyOnWriteArrayList<HotSearchItem> c;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        if (this.c.size() == 0) {
            return this.b.size();
        }
        if (this.a.getExpandedRelatedWords()) {
            return this.b.size();
        }
        return this.b.size() + 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (i == this.b.size() && this.c.size() != 0 && !this.a.getExpandedRelatedWords()) {
            return 0;
        }
        return 1;
    }

    public AbstractC945540abV(HotSearchItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        this.a = item;
        CopyOnWriteArrayList<HotSearchItem> relatedWords = item.getRelatedWords();
        this.b = new CopyOnWriteArrayList<>();
        this.c = new CopyOnWriteArrayList<>();
        if (relatedWords != null) {
            if (item.getExpandedRelatedWords()) {
                this.b = relatedWords;
                return;
            }
            Iterator<HotSearchItem> it = relatedWords.iterator();
            int i = 0;
            int i2 = 0;
            while (true) {
                if (it.hasNext()) {
                    if (TextUtils.equals(it.next().getWord(), this.a.getWord())) {
                        break;
                    } else {
                        i2++;
                    }
                } else {
                    i2 = -1;
                    break;
                }
            }
            int i3 = 3;
            if (i2 < 3) {
                if (relatedWords.size() <= 3) {
                    this.b.addAll(relatedWords);
                    return;
                } else {
                    do {
                        this.b.add(relatedWords.get(i));
                        i++;
                    } while (i < 3);
                }
            } else {
                while (true) {
                    this.b.add(relatedWords.get(i));
                    if (i == i2) {
                        break;
                    } else {
                        i++;
                    }
                }
                i3 = i2 + 1;
                if (i3 == -1) {
                    return;
                }
            }
            int size = relatedWords.size();
            while (i3 < size) {
                this.c.add(relatedWords.get(i3));
                i3++;
            }
        }
    }
}
