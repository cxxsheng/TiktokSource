package X;

import android.content.Context;
import android.text.TextUtils;
import com.bd.im.model.share.ShareFunctionKey;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.refactor.douyin.share.impl.ShareExperimentImpl;
import com.ss.android.ugc.aweme.replay.setting.ReplaySdkExp;
import com.ss.android.ugc.aweme.replay.setting.ReplayUploadExp;
import com.ss.android.ugc.aweme.share.ShareActionImpl;
import com.ss.android.ugc.aweme.share.improve.action.VideoFeedbackAction;
import com.ss.android.ugc.aweme.sharePlatformApi.SceneType;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eJy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1088430eJy extends AbstractC1089880eMJ {
    public static final List<? extends InterfaceC1082590eAY> LJII = CollectionsKt__CollectionsKt.listOf((Object[]) new SceneType[]{SceneType.friendVisible, SceneType.forward, SceneType.longVideo, SceneType.privacyAwemeOrAuthor, SceneType.xiGua, SceneType.timerAweme, SceneType.others});

    @Override // X.AbstractC1089880eMJ
    public final Integer LJFF() {
        return Integer.valueOf(R.drawable.__res_0x7f082bfa);
    }

    @Override // X.AbstractC1089880eMJ
    public final String LJII() {
        return ShareFunctionKey.VIDEO_FEEDBACK.getFunctionKey();
    }

    @Override // X.AbstractC1089880eMJ
    public final Integer LJIIJ() {
        return Integer.valueOf(R.drawable.__res_0x7f082ded);
    }

    @Override // X.AbstractC1089880eMJ
    public final String LJI() {
        String string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f11464e);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // X.AbstractC1089880eMJ
    public final void LJIILIIL() {
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("video_id", this.LIZ.LIZ().getAid());
        eventMapBuilder.appendParam("user_id", AccountProxyService.userService().getCurUserId());
        eventMapBuilder.appendParam("device_id", DeviceRegisterManager.getDeviceId());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("show_video_feedback_button", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.im.share.aweme.only.sharepanel.function.VideoFeedbackFunction", "com.ss.android.ugc.aweme.im.share.aweme.only.sharepanel.function.VideoFeedbackFunction", "onFunctionShow", "()V", "0");
    }

    @Override // X.AbstractC1089880eMJ
    public final boolean LIZ() {
        if (!C1085300eEv.LIZ(LJII, this.LIZ.LIZIZ()) || TextUtils.isEmpty(ShareExperimentImpl.LJIILIIL().LJIIL()) || PhotosService.LIZIZ.LJJJ().isSlides(this.LIZ.LIZ()) || C21629519e6.LJJJJLL(this.LIZ.LIZ())) {
            return false;
        }
        if (C015S.LIZ() && !AccountProxyService.userService().isLogin()) {
            return false;
        }
        return true;
    }

    @Override // X.AbstractC1089880eMJ
    public final boolean LJIIJJI() {
        C1088100eJR c1088100eJR = this.LIZ;
        SharePackage sharePackage = c1088100eJR.LIZ;
        Context context = c1088100eJR.LIZIZ;
        if (context != null && sharePackage != null) {
            if ((ReplayUploadExp.LIZ() & 512) != 0 && ReplaySdkExp.LIZ()) {
                C851880XNf c851880XNf = C851880XNf.LIZJ;
                C0KUN c0kun = C0KUN.LIZ;
                C851880XNf.LIZJ(c851880XNf, new C0XNY(c0kun, false, null, 0L, null, 28));
                C851880XNf.LIZLLL(new C0XNV(c0kun, null, null, 0L, 14), null);
            }
            VideoFeedbackAction videoFeedbackActionLJJJJ = ShareActionImpl.LJJJLIIL().LJJJJ(this.LIZ.LIZ());
            if (videoFeedbackActionLJJJJ != null) {
                videoFeedbackActionLJJJJ.execute(context, sharePackage);
            }
            return true;
        }
        C559630LqQ.LJFF("VideoFeedbackFunction context or sharePackage is null", false, false, false, 14);
        return false;
    }
}
