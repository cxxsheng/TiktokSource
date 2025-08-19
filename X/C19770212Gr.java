package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.functions.Function1;

/* renamed from: X.12Gr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19770212Gr {
    public static final void LIZ(Object obj, Function1 function1) {
        try {
            function1.invoke(obj);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.out.ut.UtilsKt", "safeApply", "java/lang/Exception", ProfileManager.VERSION);
            C12HT.LIZ(e);
        }
    }
}
