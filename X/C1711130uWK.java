package X;

import android.content.Context;
import android.content.res.Configuration;
import android.view.ContextThemeWrapper;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uWK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1711130uWK implements ByteXGenericLifecycleObserver {
    public final FragmentActivity a;
    public final Context b;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        C1711140uWL.LIZ.remove(this.a);
    }

    public C1711130uWK(FragmentActivity activity) {
        Context contextThemeWrapper;
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.a = activity;
        try {
            Configuration configuration = new Configuration(activity.getResources().getConfiguration());
            C1711320uWd c1711320uWd = C1710810uVo.LIZ;
            Object objLIZ = c1711320uWd.LIZ(configuration);
            Intrinsics.checkNotNull(objLIZ, "null cannot be cast to non-null type kotlin.Int");
            int iIntValue = ((Integer) objLIZ).intValue();
            int i = C1711140uWL.LIZIZ;
            C1711140uWL.LIZIZ = i + 1;
            c1711320uWd.LIZIZ(configuration, Integer.valueOf(iIntValue + i));
            Context contextCreateConfigurationContext = activity.createConfigurationContext(configuration);
            Object objLIZ2 = C1710810uVo.LIZIZ.LIZ(activity, new Object[0]);
            Intrinsics.checkNotNull(objLIZ2, "null cannot be cast to non-null type kotlin.Int");
            contextThemeWrapper = new ContextThemeWrapper(contextCreateConfigurationContext, ((Integer) objLIZ2).intValue());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.pre1.nit2", "buwra1", "java/lang/Exception", ProfileManager.VERSION);
            contextThemeWrapper = this.a;
        }
        this.b = contextThemeWrapper;
        this.a.getLifecycle().addObserver(this);
    }
}
