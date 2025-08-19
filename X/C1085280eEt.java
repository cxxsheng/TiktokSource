package X;

import android.os.Bundle;
import com.ss.android.ugc.aweme.feed.model.VideoControl;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.sharePlatformApi.SceneType;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.utils.ExtraKey;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eEt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1085280eEt {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZJ(SharePackage sharePackage) {
        int i;
        Bundle extras;
        Bundle extras2;
        String string;
        String str = "type_common";
        if (sharePackage != null && (extras2 = sharePackage.getExtras()) != null && (string = extras2.getString("share_panel_type", "type_common")) != null) {
            str = string;
        }
        if (sharePackage != null && (extras = sharePackage.getExtras()) != null) {
            i = extras.getInt("screen_orientation", 0);
        } else {
            i = 0;
        }
        if (i != 1 && !Intrinsics.areEqual(str, "type_landscape")) {
            return false;
        }
        return true;
    }

    public static boolean LIZ(List typeList, InterfaceC1082590eAY currentScene) {
        Intrinsics.checkNotNullParameter(typeList, "typeList");
        Intrinsics.checkNotNullParameter(currentScene, "currentScene");
        if (!typeList.contains(currentScene) && !typeList.contains(SceneType.all)) {
            return false;
        }
        return true;
    }

    public static SceneType LIZIZ(SharePackage sharePackage, C1085290eEu model) {
        SceneType sceneType;
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNullParameter(model, "model");
        SceneType sceneType2 = model.LIZLLL;
        if (sceneType2 != SceneType.initial) {
            return sceneType2;
        }
        if (sharePackage.getExtras().getBoolean(ExtraKey.privateType.getValue(), false)) {
            return SceneType.isprivate;
        }
        if (LIZJ(sharePackage)) {
            sceneType = SceneType.landscape;
        } else if (PrivacyPermissionService.LIZIZ.LJIIJJI(model.LIZIZ) && !C21629519e6.LJJJJLL(model.LIZIZ)) {
            sceneType = SceneType.friendVisible;
        } else if (model.LIZIZ.getAwemeType() == 13) {
            sceneType = SceneType.forward;
        } else if (C1975607hn.LIZJ(model.LIZIZ) && !C21629519e6.LJJJJLL(model.LIZIZ)) {
            sceneType = SceneType.privacyAwemeOrAuthor;
        } else if (model.LIZIZ.isAwemeFromXiGua()) {
            sceneType = SceneType.xiGua;
        } else {
            VideoControl videoControl = model.LIZIZ.getVideoControl();
            if (videoControl != null && videoControl.timerStatus == 0) {
                sceneType = SceneType.timerAweme;
            } else {
                sceneType = SceneType.others;
            }
        }
        Intrinsics.checkNotNullParameter(sceneType, "<set-?>");
        model.LIZLLL = sceneType;
        return sceneType;
    }
}
