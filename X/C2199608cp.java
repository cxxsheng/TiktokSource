package X;

import android.graphics.Typeface;
import android.os.Build;
import android.widget.TextView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08cp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2199608cp {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(int i, TextView view) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(view, "view");
        if (Build.VERSION.SDK_INT >= 28) {
            try {
                Typeface typeface = view.getPaint().getTypeface();
                Intrinsics.checkNotNullExpressionValue(typeface, "getTypeface(...)");
                view.getPaint().setTypeface(Typeface.create(typeface, i, false));
                view.postInvalidate();
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.g.bu.uti.tex26", "setWeightOrBold", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Result.m1865boximpl(objCreateFailure);
            return;
        }
        view.setTypeface(null, 0);
    }
}
