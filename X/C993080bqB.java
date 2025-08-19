package X;

import android.net.Uri;
import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.aweme.groupon.bizmodule.diamond.exp.NearbyC2DiamondImageOptExp;
import com.bytedance.locallife.aweme.groupon.experiment.ActivityResourceOptExp;
import com.bytedance.locallife.aweme.groupon.guesslike.perf.GuessLikePerfManager;
import com.ss.android.ugc.aweme.basic.experiment.NearbyDiamondRenderOpt;
import com.ss.android.ugc.aweme.basic.experiment.NearbyMainThreadBusyOpt;
import com.ss.android.ugc.aweme.basic.experiment.RefactorConfig;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2FeedCardModeExp;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bqB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C993080bqB {
    public static Uri LIZ(C989990blC config, C980180bVN params, boolean z) {
        int iMakeMeasureSpec;
        String queryParameter;
        List<C993120bqF> appendQueries;
        C993130bqG[] c993130bqGArrLIZ;
        C993140bqH[] c993140bqHArrLIZ;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(params, "params");
        C1000980c2v c1000980c2v = C1000980c2v.LIZ;
        String str = params.LIZJ;
        NearbyPageType nearbyPageType = params.LJIIIIZZ;
        c1000980c2v.getClass();
        Uri uri = Uri.parse(C1000980c2v.LIZ(nearbyPageType, str));
        Uri.Builder builderBuildUpon = uri.buildUpon();
        config.getClass();
        NearbyPageType pageType = params.LJIIIIZZ;
        if (pageType == null) {
            pageType = NearbyPageType.TAB_GROUP_BUY;
        }
        C973970bLM c973970bLM = C973960bLL.LIZ;
        if (c973970bLM != null && (c993140bqHArrLIZ = c973970bLM.LIZ()) != null) {
            for (C993140bqH c993140bqH : c993140bqHArrLIZ) {
                if (c993140bqH != null) {
                    String strLIZ = c993140bqH.LIZ();
                    String strLIZIZ = c993140bqH.LIZIZ();
                    if (strLIZ != null && strLIZIZ != null && builderBuildUpon != null) {
                        builderBuildUpon.appendQueryParameter(strLIZ, strLIZIZ);
                    }
                }
            }
        }
        C787920Uol c787920Uol = C787930Uom.LIZ;
        if (c787920Uol != null && (c993130bqGArrLIZ = c787920Uol.LIZ()) != null) {
            for (C993130bqG c993130bqG : c993130bqGArrLIZ) {
                if (c993130bqG != null) {
                    String strLIZ2 = c993130bqG.LIZ();
                    String strLIZIZ2 = c993130bqG.LIZIZ();
                    if (strLIZ2 != null && strLIZIZ2 != null && builderBuildUpon != null) {
                        builderBuildUpon.appendQueryParameter(strLIZ2, strLIZIZ2);
                    }
                }
            }
        }
        RefactorConfig refactorConfig = C990340bll.LIZ;
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        if (C990340bll.LIZLLL(pageType) && (appendQueries = C990340bll.LIZ.getAppendQueries()) != null) {
            for (C993120bqF c993120bqF : appendQueries) {
                String strLIZ3 = c993120bqF.LIZ();
                String strLIZIZ3 = c993120bqF.LIZIZ();
                if (strLIZ3 != null && strLIZIZ3 != null && builderBuildUpon != null) {
                    builderBuildUpon.appendQueryParameter(strLIZ3, strLIZIZ3);
                }
            }
        }
        if (C01AO.LIZ) {
            builderBuildUpon.appendQueryParameter("enable_fluency_collection", ProfileManager.VERSION);
        }
        if (NearbyDiamondRenderOpt.LIZ()) {
            if (uri.getQueryParameter("bid") == null) {
                builderBuildUpon.appendQueryParameter("bid", "life_service");
            }
            builderBuildUpon.appendQueryParameter("enable_image_load_opt", ProfileManager.VERSION);
        }
        if (NearbyDiamondRenderOpt.LIZIZ()) {
            builderBuildUpon.appendQueryParameter("lynx_image_opt_config", NearbyDiamondRenderOpt.LIZJ());
        }
        NearbyMainThreadBusyOpt.LIZ.getClass();
        if (Intrinsics.areEqual(((C993730brE) NearbyMainThreadBusyOpt.LIZJ.getValue()).LIZ(), Boolean.TRUE)) {
            builderBuildUpon.appendQueryParameter("main_thread_busy_opt_config", NearbyMainThreadBusyOpt.LIZIZ());
        }
        if (NearbyC2FeedCardModeExp.LIZ() && ((queryParameter = uri.getQueryParameter("use_card_mode")) == null || queryParameter.length() == 0)) {
            builderBuildUpon.appendQueryParameter("use_card_mode", ProfileManager.VERSION);
        }
        if (z) {
            Intrinsics.checkNotNull(builderBuildUpon);
            builderBuildUpon.appendQueryParameter("lynx_preset_width", String.valueOf(params.LJIIJ));
            int i = params.LJIIJ;
            if (i > 0) {
                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i, 1073741824);
            } else {
                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
            }
            builderBuildUpon.appendQueryParameter("lynx_preset_width_spec", String.valueOf(iMakeMeasureSpec));
        }
        if (((Boolean) NearbyC2DiamondImageOptExp.LIZ.getValue()).booleanValue()) {
            GuessLikePerfManager guessLikePerfManager = GuessLikePerfManager.LIZ;
            if (C1001080c35.LIZIZ(GuessLikePerfManager.LIZIZ())) {
                builderBuildUpon.appendQueryParameter("enable_image_set_custom_cache", ProfileManager.VERSION);
            }
            if (C1001080c35.LIZ(GuessLikePerfManager.LIZIZ())) {
                builderBuildUpon.appendQueryParameter("enable_image_set_high_priority", ProfileManager.VERSION);
            }
        }
        if (ActivityResourceOptExp.LIZJ()) {
            builderBuildUpon.appendQueryParameter("enable_preload_res", ProfileManager.VERSION);
        }
        if (ActivityResourceOptExp.LIZLLL()) {
            builderBuildUpon.appendQueryParameter("enable_reuse_same_uri_image", ProfileManager.VERSION);
        }
        Uri uriBuild = builderBuildUpon.build();
        Intrinsics.checkNotNull(uriBuild);
        return uriBuild;
    }
}
