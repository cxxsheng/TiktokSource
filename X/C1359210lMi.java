package X;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.tools.infosticker.view.internal.base.BaseInfoStickerListView;
import com.ss.android.ugc.tools.infosticker.view.internal.base.StickerItemViewKt;
import com.ss.android.ugc.tools.repository.api.CommonDataState;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.android.ugc.tools.view.widget.state.CommonUiState;
import com.ss.android.ugc.tools.view.widget.textimageview.EffectResourceStickerView;
import com.ss.ugc.effectplatform.model.net.InfoStickerEffect;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lMi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public class C1359210lMi extends BaseInfoStickerListView<InfoStickerEffect> implements InterfaceC1359340lMv {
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
    public void destroy() {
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
    public RecyclerView.ItemDecoration LJJII() {
        int iLJIIIZ = C706770RhA.LJIIIZ(this.LIZ);
        return new C1426505bQ(((iLJIIIZ / this.LJJIJIIJI) - UIUtils.dip2Px(this.LIZ, 57.0f)) / 2);
    }

    @Override // com.ss.android.ugc.tools.infosticker.view.internal.base.BaseInfoStickerListView
    public RecyclerView.ViewHolder LJI(ViewGroup parent, int i, Function3<? super InfoStickerEffect, ? super Integer, ? super CommonDataState, Unit> clickListener) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Pair<FrameLayout, EffectResourceStickerView> pairLIZIZ = StickerItemViewKt.LIZIZ(context);
        return new C1360300lOT(pairLIZIZ.getFirst(), pairLIZIZ.getSecond(), clickListener);
    }

    @Override // com.ss.android.ugc.tools.infosticker.view.internal.base.BaseInfoStickerListView
    /* renamed from: LJJIIZI, reason: merged with bridge method [inline-methods] */
    public void LJ(RecyclerView.ViewHolder holder, int i, InfoStickerEffect sticker, CommonDataState state, Integer num) {
        AbstractC1359430lN4 abstractC1359430lN4;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        Intrinsics.checkNotNullParameter(state, "state");
        if ((holder instanceof C1360300lOT) && (abstractC1359430lN4 = (AbstractC1359430lN4) holder) != null) {
            abstractC1359430lN4.h2(sticker, i, state, num);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1359210lMi(Context context, LifecycleOwner lifecycle, InterfaceC1354430lF0 interfaceC1354430lF0, InterfaceC1359130lMa interfaceC1359130lMa, int i, boolean z, boolean z2, boolean z3, boolean z4, Function1 function1) {
        super(context, lifecycle, interfaceC1354430lF0, interfaceC1359130lMa, null, i, z, z2, z3, function1);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        this.LJJIJ = lifecycle;
        this.LJJIJIIJI = i;
        this.LJJIJIIJIL = z4;
    }
}
