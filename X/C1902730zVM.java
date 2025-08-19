package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.librarian.Librarian;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;

/* renamed from: X.0zVM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1902730zVM {
    public final synchronized void LIZ() {
        Object objCreateFailure;
        if (!C1902740zVN.LIZ) {
            C1902740zVN.LIZ = true;
            try {
                Librarian.LIZLLL("ExtractorJni");
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.mediaprocessors.ext10.ExtractorNativeLibsLoader$Companion", "lolib", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Result.m1869exceptionOrNullimpl(objCreateFailure);
        }
    }
}
