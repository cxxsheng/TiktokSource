package X;

import com.bytedance.android.ec.hybrid.list.entity.dto.ECHybridListDTO;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.channel.follow.component.MallFollowDataComponent;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.channel.follow.data.FollowTabModelBffModel;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.channel.follow.data.SkylightCard;

/* renamed from: X.0N6U, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0N6U implements C0N6W {
    public FollowTabModelBffModel LIZ;
    public boolean LIZIZ;
    public final /* synthetic */ MallFollowDataComponent LIZJ;

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZIZ() {
        FollowTabModelBffModel followTabModelBffModel = this.LIZ;
        MallFollowDataComponent mallFollowDataComponent = this.LIZJ;
        if (!mallFollowDataComponent.k && !this.LIZIZ && followTabModelBffModel != null) {
            this.LIZIZ = true;
            ((C0N6L) mallFollowDataComponent.getViewModel()).b = true;
            SkylightCard skylightCard = followTabModelBffModel.getSkylightCard();
            if (skylightCard != null) {
                ((C0N6L) this.LIZJ.getViewModel()).f.setValue(skylightCard);
            }
            ECHybridListDTO feed = followTabModelBffModel.getFeed();
            if (feed != null) {
                ECHybridListDTO.Companion.getClass();
                ((C0N6L) this.LIZJ.getViewModel()).d.setValue(ECHybridListDTO.Companion.LIZLLL(feed, true, null));
            }
        }
    }

    public C0N6U(MallFollowDataComponent mallFollowDataComponent) {
        this.LIZJ = mallFollowDataComponent;
    }

    @Override // X.C0N6W
    public final void LIZ(FollowTabModelBffModel followTabModelBffModel) {
        this.LIZ = followTabModelBffModel;
        LIZIZ();
    }
}
