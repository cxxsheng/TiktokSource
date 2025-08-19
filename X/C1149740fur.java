package X;

import android.os.Message;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fur, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1149740fur {
    public static final HandlerC1149730fuq LIZ;
    public static final LinkedList<Function0<Unit>> LIZIZ;

    static {
        TransmitHandler transmitHandler = new TransmitHandler() { // from class: X.0fuq
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
            }

            public static void LJI(Message msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                int i = msg.what;
                if (i != 1) {
                    if (i == 2) {
                        IMLog.LIZJ("firstFrame task delay at max time");
                        if (!C1149760fut.LIZ && (!C1149740fur.LIZIZ.isEmpty())) {
                            C1149740fur.LIZ.sendEmptyMessage(1);
                            return;
                        }
                        return;
                    }
                    return;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                Function0<Unit> function0Poll = C1149740fur.LIZIZ.poll();
                if (function0Poll != null) {
                    function0Poll.invoke();
                }
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("firstFrame task, tag = ");
                sb.append(msg.obj);
                sb.append(", time = ");
                sb.append(jCurrentTimeMillis2);
                IMLog.LIZJ(StringBuilderCache.release(sb));
                if (!(!r4.isEmpty())) {
                    return;
                }
                C1149740fur.LIZ.sendEmptyMessageDelayed(1, 16L);
            }
        };
        QmiHandler.setName2(transmitHandler, "MsgTabFirstFrameManagerKt_<clinit>_mainHandler");
        LIZ = (HandlerC1149730fuq) transmitHandler;
        LIZIZ = new LinkedList<>();
    }

    public static final void LIZ(int i, String tag, final Function0 block) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(block, "block");
        if (i != 1) {
            block.invoke();
            return;
        }
        HandlerC1149730fuq handlerC1149730fuq = LIZ;
        Message messageObtain = Message.obtain(handlerC1149730fuq, new Runnable(block) { // from class: X.0fus
            public CallbackRunnable _d_p;
            public final /* synthetic */ Function0 a;

            {
                Intrinsics.checkNotNullParameter(block, "function");
                this.a = block;
            }

            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.a.invoke();
            }
        });
        if (!TextUtils.isEmpty(tag)) {
            messageObtain.obj = tag;
        }
        LIZIZ.add(block);
        handlerC1149730fuq.sendEmptyMessageDelayed(2, 5000L);
    }
}
