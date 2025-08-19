package X;

import com.GlobalProxyLancet;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.cache.goldhouse.monitor.BlockType;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.13WZ, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13WZ implements Observer<Pair<? extends Integer, ? extends Integer>> {
    public static final C13WZ a = new C13WZ();
    public static final AtomicInteger b = new AtomicInteger(0);
    public static long c = -1;
    public static int d = -1;
    public static String e = "UNKNOWN";
    public static String f = "Unblock";
    public static int g = -1;
    public static final TransmitHandler h;

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "GWeakNetStatus_<clinit>_mUIHandler");
        h = transmitHandler;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        Pair pair = (Pair) obj;
        if (pair != null && ((Number) pair.getSecond()).intValue() > 2) {
            LIZ(1);
        }
    }

    public static void LIZ(final int i) {
        if (b.compareAndSet(1, 0)) {
            ThreadPoolHelper.getSerialExecutor().submit(new Runnable() { // from class: X.13WY
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    int i2;
                    C13WZ c13wz = C13WZ.a;
                    int i3 = i;
                    c13wz.getClass();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    long j = C13WZ.c;
                    if (jCurrentTimeMillis > j && j > 0) {
                        JSONObject jSONObjectPut = new JSONObject().put("start_time", C13WZ.c).put("end_time", jCurrentTimeMillis).put("duration", jCurrentTimeMillis - C13WZ.c).put("start_internet_speed", C13WZ.d).put("end_internet_speed", C20049013Px.LIZLLL()).put("network_type", C13WZ.e).put("weak_secene_type", C13WZ.f).put("end_type", i3);
                        if (C13WZ.g > 0) {
                            i2 = 1;
                        } else {
                            i2 = 0;
                        }
                        JSONObject jSONObjectPut2 = jSONObjectPut.put("is_golden_house_cache", i2).put("golden_house_release_video_cnt", C13WZ.g);
                        TrackerAttributionWrapper.appLogNewUtilsOnEventV3("prf_weak_net_status", jSONObjectPut2, "com.ss.android.ugc.aweme.feed.cache.goldhouse.GWeakNetStatus", "com.ss.android.ugc.aweme.feed.cache.goldhouse.GWeakNetStatus", "doReport", "(I)V", "0");
                        Objects.toString(jSONObjectPut2);
                    }
                    c13wz.getClass();
                    C13WZ.c = -1L;
                    C13WZ.d = -1;
                    C13WZ.e = "UNKNOWN";
                    C13WZ.f = "Unblock";
                    C13WZ.g = -1;
                }
            });
            RunnableC20064913Wa r = new Runnable() { // from class: X.13Wa
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C13WZ c13wz = C13WZ.a;
                    c13wz.getClass();
                    C533500KpN.LIZIZ.removeObserver(c13wz);
                }
            };
            Intrinsics.checkNotNullParameter(r, "r");
            h.post(r);
        }
    }

    public final void LIZIZ(final int i) {
        if (c == -1 && b.compareAndSet(0, 1)) {
            c = System.currentTimeMillis();
            ThreadPoolHelper.getSerialExecutor().submit(new Runnable() { // from class: X.13WX
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C20133813jR c20133813jR = C20133813jR.LIZ;
                    BlockType blockType = C20133813jR.LIZJ;
                    C13WZ.a.getClass();
                    C13WZ.d = C20049013Px.LIZLLL();
                    C13WZ.e = NetworkUtils.getNetworkTypeFast(AppContextManager.INSTANCE.getApplicationContext()).name();
                    C13WZ.f = blockType.name();
                    C13WZ.g = i;
                }
            });
            C533500KpN.LIZIZ.observeForever(this);
        }
    }
}
