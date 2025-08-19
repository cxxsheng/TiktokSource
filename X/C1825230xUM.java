package X;

import com.ss.android.ugc.aweme.sticker.view.internal.pager.adapter.BaseStickerViewHolder;
import com.ss.android.ugc.aweme.sticker.view.internal.pager.adapter.StickerAdapter;
import com.ss.android.ugc.aweme.sticker.view.internal.pager.adapter.StickerAdapterManager;
import com.ss.android.ugc.aweme.tools.live.sticker.model.LiveFavoriteCategoryEffectModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.AFLambdaS394S0000000_36;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xUM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1825230xUM extends StickerAdapter<Effect> {
    public final InterfaceC700130RRo g;
    public final InterfaceC708930Rke h;
    public final C1827240xXb i;
    public LiveFavoriteCategoryEffectModel j;

    @Override // com.ss.android.ugc.aweme.sticker.view.internal.pager.adapter.StickerAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.d.size();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.ss.android.ugc.effectmanager.effect.model.Effect, java.lang.Object] */
    @Override // com.ss.android.ugc.aweme.sticker.view.internal.pager.adapter.StickerAdapter
    public final Effect getItem(int i) {
        return this.d.get(i);
    }

    @Override // com.ss.android.ugc.aweme.sticker.view.internal.pager.adapter.StickerAdapter
    public final void LLLLIL(BaseStickerViewHolder<Effect> holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        BaseStickerViewHolder.enableItemTouchScale$default(holder, this.i.LJIILL, 0.0f, 2, null);
    }

    @Override // com.ss.android.ugc.aweme.sticker.view.internal.pager.adapter.StickerAdapter
    public final boolean LLLLL(int i) {
        LiveFavoriteCategoryEffectModel liveFavoriteCategoryEffectModel = this.j;
        if (liveFavoriteCategoryEffectModel != null && liveFavoriteCategoryEffectModel.isEmptyFavoriteEffect$tools_creative_live_release(i)) {
            return true;
        }
        LiveFavoriteCategoryEffectModel liveFavoriteCategoryEffectModel2 = this.j;
        if (liveFavoriteCategoryEffectModel2 != null && liveFavoriteCategoryEffectModel2.isDividerEffect$tools_creative_live_release(i)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.sticker.view.internal.pager.adapter.StickerAdapter
    public final void LLLLLL(StickerAdapterManager registry) {
        Intrinsics.checkNotNullParameter(registry, "registry");
        registry.LIZ(new ALambdaS920S0100000_36(this, 562), AFLambdaS371S0000000_16.get$arr$(482));
        registry.LIZ(new ALambdaS920S0100000_36(this, 563), AFLambdaS371S0000000_16.get$arr$(483));
        registry.LIZ(new ALambdaS920S0100000_36(this, 564), new ALambdaS920S0100000_36(this, 565));
        registry.LIZ(AFLambdaS394S0000000_36.get$arr$(150), new ALambdaS920S0100000_36(this, 566));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1825230xUM(InterfaceC700130RRo stickerDataManager, InterfaceC708930Rke tagHandler, InterfaceC707860Riv listViewModel, C1827240xXb stickerViewHolderConfigure) {
        super(listViewModel, null);
        Intrinsics.checkNotNullParameter(stickerDataManager, "stickerDataManager");
        Intrinsics.checkNotNullParameter(tagHandler, "tagHandler");
        Intrinsics.checkNotNullParameter(listViewModel, "listViewModel");
        Intrinsics.checkNotNullParameter(stickerViewHolderConfigure, "stickerViewHolderConfigure");
        this.g = stickerDataManager;
        this.h = tagHandler;
        this.i = stickerViewHolderConfigure;
    }
}
