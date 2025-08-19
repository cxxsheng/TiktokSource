package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LGH, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0LGH {
    public static C0LGG LIZ(String str) {
        try {
            Object objFromJson = GsonUtil.fromJson(str, (Class<Object>) C0LGG.class);
            Intrinsics.checkNotNull(objFromJson);
            return (C0LGG) objFromJson;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.sha.ope112", "tshex", "java/lang/Exception", ProfileManager.VERSION);
            return new C0LGG();
        }
    }
}
