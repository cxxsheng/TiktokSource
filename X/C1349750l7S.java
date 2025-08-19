package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.music.model.Music;
import org.json.JSONObject;

/* renamed from: X.0l7S, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1349750l7S {
    public static final C1349750l7S LIZ = new C1349750l7S();

    public final boolean LIZ(Music music) {
        String extra;
        boolean z = false;
        if (music != null && (extra = music.getExtra()) != null && extra.length() > 0) {
            try {
                z = JSONObjectProtectorUtils.getBoolean(new JSONObject(extra), "mini_luna");
                return z;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ds.lun.min94", "gusemilun", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        return z;
    }
}
