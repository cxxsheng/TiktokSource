package X;

import android.os.Build;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;

/* renamed from: X.0X7J, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0X7J extends TransmitHandler implements ByteXGenericLifecycleObserver {
    public static final String[] u = {"SM-G9500", "SM-G9550", "SM-G9600", "SM-G9608", "SM-G9650", "SM-N9500"};
    public static C0X7J v;
    public View r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public final boolean f2429t;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume(lifecycleOwner);
        } else if (event == Lifecycle.Event.ON_PAUSE) {
            onPause();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public void onPause() {
        LJII(false);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onDestroy() {
        if (QmiHandler.hasMessages2(this, 1)) {
            QmiHandler.removeMessages2(this, 1);
        }
        this.r = null;
    }

    public static C0X7J LJI() {
        if (v == null) {
            C0X7J c0x7j = new C0X7J();
            QmiHandler.setName2(c0x7j, "TabAlphaController_get_sSelf");
            v = c0x7j;
        }
        return v;
    }

    public C0X7J() {
        if (TextUtils.equals("samsung", Build.BRAND.toLowerCase())) {
            for (String str : u) {
                if (TextUtils.equals(str, Build.MODEL)) {
                    this.f2429t = true;
                    return;
                }
            }
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public void onResume(LifecycleOwner lifecycleOwner) {
        LJII(true);
    }

    public final void LJII(boolean z) {
        if (this.r != null && this.f2429t) {
            if (z && !this.s) {
                if (!QmiHandler.hasMessages2(this, 1)) {
                    sendEmptyMessageDelayed(1, 1200000L);
                }
            } else {
                if (!QmiHandler.hasMessages2(this, 1)) {
                    return;
                }
                QmiHandler.removeMessages2(this, 1);
            }
        }
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        View view;
        try {
            StackCarrier.replay(message);
            if (message.what == 1 && (view = this.r) != null && !this.s) {
                view.setAlpha(view.getAlpha() / 2.0f);
                this.s = true;
            }
        } finally {
            StackCarrier.restore();
        }
    }
}
