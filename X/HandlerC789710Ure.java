package X;

import android.os.Message;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ure, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class HandlerC789710Ure<T> extends HandlerC788360UpT {

    /* renamed from: t, reason: collision with root package name */
    public Function0<Unit> f2323t;
    public Function1<? super T, Unit> u;
    public boolean v;

    @Override // X.HandlerC788360UpT, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.HandlerC788360UpT
    public final void destroy() {
        super.destroy();
        this.u = null;
        this.f2323t = null;
    }

    public final void LJI(T t2) {
        if (this.s || this.v) {
            return;
        }
        QmiHandler.removeMessages2(this, 1);
        obtainMessage(2, t2).sendToTarget();
    }

    public final void LJII(long j) {
        if (this.s || j <= 0) {
            return;
        }
        QmiHandler.removeMessages2(this, 1);
        sendEmptyMessageDelayed(1, j);
    }

    @Override // android.os.Handler
    public final void handleMessage(Message msg) {
        try {
            StackCarrier.replay(msg);
            Intrinsics.checkNotNullParameter(msg, "msg");
            int i = msg.what;
            if (i == 2) {
                Object obj = msg.obj;
                if (obj == null) {
                    obj = null;
                }
                this.v = true;
                Function1<? super T, Unit> function1 = this.u;
                if (function1 != null) {
                    function1.invoke(obj);
                }
                destroy();
            } else if (i == 1) {
                Function0<Unit> function0 = this.f2323t;
                if (function0 != null) {
                    function0.invoke();
                }
                destroy();
            }
        } finally {
            StackCarrier.restore();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerC789710Ure(LifecycleOwner lifecycleOwner, Function0<Unit> function0, Function1<? super T, Unit> function1) {
        super(lifecycleOwner);
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.f2323t = function0;
        this.u = function1;
    }
}
