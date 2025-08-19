package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.api.MLCommonService;
import com.ss.android.ugc.aweme.ml.infra.FeatureProfileTypeConfig;
import com.ss.android.ugc.aweme.ml.infra.InputFeaturesConfig;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartServiceConfig;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12tV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19941412tV extends C19948612uf implements InterfaceC19936012sd {
    public static final C19941412tV b = new C19941412tV();
    public static boolean c = true;

    @Override // X.C19948612uf
    public final void LIZJ(SmartServiceConfig config) {
        InputFeaturesConfig features;
        FeatureProfileTypeConfig fTypeProfile;
        Intrinsics.checkNotNullParameter(config, "config");
        SmartSceneConfig smartSceneConfigLJIIJJI = C199875132g.LJIIJJI(config);
        if (smartSceneConfigLJIIJJI != null && (features = smartSceneConfigLJIIJJI.getFeatures()) != null && (fTypeProfile = features.getFTypeProfile()) != null && fTypeProfile.getEnable()) {
            if (c) {
                c = false;
                MLCommonService.Companion.getClass();
                C03W1.LIZ.addCommonEventListener("app_enter_background", b);
            }
            C19941512tW c19941512tW = C19941512tW.LJIIL;
            if (!c19941512tW.LJI && fTypeProfile.getRange() > 0) {
                c19941512tW.LJI = true;
                if (fTypeProfile.getEnableSave()) {
                    c19941512tW.LJII = true;
                }
                MLCommonService.Companion.getClass();
                C03W1.LIZ.addCommonEventListener("enter_personal_detail", b);
            }
        }
    }

    @Override // X.InterfaceC19936012sd
    public void onSmartCommonEvent(String type, C19948512ue c19948512ue) {
        String strLJIIIZ;
        Intrinsics.checkNotNullParameter(type, "type");
        if (Intrinsics.areEqual(type, "app_enter_background")) {
            C19941512tW.LJIIL.LJII();
        } else {
            if (!Intrinsics.areEqual(type, "enter_personal_detail") || c19948512ue == null || (strLJIIIZ = c19948512ue.LJIIIZ("awemeId")) == null || C19939612tD.LJ(strLJIIIZ) == null) {
                return;
            }
            C19941512tW.LJIIL.LJI(strLJIIIZ);
        }
    }

    @Override // X.C19948612uf
    public final void LIZLLL(SmartServiceConfig config, SmartInputData inputData) {
        InputFeaturesConfig features;
        FeatureProfileTypeConfig fTypeProfile;
        String aid;
        User author;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(inputData, "inputData");
        SmartSceneConfig smartSceneConfigLJIIJJI = C199875132g.LJIIJJI(config);
        if (smartSceneConfigLJIIJJI == null || (features = smartSceneConfigLJIIJJI.getFeatures()) == null || (fTypeProfile = features.getFTypeProfile()) == null || !fTypeProfile.getEnable()) {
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
        sb.append(fTypeProfile);
        StringBuilderCache.release(sb);
        if (fTypeProfile.getRange() > 0) {
            C19941512tW.LJIIL.LIZ(fTypeProfile, config, awemeLIZIZ, inputData);
        }
    }
}
