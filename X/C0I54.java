package X;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.kite_device.constants.NetworkMethodEnum;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.news.common.settings.IndividualManager;
import com.bytedance.news.common.settings.LazyConfig;
import com.bytedance.news.common.settings.SettingsConfig;
import com.bytedance.news.common.settings.SettingsUpdateListener;
import com.bytedance.news.common.settings.api.RequestService;
import com.bytedance.news.common.settings.api.Response;
import com.bytedance.news.common.settings.api.SettingsData;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import org.json.JSONObject;

/* renamed from: X.0I54, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0I54 implements Handler.Callback, C0I5D, C0I5E {
    public static final C0I52 g = new C0HOC<C0HO8>() { // from class: X.0I52
        @Override // X.C0HOC
        public final C0HO8 LIZ(Object[] objArr) {
            return new C0HO8((Context) objArr[0]);
        }
    };
    public final C0HQW a;
    public final TransmitHandler b;
    public final C464870I4s c;
    public final C0I57 d;
    public final C464960I5b e;
    public final Set<Integer> f;

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            LIZ(message);
            StackCarrier.restore();
            return false;
        } catch (Throwable th) {
            StackCarrier.restore();
            throw th;
        }
    }

    public final void LIZIZ() {
        QmiHandler.removeMessages2(this.b, 1004);
        TransmitHandler transmitHandler = this.b;
        C464880I4t c464880I4tLIZ = this.a.LIZ();
        if (c464880I4tLIZ.LJIIJ <= 0) {
            c464880I4tLIZ.LJIIJ = 2000L;
        }
        transmitHandler.sendEmptyMessageDelayed(1004, c464880I4tLIZ.LJIIJ);
    }

    public final void LIZLLL() {
        C0HQY.LIZ("[init] ", "~~~开始初始化~~~");
        C0I5G.LIZ().LIZIZ.LIZJ = System.currentTimeMillis();
        final C464870I4s c464870I4s = this.c;
        final C0I55 c0i55 = new C0I55(this);
        IndividualManager individualManager = c464870I4s.LIZIZ;
        if (individualManager != null) {
            SettingsUpdateListener settingsUpdateListener = new SettingsUpdateListener() { // from class: X.0I59
                @Override // com.bytedance.news.common.settings.SettingsUpdateListener
                public final void onSettingsUpdate(SettingsData settingsData) {
                    C0HQY.LIZ("[init] ", "settings初始化完成，回调成功~~~");
                    try {
                        try {
                            c464870I4s.LIZ(settingsData.getAppSettings());
                            ((C0I55) c0i55).LIZIZ(c464870I4s.LIZ.LIZ());
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.kite_device.set1.SettingsManager$1", "onSettingsUpdate", "java/lang/Exception", ProfileManager.VERSION);
                            ((C0I55) c0i55).LIZ(e);
                        }
                    } finally {
                        c464870I4s.LIZIZ.unregisterListener(this);
                    }
                }
            };
            C0I50.LIZ.LIZ.LJIIIIZZ.LIZIZ();
            individualManager.registerListener(settingsUpdateListener, false);
            c464870I4s.LIZIZ.init(new LazyConfig() { // from class: X.0I5B
                @Override // com.bytedance.news.common.settings.LazyConfig
                public final SettingsConfig create() {
                    C0HQY.LIZ("[init] ", "settings初始化完成 SettingsConfig创建成功~~~");
                    SettingsConfig.Builder builder = new SettingsConfig.Builder();
                    builder.context(c464870I4s.LIZ.LIZ);
                    builder.requestService(new RequestService(c0i55) { // from class: X.0I58
                        public final C0I5F LIZ;

                        @Override // com.bytedance.news.common.settings.api.RequestService
                        public final Response request() {
                            HashMap map = new HashMap();
                            C0I51 c0i51 = C0I50.LIZ;
                            map.put("aid", String.valueOf(c0i51.LIZ.LIZIZ));
                            map.put("iid", c0i51.LIZ.LJIIIIZZ.getInstallId());
                            map.put("device_id", c0i51.LIZ.LJIIIIZZ.getDeviceId());
                            map.put("channel", c0i51.LIZ.LJIIIIZZ.getChannel());
                            map.put("device_platform", "android");
                            map.put("version_code", c0i51.LIZ.LJIIIIZZ.getVersionCode());
                            map.put("caller_name", "kite_device_android");
                            map.put("device_type", Build.MODEL);
                            Response response = new Response();
                            response.success = true;
                            try {
                                C0I4S c0i4sLIZJ = C0I4S.LIZJ();
                                NetworkMethodEnum networkMethodEnum = NetworkMethodEnum.GET;
                                C0HQV c0hqv = c0i4sLIZJ.LIZ;
                                c0hqv.getClass();
                                JSONObject jSONObjectOptJSONObject = new JSONObject(c0hqv.LIZIZ(new C0HQR("https://is.snssdk.com/service/settings/v3/", networkMethodEnum, C0HQV.LIZ(), map, "")).LIZLLL).optJSONObject("data");
                                if (jSONObjectOptJSONObject != null) {
                                    JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("settings");
                                    response.settingsData = new SettingsData(jSONObjectOptJSONObject2, null);
                                    response.vidInfo = jSONObjectOptJSONObject.optJSONObject("vid_info");
                                    response.ctxInfos = jSONObjectOptJSONObject.optString("ctx_infos");
                                    response.success = true;
                                    if (jSONObjectOptJSONObject2 != null) {
                                        c0i51.LIZIZ.LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject2));
                                    }
                                }
                                if (C0HQY.LJ()) {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("settings 请求结果 ");
                                    sb.append(jSONObjectOptJSONObject);
                                    C0HQY.LIZ("[init] ", StringBuilderCache.release(sb));
                                }
                                return response;
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.kite_device.set1.im.SettingsRequestImpl", "re", "java/lang/Exception", ProfileManager.VERSION);
                                ((C0I55) this.LIZ).LIZ(e);
                                return response;
                            }
                        }

                        {
                            this.LIZ = c0i5f;
                        }
                    });
                    builder.useReflect(true);
                    return builder.build();
                }
            });
            c464870I4s.LIZIZ.updateSettings(true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00df  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(android.os.Message r8) {
        /*
            r7 = this;
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "dispatcher# handleMessage, worker type="
            r1.append(r0)
            int r0 = r8.what
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r5 = "[worker] "
            X.C0HQY.LIZ(r5, r0)
            X.0I5G r0 = X.C0I5G.LIZ()
            X.0I5L r2 = r0.LIZ
            long r0 = java.lang.System.currentTimeMillis()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            r2.LJIIIZ = r0
            int r1 = r8.what
            r0 = 1004(0x3ec, float:1.407E-42)
            if (r1 == r0) goto L7c
            switch(r1) {
                case 2000: goto L31;
                case 2001: goto L4a;
                case 2002: goto L63;
                default: goto L30;
            }
        L30:
            return
        L31:
            r0 = 2000(0x7d0, float:2.803E-42)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
            java.lang.Object r2 = r8.obj
            X.0I5m r2 = (X.AbstractC465070I5m) r2
            X.0HO9 r0 = X.C0HO9.LIZ()
            X.0I5d r1 = new X.0I5d
            r1.<init>(r7, r2, r3)
            com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor r0 = r0.LIZ
            r0.execute(r1)
            return
        L4a:
            r0 = 2001(0x7d1, float:2.804E-42)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
            java.lang.Object r2 = r8.obj
            X.0I5m r2 = (X.AbstractC465070I5m) r2
            X.0HO9 r0 = X.C0HO9.LIZ()
            X.0I5d r1 = new X.0I5d
            r1.<init>(r7, r2, r3)
            com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor r0 = r0.LIZ
            r0.execute(r1)
            return
        L63:
            r0 = 2002(0x7d2, float:2.805E-42)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
            java.lang.Object r2 = r8.obj
            X.0I5m r2 = (X.AbstractC465070I5m) r2
            X.0HO9 r0 = X.C0HO9.LIZ()
            X.0I5d r1 = new X.0I5d
            r1.<init>(r7, r2, r3)
            com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor r0 = r0.LIZ
            r0.execute(r1)
            return
        L7c:
            java.lang.String r0 = "###消息防抖触发###"
            X.C0HQY.LIZ(r5, r0)
            X.0HQW r0 = r7.a
            X.0I4t r6 = r0.LIZ()
            java.util.Set<java.lang.Integer> r0 = r7.f     // Catch: java.lang.Exception -> Ld0
            java.util.concurrent.CopyOnWriteArraySet r0 = (java.util.concurrent.CopyOnWriteArraySet) r0     // Catch: java.lang.Exception -> Ld0
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Exception -> Ld0
            if (r0 != 0) goto Ldf
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch: java.lang.Exception -> Ld0
            r3.<init>()     // Catch: java.lang.Exception -> Ld0
            java.util.Set<java.lang.Integer> r0 = r7.f     // Catch: java.lang.Exception -> Ld0
            java.util.concurrent.CopyOnWriteArraySet r0 = (java.util.concurrent.CopyOnWriteArraySet) r0     // Catch: java.lang.Exception -> Ld0
            java.util.Iterator r1 = r0.iterator()     // Catch: java.lang.Exception -> Ld0
        L9e:
            boolean r0 = r1.hasNext()     // Catch: java.lang.Exception -> Ld0
            if (r0 == 0) goto Lae
            java.lang.Object r0 = r1.next()     // Catch: java.lang.Exception -> Ld0
            java.lang.Integer r0 = (java.lang.Integer) r0     // Catch: java.lang.Exception -> Ld0
            r3.add(r0)     // Catch: java.lang.Exception -> Ld0
            goto L9e
        Lae:
            boolean r0 = r3.isEmpty()     // Catch: java.lang.Exception -> Ld0
            if (r0 != 0) goto Ldf
            int r0 = r3.size()     // Catch: java.lang.Exception -> Ld0
            int[] r2 = new int[r0]     // Catch: java.lang.Exception -> Ld0
            r1 = 0
        Lbb:
            int r0 = r3.size()     // Catch: java.lang.Exception -> Ld0
            if (r1 >= r0) goto Le0
            java.lang.Object r0 = r3.get(r1)     // Catch: java.lang.Exception -> Ld0
            java.lang.Integer r0 = (java.lang.Integer) r0     // Catch: java.lang.Exception -> Ld0
            int r0 = r0.intValue()     // Catch: java.lang.Exception -> Ld0
            r2[r1] = r0     // Catch: java.lang.Exception -> Ld0
            int r1 = r1 + 1
            goto Lbb
        Ld0:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.kite_device.co.DispatcherService"
            java.lang.String r0 = "getWorkerArray"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            X.C0HQY.LIZJ(r5, r4)
        Ldf:
            r2 = 0
        Le0:
            r7.LIZJ(r6, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0I54.LIZ(android.os.Message):void");
    }

    public final void LIZJ(C464880I4t c464880I4t, int[] iArr) {
        boolean z;
        Object c0i5h;
        if (!c464880I4t.LJ) {
            C0HQY.LJFF("[worker] ", "settings关闭SDK能力~~~~");
            return;
        }
        if (iArr != null && iArr.length > 0) {
            z = true;
        } else {
            z = false;
        }
        try {
            for (Map.Entry entry : ((HashMap) c464880I4t.LJIIIZ).entrySet()) {
                Integer num = (Integer) entry.getKey();
                C0I5C c0i5c = (C0I5C) entry.getValue();
                if (z) {
                    for (int i : iArr) {
                        if (num.intValue() != i) {
                        }
                    }
                }
                if (!c0i5c.isEnable()) {
                    C0HQY.LJFF("[worker] ", "dispatcher# 不执行" + num + " 任务");
                } else {
                    TransmitHandler transmitHandler = this.b;
                    int iIntValue = num.intValue();
                    final C0HQW c0hqw = this.a;
                    switch (num.intValue()) {
                        case Constants.ASSEMBLE_PUSH_RETRY_INTERVAL /* 2000 */:
                            c0i5h = new AbstractC465070I5m(c0hqw) { // from class: X.0I4P
                                public final List<C0I4U> LJFF;
                                public final List<C0I4T> LJI;
                                public final Context LJII;
                                public final C0I4Q LJIIIIZZ;
                                public final SharedPreferences LJIIIZ;

                                @Override // X.AbstractC465070I5m
                                public final String LIZIZ() {
                                    return "collect# ";
                                }

                                @Override // X.AbstractC465070I5m
                                public final void LJ() {
                                }

                                @Override // X.AbstractC465070I5m
                                public final boolean LJFF() {
                                    return true;
                                }

                                @Override // X.AbstractC465070I5m
                                public final Integer LIZLLL() {
                                    return Integer.valueOf(Constants.ASSEMBLE_PUSH_RETRY_INTERVAL);
                                }

                                @Override // X.AbstractC465070I5m
                                public final long LIZ() {
                                    C464770I4i c464770I4i = this.LJ.LIZ().LIZ;
                                    if (c464770I4i.LIZIZ <= 0) {
                                        c464770I4i.LIZIZ = 43200000L;
                                    }
                                    return c464770I4i.LIZIZ;
                                }

                                public final void LJII(C0I4U c0i4u) {
                                    ((ArrayList) this.LJFF).add(c0i4u);
                                }

                                {
                                    super(c0hqw);
                                    this.LJII = c0hqw.LIZ;
                                    this.LJI = new ArrayList();
                                    this.LJIIIIZZ = new C0I4Q();
                                    this.LJIIIZ = c0hqw.LJI;
                                    this.LJFF = new ArrayList();
                                }

                                /* JADX WARN: Removed duplicated region for block: B:119:0x04e2  */
                                /* JADX WARN: Removed duplicated region for block: B:143:0x054a  */
                                /* JADX WARN: Removed duplicated region for block: B:255:0x058e A[SYNTHETIC] */
                                /* JADX WARN: Removed duplicated region for block: B:265:0x0550 A[SYNTHETIC] */
                                /* JADX WARN: Removed duplicated region for block: B:46:0x0220  */
                                /* JADX WARN: Removed duplicated region for block: B:49:0x0230  */
                                /* JADX WARN: Removed duplicated region for block: B:52:0x023f  */
                                /* JADX WARN: Removed duplicated region for block: B:55:0x0249  */
                                /* JADX WARN: Removed duplicated region for block: B:58:0x026e  */
                                /* JADX WARN: Removed duplicated region for block: B:59:0x027b  */
                                /* JADX WARN: Removed duplicated region for block: B:80:0x038a  */
                                /* JADX WARN: Removed duplicated region for block: B:96:0x0428  */
                                /* JADX WARN: Removed duplicated region for block: B:99:0x0434  */
                                /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x01e5 -> B:214:0x01fe). Please report as a decompilation issue!!! */
                                @Override // X.AbstractC465070I5m
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                    To view partially-correct add '--show-bad-code' argument
                                */
                                public final void LJI(X.C464990I5e r32) throws java.lang.Exception {
                                    /*
                                        Method dump skipped, instructions count: 1704
                                        To view this dump add '--comments-level debug' option
                                    */
                                    throw new UnsupportedOperationException("Method not decompiled: X.C0I4P.LJI(X.0I5e):void");
                                }
                            };
                            break;
                        case 2001:
                            c0i5h = new C464690I4a(c0hqw);
                            break;
                        case 2002:
                            c0i5h = new C0I5H(c0hqw);
                            break;
                        default:
                            c0i5h = null;
                            break;
                    }
                    this.b.sendMessageDelayed(transmitHandler.obtainMessage(iIntValue, c0i5h), c0i5c.getDelayTime());
                    C0HQY.LIZLLL("[worker] ", "dispatcher# 开始执行任务，当前Worker:" + num + "的配置=" + c0i5c);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.kite_device.co.DispatcherService", "dis2", "java/lang/Exception", ProfileManager.VERSION);
            C0HQY.LIZJ("[worker] ", e);
        }
    }

    public C0I54(C0HQW c0hqw, C464870I4s c464870I4s, C0I57 c0i57) {
        this.a = c0hqw;
        C0HO9.LIZ().getClass();
        TransmitHandler transmitHandler = new TransmitHandler(C0HO9.LJFF.LIZIZ(new Object[0]), this);
        QmiHandler.setName2(transmitHandler, "DispatcherService_<init>_handler");
        this.b = transmitHandler;
        this.c = c464870I4s;
        this.d = c0i57;
        C464960I5b c464960I5b = new C464960I5b(c0hqw.LIZ);
        this.e = c464960I5b;
        c464960I5b.LJ = this;
        c464960I5b.LIZIZ = this;
        this.f = new CopyOnWriteArraySet();
    }
}
