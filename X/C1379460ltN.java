package X;

import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.sticker.CustomStickerList;
import com.ss.android.ugc.gamora.editor.sticker.panel.ui.MyStickerRecyclerViewContainer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ltN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1379460ltN implements InterfaceC1379410ltI {
    public final /* synthetic */ MyStickerRecyclerViewContainer LIZ;

    @Override // X.InterfaceC1379410ltI
    public final void onFail() {
        this.LIZ.getErrorView().setVisibility(0);
    }

    public C1379460ltN(MyStickerRecyclerViewContainer myStickerRecyclerViewContainer) {
        this.LIZ = myStickerRecyclerViewContainer;
    }

    @Override // X.InterfaceC1379410ltI
    public final void LIZ(CustomStickerList customStickerList) {
        if (customStickerList != null) {
            MyStickerRecyclerViewContainer myStickerRecyclerViewContainer = this.LIZ;
            if (myStickerRecyclerViewContainer.getRv().getAdapter() instanceof MyStickerRecyclerViewContainer.MyStickerRecyclerViewAdapter) {
                RecyclerView.Adapter adapter = myStickerRecyclerViewContainer.getRv().getAdapter();
                Intrinsics.checkNotNull(adapter, "null cannot be cast to non-null type com.ss.android.ugc.gamora.editor.sticker.panel.ui.MyStickerRecyclerViewContainer.MyStickerRecyclerViewAdapter");
                MyStickerRecyclerViewContainer.MyStickerRecyclerViewAdapter myStickerRecyclerViewAdapter = (MyStickerRecyclerViewContainer.MyStickerRecyclerViewAdapter) adapter;
                myStickerRecyclerViewAdapter.getClass();
                myStickerRecyclerViewAdapter.a = customStickerList.getStickerList();
                myStickerRecyclerViewAdapter.notifyDataSetChanged();
            }
        }
    }
}
