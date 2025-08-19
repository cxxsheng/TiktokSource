package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.ab.NoteRemoveExperiment;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.bytedance.ies.ugc.aweme.horizon.experiment.SlidesPhotosPlayIntervalExperiment;
import com.bytedance.ies.ugc.aweme.photos.ab.PhotoFirstLaunchOptAB2;
import com.bytedance.ies.ugc.aweme.photos.detail.slides.utils.SlidesUtils;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.lighten.core.CacheChoice;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.settings.PoiCommentAsNoteExperiment;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.feed.cache.loader.store.provider.ProviderDataChannel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.horizon.experiment.ABPhotoLaunchUnconsumedCache;
import com.ss.android.ugc.aweme.horizon.experiment.ABPhotosLaunchRequestCache;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.IABTestService;
import com.ss.android.ugc.aweme.setting.CreateImageAlbumNoteFeedExperiment;
import com.ss.android.ugc.aweme.util.AwemeUtilKt;
import com.ss.ugc.aweme.SpecialImageStruct;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0tJq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1664950tJq {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LJI() {
        return !ComplianceServiceProvider.teenModeService().isTeenModeON();
    }

    public static boolean LJII(Aweme aweme) {
        if (C21629519e6.LJJJIL(aweme) && LJI()) {
            return true;
        }
        return false;
    }

    public static boolean LJIIIZ(Aweme aweme) {
        if (PhotosService.LIZIZ.LJJJ().isSlides(aweme)) {
            return false;
        }
        if (aweme != null && aweme.isStory()) {
            return false;
        }
        if (C21629519e6.LJJJLIIL(aweme) && !C018H.LIZ) {
            return false;
        }
        return LJII(aweme);
    }

    public static boolean LIZIZ(VideoItemParams model) {
        Intrinsics.checkNotNullParameter(model, "model");
        if (model.LJJJLL() || model.LJJJLIIL() || model.getAweme().isAd()) {
            return false;
        }
        if (C21629519e6.LJJJJ(model.getAweme()) && (!C21629519e6.LJJIIZ(model.getAweme()) || !PoiCommentAsNoteExperiment.DotType.LIZ())) {
            return false;
        }
        if (!PhotoFirstLaunchOptAB2.LIZ().getDotReduce()) {
            return true;
        }
        return SlidesUtils.LIZIZ(model.getAweme());
    }

    public static long LIZLLL(Aweme aweme) {
        Music music;
        long duration = 0;
        if (C21629519e6.LJJJLIIL(aweme)) {
            if (aweme != null && (music = aweme.getMusic()) != null) {
                duration = music.getDuration();
            }
            long j = duration * 1000;
            long j2 = 5000;
            if (j >= 5000) {
                j2 = 30000;
                if (j <= 30000) {
                    return j;
                }
            }
            return j2;
        }
        Lazy lazy = SlidesPhotosPlayIntervalExperiment.LIZ;
        if (((Number) lazy.getValue()).longValue() > 0) {
            return ((Number) lazy.getValue()).longValue();
        }
        return 2000L;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x005c A[PHI: r1
      0x005c: PHI (r1v1 int) = (r1v0 int), (r1v3 int) binds: [B:34:0x0059, B:24:0x003d] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LJIIJ(com.ss.android.ugc.aweme.feed.model.Aweme r3) {
        /*
            boolean r0 = X.C21629519e6.LJJJIL(r3)
            r2 = 0
            if (r0 == 0) goto L57
            boolean r0 = X.C21629519e6.LJJLIIIJLJLI(r3)
            if (r0 != 0) goto L57
            if (r3 == 0) goto L57
            java.util.List<com.ss.ugc.aweme.ImageGearedStruct> r0 = r3.imgBitrate
            if (r0 == 0) goto L57
            java.lang.Object r0 = kotlin.collections.CollectionsKt.getOrNull(r0, r2)
            com.ss.ugc.aweme.ImageGearedStruct r0 = (com.ss.ugc.aweme.ImageGearedStruct) r0
            if (r0 == 0) goto L57
            java.util.List<com.ss.ugc.aweme.ImageUrlStruct> r0 = r0.images
            if (r0 == 0) goto L57
            int r0 = r0.size()
            if (r0 <= 0) goto L57
            if (r3 == 0) goto L57
            java.util.List<com.ss.ugc.aweme.ImageGearedStruct> r0 = r3.imgBitrate
            if (r0 == 0) goto L58
            java.lang.Object r0 = kotlin.collections.CollectionsKt.getOrNull(r0, r2)
            com.ss.ugc.aweme.ImageGearedStruct r0 = (com.ss.ugc.aweme.ImageGearedStruct) r0
            if (r0 == 0) goto L58
            java.util.List<com.ss.ugc.aweme.ImageUrlStruct> r0 = r0.images
            if (r0 == 0) goto L58
            int r1 = r0.size()
        L3b:
            java.util.List<com.ss.ugc.aweme.ImageUrlStruct> r0 = r3.images
            if (r0 == 0) goto L5c
            int r0 = r0.size()
        L43:
            if (r1 >= r0) goto L57
            com.ss.android.ugc.aweme.horizon.experiment.ImageBitrate r0 = com.ss.android.ugc.aweme.horizon.experiment.ImageBitrateSettings.LIZ()
            if (r0 == 0) goto L57
            com.ss.android.ugc.aweme.horizon.utils.CommonHorizonUtils r0 = com.ss.android.ugc.aweme.horizon.utils.CommonHorizonUtils.INSTANCE
            r0.getClass()
            boolean r0 = com.ss.android.ugc.aweme.horizon.utils.CommonHorizonUtils.LIZLLL(r3)
            if (r0 != 0) goto L57
            r2 = 1
        L57:
            return r2
        L58:
            r1 = 0
            if (r3 == 0) goto L5c
            goto L3b
        L5c:
            r0 = 0
            goto L43
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1664950tJq.LJIIJ(com.ss.android.ugc.aweme.feed.model.Aweme):boolean");
    }

    public static String LJFF(Aweme aweme) {
        Boolean boolValueOf;
        SpecialImageStruct specialImageStruct;
        String str;
        JSONObject jSONObjectLIZIZ;
        IABTestService iABTestServiceAbTestService;
        if (aweme != null) {
            boolValueOf = Boolean.valueOf(AwemeUtilKt.LJIIL(aweme));
        } else {
            boolValueOf = null;
        }
        if (C0G0D.LIZLLL(boolValueOf)) {
            String string = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f118450);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        if (C21629519e6.LJJJJZI(aweme)) {
            String string2 = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f111add);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            return string2;
        }
        if (C21629519e6.LJJIIZ(aweme)) {
            if (CreateImageAlbumNoteFeedExperiment.getEnable() && ((Number) PoiCommentAsNoteExperiment.TagType.LIZ.getValue()).intValue() == 2 && !NoteRemoveExperiment.LIZ()) {
                String string3 = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f118441);
                Intrinsics.checkNotNull(string3);
                return string3;
            }
            String string4 = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f118423);
            Intrinsics.checkNotNull(string4);
            return string4;
        }
        String string5 = "";
        if (CreateImageAlbumNoteFeedExperiment.getEnable() && aweme != null && AwemeUtilKt.isFromNotes(aweme)) {
            if (NoteRemoveExperiment.LIZ()) {
                return "";
            }
            IExternalService orNull = IExternalService.Companion.getOrNull();
            if (orNull != null && (iABTestServiceAbTestService = orNull.abTestService()) != null && iABTestServiceAbTestService.isNotesUseImageStyle()) {
                String string6 = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f118442);
                Intrinsics.checkNotNull(string6);
                return string6;
            }
            String string7 = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f118441);
            Intrinsics.checkNotNull(string7);
            return string7;
        }
        if (!CreateImageAlbumNoteFeedExperiment.getEnable() || (aweme != null && AwemeUtilKt.isFromNotes(aweme))) {
            string5 = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f118442);
            Intrinsics.checkNotNull(string5);
        }
        if (aweme != null && (specialImageStruct = aweme.specialImageInfo) != null && (str = specialImageStruct.extraInfo) != null && (jSONObjectLIZIZ = C896403Vn.LIZIZ(str)) != null && jSONObjectLIZIZ.optInt("tag_type") == 1) {
            return "商品图文";
        }
        return string5;
    }

    public static boolean LIZJ(float f, float f2) {
        float f3 = 10000;
        if (Math.abs(((int) (f * f3)) - ((int) (f2 * f3))) <= 10) {
            return true;
        }
        return false;
    }

    public static long LJ(long j, Aweme aweme) {
        if (C1660490tCe.LJIIJJI(aweme)) {
            if (!CommonAdDataBaseUtils.LJL(aweme)) {
                return (long) (ABManager.getInstance().getFloatValue(true, "familiar_slides_animation_duration", 31744, 0.7f) * 1000);
            }
            return SplashAdServices.getSplashAdService().LJIL();
        }
        return j;
    }

    public static boolean LJIIIIZZ(Aweme aweme, boolean z) {
        if (!C21629519e6.LJJJJI(aweme) || !z) {
            return false;
        }
        if (C21629519e6.LJJLI(aweme) && FamiliarFeedService.INSTANCE.isFeedMixAggregatedEnabled("homepage_hot", aweme)) {
            return true;
        }
        return !LJI();
    }

    public static void LIZ(int i, LightenImageRequestBuilder lightenImageRequestBuilder, Aweme aweme) {
        Intrinsics.checkNotNullParameter(lightenImageRequestBuilder, "<this>");
        Object otherParam = null;
        if (aweme != null) {
            otherParam = aweme.getOtherParam("photo_provider_data_channel");
        }
        if ((otherParam instanceof String) && otherParam != null) {
            if (Intrinsics.areEqual(otherParam, ProviderDataChannel.UNCONSUMED_DATA.getType())) {
                if (ABPhotoLaunchUnconsumedCache.LIZ().getEnable() && i < ABPhotoLaunchUnconsumedCache.LIZ().getCount()) {
                    lightenImageRequestBuilder.LJJIJ = CacheChoice.CUSTOM;
                    lightenImageRequestBuilder.LJJJJI = "photo_launch_cache_unconsumed_data";
                    return;
                }
                return;
            }
            if (!Intrinsics.areEqual(otherParam, ProviderDataChannel.CACHE_REQUEST.getType()) || !ABPhotosLaunchRequestCache.LIZ().getEnable() || i >= ABPhotosLaunchRequestCache.LIZ().getCount()) {
                return;
            }
            lightenImageRequestBuilder.LJJIJ = CacheChoice.CUSTOM;
            lightenImageRequestBuilder.LJJJJI = "photo_launch_cache_request_data";
        }
    }
}
