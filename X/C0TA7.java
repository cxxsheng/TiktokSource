package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.publish.InfiniPublishExpOptExperiments$MixedMaterialsDontSupportHighQualityCompileSwitch;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TA7, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TA7 {
    public static final String LIZ() {
        int i = Keva.getRepo("TOOLS_PUBLISH_REPO_NAME").getInt("USER_HD_VIDEO_SWITCH_SETTING", 0);
        if (i != 0) {
            if (i != 1) {
                return "0";
            }
            return ProfileManager.VERSION;
        }
        if (!C3184015f.LIZ() && !C705100ReT.LIZ() && !C746510T9y.LIZIZ) {
            return "d0";
        }
        return "d1";
    }

    public static final boolean LIZLLL(VideoPublishEditModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        if (C3210016f.LIZ() && LIZIZ(model)) {
            return true;
        }
        C753160TZn.LIZ();
        return false;
    }

    public static final boolean LJ(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        if ((((Boolean) InfiniPublishExpOptExperiments$MixedMaterialsDontSupportHighQualityCompileSwitch.LIZ.getValue()).booleanValue() && !CreationReviewerExtKt.g(creationData)) || !C3210016f.LIZ() || !LIZJ(creationData)) {
            return false;
        }
        return true;
    }

    public static final boolean LIZIZ(VideoPublishEditModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        int i = Keva.getRepo("TOOLS_PUBLISH_REPO_NAME").getInt("USER_HD_VIDEO_SWITCH_SETTING", 0);
        C0GHI c0ghi = C0GHI.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HDSwitchStatus -> ");
        sb.append(i);
        C1G59.LJIILIIL(c0ghi, StringBuilderCache.release(sb));
        if (i != 0) {
            if (i == 1) {
                return true;
            }
        } else if (C3184015f.LIZ() || C705100ReT.LIZ() || C746510T9y.LIZ(model)) {
            return true;
        }
        return false;
    }

    public static final boolean LIZJ(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        int i = Keva.getRepo("TOOLS_PUBLISH_REPO_NAME").getInt("USER_HD_VIDEO_SWITCH_SETTING", 0);
        C0GHI c0ghi = C0GHI.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HDSwitchStatus -> ");
        sb.append(i);
        C1G59.LJIILIIL(c0ghi, StringBuilderCache.release(sb));
        if (i != 0) {
            if (i == 1) {
                return true;
            }
        } else if (C3184015f.LIZ() || C705100ReT.LIZ() || C746510T9y.LIZIZ(creationData)) {
            return true;
        }
        return false;
    }
}
