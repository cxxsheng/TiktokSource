package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.api.MLCommonService;
import com.ss.android.ugc.aweme.ml.infra.FeatureAdPlayTypeConfig;
import com.ss.android.ugc.aweme.ml.infra.InputFeaturesConfig;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartServiceConfig;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12tO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19940712tO extends C19948612uf implements InterfaceC19936012sd {
    public static final C19940712tO b = new C19940712tO();
    public static boolean c = true;

    @Override // X.C19948612uf
    public final void LIZJ(SmartServiceConfig config) {
        InputFeaturesConfig features;
        FeatureAdPlayTypeConfig fTypeAdPlay;
        Intrinsics.checkNotNullParameter(config, "config");
        SmartSceneConfig smartSceneConfigLJIIJJI = C199875132g.LJIIJJI(config);
        if (smartSceneConfigLJIIJJI != null && (features = smartSceneConfigLJIIJJI.getFeatures()) != null && (fTypeAdPlay = features.getFTypeAdPlay()) != null && fTypeAdPlay.getEnable()) {
            C19940812tP c19940812tP = C19940812tP.LJIIL;
            c19940812tP.LJI = true;
            if (fTypeAdPlay.getEnableSave()) {
                c19940812tP.LJII = true;
            }
            if (c) {
                c = false;
                MLCommonService.Companion.getClass();
                C03W1.LIZ.addCommonEventListener("app_enter_background", b);
            }
        }
    }

    @Override // X.InterfaceC19936012sd
    public void onSmartCommonEvent(String event, C19948512ue c19948512ue) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (Intrinsics.areEqual(event, "app_enter_background")) {
            C19940812tP.LJIIL.LJII();
        }
    }

    @Override // X.C19948612uf
    public final void LIZLLL(SmartServiceConfig config, SmartInputData inputData) {
        InputFeaturesConfig features;
        FeatureAdPlayTypeConfig fTypeAdPlay;
        String aid;
        User author;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(inputData, "inputData");
        SmartSceneConfig smartSceneConfigLJIIJJI = C199875132g.LJIIJJI(config);
        if (smartSceneConfigLJIIJJI != null && (features = smartSceneConfigLJIIJJI.getFeatures()) != null && (fTypeAdPlay = features.getFTypeAdPlay()) != null && fTypeAdPlay.getEnable() && fTypeAdPlay.getRange() > 0) {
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
            sb.append(fTypeAdPlay);
            StringBuilderCache.release(sb);
            C19940812tP.LJIIL.LIZ(fTypeAdPlay, config, awemeLIZIZ, inputData);
        }
    }
}
