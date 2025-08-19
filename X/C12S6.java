package X;

import android.graphics.Rect;
import com.bytedance.scx.engine.sc.unity.unity2021.SoftInputDialog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12S6, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12S6 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C12SD a;

    public C12S6(C12SD c12sd) {
        this.a = c12sd;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.LIZJ.reportSoftInputArea(new Rect());
        this.a.LIZJ.reportSoftInputIsVisible(false);
        SoftInputDialog softInputDialog = this.a.LIZLLL;
        if (softInputDialog != null) {
            Intrinsics.checkNotNull(softInputDialog);
            softInputDialog.dismiss();
            C12SD c12sd = this.a;
            c12sd.LIZLLL = null;
            c12sd.LIZJ.nativeReportKeyboardConfigChanged();
        }
    }
}
