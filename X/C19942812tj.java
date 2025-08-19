package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.api.MLCommonService;
import com.ss.android.ugc.aweme.ml.infra.FeatureFinishTypeConfig;
import com.ss.android.ugc.aweme.ml.infra.InputFeaturesConfig;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartServiceConfig;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12tj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19942812tj extends C19948612uf implements InterfaceC19936012sd {
    public static final C19942812tj b = new C19942812tj();
    public static boolean c = true;

    @Override // X.C19948612uf
    public final void LIZJ(SmartServiceConfig config) {
        InputFeaturesConfig features;
        FeatureFinishTypeConfig fTypeFinish;
        Intrinsics.checkNotNullParameter(config, "config");
        SmartSceneConfig smartSceneConfigLJIIJJI = C199875132g.LJIIJJI(config);
        if (smartSceneConfigLJIIJJI != null && (features = smartSceneConfigLJIIJJI.getFeatures()) != null && (fTypeFinish = features.getFTypeFinish()) != null && fTypeFinish.getEnable()) {
            if (c) {
                c = false;
                MLCommonService.Companion.getClass();
                C03W1.LIZ.addCommonEventListener("app_enter_background", b);
            }
            C19942912tk c19942912tk = C19942912tk.LJIIL;
            if (!c19942912tk.LJI && fTypeFinish.getRange() > 0) {
                c19942912tk.LJI = true;
                if (fTypeFinish.getEnableSave()) {
                    c19942912tk.LJII = true;
                }
                MLCommonService.Companion.getClass();
                C03W1.LIZ.addCommonEventListener("video_play_end", b);
            }
        }
    }

    @Override // X.C19948612uf
    public final void LIZLLL(SmartServiceConfig config, SmartInputData inputData) {
        InputFeaturesConfig features;
        FeatureFinishTypeConfig fTypeFinish;
        String aid;
        User author;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(inputData, "inputData");
        SmartSceneConfig smartSceneConfigLJIIJJI = C199875132g.LJIIJJI(config);
        if (smartSceneConfigLJIIJJI == null || (features = smartSceneConfigLJIIJJI.getFeatures()) == null || (fTypeFinish = features.getFTypeFinish()) == null || !fTypeFinish.getEnable()) {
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
        sb.append(fTypeFinish);
        StringBuilderCache.release(sb);
        if (fTypeFinish.getRange() > 0) {
            C19942912tk.LJIIL.LIZ(fTypeFinish, config, awemeLIZIZ, inputData);
        }
    }

    @Override // X.InterfaceC19936012sd
    public void onSmartCommonEvent(String type, C19948512ue c19948512ue) {
        String strLJIIIZ;
        String strLJIIIZ2;
        String nickname;
        String strLJIIIZ3;
        AbstractC19939512tC abstractC19939512tCLJ;
        User author;
        User author2;
        Intrinsics.checkNotNullParameter(type, "type");
        if (Intrinsics.areEqual(type, "app_enter_background")) {
            C19942912tk.LJIIL.LJII();
            return;
        }
        if (!Intrinsics.areEqual(type, "video_play_end")) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("type:");
        sb.append(type);
        sb.append(", aid:");
        String nickname2 = null;
        if (c19948512ue != null) {
            strLJIIIZ = c19948512ue.LJIIIZ("awemeId");
        } else {
            strLJIIIZ = null;
        }
        sb.append(strLJIIIZ);
        sb.append(", author:");
        if (c19948512ue != null) {
            strLJIIIZ2 = c19948512ue.LJIIIZ("awemeId");
        } else {
            strLJIIIZ2 = null;
        }
        Aweme awemeLIZ = C19948912ui.LIZ(strLJIIIZ2);
        if (awemeLIZ != null && (author2 = awemeLIZ.getAuthor()) != null) {
            nickname = author2.getNickname();
        } else {
            nickname = null;
        }
        sb.append(nickname);
        StringBuilderCache.release(sb);
        if (c19948512ue == null || (strLJIIIZ3 = c19948512ue.LJIIIZ("awemeId")) == null || (abstractC19939512tCLJ = C19939612tD.LJ(strLJIIIZ3)) == null) {
            return;
        }
        Aweme awemeLIZ2 = C19948912ui.LIZ(strLJIIIZ3);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("type:");
        sb2.append(type);
        sb2.append(", aid:");
        sb2.append(strLJIIIZ3);
        sb2.append(", author:");
        if (awemeLIZ2 != null && (author = awemeLIZ2.getAuthor()) != null) {
            nickname2 = author.getNickname();
        }
        sb2.append(nickname2);
        StringBuilderCache.release(sb2);
        if (C19948712ug.LJ(abstractC19939512tCLJ, "feedback_finish", 0) <= 0 || C19948712ug.LJ(abstractC19939512tCLJ, "feedback_strong_neg", 0) > 0) {
            return;
        }
        C19942912tk.LJIIL.LJI(strLJIIIZ3);
    }
}
