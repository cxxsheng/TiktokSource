package X;

import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14U9, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C14U9 {
    public static C20517915Ag LIZ(Context context, C966080b8d data) {
        Object objCreateFailure;
        Class cls;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(data, "data");
        C0XW1 c0xw1 = new C0XW1(context, data.LIZ(), data.LIZIZ());
        try {
            Map<String, C14U8> map = C20518215Aj.LIZ;
            C14U8 c14u8 = (C14U8) ((LinkedHashMap) C20518215Aj.LIZ).get(data.LIZ());
            if (c14u8 == null || (cls = c14u8.LIZ) == null) {
                cls = C20517915Ag.class;
            }
            objCreateFailure = (C20517915Ag) cls.getConstructor(C0XW1.class).newInstance(c0xw1);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ho.cta.top41", "buent", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        return (C20517915Ag) objCreateFailure;
    }
}
