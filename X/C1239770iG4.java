package X;

import android.os.Looper;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.feed.cache.FeedCacheLoader;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iG4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1239770iG4 {
    public static final List<Long> LIZ = new ArrayList();
    public static long LIZIZ = -1;
    public static final HandlerC1239760iG3 LIZJ;

    static {
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.0iG3
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public static void LJI(Message msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                if (msg.what == 100) {
                    FeedCacheLoader.LIZ.getClass();
                    FeedCacheLoader.LJIILL();
                }
                List<Long> list = C1239770iG4.LIZ;
                synchronized (list) {
                    ((ArrayList) list).remove(Long.valueOf(msg.getWhen()));
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("pendingUpdateTimes size: ");
                sb.append(((ArrayList) list).size());
                StringBuilderCache.release(sb);
            }
        };
        QmiHandler.setName2(transmitHandler, "FeedUpdateScheduler_<clinit>_handler");
        LIZJ = (HandlerC1239760iG3) transmitHandler;
    }
}
