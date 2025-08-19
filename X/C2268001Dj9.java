package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.benchmark.bytemonitor.BatteryMonitor;
import com.benchmark.bytemonitor.nativePort.ByteMonitorPort;
import com.benchmark.db.BXDBHelper;
import com.benchmark.network.BXNetWorkController;
import com.benchmark.port.nativePort.ApplogUtilsInvoker;
import com.benchmark.port.nativePort.LogcatInvoker;
import com.benchmark.runtime.nativePort.ByteBenchContextPort;
import com.benchmark.strategy.BXPitayaHandler;
import com.benchmark.strategy.BXVmsdkHandler;
import com.bytedance.keva.Keva;
import com.bytedance.keva.KevaBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.ttnet.utils.RetrofitUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.io.File;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.1Dj9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2268001Dj9 {
    public static volatile C2268001Dj9 LJIJI;
    public Context LIZ;
    public String LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public String LJ;
    public String LJFF;
    public long LJI;
    public String LJII;
    public String LJIIIIZZ;
    public Map<String, String> LJIIIZ;
    public boolean LJIIJJI;
    public boolean LJIILJJIL;
    public byte LJIILL;
    public String LJIILLIIL;
    public String LJIIZILJ;
    public BXDBHelper LJIJ;
    public boolean LJIIJ = true;
    public final AtomicBoolean LJIIL = new AtomicBoolean(false);
    public final ByteBenchContextPort LJIILIIL = new ByteBenchContextPort();

    static {
        C1787380wVJ.LIZ();
        if (!C1787380wVJ.LIZJ) {
            C1787380wVJ.LIZ();
        }
        LJIJI = new C2268001Dj9();
    }

    public C2268001Dj9() {
        new AtomicBoolean(false);
        this.LJIILJJIL = true;
        this.LJIILL = (byte) 7;
    }

    public final boolean LIZIZ() {
        if (!C2268031DjC.LIZ()) {
            return false;
        }
        if (this.LJIIL.get()) {
            return true;
        }
        synchronized (this) {
            if (!this.LJIIL.get()) {
                C2268011DjA c2268011DjA = C2268031DjC.LIZIZ;
                if (c2268011DjA == null) {
                    return false;
                }
                LIZ(c2268011DjA);
                this.LJIIL.set(true);
            }
            return true;
        }
    }

    public final void LIZ(C2268011DjA c2268011DjA) {
        this.LIZ = c2268011DjA.LIZ;
        this.LIZIZ = c2268011DjA.LIZJ;
        this.LIZJ = c2268011DjA.LIZLLL;
        this.LIZLLL = c2268011DjA.LJ;
        this.LJ = c2268011DjA.LJFF;
        this.LJFF = c2268011DjA.LJI;
        this.LJI = c2268011DjA.LJII;
        this.LJII = c2268011DjA.LJIIIIZZ;
        this.LJIIIIZZ = c2268011DjA.LJIIIZ;
        this.LJIILL = c2268011DjA.LJIIJ;
        this.LJIILJJIL = c2268011DjA.LJIIJJI;
        this.LJIILLIIL = c2268011DjA.LJIIL;
        this.LJIIZILJ = c2268011DjA.LIZIZ;
        this.LJIIIZ = c2268011DjA.LJIILIIL;
        this.LJIIJ = c2268011DjA.LJIILJJIL;
        this.LJIIJJI = c2268011DjA.LJIILL;
        this.LJIILIIL.LIZ(this);
        KevaBuilder.getInstance().setContext(this.LIZ);
        Keva.forceInit();
        C1791970wci c1791970wciLIZIZ = C1791970wci.LIZIZ();
        String str = this.LJIIZILJ;
        c1791970wciLIZIZ.getClass();
        c1791970wciLIZIZ.LIZ = RetrofitUtils.getSsRetrofit(str);
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        builder.connectTimeout(60000L, timeUnit);
        builder.readTimeout(60000L, timeUnit);
        builder.retryOnConnectionFailure(true);
        builder.addNetworkInterceptor(new C1270780j45());
        builder.protocols(Collections.singletonList(Protocol.HTTP_1_1));
        GlobalProxyLancet.com_bytedance_oscar_channel_OscarOkhttpLancet_build(builder);
        BXVmsdkHandler.LIZ();
        C1784050wPw.LIZLLL("ByteBench", this.LJIILL);
        LogcatInvoker.LIZ(this.LJIILL);
        BXNetWorkController.init();
        ApplogUtilsInvoker.Init();
        Context context = this.LIZ;
        if (C2267951Dj4.LIZ == null) {
            synchronized (C2267951Dj4.class) {
                if (C2267951Dj4.LIZ == null) {
                    C2267951Dj4.LIZ = new BatteryMonitor(context);
                }
            }
        }
        BatteryMonitor batteryMonitor = C2267951Dj4.LIZ;
        if (batteryMonitor != null) {
            ByteMonitorPort.LIZ(batteryMonitor);
        }
        BXPitayaHandler.InitPitayaHandler();
        C0IJ9.LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor();
        C0IJ9.LIZIZ = new HashSet<>();
        C0IJ9.LIZ.execute(new Runnable() { // from class: X.0IJ8
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("bytebench_");
                sb.append(C2268001Dj9.LJIJI.LIZLLL);
                String string = Keva.getRepo(StringBuilderCache.release(sb)).getString("LocalAggregationProtocol", "");
                if (string != null && !string.isEmpty()) {
                    try {
                        JSONObject jSONObject = new JSONObject(string);
                        Iterator<String> itKeys = jSONObject.keys();
                        while (itKeys.hasNext()) {
                            JSONArray jSONArrayOptJSONArray = JSONObjectProtectorUtils.getJSONObject(jSONObject, itKeys.next()).optJSONArray("need_event_list");
                            if (jSONArrayOptJSONArray != null) {
                                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                                    String strOptString = JSONArrayProtectorUtils.getJSONObject(jSONArrayOptJSONArray, i).optString("origin_event");
                                    if (!strOptString.isEmpty()) {
                                        C0IJ9.LIZIZ.add(strOptString);
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append("need event: ");
                                        sb2.append(strOptString);
                                        StringBuilderCache.release(sb2);
                                        C1784050wPw.LIZ("ByteBenchFeatureCenter");
                                    }
                                }
                            }
                        }
                        return;
                    } catch (Exception unused) {
                        return;
                    }
                }
                C1784050wPw.LIZIZ("ByteBenchFeatureCenter");
            }
        });
        new InterfaceC2221041Bpb() { // from class: X.1Dj8
            @Override // X.InterfaceC2221041Bpb
            public final String getModule() {
                return "CACHE";
            }

            {
                C1289480jYF.LJ(this);
            }

            @Override // X.InterfaceC2221041Bpb
            public final File LIZIZ() {
                return new File(C2268001Dj9.LJIJI.LJIILLIIL);
            }

            @Override // X.InterfaceC2221041Bpb
            public final boolean LIZJ() {
                C1784050wPw.LIZIZ("ByteBench");
                C627902Qg.LIZIZ(LIZIZ());
                return true;
            }

            @Override // X.InterfaceC2221041Bpb
            public final long LIZ() {
                long jLIZ = C627902Qg.LIZ(C2268001Dj9.LJIJI.LJIILLIIL);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getCanDeleteSize: ");
                sb.append(jLIZ);
                StringBuilderCache.release(sb);
                C1784050wPw.LIZIZ("ByteBench");
                return jLIZ;
            }
        };
        ThreadMethodProxy.start(new TransmitThread(new Runnable() { // from class: X.0IJ4
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C2268001Dj9 c2268001Dj9 = this.a;
                if (c2268001Dj9.LJIILJJIL) {
                    try {
                        c2268001Dj9.LJIJ = new BXDBHelper(this.a.LIZ);
                        this.a.LJIJ.getWritableDatabase();
                        BXDBHelper.setHander(this.a.LJIJ);
                    } catch (Exception unused) {
                        BXDBHelper.setHander(null);
                        C1784050wPw.LIZIZ("ByteBench");
                    }
                }
                this.a.LJIILIIL.LIZIZ();
            }
        }));
        C1784050wPw.LIZJ("ByteBench");
    }
}
