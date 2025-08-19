package X;

import android.text.Editable;
import android.widget.EditText;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.ui.SearchStickerListAdapter;
import com.ss.android.ugc.aweme.tools.infini.sticker.panel.feature.ui.StickerPanelScene;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lup, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1380360lup implements Function0<Unit>, InterfaceC1380260luf {
    public final /* synthetic */ StickerPanelScene a;

    @Override // kotlin.jvm.functions.Function0
    public final /* bridge */ /* synthetic */ Unit invoke() {
        LIZJ();
        return Unit.INSTANCE;
    }

    public final void LIZJ() {
        int itemCount;
        Editable text;
        Function2<Integer, String, Unit> function2 = this.a.getUiActions().LJII;
        SearchStickerListAdapter searchStickerListAdapter = this.a.q;
        if (searchStickerListAdapter != null) {
            itemCount = searchStickerListAdapter.getItemCount();
        } else {
            itemCount = 0;
        }
        Integer numValueOf = Integer.valueOf(itemCount);
        EditText editTextLLJLIL = this.a.LLJLIL();
        if (editTextLLJLIL != null) {
            text = editTextLLJLIL.getText();
        } else {
            text = null;
        }
        function2.invoke(numValueOf, String.valueOf(text));
    }

    public C1380360lup(StickerPanelScene stickerPanelScene) {
        this.a = stickerPanelScene;
    }

    @Override // X.InterfaceC1380260luf
    public final void LIZIZ(int i, RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
    }

    @Override // X.InterfaceC1380260luf
    public final void LIZ(RecyclerView.ViewHolder holder, int i) {
        int spanCount;
        int itemCount;
        GridLayoutManager gridLayoutManager;
        Intrinsics.checkNotNullParameter(holder, "holder");
        RecyclerView recyclerViewLLJLLIL = this.a.LLJLLIL();
        if (recyclerViewLLJLLIL == null) {
            return;
        }
        int childCount = recyclerViewLLJLLIL.getChildCount();
        RecyclerView.LayoutManager layoutManager = recyclerViewLLJLLIL.getLayoutManager();
        if ((layoutManager instanceof GridLayoutManager) && (gridLayoutManager = (GridLayoutManager) layoutManager) != null) {
            spanCount = gridLayoutManager.getSpanCount();
        } else {
            spanCount = 4;
        }
        int i2 = i + childCount + spanCount;
        RecyclerView.Adapter adapter = recyclerViewLLJLLIL.getAdapter();
        if (adapter != null) {
            itemCount = adapter.getItemCount();
        } else {
            itemCount = UserPublishActiveness.INVALID_VALUE;
        }
        if (i2 >= itemCount) {
            LIZJ();
        }
    }
}
