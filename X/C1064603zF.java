package X;

import android.content.Context;
import android.graphics.Typeface;
import androidx.core.content.res.ResourcesCompat;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.03zF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C1064603zF {
    public static Typeface LIZ;

    public static Typeface LIZ(Context context) {
        if (LIZ == null) {
            synchronized (C1064603zF.class) {
                if (LIZ == null) {
                    try {
                        LIZ = ResourcesCompat.getFont(context, R.font.__res_0x7f090005);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.cam.ut.coi25", "gtypdou2numexbol", "java/lang/Exception", ProfileManager.VERSION);
                        ALog.e("ProfileTypeFaceUtil", e.getMessage());
                    }
                }
            }
        }
        return LIZ;
    }
}
