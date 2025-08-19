package X;

import android.content.Context;
import android.util.Size;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.horizon.base.model.HorizonParams;
import com.bytedance.android.horizon.base.model.HorizonStruct;
import com.bytedance.ies.ugc.aweme.photos.horizon.holder.video.normal.BgVHPresenter;
import com.bytedance.ies.ugc.aweme.photos.horizon.holder.video.normal.CoverVHPresenter;
import com.bytedance.ies.ugc.aweme.photos.horizon.holder.video.normal.EventHandlePresenter;
import com.bytedance.ies.ugc.aweme.photos.horizon.holder.video.normal.PinchVHPresenter;
import com.bytedance.ies.ugc.aweme.photos.horizon.holder.video.normal.ResizeVHPresenter;
import com.bytedance.ies.ugc.aweme.photos.horizon.holder.video.normal.ScaleTranslateVHPresenter;
import com.bytedance.ies.ugc.aweme.photos.horizon.holder.video.normal.StickerVHPresenter;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel;
import com.ss.android.ugc.aweme.horizon.ability.ExtendVideoHolderAbility;
import com.ss.android.ugc.aweme.horizon.experiment.SlidesSurfaceViewExperiment;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonParams;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonStruct;
import com.ss.android.ugc.aweme.horizon.model.HorizonEnterFrom;
import com.ss.android.ugc.aweme.o.oplayer.experiment.FeedSlidesVideoPreRenderExp;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import com.ss.ugc.aweme.ImageUrlStruct;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tGr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public class C1663100tGr implements ExtendVideoHolderAbility {
    @Override // com.ss.android.ugc.aweme.horizon.ability.ExtendVideoHolderAbility
    public boolean LJ() {
        return false;
    }

    @Override // com.bytedance.android.horizon.holder.video.VideoHolderAbility
    public int LJIIIZ() {
        return R.id.cover;
    }

    @Override // com.bytedance.android.horizon.holder.video.VideoHolderAbility
    public int LJIIJJI() {
        return R.id.pr2;
    }

    @Override // com.bytedance.android.horizon.holder.video.VideoHolderAbility
    public final void layoutId() {
    }

    @Override // com.bytedance.android.horizon.holder.video.VideoHolderAbility
    public final boolean LJIIL() {
        return SlidesSurfaceViewExperiment.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.horizon.ability.ExtendVideoHolderAbility
    public final boolean LJII() {
        C14P2 c14p2 = FeedSlidesVideoPreRenderExp.LIZ;
        return ((Boolean) FeedSlidesVideoPreRenderExp.LJ.getValue()).booleanValue();
    }

    @Override // com.bytedance.android.horizon.holder.video.VideoHolderAbility
    public final void LIZIZ(C1662890tGW vhContext) {
        Intrinsics.checkNotNullParameter(vhContext, "vhContext");
    }

    @Override // com.ss.android.ugc.aweme.horizon.ability.ExtendVideoHolderAbility
    public boolean LJIIJ(CommonHorizonParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return false;
    }

    @Override // com.ss.android.ugc.aweme.horizon.ability.ExtendVideoHolderAbility
    public C2226908hE LIZLLL(CommonHorizonStruct struct) {
        Object obj;
        Intrinsics.checkNotNullParameter(struct, "struct");
        C1660790tD8 videoModel = struct.getVideoModel();
        if (videoModel != null) {
            obj = videoModel.LIZ;
        } else {
            obj = null;
        }
        if (!(obj instanceof C2226908hE)) {
            return null;
        }
        return (C2226908hE) obj;
    }

    @Override // com.bytedance.android.horizon.holder.video.VideoHolderAbility
    public final void LJI(LightenImageRequestBuilder builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        builder.placeholder(R.drawable.__res_0x7f081464);
        builder.callerId("HorizonVideoHolder");
    }

    @Override // com.bytedance.android.horizon.holder.video.VideoHolderAbility
    public C1663620tHh LIZJ(C1662890tGW vhContext) {
        Intrinsics.checkNotNullParameter(vhContext, "vhContext");
        C1663620tHh c1663620tHh = new C1663620tHh(vhContext);
        c1663620tHh.LIZ(new CoverVHPresenter(vhContext, this));
        c1663620tHh.LIZ(new BgVHPresenter(vhContext));
        c1663620tHh.LIZ(new EventHandlePresenter(vhContext, this));
        c1663620tHh.LIZ(new PinchVHPresenter(vhContext));
        c1663620tHh.LIZ(new ResizeVHPresenter(vhContext, this));
        c1663620tHh.LIZ(new ScaleTranslateVHPresenter(vhContext, R.id._4fs_res_0x7f0ac591));
        c1663620tHh.LIZ(new StickerVHPresenter(vhContext, this));
        return c1663620tHh;
    }

    @Override // com.bytedance.android.horizon.holder.video.VideoHolderAbility
    public boolean LIZ(HorizonStruct data, HorizonParams params) {
        CommonHorizonStruct commonHorizonStruct;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(params, "params");
        ImageUrlStruct urlStruct = null;
        if ((data instanceof CommonHorizonStruct) && (commonHorizonStruct = (CommonHorizonStruct) data) != null) {
            urlStruct = commonHorizonStruct.getUrlStruct();
        }
        if (C1660490tCe.LJI(urlStruct) && data.getVideoModel() != null) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.horizon.ability.ExtendVideoHolderAbility
    public final boolean LJIIIIZZ(Context context, CommonHorizonParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        if (params.LIZIZ().LJJJ != HorizonEnterFrom.PIP && params.LIZIZ().LJJJ != HorizonEnterFrom.FEED_PIP) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.horizon.ability.ExtendVideoHolderAbility
    public final Size LJFF(Context context, CommonHorizonParams params) {
        FragmentActivity activity;
        Pair<Integer, Integer> pairRs0;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        if (params.LIZIZ().LJJJ == HorizonEnterFrom.PIP) {
            FeedPinchService feedPinchService = FeedPinchService.INSTANCE;
            Fragment fragment = params.getFragment();
            if (fragment != null) {
                activity = fragment.getActivity();
            } else {
                activity = null;
            }
            IPinchViewModel pinchViewModel = feedPinchService.getPinchViewModel(activity, params.getEventType());
            if (pinchViewModel != null && (pairRs0 = pinchViewModel.Rs0()) != null) {
                return new Size(pairRs0.getFirst().intValue(), pairRs0.getSecond().intValue());
            }
        }
        if (IFoldCommonServiceDelegate.INSTANCE.isFoldDevice()) {
            return null;
        }
        if (params.LJJIIJ > 0 && params.LJJIIJZLJL > 0) {
            return new Size(params.LJJIIJZLJL, params.LJJIIJ);
        }
        return new Size(ScreenUtils.getScreenWidth(context), ScreenUtils.getScreenHeight(context));
    }
}
