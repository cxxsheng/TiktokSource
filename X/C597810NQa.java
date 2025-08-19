package X;

import android.graphics.Rect;
import android.view.ViewGroup;
import com.bytedance.android.ec.store.product.holder.LayoutTypes;
import com.bytedance.android.ec.store.utils.playable.PlayAbleType;
import com.bytedance.android.shopping.store.hybridproduct.module.ECShopSlcCommonCardModule;
import com.bytedance.android.shopping.store.viewmodel.ECStoreViewModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0NQa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C597810NQa extends C0NOI implements C0NN9 {
    public static final C0NQY x = new Object() { // from class: X.0NQY
    };
    public final QUIManager r;
    public final ViewGroup s;

    /* renamed from: t, reason: collision with root package name */
    public final ECStoreViewModel f1841t;
    public final LayoutTypes u;
    public final C597870NQg v;
    public final C0NNH w;

    @Override // X.C0NN9
    public final void LJJIJ() {
        this.w.LJJIJ();
    }

    @Override // X.C0NN9
    public final List<C0NN9> LJJJJIZL(Rect visibleArea) {
        Intrinsics.checkNotNullParameter(visibleArea, "visibleArea");
        return this.w.LJJJJIZL(visibleArea);
    }

    @Override // X.C0NN9
    public final void LJJJLL() {
        this.w.LJJJLL();
    }

    @Override // X.C0NN9
    public final Rect LJJLIIIIJ() {
        this.w.getClass();
        return null;
    }

    @Override // X.C0NN9
    public final void LJJLIIIJILLIZJL() {
        this.w.LJJLIIIJILLIZJL();
    }

    @Override // X.C0NN9
    public final void U1(C0NN8 c0nn8) {
        this.w.U1(c0nn8);
    }

    @Override // X.C0NN9
    public final boolean isPlaying() {
        return this.w.isPlaying();
    }

    @Override // X.C0NN9
    public final PlayAbleType LJLJJLL() {
        this.w.getClass();
        return PlayAbleType.OTHER;
    }

    @Override // X.C0NN9
    public final C0NNF LJLL() {
        return this.w.b;
    }

    @Override // X.C0NN9
    public final void LIZLLL() {
        C0NNH c0nnh = this.w;
        c0nnh.getClass();
        C0NNA.LJ(c0nnh);
    }

    @Override // X.C0NN9
    public final void LJJIFFI() {
        C0NNH c0nnh = this.w;
        c0nnh.getClass();
        C0NNA.LIZ(c0nnh);
    }

    @Override // X.C0NN9
    public final void LJJIJIIJIL() {
        C0NNH c0nnh = this.w;
        c0nnh.getClass();
        C0NNA.LIZJ(c0nnh);
    }

    @Override // X.C0NN9
    public final void LJJLIIIJ() {
        C0NNH c0nnh = this.w;
        c0nnh.getClass();
        C0NNA.LIZIZ(c0nnh);
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder, com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public final void onRelease() throws JSONException {
        super.onRelease();
        this.r.unbind(ECShopSlcCommonCardModule.class);
    }

    @Override // com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder, com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
    public final void onUnbind() throws JSONException {
        super.onUnbind();
        this.r.unbind(ECShopSlcCommonCardModule.class);
    }

    @Override // X.C0NN9
    public final void pausePlay() {
        C0NNH c0nnh = this.w;
        c0nnh.getClass();
        C0NNA.LIZLLL(c0nnh);
    }

    @Override // X.C0NN9
    public final void stopPlay() {
        C0NNH c0nnh = this.w;
        c0nnh.getClass();
        C0NNA.LJFF(c0nnh);
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0173  */
    @Override // X.C0NOI
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void l2(java.lang.Object r12, java.lang.String r13) {
        /*
            Method dump skipped, instructions count: 475
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C597810NQa.l2(java.lang.Object, java.lang.String):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C597810NQa(QUIManager uiManager, ViewGroup itemViewO, ECStoreViewModel storeViewModel, LayoutTypes layoutType, C597870NQg viewInfoProxy, C0NNH playableProxy) {
        super(itemViewO, storeViewModel);
        Intrinsics.checkNotNullParameter(uiManager, "uiManager");
        Intrinsics.checkNotNullParameter(itemViewO, "itemViewO");
        Intrinsics.checkNotNullParameter(storeViewModel, "storeViewModel");
        Intrinsics.checkNotNullParameter(layoutType, "layoutType");
        Intrinsics.checkNotNullParameter(viewInfoProxy, "viewInfoProxy");
        Intrinsics.checkNotNullParameter(playableProxy, "playableProxy");
        this.r = uiManager;
        this.s = itemViewO;
        this.f1841t = storeViewModel;
        this.u = layoutType;
        this.v = viewInfoProxy;
        this.w = playableProxy;
    }
}
