package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02A9, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02A9 {
    @JvmStatic
    public static final String LIZJ(Object obj) {
        Object objCreateFailure;
        try {
            objCreateFailure = C02A8.LIZJ(obj);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.ut.saf5", "tj", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        return (String) objCreateFailure;
    }

    @JvmStatic
    public static final <T> T LIZ(String str, Class<T> clazz) {
        Object objLIZ;
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        if (str == null) {
            objLIZ = (T) null;
        } else {
            try {
                objLIZ = C02A8.LIZ(str, clazz);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.ut.saf5", "fj", "java/lang/Throwable", ProfileManager.VERSION);
                objLIZ = (T) ResultKt.createFailure(th);
                Result.m1866constructorimpl(objLIZ);
            }
        }
        Result.m1866constructorimpl(objLIZ);
        if (Result.m1872isFailureimpl(objLIZ)) {
            return null;
        }
        return (T) objLIZ;
    }

    @JvmStatic
    public static final List LIZIZ(Class arrayClass, String str) {
        Object arrayList;
        Intrinsics.checkNotNullParameter(arrayClass, "arrayClass");
        Object obj = null;
        if (str == null) {
            arrayList = null;
        } else {
            try {
                Object[] objArr = (Object[]) GsonProtectorUtils.fromJson(C02A8.LIZIZ(), str, arrayClass);
                if (objArr == null) {
                    arrayList = new ArrayList();
                } else {
                    arrayList = new ArrayList(Arrays.asList(objArr));
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.ut.saf5", "fjar", "java/lang/Throwable", ProfileManager.VERSION);
                arrayList = ResultKt.createFailure(th);
                Result.m1866constructorimpl(arrayList);
            }
        }
        Result.m1866constructorimpl(arrayList);
        if (!Result.m1872isFailureimpl(arrayList)) {
            obj = arrayList;
        }
        return (List) obj;
    }
}
