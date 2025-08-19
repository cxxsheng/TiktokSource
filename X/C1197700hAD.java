package X;

import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.search.vision.ScanPageParams;
import com.ss.android.ugc.aweme.utils.GsonUtil;

/* renamed from: X.0hAD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1197700hAD {
    public static ScanPageParams LIZ(FragmentActivity fragmentActivity) {
        Intent intent;
        String stringExtra;
        if (fragmentActivity != null && (intent = fragmentActivity.getIntent()) != null && (stringExtra = intent.getStringExtra("search_scan_params")) != null) {
            try {
                return (ScanPageParams) GsonUtil.fromJson(stringExtra, ScanPageParams.class);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis.sca49", "gscapagp", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return null;
    }
}
