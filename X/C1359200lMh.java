package X;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.effectmanager.common.model.UrlModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.image.AVFrescoHelper;
import com.ss.android.ugc.tools.infosticker.view.internal.base.BaseInfoStickerListView;
import com.ss.android.ugc.tools.infosticker.view.internal.base.StickerItemViewKt;
import com.ss.android.ugc.tools.repository.api.CommonDataState;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.android.ugc.tools.view.widget.state.CommonUiState;
import com.ss.android.ugc.tools.view.widget.textimageview.EffectResourceStickerView;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lMh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1359200lMh extends BaseInfoStickerListView<Effect> implements InterfaceC1359340lMv {
    public final LifecycleOwner LJJIJ;
    public final int LJJIJIIJI;
    public final boolean LJJIJIIJIL;
    public boolean LJJIJIL;

    @Override // com.ss.android.ugc.tools.infosticker.view.internal.base.BaseInfoStickerListView
    public final LifecycleOwner LJIIIZ() {
        return this.LJJIJ;
    }

    @Override // com.ss.android.ugc.tools.infosticker.view.internal.base.BaseInfoStickerListView
    public final int LJIIJ() {
        return this.LJJIJIIJI;
    }

    @Override // com.ss.android.ugc.tools.infosticker.view.internal.base.BaseInfoStickerListView, X.InterfaceC1359640lNP
    public final void destroy() {
        super.destroy();
        this.LJJIJIL = false;
    }

    @Override // X.InterfaceC1359340lMv
    public final void LIZIZ() {
        if (!this.LJJIJIIJIL || this.LJJIJIL) {
            return;
        }
        this.LJJIJIL = true;
        LJIILIIL(this.LJJIJ);
    }

    @Override // com.ss.android.ugc.tools.infosticker.view.internal.base.BaseInfoStickerListView
    public final void LJIILJJIL() {
        super.LJIILJJIL();
        if (this.LJJIJIIJIL) {
            InterfaceC21119517e2<CommonUiState> interfaceC21119517e2 = this.LJIILIIL;
            if (interfaceC21119517e2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pageStateView");
                interfaceC21119517e2 = null;
            }
            interfaceC21119517e2.setState(CommonUiState.LOADING);
        }
    }

    @Override // com.ss.android.ugc.tools.infosticker.view.internal.base.BaseInfoStickerListView
    public final RecyclerView.ItemDecoration LJJII() {
        int iLJIIIZ = C706770RhA.LJIIIZ(this.LIZ);
        return new C1426505bQ(((iLJIIIZ / this.LJJIJIIJI) - UIUtils.dip2Px(this.LIZ, 57.0f)) / 2);
    }

    @Override // com.ss.android.ugc.tools.infosticker.view.internal.base.BaseInfoStickerListView
    public final RecyclerView.ViewHolder LJI(ViewGroup parent, int i, final Function3<? super Effect, ? super Integer, ? super CommonDataState, Unit> clickListener) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Pair<FrameLayout, EffectResourceStickerView> pairLIZIZ = StickerItemViewKt.LIZIZ(context);
        final FrameLayout first = pairLIZIZ.getFirst();
        final EffectResourceStickerView second = pairLIZIZ.getSecond();
        return new AbstractC1359430lN4<Effect>(first, second, clickListener) { // from class: X.0lN6
            @Override // X.AbstractC1359430lN4
            public final void LJJJI(Effect effect) {
                List<String> urlList;
                String str;
                Effect stickerData = effect;
                Intrinsics.checkNotNullParameter(stickerData, "stickerData");
                UrlModel iconUrl = stickerData.getIconUrl();
                if (iconUrl != null && (urlList = iconUrl.getUrlList()) != null && (str = (String) CollectionsKt___CollectionsKt.getOrNull(urlList, 0)) != null) {
                    AVFrescoHelper.bindImage(this.a.getImageView(), str);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(first, second, clickListener);
                Intrinsics.checkNotNullParameter(first, "itemView");
                Intrinsics.checkNotNullParameter(second, "view");
                Intrinsics.checkNotNullParameter(clickListener, "clickListener");
            }
        };
    }

    @Override // com.ss.android.ugc.tools.infosticker.view.internal.base.BaseInfoStickerListView
    public final void LJ(RecyclerView.ViewHolder holder, int i, Effect sticker, CommonDataState state, Integer num) {
        AbstractC1359430lN4 abstractC1359430lN4;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        Intrinsics.checkNotNullParameter(state, "state");
        if ((holder instanceof C1359450lN6) && (abstractC1359430lN4 = (AbstractC1359430lN4) holder) != null) {
            abstractC1359430lN4.h2(sticker, i, state, num);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1359200lMh(Context context, LifecycleOwner lifecycle, C1354180lEb c1354180lEb, C1354220lEf c1354220lEf, ViewGroup viewGroup) {
        super(context, lifecycle, c1354180lEb, c1354220lEf, viewGroup, 5, false, true, false, false, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        this.LJJIJ = lifecycle;
        this.LJJIJIIJI = 5;
        this.LJJIJIIJIL = false;
    }
}
