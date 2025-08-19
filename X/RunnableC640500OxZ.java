package X;

import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import com.ss.avframework.effect.EffectWrapper;
import com.ss.avframework.utils.TimeUtils;
import com.ss.bytertc.engine.video.IVideoFrame;
import java.nio.ByteBuffer;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* renamed from: X.0OxZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public class RunnableC640500OxZ implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ int a;
    public final /* synthetic */ String[] b;
    public final /* synthetic */ IVideoFrame[] c;
    public final /* synthetic */ C640520Oxb d;

    @Override // java.lang.Runnable
    public final void run() {
        Handler handler;
        for (int i = 0; i < this.a; i++) {
            final String str = this.b[i];
            final IVideoFrame iVideoFrame = this.c[i];
            if (!((ConcurrentHashMap) this.d.LIZ.b.LJJLIIIJLJLI).containsKey(str)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ConsumerVideoDispatcher_");
                sb.append(str);
                PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2(StringBuilderCache.release(sb));
                ((ConcurrentHashMap) this.d.LIZ.b.LJJLIIIJLJLI).put(str, pthreadHandlerThreadV2);
                ThreadMethodProxy.start(pthreadHandlerThreadV2);
                TransmitHandler transmitHandler = new TransmitHandler(pthreadHandlerThreadV2.getLooper());
                QmiHandler.setName2(transmitHandler, "ClientImpl$99$1$1_run_curVideoDispatcherHandler");
                ((ConcurrentHashMap) this.d.LIZ.b.LJJLIIIJLLLLLLLZ).put(str, transmitHandler);
            }
            Set<String> set = this.d.LIZ.b.LJJLIIIJL;
            if (set == null || !set.contains(str) || (handler = (Handler) ((ConcurrentHashMap) this.d.LIZ.b.LJJLIIIJLLLLLLLZ).get(str)) == null || handler.getLooper() == null || !handler.post(new Runnable() { // from class: X.0OxY
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String stringFromByteBuffer;
                    if (((ConcurrentHashMap) this.c.d.LIZ.b.LJIJJ).containsKey(str)) {
                        ((C640280OxD) ((ConcurrentHashMap) this.c.d.LIZ.b.LJIJJ).get(str)).onFrame(iVideoFrame);
                        ByteBuffer byteBufferSeiData = iVideoFrame.seiData();
                        if (byteBufferSeiData != null && this.c.d.LIZ.b.LJJLIIJ && (stringFromByteBuffer = EffectWrapper.AlgorithmResult.parseStringFromByteBuffer(0, byteBufferSeiData)) != null) {
                            try {
                                if (new JSONObject(stringFromByteBuffer).has("ktv_sei")) {
                                    TimeUtils.nanoTime();
                                    C641090OyW c641090OyW = this.c.d.LIZ.b;
                                    int iLJII = c641090OyW.LIZIZ.LJII(c641090OyW.LJJJJZI);
                                    C641090OyW c641090OyW2 = this.c.d.LIZ.b;
                                    c641090OyW2.LIZIZ.LJI(iLJII, c641090OyW2.LJJJJZI, byteBufferSeiData);
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.liv6.ClientImpl$99$1$1$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            }
                        }
                    }
                    iVideoFrame.releaseRef();
                }
            })) {
                iVideoFrame.releaseRef();
            }
        }
    }

    public RunnableC640500OxZ(C640520Oxb c640520Oxb, int i, String[] strArr, IVideoFrame[] iVideoFrameArr) {
        this.d = c640520Oxb;
        this.a = i;
        this.b = strArr;
        this.c = iVideoFrameArr;
    }
}
