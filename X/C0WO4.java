package X;

import com.GlobalProxyLancet;
import com.bytedance.bdturing.livedetect.camera.ImageDataWrapper;
import com.bytedance.bdturing.livedetect.camera.ImageUtil;
import com.bytedance.bdturing.livedetect.view.LiveDetectView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.idelegate.IContextGetter;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* renamed from: X.0WO4, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WO4 extends TransmitThread {
    public CallbackRunnable _d_p;
    public C0WMF v;
    public final ArrayBlockingQueue<C0X8L> u = new ArrayBlockingQueue<>(1);
    public final AtomicBoolean w = new AtomicBoolean(true);
    public final AtomicBoolean x = new AtomicBoolean(false);

    @Override // com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread, com.ss.android.ugc.bytex.pthread.base.proxy.PthreadThreadV2, java.lang.Thread, java.lang.Runnable
    public final void run() {
        try {
            StackCarrier.replay((IContextGetter) this);
            LIZLLL();
        } finally {
            StackCarrier.restore((IContextGetter) this);
        }
    }

    public final void LIZLLL() throws InterruptedException {
        while (!this.x.get()) {
            try {
                C0X8L c0x8lTake = this.u.take();
                this.w.set(false);
                long jCurrentTimeMillis = System.currentTimeMillis();
                ImageDataWrapper imageDataWrapperBuildBitmap = ImageUtil.buildBitmap(c0x8lTake);
                JSONObject jSONObject = new JSONObject();
                C01ZZ.LIZIZ("convert_camera_data_time_use", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), jSONObject);
                C0WMF c0wmf = this.v;
                if (c0wmf != null && imageDataWrapperBuildBitmap != null && imageDataWrapperBuildBitmap.bitmap != null) {
                    ((LiveDetectView) c0wmf).LIZLLL(imageDataWrapperBuildBitmap, jSONObject);
                }
                this.w.set(true);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bdt.liv283.cam1.cam16", "com_bytedance_bdturing_livedetect_camera_CameraImageHandleTask_fork_by_async_run", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public C0WO4(C0WMF c0wmf) {
        this.v = c0wmf;
        ThreadMethodProxy.setName(this, "turing_live_detect");
    }

    public final void LJ(C0X8L c0x8l) {
        try {
            if (this.u.isEmpty() && this.w.get()) {
                this.u.put(c0x8l);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.liv283.cam1.cam16", "puim", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
