package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.poi.bean.PoiBizCode;
import java.util.NoSuchElementException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pKj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1511740pKj {
    public static final PoiBizCode LIZ(String str) {
        Object obj;
        int i;
        if (str == null) {
            str = "default";
        }
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.be.poi230", "tpoibizcod", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            obj = objCreateFailure;
        }
        for (PoiBizCode poiBizCode : PoiBizCode.values()) {
            if (Intrinsics.areEqual(poiBizCode.bizCode, str)) {
                Result.m1866constructorimpl(poiBizCode);
                obj = poiBizCode;
                boolean zM1872isFailureimpl = Result.m1872isFailureimpl(obj);
                Object obj2 = obj;
                if (zM1872isFailureimpl) {
                    obj2 = null;
                }
                PoiBizCode poiBizCode2 = (PoiBizCode) obj2;
                if (poiBizCode2 == null) {
                    return PoiBizCode.DEFAULT;
                }
                return poiBizCode2;
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }
}
