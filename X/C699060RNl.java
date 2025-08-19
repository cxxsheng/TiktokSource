package X;

import android.app.Activity;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.ChangeDuetLayoutJudge;
import com.ss.android.ugc.aweme.shortvideo.CameraComponentModel;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.android.ugc.tools.view.widget.CukaieToast;

/* renamed from: X.0RNl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C699060RNl {
    public static void onEvent(Activity activity, CameraComponentModel cameraComponentModel, C0R5H c0r5h, boolean z, boolean z2, boolean z3) {
        String string;
        if (ChangeDuetLayoutJudge.supportChangeDuetLayout(cameraComponentModel, z) || z2) {
            int i = c0r5h.LIZ;
            if (i != 1) {
                if (i == 2) {
                    CukaieManifest.LJFF().i("SetMicrophoneStateEventHandler isMuted true");
                    cameraComponentModel.n = true;
                    return;
                }
                return;
            }
            CukaieManifest.LJFF().i("SetMicrophoneStateEventHandler isMuted false");
            cameraComponentModel.n = false;
            if (!z3) {
                return;
            }
            CukaieToast.LJ.getClass();
            if (activity != null) {
                string = activity.getString(R.string.__res_0x7f117351);
            } else {
                string = null;
            }
            new CukaieToast(activity, string, 1, 3).LIZ();
        }
    }
}
