package X;

import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.alligator.tools.now.camera.viewmodel.NowCameraStageViewModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0w6a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1772050w6a {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(FragmentActivity fragmentActivity, NowCameraStageViewModel nowCameraStageViewModel) {
        C942780aX3 c942780aX3 = new C942780aX3();
        Intrinsics.checkNotNull(c942780aX3);
        C1771760w67.LIZ(c942780aX3, fragmentActivity, nowCameraStageViewModel, null);
        String strLJFF = C1795780wir.LIZ().getRelationService().LJFF(fragmentActivity);
        if (strLJFF.length() > 0) {
            c942780aX3.LIZLLL("my_notes_cell_publish", strLJFF);
        }
        C1771900w6L.LIZ("enter_moment_camera_tab", c942780aX3.LIZ);
    }

    public static void LIZIZ(FragmentActivity fragmentActivity, String subTab, String enterMethod) {
        Intent intent;
        Intrinsics.checkNotNullParameter(subTab, "subTab");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        C942780aX3 c942780aX3 = new C942780aX3();
        String stringExtra = null;
        if (fragmentActivity != null && (intent = fragmentActivity.getIntent()) != null) {
            stringExtra = intent.getStringExtra("enter_from");
        }
        c942780aX3.LIZLLL("enter_from", stringExtra);
        c942780aX3.LIZLLL("camera_tab", "notes");
        c942780aX3.LIZLLL("camera_subtab", subTab);
        c942780aX3.LIZLLL("camera_tab_enter_method", enterMethod);
        String strLJFF = C1795780wir.LIZ().getRelationService().LJFF(fragmentActivity);
        if (strLJFF.length() > 0) {
            c942780aX3.LIZLLL("my_notes_cell_publish", strLJFF);
        }
        C1771900w6L.LIZ("enter_moment_camera_subtab", c942780aX3.LIZ);
    }

    public static void LIZJ(FragmentActivity fragmentActivity, String subTab, String cancelMethod, int i) {
        Intent intent;
        Intrinsics.checkNotNullParameter(subTab, "subTab");
        Intrinsics.checkNotNullParameter(cancelMethod, "cancelMethod");
        C942780aX3 c942780aX3 = new C942780aX3();
        String stringExtra = null;
        if (fragmentActivity != null && (intent = fragmentActivity.getIntent()) != null) {
            stringExtra = intent.getStringExtra("enter_from");
        }
        c942780aX3.LIZLLL("enter_from", stringExtra);
        c942780aX3.LIZLLL("camera_tab", "notes");
        c942780aX3.LIZLLL("camera_subtab", subTab);
        c942780aX3.LIZ(i, "voice_duration");
        c942780aX3.LIZLLL("cancel_method", cancelMethod);
        String strLJFF = C1795780wir.LIZ().getRelationService().LJFF(fragmentActivity);
        if (strLJFF.length() > 0) {
            c942780aX3.LIZLLL("my_notes_cell_publish", strLJFF);
        }
        C1771900w6L.LIZ("voice_moment_cancel_recording", c942780aX3.LIZ);
    }
}
