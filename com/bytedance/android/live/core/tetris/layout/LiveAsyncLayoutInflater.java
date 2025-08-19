package com.bytedance.android.live.core.tetris.layout;

import X.C2283251EIm;
import X.C2283281EIp;
import X.C2283301EIr;
import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.tetris.utils.TetrisOptABHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public class LiveAsyncLayoutInflater {
    public final C2283251EIm LIZ;
    public final C2283281EIp LIZIZ;
    public final TransmitHandler LIZJ;

    public interface OnInflateFinishedListener {
        void onInflateFinished(View view, int i, ViewGroup viewGroup);
    }

    public LiveAsyncLayoutInflater(Context context) {
        Handler.Callback callback = new Handler.Callback() { // from class: X.1EIq
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LIZ(message);
                    StackCarrier.restore();
                    return true;
                } catch (Throwable th) {
                    StackCarrier.restore();
                    throw th;
                }
            }

            public final void LIZ(Message message) {
                WeakReference<ViewGroup> weakReference;
                C2283301EIr c2283301EIr = (C2283301EIr) message.obj;
                ViewGroup viewGroup = c2283301EIr.LIZLLL;
                Boolean fixLeak = TetrisOptABHelper.LIZIZ;
                Intrinsics.checkNotNullExpressionValue(fixLeak, "fixLeak");
                if (fixLeak.booleanValue() && (weakReference = c2283301EIr.LIZJ) != null) {
                    viewGroup = weakReference.get();
                }
                if (c2283301EIr.LJFF == null) {
                    c2283301EIr.LJFF = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(this.a.LIZ, c2283301EIr.LJ, viewGroup, false);
                }
                View view = c2283301EIr.LJFF;
                if (view != null) {
                    c2283301EIr.LJI.onInflateFinished(view, c2283301EIr.LJ, viewGroup);
                }
                C2283281EIp c2283281EIp = this.a.LIZIZ;
                c2283281EIp.getClass();
                c2283301EIr.LJI = null;
                c2283301EIr.LIZ = null;
                c2283301EIr.LIZIZ = null;
                c2283301EIr.LIZJ = null;
                c2283301EIr.LIZLLL = null;
                c2283301EIr.LJ = 0;
                c2283301EIr.LJFF = null;
                c2283281EIp.v.release(c2283301EIr);
            }
        };
        this.LIZ = new C2283251EIm(context);
        this.LIZIZ = C2283281EIp.w;
        TransmitHandler transmitHandler = new TransmitHandler(callback);
        QmiHandler.setName2(transmitHandler, "LiveAsyncLayoutInflater_<init>_mHandler");
        this.LIZJ = transmitHandler;
    }

    public void inflate(int i, ViewGroup viewGroup, OnInflateFinishedListener onInflateFinishedListener) throws InterruptedException {
        if (onInflateFinishedListener != null) {
            C2283301EIr c2283301EIrAcquire = this.LIZIZ.v.acquire();
            if (c2283301EIrAcquire == null) {
                c2283301EIrAcquire = new C2283301EIr();
            }
            Boolean fixLeak = TetrisOptABHelper.LIZIZ;
            Intrinsics.checkNotNullExpressionValue(fixLeak, "fixLeak");
            if (fixLeak.booleanValue()) {
                c2283301EIrAcquire.LIZIZ = new WeakReference<>(this);
                c2283301EIrAcquire.LIZJ = new WeakReference<>(viewGroup);
            } else {
                c2283301EIrAcquire.LIZ = this;
                c2283301EIrAcquire.LIZLLL = viewGroup;
            }
            c2283301EIrAcquire.LJ = i;
            c2283301EIrAcquire.LJI = onInflateFinishedListener;
            C2283281EIp c2283281EIp = this.LIZIZ;
            c2283281EIp.getClass();
            try {
                c2283281EIp.u.put(c2283301EIrAcquire);
                return;
            } catch (InterruptedException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.co.tet.lay.liv55", "enq", "java/lang/InterruptedException", ProfileManager.VERSION);
                return;
            }
        }
        throw new NullPointerException("callback argument may not be null!");
    }
}
