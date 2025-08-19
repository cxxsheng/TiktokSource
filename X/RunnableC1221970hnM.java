package X;

import android.app.Application;
import android.content.Context;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_impl.init.FoldInitTask;
import com.ss.android.ugc.aweme.pad_impl.init.FoldInitTask$foldActivityLifecycleCallback$1;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* renamed from: X.0hnM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class RunnableC1221970hnM implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ Function0<Unit> a;
    public final /* synthetic */ FoldInitTask b;

    public RunnableC1221970hnM(Function0<Unit> function0, FoldInitTask foldInitTask) {
        this.a = function0;
        this.b = foldInitTask;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Application application;
        Application application2;
        if (IFoldCommonServiceDelegate.INSTANCE.isFoldDevice()) {
            this.a.invoke();
            return;
        }
        FoldInitTask$foldActivityLifecycleCallback$1 foldInitTask$foldActivityLifecycleCallback$1 = this.b.c;
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        Context applicationContext = appContextManager.getApplicationContext();
        if ((applicationContext instanceof Application) && (application2 = (Application) applicationContext) != null) {
            application2.unregisterActivityLifecycleCallbacks(foldInitTask$foldActivityLifecycleCallback$1);
        }
        ComponentCallbacksC1221950hnK componentCallbacksC1221950hnK = this.b.d;
        Context applicationContext2 = appContextManager.getApplicationContext();
        if (!(applicationContext2 instanceof Application) || (application = (Application) applicationContext2) == null) {
            return;
        }
        application.unregisterComponentCallbacks(componentCallbacksC1221950hnK);
    }
}
