package X;

import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.feed.FeedRawAdLogServiceImpl;
import com.ss.android.ugc.aweme.commercialize.model.SearchAlbumParams;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.desc.utils.SearchEntityTextExtraRepo;
import com.ss.android.ugc.aweme.feed.mensa.MensaEventFunction;
import com.ss.android.ugc.aweme.feed.mensa.behavior.event.MensaEventPriority;
import com.ss.android.ugc.aweme.feed.mensa.external.MensaCommonHelper;
import com.ss.android.ugc.aweme.feed.mensa.model.MensaContext;
import com.ss.android.ugc.aweme.feed.mensa.model.MensaParams;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.CommentSlidesPhotosParams;
import com.ss.android.ugc.aweme.feed.model.ImageAdData;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19PX, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19PX extends C19S5 {
    public static final C19PX LIZ = new C19PX();
    public static final MensaEventPriority LIZIZ = MensaEventPriority.SLIDE_PHOTO;
    public static final C19S6 LIZJ = C19SI.LIZJ(C19S2.LIZIZ, C19S0.LIZIZ);

    @Override // X.C19S5
    public final MensaEventPriority LIZ() {
        return LIZIZ;
    }

    @Override // X.C19S5
    public final C19SN LIZIZ() {
        return LIZJ;
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [T, kotlin.Unit] */
    @Override // X.C19S5
    public final MensaEventFunction LIZJ(C19SN mEvent, MensaContext mContext) {
        String str;
        AwemeRawAd awemeRawAdLIZIZ;
        ImageAdData imageAdData;
        Intrinsics.checkNotNullParameter(mEvent, "mEvent");
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Aweme awemeLIZIZ = C19RT.LIZIZ(mContext);
        if (awemeLIZIZ == null || C21629519e6.LJJJZ(awemeLIZIZ)) {
            return null;
        }
        C19S2 c19s2 = C19S2.LIZIZ;
        if (Intrinsics.areEqual(mEvent, c19s2)) {
            str = "more_caption";
        } else {
            str = "caption";
        }
        if (Intrinsics.areEqual(mEvent, c19s2)) {
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            boolean z = false;
            if (!callScope.getHasMatched()) {
                CallResult callResult = callScope.getCallResult();
                LIZ.getClass();
                if (AwemeRawAdExtensions.LJIIJ(awemeLIZIZ) && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(awemeLIZIZ)) != null && (((imageAdData = awemeRawAdLIZIZ.getImageAdData()) == null || imageAdData.getAdType() != 2) && PhotosService.LIZIZ.LJJLIIIJ() && LJ(awemeLIZIZ, str, mContext))) {
                    z = true;
                }
                callResult.value = Unit.INSTANCE;
            }
            callScope.getCallResult();
            if (z) {
                return MensaEventFunction.PIC_MORE;
            }
        }
        if (!LJ(awemeLIZIZ, str, mContext)) {
            return null;
        }
        return MensaEventFunction.PIC_MORE;
    }

    public static boolean LJ(Aweme aweme, String str, MensaContext mensaContext) {
        AwemeRawAd awemeRawAdLIZIZ;
        SearchAlbumParams searchAlbumParams;
        AwemeRawAd awemeRawAdLIZIZ2;
        SearchAlbumParams searchAlbumParams2;
        String str2;
        FragmentActivity fragmentActivityLIZJ = C19RT.LIZJ(mensaContext);
        C1318760kJT dataCenter = mensaContext.getDataCenter();
        MensaParams mParams = mensaContext.getMParams();
        MensaCommonHelper.LIZ.getClass();
        if (MensaCommonHelper.LJIIJ(aweme)) {
            return false;
        }
        if ((!aweme.isAd() && PhotosService.LIZIZ.LJIIL(aweme)) || (aweme.isAd() && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (searchAlbumParams = awemeRawAdLIZIZ.searchAlbumParams) != null && searchAlbumParams.getSearchAlbumShouldOpenPage())) {
            if (aweme.isCanPlay() && !aweme.isDelete()) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis - mParams.LJJIJ < 1000) {
                    return true;
                }
                mParams.LJJIJ = jCurrentTimeMillis;
                TrackerAttributionWrapper.LJFF("video_title", C19SF.LIZ(mensaContext, "spread", str, 8), CollectionsKt__CollectionsJVMKt.listOf(new C03CW(aweme, C19RT.LJ(mensaContext))), "com.bytedance.ies.ugc.aweme.photos.feed.desc.PhotoDescEventFullPageListener", "com.bytedance.ies.ugc.aweme.photos.feed.desc.PhotoDescEventFullPageListener", "handleSlidesPhotoClick", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/mensa/model/MensaContext;)Z");
                SearchEntityTextExtraRepo.LIZ(aweme, C19RT.LJ(mensaContext));
                if (dataCenter != null) {
                    Integer numValueOf = Integer.valueOf(mParams.LJJIIZI);
                    if (mParams.LJIJI < mParams.LJIJ) {
                        str2 = ProfileManager.VERSION;
                    } else {
                        str2 = "0";
                    }
                    dataCenter.bl1(new CommentSlidesPhotosParams(aweme, 7, 4, numValueOf, str, str2), "video_comment_list");
                }
                if (aweme.isAd() && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (searchAlbumParams2 = awemeRawAdLIZIZ2.searchAlbumParams) != null && searchAlbumParams2.getSearchAlbumShouldOpenPage() && TextUtils.equals("caption", str)) {
                    FeedRawAdLogServiceImpl.LJLLI().LJJLI(fragmentActivityLIZJ, aweme, "open_url_h5", MiPushMessage.KEY_TITLE, null);
                }
                return true;
            }
            DmtToast.makeNegativeToast(fragmentActivityLIZJ, R.string.__res_0x7f11b77c).show();
        }
        return false;
    }
}
