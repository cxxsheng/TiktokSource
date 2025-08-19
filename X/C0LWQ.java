package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Type;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LWQ, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0LWQ {
    public static final /* synthetic */ int LIZ = 0;

    public static Object LIZ(Object obj, Type type) {
        Intrinsics.checkNotNullParameter(type, "type");
        try {
            return C2268221DjV.LIZ().LJJLIIIJLJLI().getGson().fromJson(C2268221DjV.LIZ().LJJLIIIJLJLI().getGson().toJson(obj), type);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.sub9.ui.v2.DeepCopyUtils", "deecop", "java/lang/Exception", ProfileManager.VERSION);
            throw new IllegalStateException("Failed to deep copy via GSON", e);
        }
    }
}
