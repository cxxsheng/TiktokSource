package X;

import android.content.DialogInterface;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;

/* renamed from: X.0WFW, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WFW implements DialogInterface.OnDismissListener {
    public final DialogInterface.OnDismissListener a;

    public C0WFW(DialogInterface.OnDismissListener onDismissListener) {
        this.a = onDismissListener;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        Object objCreateFailure;
        DialogInterface.OnDismissListener onDismissListener = this.a;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(dialogInterface);
        }
        if (dialogInterface != null) {
            try {
                C1273370j8G.LIZ.getClass();
                C1273390j8I c1273390j8ILIZIZ = C1273370j8G.LIZIZ();
                if (c1273390j8ILIZIZ == null) {
                    objCreateFailure = null;
                } else {
                    String canonicalName = dialogInterface.getClass().getCanonicalName();
                    if (canonicalName == null) {
                        canonicalName = "";
                    }
                    c1273390j8ILIZIZ.LIZ(dialogInterface.hashCode(), 1, canonicalName, dialogInterface.getClass().getSimpleName());
                    objCreateFailure = Unit.INSTANCE;
                }
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.sca8.scenemanager.lis2.SceneOnDismissListener", "odis", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Result.m1865boximpl(objCreateFailure);
        }
    }
}
