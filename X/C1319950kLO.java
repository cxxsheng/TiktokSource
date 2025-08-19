package X;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.discover.model.HotSearchItem;
import com.ss.android.ugc.aweme.hotspot.list.BaseHotSpotListDialog;
import com.ss.android.ugc.aweme.hotspot.list.HotSpotViewHolder;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kLO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1319950kLO extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final BaseHotSpotListDialog a;
    public List<? extends HotSearchItem> b;
    public final C1313890kBc c;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.b.size();
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0kBc] */
    public C1319950kLO(BaseHotSpotListDialog fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = fragment;
        this.b = CollectionsKt__CollectionsKt.emptyList();
        this.c = new InterfaceC945500abR() { // from class: X.0kBc
            @Override // X.InterfaceC945500abR
            public final void LIZ(HotSearchItem item, View view) {
                String word;
                Intrinsics.checkNotNullParameter(item, "item");
                Intrinsics.checkNotNullParameter(view, "view");
                if (item.getParentWord() != null) {
                    String word2 = item.getWord();
                    HotSearchItem parentWord = item.getParentWord();
                    if (parentWord != null) {
                        word = parentWord.getWord();
                    } else {
                        word = null;
                    }
                    if (TextUtils.equals(word2, word)) {
                        item = item.getParentWord();
                        Intrinsics.checkNotNull(item);
                    }
                }
                BaseHotSpotListDialog.switch$default(this.LIZ.a, item, null, 2, null);
            }
        };
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (!this.b.get(i).isOtherSpot() && this.b.get(i).getHotValue() >= 0) {
            return 0;
        }
        if (this.b.get(i).getHotValue() < 0) {
            return 1;
        }
        return 2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewholder, int i) {
        InterfaceC1320060kLZ interfaceC1320060kLZ;
        Intrinsics.checkNotNullParameter(viewholder, "viewholder");
        if ((viewholder instanceof InterfaceC1320060kLZ) && (interfaceC1320060kLZ = (InterfaceC1320060kLZ) viewholder) != null) {
            interfaceC1320060kLZ.LLLLIL(this.c);
        }
        ((InterfaceC1320060kLZ) viewholder).F0(i, this.b.get(i));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i != 0) {
            if (i != 1) {
                int i2 = C1320370kM4.k;
                return C1319990kLS.LIZ(this.a.getDialogContextType(), parent);
            }
            int i3 = C1320010kLU.a;
            return C1320000kLT.LIZ(parent);
        }
        int i4 = HotSpotViewHolder.r;
        return C1319980kLR.LIZ(this.a.getDialogContextType(), parent);
    }
}
