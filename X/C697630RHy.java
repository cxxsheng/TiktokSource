package X;

import android.os.Looper;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.shortvideo.ui.task.ITask;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RHy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C697630RHy implements ITask, ByteXGenericLifecycleObserver {
    public final LifecycleOwner a;
    public final Function0<Unit> b;
    public final HandlerC285110Azi c;

    @Override // com.ss.android.ugc.aweme.shortvideo.ui.task.ITask
    public final boolean directlyRun() {
        return true;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.ui.task.ITask
    public final void run() {
        if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            this.b.invoke();
        } else {
            this.c.post(new Runnable() { // from class: X.0RI7
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.b.invoke();
                }
            });
        }
    }

    public C697630RHy(LifecycleOwner lifecycle, Function0<Unit> fetchStickerData) {
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        Intrinsics.checkNotNullParameter(fetchStickerData, "fetchStickerData");
        this.a = lifecycle;
        this.b = fetchStickerData;
        HandlerC285110Azi handlerC285110Azi = new HandlerC285110Azi(lifecycle);
        QmiHandler.setName2(handlerC285110Azi, "StickerDataFetchTask_<init>_mSafeHandler");
        this.c = handlerC285110Azi;
    }
}
