package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.api.MLCommonService;
import com.ss.android.ugc.aweme.ml.infra.FeaturePlayTypeConfig;
import com.ss.android.ugc.aweme.ml.infra.InputFeaturesConfig;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartServiceConfig;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12tQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19940912tQ extends C19948612uf implements InterfaceC19936012sd {
    public static final C19940912tQ b = new C19940912tQ();
    public static boolean c = true;
    public static boolean d;
    public static boolean e;

    public static boolean LJIIJ() {
        return d;
    }

    public static boolean LJIIJJI() {
        return e;
    }

    @Override // X.C19948612uf
    public final void LIZJ(SmartServiceConfig config) {
        InputFeaturesConfig features;
        FeaturePlayTypeConfig fTypePlay;
        Intrinsics.checkNotNullParameter(config, "config");
        SmartSceneConfig smartSceneConfigLJIIJJI = C199875132g.LJIIJJI(config);
        if (smartSceneConfigLJIIJJI != null && (features = smartSceneConfigLJIIJJI.getFeatures()) != null && (fTypePlay = features.getFTypePlay()) != null && fTypePlay.getEnable()) {
            C19935812sb c19935812sb = C19935812sb.LJIIL;
            c19935812sb.LJI = true;
            if (fTypePlay.getEnableSave()) {
                c19935812sb.LJII = true;
            }
            if (c) {
                c = false;
                MLCommonService.Companion.getClass();
                C03W1.LIZ.addCommonEventListener("app_enter_background", b);
            }
            if (fTypePlay.containSubType("gc_performance")) {
                d = true;
            }
            if (fTypePlay.containSubType("network")) {
                e = true;
            }
        }
    }

    @Override // X.InterfaceC19936012sd
    public void onSmartCommonEvent(String event, C19948512ue c19948512ue) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (Intrinsics.areEqual(event, "app_enter_background")) {
            C19935812sb.LJIIL.LJII();
        }
    }

    @Override // X.C19948612uf
    public final void LIZLLL(SmartServiceConfig config, SmartInputData inputData) {
        InputFeaturesConfig features;
        FeaturePlayTypeConfig fTypePlay;
        String aid;
        User author;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(inputData, "inputData");
        SmartSceneConfig smartSceneConfigLJIIJJI = C199875132g.LJIIJJI(config);
        if (smartSceneConfigLJIIJJI != null && (features = smartSceneConfigLJIIJJI.getFeatures()) != null && (fTypePlay = features.getFTypePlay()) != null && fTypePlay.getEnable() && fTypePlay.getRange() > 0) {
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
            sb.append(fTypePlay);
            StringBuilderCache.release(sb);
            C19935812sb.LJIIL.LIZ(fTypePlay, config, awemeLIZIZ, inputData);
        }
    }
}
