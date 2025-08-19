package X;

import Y.AObjectS170S0100000_33;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.horizon.base.model.HorizonParams;
import com.bytedance.android.horizon.base.model.HorizonStruct;
import com.bytedance.ies.ugc.aweme.ab.PhotoDetailCropExperiment;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.PhotosPageFragment;
import com.bytedance.ies.ugc.aweme.photos.horizon.holder.image.flow.SystemBgToColorPresenter;
import com.bytedance.ies.ugc.aweme.photos.horizon.holder.video.normal.CoverVHPresenter;
import com.bytedance.ies.ugc.aweme.photos.horizon.holder.video.normal.EventHandlePresenter;
import com.bytedance.ies.ugc.aweme.photos.horizon.holder.video.normal.ResizeVHPresenter;
import com.bytedance.ies.ugc.aweme.photos.horizon.holder.video.normal.ScaleTranslateVHPresenter;
import com.bytedance.ies.ugc.aweme.photos.horizon.holder.video.normal.StickerVHPresenter;
import com.bytedance.ies.ugc.aweme.photos.model.SlidesDetailParams;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.horizon.holder.CommonVHPresenter;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonParams;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tGq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1663090tGq extends C1663100tGr {
    public final SlidesDetailParams LIZ;

    @Override // X.C1663100tGr, com.bytedance.android.horizon.holder.video.VideoHolderAbility
    public final int LJIIIZ() {
        return R.id.o9q;
    }

    @Override // X.C1663100tGr, com.ss.android.ugc.aweme.horizon.ability.ExtendVideoHolderAbility
    public final boolean LJIIJ(CommonHorizonParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return true;
    }

    @Override // X.C1663100tGr, com.bytedance.android.horizon.holder.video.VideoHolderAbility
    public final int LJIIJJI() {
        return R.id.o9u;
    }

    @Override // X.C1663100tGr, com.ss.android.ugc.aweme.horizon.ability.ExtendVideoHolderAbility
    public final boolean LJ() {
        if (this.LIZ == null) {
            return true;
        }
        return false;
    }

    public C1663090tGq(SlidesDetailParams slidesDetailParams) {
        this.LIZ = slidesDetailParams;
    }

    @Override // X.C1663100tGr, com.ss.android.ugc.aweme.horizon.ability.ExtendVideoHolderAbility
    public final C2226908hE LIZLLL(CommonHorizonStruct struct) {
        Object obj;
        Intrinsics.checkNotNullParameter(struct, "struct");
        C1662330tFc photoModel = struct.getPhotoModel();
        if (photoModel != null) {
            obj = photoModel.LIZ;
        } else {
            obj = null;
        }
        if (!(obj instanceof C2226908hE)) {
            return null;
        }
        return (C2226908hE) obj;
    }

    @Override // X.C1663100tGr, com.bytedance.android.horizon.holder.video.VideoHolderAbility
    public final C1663620tHh LIZJ(final C1662890tGW vhContext) {
        Intrinsics.checkNotNullParameter(vhContext, "vhContext");
        C1663620tHh c1663620tHh = new C1663620tHh(vhContext);
        c1663620tHh.LIZ(new CommonVHPresenter(vhContext) { // from class: X.0tG9
            public IPinchViewModel p;
            public final AObjectS170S0100000_33 q;

            @Override // com.ss.android.ugc.aweme.horizon.holder.CommonVHPresenter
            public final void LJII() {
                FragmentActivity activity;
                String eventType;
                Fragment fragment = this.k.getFragment();
                if (fragment != null && (activity = fragment.getActivity()) != null && (eventType = this.k.getEventType()) != null) {
                    this.p = FeedPinchService.INSTANCE.getPinchViewModel(activity, eventType);
                }
            }

            @Override // com.ss.android.ugc.aweme.horizon.holder.CommonVHPresenter, com.bytedance.android.horizon.holder.HorizonVHPresenter, X.InterfaceC1663700tHp
            public final void LIZLLL(boolean z) {
                super.LIZLLL(z);
                IPinchViewModel iPinchViewModel = this.p;
                if (iPinchViewModel != null) {
                    iPinchViewModel.TM(this.q);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(vhContext);
                Intrinsics.checkNotNullParameter(vhContext, "vhContext");
                this.q = new AObjectS170S0100000_33(this, 1);
                this.o.al1(this.a);
            }

            @Override // com.ss.android.ugc.aweme.horizon.holder.CommonVHPresenter
            public final void LJIIIIZZ(CommonHorizonStruct struct, int i) {
                Intrinsics.checkNotNullParameter(struct, "struct");
                this.o.al1(this.a);
                IPinchViewModel iPinchViewModel = this.p;
                if (iPinchViewModel != null) {
                    iPinchViewModel.TI0(this.d, this.q);
                }
            }
        });
        c1663620tHh.LIZ(new CoverVHPresenter(vhContext, this));
        c1663620tHh.LIZ(new ResizeVHPresenter(vhContext, this));
        c1663620tHh.LIZ(new EventHandlePresenter(vhContext, this));
        c1663620tHh.LIZ(new ScaleTranslateVHPresenter(vhContext, R.id.pa__res_0x7f0a6645));
        c1663620tHh.LIZ(new StickerVHPresenter(vhContext, this));
        HorizonParams horizonParams = vhContext.LIZLLL;
        Intrinsics.checkNotNull(horizonParams, "null cannot be cast to non-null type com.ss.android.ugc.aweme.horizon.model.CommonHorizonParams");
        Aweme aweme = ((CommonHorizonParams) horizonParams).getAweme();
        if ((vhContext.LIZLLL.getFragment() instanceof PhotosPageFragment) && PhotoDetailCropExperiment.LIZLLL(aweme)) {
            c1663620tHh.LIZ(new SystemBgToColorPresenter(vhContext));
        }
        return c1663620tHh;
    }

    @Override // X.C1663100tGr, com.bytedance.android.horizon.holder.video.VideoHolderAbility
    public final boolean LIZ(HorizonStruct data, HorizonParams params) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(params, "params");
        return C21629519e6.LJJJJZI(((CommonHorizonParams) params).getAweme());
    }
}
