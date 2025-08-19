package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;

/* renamed from: X.11T9, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11T9 implements ByteXGenericLifecycleObserver {
    public boolean a;
    public boolean b;
    public boolean c;
    public boolean d = true;
    public boolean e = true;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
            return;
        }
        if (event == Lifecycle.Event.ON_PAUSE) {
            onPause();
        } else if (event == Lifecycle.Event.ON_STOP) {
            onStop();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public final void onStop() {
        GameCPLogger.LIZ("gamecp_InstallChainReporter", "onStop");
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        this.c = true;
        GameCPLogger.LIZ("gamecp_InstallChainReporter", "onDestroy");
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onPause() {
        this.b = true;
        this.e = false;
        GameCPLogger.LIZ("gamecp_InstallChainReporter", "onPause");
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        if (this.d) {
            GameCPLogger.LIZ("gamecp_InstallChainReporter", "isFirst，设置监听时回调先忽略");
            this.d = false;
        } else {
            this.a = true;
            this.e = true;
            GameCPLogger.LIZ("gamecp_InstallChainReporter", "onResume");
        }
    }
}
