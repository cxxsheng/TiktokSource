package X;

import android.text.TextUtils;
import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RtT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C714400RtT {
    public static final void LIZIZ(View view) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(view, "<this>");
        try {
            objCreateFailure = Boolean.valueOf(view.performHapticFeedback(0, 2));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.u.a.ed.pre2.ext2.nle8", "saf1per1hapfee", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Result.m1869exceptionOrNullimpl(objCreateFailure);
        Boolean bool = Boolean.FALSE;
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = bool;
        }
        ((Boolean) objCreateFailure).booleanValue();
    }

    public static final NLETrack LIZ(NLEModel nLEModel, String str) {
        Intrinsics.checkNotNullParameter(nLEModel, "<this>");
        if (str == null || TextUtils.isEmpty(str)) {
            return null;
        }
        ArrayList<NLETrack> arrayListLJJLIIIJL = nLEModel.LJJLIIIJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
        Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
        while (it.hasNext()) {
            NLETrack next = it.next();
            if (next.LJJJJZ(str) != null) {
                return next;
            }
        }
        return null;
    }
}
