package X;

import Y.AConsumerS125S0100000_38;
import android.app.Activity;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.router.SmartRouter;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.11Ez, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19511011Ez extends C11F1 {
    public Disposable LIZJ;
    public boolean LIZLLL;
    public C856600XcF LJ;

    public final void LIZ() {
        C11F5 c11f5;
        String strLIZIZ;
        String strLIZIZ2;
        AppMonitor appMonitor = AppMonitor.INSTANCE;
        Activity currentActivity = appMonitor.getCurrentActivity();
        if (!this.LIZLLL && (c11f5 = this.LIZ) != null && (strLIZIZ = c11f5.LIZIZ()) != null && (!StringsKt__StringsKt.isBlank(strLIZIZ)) && currentActivity != null) {
            this.LIZIZ = true;
            this.LIZLLL = true;
            C11F5 c11f52 = this.LIZ;
            if (c11f52 != null) {
                strLIZIZ2 = c11f52.LIZIZ();
            } else {
                strLIZIZ2 = null;
            }
            SmartRouter.buildRoute(currentActivity, strLIZIZ2).open();
            this.LIZJ = appMonitor.getActivityDestoryedOb().subscribe(new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(this, 718), 119));
        }
    }
}
