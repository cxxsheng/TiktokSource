package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.api.MLCommonService;
import com.ss.android.ugc.aweme.ml.infra.FeatureNegFeedbackTypeConfig;
import com.ss.android.ugc.aweme.ml.infra.InputFeaturesConfig;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartServiceConfig;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12tl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19943012tl extends C19948612uf implements InterfaceC19936012sd {
    public static final C19943012tl b = new C19943012tl();
    public static boolean c = true;

    @Override // X.C19948612uf
    public final void LIZJ(SmartServiceConfig config) {
        InputFeaturesConfig features;
        FeatureNegFeedbackTypeConfig fTypeNegFeedback;
        Intrinsics.checkNotNullParameter(config, "config");
        SmartSceneConfig smartSceneConfigLJIIJJI = C199875132g.LJIIJJI(config);
        if (smartSceneConfigLJIIJJI != null && (features = smartSceneConfigLJIIJJI.getFeatures()) != null && (fTypeNegFeedback = features.getFTypeNegFeedback()) != null && fTypeNegFeedback.getEnable()) {
            if (c) {
                c = false;
                MLCommonService.Companion.getClass();
                C03W1.LIZ.addCommonEventListener("app_enter_background", b);
            }
            C19943212tn c19943212tn = C19943212tn.LJIIL;
            if (!c19943212tn.LJI && fTypeNegFeedback.getRange() > 0) {
                c19943212tn.LJI = true;
                if (fTypeNegFeedback.getEnableSave()) {
                    c19943212tn.LJII = true;
                }
                MLCommonService.Companion.getClass();
                C03W1.LIZ.addCommonEventListener("video_play_end", b);
            }
        }
    }

    @Override // X.C19948612uf
    public final void LIZLLL(SmartServiceConfig config, SmartInputData inputData) {
        InputFeaturesConfig features;
        FeatureNegFeedbackTypeConfig fTypeNegFeedback;
        String aid;
        User author;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(inputData, "inputData");
        SmartSceneConfig smartSceneConfigLJIIJJI = C199875132g.LJIIJJI(config);
        if (smartSceneConfigLJIIJJI == null || (features = smartSceneConfigLJIIJJI.getFeatures()) == null || (fTypeNegFeedback = features.getFTypeNegFeedback()) == null || !fTypeNegFeedback.getEnable()) {
            return;
        }
        Aweme awemeLIZIZ = C19950212uv.LIZIZ(inputData);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fillFeatures aid:");
        String nickname = null;
        if (awemeLIZIZ != null) {
            aid = awemeLIZIZ.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append('-');
        if (awemeLIZIZ != null && (author = awemeLIZIZ.getAuthor()) != null) {
            nickname = author.getNickname();
        }
        sb.append(nickname);
        sb.append(" featureConfig:");
        sb.append(fTypeNegFeedback);
        StringBuilderCache.release(sb);
        if (fTypeNegFeedback.getRange() > 0) {
            C19943212tn.LJIIL.LIZ(fTypeNegFeedback, config, awemeLIZIZ, inputData);
        }
    }

    @Override // X.InterfaceC19936012sd
    public void onSmartCommonEvent(String type, C19948512ue c19948512ue) {
        String strLJIIIZ;
        AbstractC19939512tC abstractC19939512tCLJ;
        String nickname;
        User author;
        Intrinsics.checkNotNullParameter(type, "type");
        if (Intrinsics.areEqual(type, "app_enter_background")) {
            C19943212tn.LJIIL.LJII();
            return;
        }
        if (!Intrinsics.areEqual(type, "video_play_end") || c19948512ue == null || (strLJIIIZ = c19948512ue.LJIIIZ("awemeId")) == null || (abstractC19939512tCLJ = C19939612tD.LJ(strLJIIIZ)) == null) {
            return;
        }
        Aweme awemeLIZ = C19948912ui.LIZ(strLJIIIZ);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("type:");
        sb.append(type);
        sb.append(", aid:");
        sb.append(strLJIIIZ);
        sb.append(", author:");
        if (awemeLIZ != null && (author = awemeLIZ.getAuthor()) != null) {
            nickname = author.getNickname();
        } else {
            nickname = null;
        }
        sb.append(nickname);
        StringBuilderCache.release(sb);
        if (C19948712ug.LJ(abstractC19939512tCLJ, "feedback_strong_neg", 0) > 0) {
            C19943212tn.LJIIL.LJI(strLJIIIZ);
            return;
        }
        int iLJ = C19948712ug.LJ(abstractC19939512tCLJ, "feedback_pos", 0);
        int iLJ2 = C19948712ug.LJ(abstractC19939512tCLJ, "feedback_like", 0);
        int iLJ3 = C19948712ug.LJ(abstractC19939512tCLJ, "feedback_favourite", 0);
        int iLJ4 = C19948712ug.LJ(abstractC19939512tCLJ, "feedback_follow", 0);
        if (iLJ > 0) {
            return;
        }
        if (iLJ2 >= 0 && iLJ3 >= 0 && iLJ4 >= 0) {
            return;
        }
        C19943212tn.LJIIL.LJI(strLJIIIZ);
    }
}
