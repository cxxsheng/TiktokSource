package X;

import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0BKy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C290730BKy {
    @JvmStatic
    public static final Room LIZ(String str) {
        if (str == null) {
            return null;
        }
        try {
            return (Room) GsonProtectorUtils.fromJson(GsonHelper.get(), str, Room.class);
        } catch (RuntimeException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.uti.liv330", "convertString2LiveRoom", "java/lang/RuntimeException", ProfileManager.VERSION);
            return null;
        }
    }
}
