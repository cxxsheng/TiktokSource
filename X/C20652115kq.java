package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15kq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20652115kq {
    public static C20652015kp LIZ(String str) {
        if (str == null) {
            return new C20652015kp(null, null);
        }
        try {
            Object objFromJson = GsonUtil.fromJson(str, (Class<Object>) C20652015kp.class);
            Intrinsics.checkNotNull(objFromJson);
            return (C20652015kp) objFromJson;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sha.dow5.dow69", "gdow1gra4shi", "java/lang/Exception", ProfileManager.VERSION);
            return new C20652015kp(null, null);
        }
    }
}
