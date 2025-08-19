package X;

import android.os.Handler;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "辐条闭环基建实验，已迁移至新架构，全量后删")
/* renamed from: X.0LpE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C558890LpE implements ByteXGenericLifecycleObserver {
    public final Lazy a;
    public final AtomicBoolean b;
    public final List<Long> c;
    public final List<String> d;
    public final HashMap<String, UrlModel> e;
    public final Lazy f;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onDestroy() {
        IMLog.LIZIZ("IMGroupTopBanner", "onDestroy");
        QmiHandler.removeCallbacks2((Handler) this.a.getValue(), (Runnable) this.f.getValue());
        IMLog.LIZIZ("IMGroupTopBanner", "dismiss");
        this.b.set(false);
    }

    public C558890LpE(FragmentActivity context, LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.a = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS310S0000000_13.get$arr$(204));
        this.b = new AtomicBoolean(false);
        this.c = new ArrayList();
        this.d = new ArrayList();
        this.e = new HashMap<>();
        lifecycleOwner.getLifecycle().addObserver(this);
        this.f = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS844S0100000_13(this, 291));
    }
}
