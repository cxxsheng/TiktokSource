package X;

import O.O;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0202, reason: invalid class name */
/* loaded from: classes.dex */
public final class AnonymousClass0202 {
    public static final Object LIZ(Class clazz, Object data) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        try {
            return GsonUtil.fromJson(data.toString(), clazz);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ug.exp.ut.gso5", "fj", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.log(6, "GsonUtil", O.C("parse settings error, the message is ", e.getMessage()));
            return null;
        }
    }
}
