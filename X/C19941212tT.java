package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.api.MLCommonService;
import com.ss.android.ugc.aweme.ml.infra.FeatureSkipTypeConfig;
import com.ss.android.ugc.aweme.ml.infra.InputFeaturesConfig;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartServiceConfig;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12tT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19941212tT extends C19948612uf implements InterfaceC19936012sd {
    public static final C19941212tT b = new C19941212tT();
    public static boolean c = true;

    @Override // X.C19948612uf
    public final void LIZJ(SmartServiceConfig config) {
        InputFeaturesConfig features;
        FeatureSkipTypeConfig fTypeSkip;
        Intrinsics.checkNotNullParameter(config, "config");
        SmartSceneConfig smartSceneConfigLJIIJJI = C199875132g.LJIIJJI(config);
        if (smartSceneConfigLJIIJJI != null && (features = smartSceneConfigLJIIJJI.getFeatures()) != null && (fTypeSkip = features.getFTypeSkip()) != null && fTypeSkip.getEnable()) {
            if (c) {
                c = false;
                MLCommonService.Companion.getClass();
                C03W1.LIZ.addCommonEventListener("app_enter_background", b);
            }
            C19941312tU c19941312tU = C19941312tU.LJIIL;
            if (!c19941312tU.LJI && fTypeSkip.getRange() > 0) {
                c19941312tU.LJI = true;
                if (fTypeSkip.getEnableSave()) {
                    c19941312tU.LJII = true;
                }
                MLCommonService.Companion.getClass();
                C03W1.LIZ.addCommonEventListener("play_skip", b);
            }
        }
    }

    @Override // X.InterfaceC19936012sd
    public void onSmartCommonEvent(String type, C19948512ue c19948512ue) {
        String strLJIIIZ;
        Intrinsics.checkNotNullParameter(type, "type");
        if (Intrinsics.areEqual(type, "app_enter_background")) {
            C19941312tU.LJIIL.LJII();
        } else {
            if (!Intrinsics.areEqual(type, "play_skip") || c19948512ue == null || (strLJIIIZ = c19948512ue.LJIIIZ("awemeId")) == null || C19939612tD.LJ(strLJIIIZ) == null) {
                return;
            }
            C19941312tU.LJIIL.LJI(strLJIIIZ);
        }
    }

    @Override // X.C19948612uf
    public final void LIZLLL(SmartServiceConfig config, SmartInputData inputData) {
        InputFeaturesConfig features;
        FeatureSkipTypeConfig fTypeSkip;
        String aid;
        User author;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(inputData, "inputData");
        SmartSceneConfig smartSceneConfigLJIIJJI = C199875132g.LJIIJJI(config);
        if (smartSceneConfigLJIIJJI == null || (features = smartSceneConfigLJIIJJI.getFeatures()) == null || (fTypeSkip = features.getFTypeSkip()) == null || !fTypeSkip.getEnable()) {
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
        sb.append(fTypeSkip);
        StringBuilderCache.release(sb);
        if (fTypeSkip.getRange() > 0) {
            C19941312tU.LJIIL.LIZ(fTypeSkip, config, awemeLIZIZ, inputData);
        }
    }
}
