package X;

import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.anchorv3.PdpTaskManager;
import com.bytedance.android.shopping.anchorv3.guessulike.model.GuessULikeResponseDTO;
import com.bytedance.android.shopping.anchorv3.repository.dto.PromotionProductDetailResponse;
import com.bytedance.android.shopping.anchorv3.repository.dto.PromotionRecommendResponse;
import com.bytedance.android.shopping.anchorv3.repository.dto.SearchSuggestWordResponse;
import com.bytedance.android.shopping.anchorv4.dto.PackResponseDTO;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cnc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C328570Cnc implements C0CU9 {
    public final InterfaceC328590Cne a;
    public final PdpTaskManager b;
    public boolean c;
    public boolean d;

    @Override // X.C0CU9
    public final void EC() {
    }

    @Override // X.C0CU9
    public final void Nw(InterfaceC321780Ccf sameGoodsDTOI) {
        Intrinsics.checkNotNullParameter(sameGoodsDTOI, "sameGoodsDTOI");
    }

    @Override // X.C0CU9
    public final void W20(PromotionRecommendResponse shopRecDTO) {
        Intrinsics.checkNotNullParameter(shopRecDTO, "shopRecDTO");
    }

    @Override // X.C0CU9
    public final void f20(PromotionProductDetailResponse detailDTO) {
        Intrinsics.checkNotNullParameter(detailDTO, "detailDTO");
    }

    @Override // X.C0CU9
    public final void j80(GuessULikeResponseDTO gulDTO) {
        Intrinsics.checkNotNullParameter(gulDTO, "gulDTO");
    }

    @Override // X.C0CU9
    public final void u61(SearchSuggestWordResponse searchDTO) {
        Intrinsics.checkNotNullParameter(searchDTO, "searchDTO");
    }

    @Override // X.C0CU9
    public final void w00() {
    }

    @Override // X.C0CU9
    public final void os0(PackResponseDTO packDTO) {
        Intrinsics.checkNotNullParameter(packDTO, "packDTO");
    }

    public C328570Cnc(InterfaceC328590Cne watcher, PdpTaskManager taskManager) {
        Intrinsics.checkNotNullParameter(watcher, "watcher");
        Intrinsics.checkNotNullParameter(taskManager, "taskManager");
        this.a = watcher;
        this.b = taskManager;
        this.c = true;
        this.d = true;
    }

    @Override // X.C0CU9
    public final void Up0(PackResponseDTO packDTO, boolean z) {
        boolean z2;
        Intrinsics.checkNotNullParameter(packDTO, "packDTO");
        if (ECSettingKeys.getTRY_SKIP_FIRST_CACHE_FRAME() && packDTO.getFromCache()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (this.d && !z2) {
            this.a.onRemotePackFetched();
            this.d = false;
        }
        if (this.c && !packDTO.getFromCache()) {
            if (C337140D3l.LIZJ() && !this.b.LIZ) {
                this.b.LJII(new C0D3Q() { // from class: X.0Cnd
                    @Override // X.C0D3Q
                    public final void LIZLLL() {
                        this.LJ.a.onFirstScreenResponseSuccessReturn();
                    }

                    {
                        super(3);
                    }
                }, false);
            } else {
                this.a.onFirstScreenResponseSuccessReturn();
            }
            this.c = false;
        }
    }
}
