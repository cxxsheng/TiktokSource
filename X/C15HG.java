package X;

import com.ss.android.ugc.aweme.im.service.experiment.ImPushGuideUnificationExp;
import com.ss.android.ugc.aweme.im.service.experiment.PushGuidePsortExperiment;
import com.ss.android.ugc.aweme.im.service.experiment.PushGuidePsortShowExperiment;
import kotlin.Lazy;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15HG, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15HG {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final boolean LIZ() {
        if (LIZIZ()) {
            Lazy lazy = PushGuidePsortShowExperiment.LIZ;
            if (((Boolean) PushGuidePsortShowExperiment.LIZ.getValue()).booleanValue()) {
                return true;
            }
            return false;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LIZIZ() {
        if (((Boolean) PushGuidePsortExperiment.LIZ.getValue()).booleanValue() && ImPushGuideUnificationExp.LIZIZ().getMsg_tab_banner_use_psort()) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final void LIZJ(String permissionScene) {
        String str;
        Intrinsics.checkNotNullParameter(permissionScene, "permissionScene");
        switch (permissionScene.hashCode()) {
            case 116895231:
                str = "back_to_message_tab_from_chat";
                break;
            case 1380946491:
                str = "enter_friend_tab";
                break;
            case 1893626998:
                str = "enter_message_tab";
                break;
            case 2042373255:
                str = "after_share_im";
                break;
            default:
                return;
        }
        permissionScene.equals(str);
    }
}
