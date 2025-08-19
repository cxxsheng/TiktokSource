package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.api.MLCommonService;
import com.ss.android.ugc.aweme.ml.infra.FeatureCommentTypeConfig;
import com.ss.android.ugc.aweme.ml.infra.InputFeaturesConfig;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartServiceConfig;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12tR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19941012tR extends C19948612uf implements InterfaceC19936012sd {
    public static final C19941012tR b = new C19941012tR();
    public static boolean c = true;

    @Override // X.C19948612uf
    public final void LIZJ(SmartServiceConfig config) {
        InputFeaturesConfig features;
        FeatureCommentTypeConfig fTypeComment;
        Intrinsics.checkNotNullParameter(config, "config");
        SmartSceneConfig smartSceneConfigLJIIJJI = C199875132g.LJIIJJI(config);
        if (smartSceneConfigLJIIJJI != null && (features = smartSceneConfigLJIIJJI.getFeatures()) != null && (fTypeComment = features.getFTypeComment()) != null && fTypeComment.getEnable()) {
            if (c) {
                c = false;
                MLCommonService.Companion.getClass();
                C03W1.LIZ.addCommonEventListener("app_enter_background", b);
            }
            C19941112tS c19941112tS = C19941112tS.LJIIL;
            if (!c19941112tS.LJI && fTypeComment.getRange() > 0) {
                c19941112tS.LJI = true;
                if (fTypeComment.getEnableSave()) {
                    c19941112tS.LJII = true;
                }
                MLCommonService.Companion.getClass();
                C03W1.LIZ.addCommonEventListener("enter_comment_board", b);
            }
        }
    }

    @Override // X.InterfaceC19936012sd
    public void onSmartCommonEvent(String type, C19948512ue c19948512ue) {
        String strLJIIIZ;
        Intrinsics.checkNotNullParameter(type, "type");
        if (Intrinsics.areEqual(type, "app_enter_background")) {
            C19941112tS.LJIIL.LJII();
        } else {
            if (!Intrinsics.areEqual(type, "enter_comment_board") || c19948512ue == null || (strLJIIIZ = c19948512ue.LJIIIZ("awemeId")) == null || C19939612tD.LJ(strLJIIIZ) == null) {
                return;
            }
            C19941112tS.LJIIL.LJI(strLJIIIZ);
        }
    }

    @Override // X.C19948612uf
    public final void LIZLLL(SmartServiceConfig config, SmartInputData inputData) {
        InputFeaturesConfig features;
        FeatureCommentTypeConfig fTypeComment;
        String aid;
        User author;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(inputData, "inputData");
        SmartSceneConfig smartSceneConfigLJIIJJI = C199875132g.LJIIJJI(config);
        if (smartSceneConfigLJIIJJI == null || (features = smartSceneConfigLJIIJJI.getFeatures()) == null || (fTypeComment = features.getFTypeComment()) == null || !fTypeComment.getEnable()) {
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
        sb.append(fTypeComment);
        StringBuilderCache.release(sb);
        if (fTypeComment.getRange() > 0) {
            C19941112tS.LJIIL.LIZ(fTypeComment, config, awemeLIZIZ, inputData);
        }
    }
}
