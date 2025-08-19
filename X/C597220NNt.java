package X;

import android.graphics.Rect;
import android.view.View;
import com.bytedance.android.ec.hybrid.list.ECHybridListAdapter;
import com.bytedance.android.ec.hybrid.list.ECHybridListItemType;
import com.bytedance.android.ec.store.repository.vo.StoreV2ProductItemVO;
import com.bytedance.android.ec.store.utils.playable.PlayAbleType;
import com.bytedance.android.shopping.store.hybridproduct.module.ECShopProductCardModule;
import com.bytedance.android.shopping.store.viewmodel.ECStoreViewModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NNt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C597220NNt extends AbstractC597230NNu implements InterfaceC597240NNv, C0NN9 {
    public static final C0NO6 v = new C0NO6();
    public final QUIManager s;

    /* renamed from: t, reason: collision with root package name */
    public final C0NNH f1835t;
    public String u;

    @Override // X.C0NN9
    public final void LJJIJ() {
        this.f1835t.LJJIJ();
    }

    @Override // X.C0NN9
    public final List<C0NN9> LJJJJIZL(Rect visibleArea) {
        Intrinsics.checkNotNullParameter(visibleArea, "visibleArea");
        return this.f1835t.LJJJJIZL(visibleArea);
    }

    @Override // X.C0NN9
    public final void LJJJLL() {
        this.f1835t.LJJJLL();
    }

    @Override // X.C0NN9
    public final Rect LJJLIIIIJ() {
        this.f1835t.getClass();
        return null;
    }

    @Override // X.C0NN9
    public final void LJJLIIIJILLIZJL() {
        this.f1835t.LJJLIIIJILLIZJL();
    }

    @Override // X.C0NN9
    public final void U1(C0NN8 c0nn8) {
        this.f1835t.U1(c0nn8);
    }

    @Override // X.C0NN9
    public final boolean isPlaying() {
        return this.f1835t.isPlaying();
    }

    @Override // X.C0NN9
    public final PlayAbleType LJLJJLL() {
        this.f1835t.getClass();
        return PlayAbleType.OTHER;
    }

    @Override // X.C0NN9
    public final C0NNF LJLL() {
        return this.f1835t.b;
    }

    @Override // X.C0NN9
    public final void LIZLLL() {
        C0NNH c0nnh = this.f1835t;
        c0nnh.getClass();
        C0NNA.LJ(c0nnh);
    }

    @Override // X.C0NN9
    public final void LJJIFFI() {
        C0NNH c0nnh = this.f1835t;
        c0nnh.getClass();
        C0NNA.LIZ(c0nnh);
    }

    @Override // X.C0NN9
    public final void LJJIJIIJIL() {
        C0NNH c0nnh = this.f1835t;
        c0nnh.getClass();
        C0NNA.LIZJ(c0nnh);
    }

    @Override // X.C0NN9
    public final void LJJLIIIJ() {
        C0NNH c0nnh = this.f1835t;
        c0nnh.getClass();
        C0NNA.LIZIZ(c0nnh);
    }

    @Override // X.C0NN9
    public final void pausePlay() {
        C0NNH c0nnh = this.f1835t;
        c0nnh.getClass();
        C0NNA.LIZLLL(c0nnh);
    }

    @Override // X.C0NN9
    public final void stopPlay() {
        C0NNH c0nnh = this.f1835t;
        c0nnh.getClass();
        C0NNA.LJFF(c0nnh);
    }

    @Override // X.C0NOI
    public final void l2(Object obj, String itemId) {
        ECHybridListAdapter adapter;
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        this.u = itemId;
        C604890NhE c604890NhE = StoreV2ProductItemVO.R;
        if (!(obj instanceof StoreV2ProductItemVO)) {
            if (!(obj instanceof C604900NhF)) {
                obj = null;
            }
            C604900NhF c604900NhF = (C604900NhF) obj;
            if (c604900NhF == null) {
                obj = null;
            } else {
                c604890NhE.getClass();
                obj = C604890NhE.LIZIZ(c604900NhF);
            }
        }
        StoreV2ProductItemVO storeV2ProductItemVO = (StoreV2ProductItemVO) obj;
        if (storeV2ProductItemVO == null) {
            return;
        }
        storeV2ProductItemVO.w = getAdapterPosition();
        int adapterPosition = getAdapterPosition();
        int i = 0;
        if (adapterPosition >= 0) {
            int i2 = 0;
            i = 0;
            while (true) {
                ECHybridListAdapter adapter2 = getAdapter();
                if ((adapter2 != null && adapter2.getItemViewType(i2) == ECHybridListItemType.SHOP_PRODUCT_LIST_PRODUCT_CARD.getType()) || ((adapter = getAdapter()) != null && adapter.getItemViewType(i2) == ECHybridListItemType.SHOP_PRODUCT_LIST_PRODUCT_CARD_SINGLE.getType())) {
                    i++;
                }
                if (i2 == adapterPosition) {
                    break;
                } else {
                    i2++;
                }
            }
        }
        storeV2ProductItemVO.x = i - 1;
        this.s.bind(ECShopProductCardModule.class, storeV2ProductItemVO);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C597220NNt(QUIManager uiManager, final View itemView, C0NNH playableProxy, final ECStoreViewModel storeViewModel) {
        new C0NOI(itemView, storeViewModel) { // from class: X.0NNu
            public final View r;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(itemView, storeViewModel);
                Intrinsics.checkNotNullParameter(itemView, "childItemView");
                Intrinsics.checkNotNullParameter(storeViewModel, "storeViewModel");
                this.r = itemView;
            }
        };
        Intrinsics.checkNotNullParameter(uiManager, "uiManager");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(playableProxy, "playableProxy");
        Intrinsics.checkNotNullParameter(storeViewModel, "storeViewModel");
        this.s = uiManager;
        this.f1835t = playableProxy;
    }
}
