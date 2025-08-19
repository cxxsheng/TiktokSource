package X;

import android.app.Application;
import android.content.Context;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_impl.init.FoldInitTaskV2;
import com.ss.android.ugc.aweme.pad_impl.init.FoldInitTaskV2$foldActivityLifecycleCallback$1;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* renamed from: X.0hnN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class RunnableC1221980hnN implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ Function0<Unit> a;
    public final /* synthetic */ FoldInitTaskV2 b;

    public RunnableC1221980hnN(Function0<Unit> function0, FoldInitTaskV2 foldInitTaskV2) {
        this.a = function0;
        this.b = foldInitTaskV2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Application application;
        Application application2;
        if (IFoldCommonServiceDelegate.INSTANCE.isFoldDevice()) {
            this.a.invoke();
            return;
        }
        FoldInitTaskV2$foldActivityLifecycleCallback$1 foldInitTaskV2$foldActivityLifecycleCallback$1 = this.b.d;
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        Context applicationContext = appContextManager.getApplicationContext();
        if ((applicationContext instanceof Application) && (application2 = (Application) applicationContext) != null) {
            application2.unregisterActivityLifecycleCallbacks(foldInitTaskV2$foldActivityLifecycleCallback$1);
        }
        ComponentCallbacksC1221960hnL componentCallbacksC1221960hnL = this.b.e;
        Context applicationContext2 = appContextManager.getApplicationContext();
        if (!(applicationContext2 instanceof Application) || (application = (Application) applicationContext2) == null) {
            return;
        }
        application.unregisterComponentCallbacks(componentCallbacksC1221960hnL);
    }
}
