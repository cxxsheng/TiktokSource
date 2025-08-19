package X;

import android.app.Application;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.bytedance.applog.AppLog;
import com.bytedance.applog.monitor.MonitorKey;
import com.bytedance.applog.monitor.exception.ExceptionType;
import com.bytedance.applog.monitor.v3.EventStage;
import com.bytedance.applog.monitor.v3.StatsCountKeys;
import com.bytedance.applog.util.UriConstants;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.19jn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21664819jn implements Handler.Callback, Comparator<AbstractC21665319js> {
    public static final List<String> y = Collections.singletonList("Engine");
    public static volatile long z = ImSdkSlowDbOpCostLimitSettings.DEFAULT;
    public final InterfaceC21661619jH a;
    public final Looper b;
    public final C21664919jo c;
    public final C21665019jp d;
    public C21662619jR e;
    public volatile C21664719jm g;
    public final C21661419jF h;
    public volatile TransmitHandler i;
    public List<AbstractC21662819jT> j;
    public final C21665419jt k;
    public C21659119is l;

    /* renamed from: m, reason: collision with root package name */
    public final TransmitHandler f4543m;
    public long n;
    public volatile boolean o;
    public volatile long q;
    public volatile AbstractC21666219k1 r;
    public volatile C21661919jK s;

    /* renamed from: t, reason: collision with root package name */
    public final C21673019l7 f4544t;
    public volatile C21668819kR u;
    public final C21667919kI w;
    public final C21667119kA x;
    public final ArrayList<AbstractC21665319js> f = new ArrayList<>(32);
    public final ArrayList<AbstractC21662819jT> p = new ArrayList<>(4);
    public volatile int v = 0;

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            LIZIZ(message);
            StackCarrier.restore();
            return true;
        } catch (Throwable th) {
            StackCarrier.restore();
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0282  */
    /* JADX WARN: Type inference failed for: r5v16, types: [X.19l2] */
    /* JADX WARN: Type inference failed for: r6v29, types: [X.19jR, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(android.os.Message r19) {
        /*
            Method dump skipped, instructions count: 2380
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21664819jn.LIZIZ(android.os.Message):void");
    }

    public final C21668819kR LJFF() {
        if (this.u == null) {
            synchronized (this) {
                C21668819kR c21668819kR = this.u;
                if (c21668819kR == null) {
                    c21668819kR = new C21668819kR(this.c, LJI(), this.h);
                }
                this.u = c21668819kR;
            }
        }
        return this.u;
    }

    public final C21664719jm LJI() {
        if (this.g == null) {
            synchronized (this) {
                C21664719jm c21664719jm = this.g;
                if (c21664719jm == null) {
                    c21664719jm = new C21664719jm(this, this.d.LIZIZ.LIZ());
                }
                this.g = c21664719jm;
            }
        }
        return this.g;
    }

    public final C21659119is LJIIIIZZ() {
        if (this.l == null) {
            C21659119is c21659119is = this.d.LIZIZ.LJIIJJI;
            this.l = c21659119is;
            if (c21659119is == null) {
                this.l = UriConstants.LIZ;
            }
        }
        return this.l;
    }

    public final List<AbstractC21662819jT> LJII() {
        ArrayList arrayList = new ArrayList();
        C21667219kB c21667219kB = this.d.LJIIJJI;
        if (c21667219kB != null && c21667219kB.LIZ()) {
            for (C21670419kh c21670419kh : c21667219kB.LIZLLL.values()) {
                if (c21670419kh != null && c21670419kh.LIZ != 0) {
                    arrayList.add(new C21663819jd(this, c21670419kh));
                }
            }
        } else {
            arrayList.add(new C21663819jd(this));
        }
        final C21663419jZ c21663419jZ = this.d.LJIILJJIL;
        if (c21663419jZ != null && c21663419jZ.LIZJ()) {
            arrayList.add(new AbstractC21662819jT(this, c21663419jZ) { // from class: X.19jX
                public static final List<String> LJI = Collections.singletonList("ForwardSender");
                public final C21663419jZ LJFF;

                @Override // X.AbstractC21662819jT
                public final String LIZLLL() {
                    return "ForwardSender";
                }

                @Override // X.AbstractC21662819jT
                public final boolean LJFF() {
                    return true;
                }

                @Override // X.AbstractC21662819jT
                public final long[] LJ() {
                    return AbstractC21662819jT.LJ;
                }

                @Override // X.AbstractC21662819jT
                public final long LJI() {
                    C21663419jZ c21663419jZ2 = this.LJFF;
                    if (c21663419jZ2 != null) {
                        return c21663419jZ2.LIZIZ;
                    }
                    return this.LIZ.d.LIZIZ();
                }

                @Override // X.AbstractC21662819jT
                public final synchronized boolean LIZJ(int i) {
                    boolean z2;
                    String str;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    C21664819jn c21664819jn = this.LIZ;
                    C21665419jt c21665419jt = c21664819jn.k;
                    C21668519kO c21668519kO = c21664819jn.c.LJJLIL;
                    List<String> list = LJI;
                    Object[] objArr = new Object[4];
                    z2 = false;
                    objArr[0] = "ForwardSender";
                    objArr[1] = Long.valueOf(jCurrentTimeMillis);
                    if (c21665419jt != null) {
                        str = c21665419jt.LJIIIIZZ;
                    } else {
                        str = "null";
                    }
                    objArr[2] = str;
                    objArr[3] = Integer.valueOf(i);
                    c21668519kO.LJFF(0, list, "{} start doWork curTs={}, curSid={}, requestFrom={}", objArr);
                    C21664719jm c21664719jmLJI = this.LIZ.LJI();
                    C21661419jF c21661419jF = this.LIZ.h;
                    if (c21661419jF.LIZJ && this.LJFF != null) {
                        JSONObject jSONObjectLIZ = c21661419jF.LIZ();
                        C0WQH.LIZ(jSONObjectLIZ);
                        InterfaceC21418218l7 interfaceC21418218l7 = this.LIZ.c.LJIILL;
                        if (interfaceC21418218l7 != null) {
                            try {
                                ((C21659319iu) interfaceC21418218l7).LIZ(jSONObjectLIZ);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.app1.eng.ForwardSender", "dowor", "java/lang/Throwable", ProfileManager.VERSION);
                                this.LIZ.c.LJJJJL.LJ(StatsCountKeys.PACK_ERROR_COUNT, 1);
                                this.LIZ.c.LJJJJL.LJIIJJI("HeaderCustomTimelyCallback update header failed", th, true);
                                this.LIZ.c.LJJLIL.LJIILLIIL(LJI, "header custom callback updateHeader error", th, new Object[0]);
                            }
                        }
                        List<C21672219kz> listLJIJJLI = c21664719jmLJI.LJIJJLI();
                        if (!((ArrayList) listLJIJJLI).isEmpty()) {
                            c21664719jmLJI.LJ(listLJIJJLI);
                            LJII(i, listLJIJJLI, jSONObjectLIZ);
                        }
                        z2 = true;
                    }
                    return z2;
                }

                {
                    super(this);
                    this.LJFF = c21663419jZ;
                }

                public final void LJII(int i, List list, JSONObject jSONObject) {
                    boolean z2;
                    int i2;
                    byte[] bytes;
                    if (this.LJFF == null) {
                        return;
                    }
                    Iterator it = ((ArrayList) list).iterator();
                    ArrayList arrayList2 = new ArrayList();
                    final HashSet hashSet = new HashSet();
                    while (it.hasNext()) {
                        JSONArray jSONArray = new JSONArray();
                        C21664619jl c21664619jl = new C21664619jl();
                        c21664619jl.LJJIJL(this.LIZ.c.LJIIIIZZ, jSONObject, null, null, null, new JSONArray[]{null, jSONArray, null}, new long[]{0, 0, 0}, null, null, i);
                        while (it.hasNext()) {
                            AbstractC21665319js abstractC21665319js = (AbstractC21665319js) it.next();
                            jSONArray.put(abstractC21665319js.LJIL());
                            if (!C21667519kE.LIZIZ()) {
                                long j = abstractC21665319js.q;
                                if (j > 0) {
                                    hashSet.add(Long.valueOf(j));
                                }
                            }
                            if (jSONArray.length() == 200) {
                                break;
                            }
                        }
                        c21664619jl.LJJIL();
                        arrayList2.add(c21664619jl);
                    }
                    C21664919jo c21664919jo = this.LIZ.c;
                    String strLIZ = c21664919jo.LIZLLL.LIZ(c21664919jo.LJIIIZ, this.LJFF.LIZIZ());
                    Iterator it2 = arrayList2.iterator();
                    final boolean z3 = true;
                    while (it2.hasNext()) {
                        C21664619jl c21664619jl2 = (C21664619jl) it2.next();
                        C21664919jo c21664919jo2 = this.LIZ.c;
                        C21665119jq c21665119jq = c21664919jo2.LJ;
                        ConcurrentHashMap<String, String> concurrentHashMap = c21664919jo2.LJJLIIIJ;
                        c21665119jq.getClass();
                        if (c21664619jl2 != null && !TextUtils.isEmpty(strLIZ)) {
                            HashMap mapLIZLLL = c21665119jq.LIZLLL(c21664619jl2.f4540O, c21664619jl2.P, true);
                            if (concurrentHashMap != null && !concurrentHashMap.isEmpty()) {
                                mapLIZLLL.putAll(concurrentHashMap);
                            }
                            String string = UUID.randomUUID().toString();
                            c21665119jq.LJII(strLIZ, string, mapLIZLLL, c21664619jl2.x);
                            c21665119jq.LIZIZ.LJJJJL.LJ(StatsCountKeys.REPORT_REQUEST_COUNT, 1);
                            try {
                                String strPost = c21665119jq.LIZIZ.getNetClient().post(strLIZ, mapLIZLLL, c21664619jl2.x);
                                c21665119jq.LIZIZ.LJJLIL.LJFF(11, C21665119jq.LIZLLL, "trySendForward resp:{} ", strPost);
                                if (TextUtils.isEmpty(strPost)) {
                                    i2 = -1;
                                } else {
                                    i2 = CameraPositionSearchWaitTime.DEFAULT;
                                }
                                if (TextUtils.isEmpty(strPost)) {
                                    bytes = null;
                                } else {
                                    bytes = strPost.getBytes("UTF-8");
                                }
                                c21665119jq.LJI(i2, string, null, bytes);
                                z2 = true;
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.app1.ser4.Api", "trySendForward", "java/lang/Throwable", ProfileManager.VERSION);
                                c21665119jq.LIZIZ.LJJLIL.LJIIIIZZ(11, C21665119jq.LIZLLL, "trySendForward failed ", th, new Object[0]);
                                c21665119jq.LIZIZ.LJJJJL.LJ(StatsCountKeys.REQUEST_ERROR_COUNT, 1);
                                c21665119jq.LIZIZ.LJJJJL.LJ(StatsCountKeys.REPORT_REQUEST_FAILED_COUNT, 1);
                                c21665119jq.LIZIZ.LJJJJL.LJIIJJI("api send forward log failed", th, true);
                                c21665119jq.LJI(-1, string, "Send forward log error", null);
                                z2 = false;
                            }
                        } else {
                            z2 = true;
                        }
                        z3 &= z2;
                    }
                    final String str = this.LIZ.c.LJIIIIZZ;
                    if (!C21667519kE.LIZIZ() && !hashSet.isEmpty()) {
                        C21667519kE.LIZJ("event_upload_eid", new C0H2H() { // from class: X.18OF
                            @Override // X.C0H2H
                            public final Object fetch() throws JSONException {
                                String str2;
                                JSONObject jSONObject2 = new JSONObject();
                                try {
                                    jSONObject2.put("$$APP_ID", str);
                                    JSONArray jSONArray2 = new JSONArray();
                                    Iterator it3 = hashSet.iterator();
                                    while (it3.hasNext()) {
                                        jSONArray2.put(it3.next());
                                    }
                                    jSONObject2.put("$$EVENT_LOCAL_ID_ARRAY", jSONArray2);
                                    if (z3) {
                                        str2 = "success";
                                    } else {
                                        str2 = "failed";
                                    }
                                    jSONObject2.put("$$UPLOAD_STATUS", str2);
                                    return jSONObject2;
                                } catch (JSONException e) {
                                    CatcherTrace.reportThrowable(e, "c.b.app1.eng.ForwardSender$1", "fet", "org/json/JSONException", ProfileManager.VERSION);
                                    return jSONObject2;
                                }
                            }
                        });
                    }
                }
            });
        }
        return arrayList;
    }

    public final void LIZLLL(String str) {
        InterfaceC21661619jH interfaceC21661619jH = this.a;
        Application application = this.c.LJIIIZ;
        C466190I9u c466190I9u = (C466190I9u) ((C21667719kG) interfaceC21661619jH).LIZIZ();
        c466190I9u.getClass();
        HashMap map = new HashMap();
        map.put("user_unique_id", str);
        c466190I9u.LJII.LIZIZ(application).LJIIIZ(application, map, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:45:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(boolean r11) {
        /*
            r10 = this;
            X.19is r0 = r10.LJIIIIZZ()
            X.0IBU r0 = r0.LJ
            X.0IBU r3 = new X.0IBU
            X.0IAt r2 = r0.b
            boolean r1 = r0.c
            boolean r0 = r0.d
            r3.<init>(r2, r1, r0, r11)
            X.19jH r0 = r10.a
            X.19kG r0 = (X.C21667719kG) r0
            X.0IBp r0 = r0.LIZIZ()
            r0.getClass()
            X.19jm r9 = r10.LJI()
            boolean r0 = r9.LJFF
            if (r0 == 0) goto L2f
            monitor-enter(r9)
            java.util.ArrayList<X.19js> r0 = r9.LJIIL     // Catch: java.lang.Throwable -> L2c
            r0.clear()     // Catch: java.lang.Throwable -> L2c
            monitor-exit(r9)     // Catch: java.lang.Throwable -> L2c
            goto L2f
        L2c:
            r0 = move-exception
            monitor-exit(r9)     // Catch: java.lang.Throwable -> L2c
            throw r0
        L2f:
            r6 = 0
            r5 = 0
            r4 = 1
            X.19k8 r0 = r9.LIZIZ     // Catch: java.lang.Throwable -> L5f
            android.database.sqlite.SQLiteDatabase r2 = r0.getWritableDatabase()     // Catch: java.lang.Throwable -> L5f
            r2.beginTransaction()     // Catch: java.lang.Throwable -> L5d
            java.util.HashMap<java.lang.String, X.19js> r0 = r9.LIZJ     // Catch: java.lang.Throwable -> L5d
            java.util.Collection r0 = r0.values()     // Catch: java.lang.Throwable -> L5d
            java.util.Iterator r1 = r0.iterator()     // Catch: java.lang.Throwable -> L5d
        L45:
            boolean r0 = r1.hasNext()     // Catch: java.lang.Throwable -> L5d
            if (r0 == 0) goto L59
            java.lang.Object r0 = r1.next()     // Catch: java.lang.Throwable -> L5d
            X.19js r0 = (X.AbstractC21665319js) r0     // Catch: java.lang.Throwable -> L5d
            java.lang.String r0 = r0.LJIILL()     // Catch: java.lang.Throwable -> L5d
            r2.delete(r0, r5, r5)     // Catch: java.lang.Throwable -> L5d
            goto L45
        L59:
            r2.setTransactionSuccessful()     // Catch: java.lang.Throwable -> L5d
            goto L8e
        L5d:
            r3 = move-exception
            goto L61
        L5f:
            r3 = move-exception
            r2 = r5
        L61:
            java.lang.String r8 = "c.b.app1.sto.DbStore"
            java.lang.String r7 = "clearAllTables"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r3, r8, r7, r1, r0)     // Catch: java.lang.Throwable -> Ld2
            X.19kN r8 = r9.LJII()     // Catch: java.lang.Throwable -> Ld2
            java.lang.String r7 = "clear tables failed"
            java.lang.Object[] r1 = new java.lang.Object[r6]     // Catch: java.lang.Throwable -> Ld2
            r0 = 5
            r8.LJI(r0, r7, r3, r1)     // Catch: java.lang.Throwable -> Ld2
            X.19jn r0 = r9.LIZ     // Catch: java.lang.Throwable -> Ld2
            X.19jo r0 = r0.c     // Catch: java.lang.Throwable -> Ld2
            X.14wQ r1 = r0.LJJJJL     // Catch: java.lang.Throwable -> Ld2
            com.bytedance.applog.monitor.v3.StatsCountKeys r0 = com.bytedance.applog.monitor.v3.StatsCountKeys.DB_ERROR_COUNT     // Catch: java.lang.Throwable -> Ld2
            r1.LJ(r0, r4)     // Catch: java.lang.Throwable -> Ld2
            X.19jn r0 = r9.LIZ     // Catch: java.lang.Throwable -> Ld2
            X.19jo r0 = r0.c     // Catch: java.lang.Throwable -> Ld2
            X.14wQ r1 = r0.LJJJJL     // Catch: java.lang.Throwable -> Ld2
            java.lang.String r0 = "clearAllTables failed"
            r1.LJIIJJI(r0, r3, r4)     // Catch: java.lang.Throwable -> Ld2
        L8e:
            X.C12ZC.LJI(r2)
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            X.19jo r0 = r10.c
            X.19k9 r0 = r0.LJIILIIL
            X.19k3 r0 = r0.b
            if (r0 == 0) goto Lcc
            X.19js r2 = r0.clone()
            X.19k3 r2 = (X.C21666419k3) r2
            if (r2 == 0) goto Lcc
            long r0 = java.lang.System.currentTimeMillis()
            r2.LJIJJLI(r0)
            r0 = -1
            r2.x = r0
            X.19jt r0 = r10.k
            r0.LIZLLL(r2, r3, r4)
            X.19jt r0 = r10.k
            r0.LIZ(r2)
            r3.add(r2)
        Lbe:
            boolean r0 = r3.isEmpty()
            if (r0 != 0) goto Lcb
            X.19jm r0 = r10.LJI()
            r0.LJJI(r3, r4)
        Lcb:
            return
        Lcc:
            X.19jt r0 = r10.k
            r0.LIZLLL(r5, r3, r6)
            goto Lbe
        Ld2:
            r0 = move-exception
            X.C12ZC.LJI(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21664819jn.LIZJ(boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x02c7  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x056c  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x058a  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x0114 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:306:0x0054 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0219  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJ(java.util.ArrayList r26) {
        /*
            Method dump skipped, instructions count: 1492
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21664819jn.LJIIJ(java.util.ArrayList):void");
    }

    public final void LJIIL(int i, List list) {
        if (list != null && !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                LJIILIIL((AbstractC21662819jT) it.next(), i);
            }
        }
    }

    @Override // java.util.Comparator
    public final int compare(AbstractC21665319js abstractC21665319js, AbstractC21665319js abstractC21665319js2) {
        long j = abstractC21665319js.b - abstractC21665319js2.b;
        if (j < 0) {
            return -1;
        }
        if (j > 0) {
            return 1;
        }
        return 0;
    }

    public final void LJIILIIL(AbstractC21662819jT abstractC21662819jT, int i) {
        if (this.i != null && abstractC21662819jT != null) {
            abstractC21662819jT.LIZJ = true;
            if (Looper.myLooper() == this.i.getLooper()) {
                if (!(true ^ abstractC21662819jT.LIZ.c.LJIILJJIL)) {
                    abstractC21662819jT.LIZ(i);
                }
            } else {
                QmiHandler.removeMessages2(this.i, 6);
                Message messageObtainMessage = this.i.obtainMessage(6);
                messageObtainMessage.arg1 = i;
                this.i.sendMessage(messageObtainMessage);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00b6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIZ(boolean r25, java.lang.String[] r26) {
        /*
            Method dump skipped, instructions count: 1133
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21664819jn.LJIIIZ(boolean, java.lang.String[]):void");
    }

    public final void LJ(ArrayList<AbstractC21665319js> arrayList, InterfaceC21673419lB interfaceC21673419lB, EventStage eventStage) {
        if (interfaceC21673419lB.LIZ()) {
            return;
        }
        Iterator<AbstractC21665319js> it = arrayList.iterator();
        while (it.hasNext()) {
            AbstractC21665319js next = it.next();
            if (next instanceof C21665519ju) {
                C21665519ju c21665519ju = (C21665519ju) next;
                LJIIJJI(next, it, interfaceC21673419lB, MonitorKey.event_v3, eventStage, c21665519ju.z, c21665519ju.x);
            } else if (next instanceof C21665819jx) {
                C21665819jx c21665819jx = (C21665819jx) next;
                LJIIJJI(next, it, interfaceC21673419lB, MonitorKey.event, eventStage, c21665819jx.y, c21665819jx.A);
            } else if (next instanceof C21666119k0) {
                LJIIJJI(next, it, interfaceC21673419lB, MonitorKey.log_data, eventStage, "log_data", ((C21666119k0) next).x);
            }
        }
    }

    public final void LIZ(boolean z2, int i, long j, InterfaceC466510IBa interfaceC466510IBa) {
        CountDownLatch countDownLatch = new CountDownLatch(1);
        Message messageObtainMessage = this.f4543m.obtainMessage(i);
        C21671819kv c21671819kv = new C21671819kv();
        c21671819kv.LIZ = z2;
        c21671819kv.LIZIZ = interfaceC466510IBa;
        c21671819kv.LIZJ = j;
        c21671819kv.LIZLLL = countDownLatch;
        messageObtainMessage.obj = c21671819kv;
        this.f4543m.sendMessage(messageObtainMessage);
        try {
            countDownLatch.await();
        } catch (InterruptedException e) {
            CatcherTrace.reportThrowable(e, "c.b.app1.eng.Engine", "clearOrResetWhenSwitchChildMode", "java/lang/InterruptedException", ProfileManager.VERSION);
            this.c.LJJLIL.LJIILLIIL(y, "clearOrResetWhenSwitchChildMode interrupted", e, new Object[0]);
        }
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.19l7] */
    /* JADX WARN: Type inference failed for: r0v68, types: [X.02SY] */
    public C21664819jn(final C21664919jo c21664919jo, C21665019jp c21665019jp, C21661419jF c21661419jF, final C21667719kG c21667719kG, InterfaceC21673219l9 interfaceC21673219l9, C21667119kA c21667119kA) {
        this.c = c21664919jo;
        this.d = c21665019jp;
        c21665019jp.LJIILL = this;
        this.h = c21661419jF;
        this.x = c21667119kA;
        this.k = new C21665419jt(this);
        this.a = c21667719kG;
        this.f4544t = new InterfaceC21673419lB(c21664919jo) { // from class: X.19l7
            public final C21664919jo LIZ;

            @Override // X.InterfaceC21673419lB
            public final boolean LIZ() {
                this.LIZ.getClass();
                return true;
            }

            {
                this.LIZ = c21664919jo;
            }

            @Override // X.InterfaceC21673419lB
            public final boolean LIZIZ(MonitorKey monitorKey, String str, String str2) {
                this.LIZ.getClass();
                return false;
            }
        };
        String str = c21664919jo.LJIIIIZZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bd_tracker_w:");
        sb.append(str);
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2(StringBuilderCache.release(sb));
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        TransmitHandler transmitHandler = new TransmitHandler(pthreadHandlerThreadV2.getLooper(), this);
        QmiHandler.setName2(transmitHandler, "Engine_<init>_mWorkHandler");
        TransmitHandler transmitHandler2 = transmitHandler;
        this.f4543m = transmitHandler2;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("bd_tracker_n:");
        sb2.append(str);
        PthreadHandlerThreadV2 pthreadHandlerThreadV22 = new PthreadHandlerThreadV2(StringBuilderCache.release(sb2));
        ThreadMethodProxy.start(pthreadHandlerThreadV22);
        Looper looper = pthreadHandlerThreadV22.getLooper();
        this.b = looper;
        C0IBU c0ibu = LJIIIIZZ().LJ;
        c21667719kG.getClass();
        C21658919iq c21658919iq = c21665019jp.LIZIZ;
        c21667719kG.LIZJ = new C0IEF(c21667719kG.LIZLLL, c21667719kG.LIZIZ());
        if (!c21667719kG.LJFF.isEmpty()) {
            c21667719kG.LIZJ.LIZ(c21667719kG.LJFF);
            c21667719kG.LJFF.clear();
        }
        if (C21667719kG.LJIIJ) {
            TransmitHandler transmitHandler3 = new TransmitHandler(looper);
            QmiHandler.setName2(transmitHandler3, "BdInstallImpl_init_handler");
            final TransmitHandler transmitHandler4 = transmitHandler3;
            C21672619l3 c21672619l3 = new C21672619l3();
            c21672619l3.LIZ = new Executor() { // from class: X.02SY
                @Override // java.util.concurrent.Executor
                public final void execute(Runnable runnable) {
                    if (transmitHandler4.getLooper() == Looper.myLooper()) {
                        runnable.run();
                    } else {
                        transmitHandler4.post(runnable);
                    }
                }
            };
            c21672619l3.LIZIZ = looper;
            InterfaceC466660IBp interfaceC466660IBpLIZIZ = c21667719kG.LIZIZ();
            String str2 = c21658919iq.LIZ;
            interfaceC466660IBpLIZIZ.getClass();
            C02SY c02sy = c21672619l3.LIZ;
            if (c02sy != null) {
                ((ConcurrentHashMap) C442550HGw.LIZ).put(str2, c02sy);
            }
            Looper looper2 = c21672619l3.LIZIZ;
            if (looper2 != null) {
                ((ConcurrentHashMap) C442550HGw.LIZJ).put(str2, looper2);
            }
        }
        C0I9G c0i9g = new C0I9G() { // from class: X.19ku
            @Override // X.C0I9G
            public void onEvent(String str3, JSONObject jSONObject) {
                if (c21667719kG.LIZLLL.LJJJJ) {
                    c21667719kG.LIZLLL.LLJJI(str3, jSONObject);
                }
            }
        };
        c21667719kG.LIZLLL.LLJJ();
        C466060I9h c466060I9h = c21667719kG.LIZ;
        c466060I9h.LJIIL = c21667719kG.LIZLLL.LJIIIZ;
        c21658919iq.getClass();
        c466060I9h.LJJIIZ = null;
        c466060I9h.LJI = c21658919iq.LJIJJLI;
        c466060I9h.LJIIJ = Integer.parseInt(c21658919iq.LIZ);
        c466060I9h.LIZLLL = c21658919iq.LJI;
        c466060I9h.LJJII = c21658919iq.LIZLLL;
        c466060I9h.LJJIII = c21658919iq.LJFF;
        c466060I9h.LJIJJ = c21658919iq.LJIIJ;
        c466060I9h.LJ = c0i9g;
        c466060I9h.LJIJJLI = c21658919iq.LIZJ;
        c466060I9h.LJIL = c21658919iq.LJIILIIL;
        c466060I9h.LJII = c21658919iq.LJII;
        c466060I9h.LJJIJIIJI = c21658919iq.LJJIIJ;
        c466060I9h.LJJIJ = null;
        c466060I9h.LJJI = c21658919iq.LJJIII;
        c466060I9h.LJJIIZI = false;
        c466060I9h.LJIIIZ = c21667719kG.LIZLLL.LJIJJ;
        c466060I9h.LJJIIJZLJL = null;
        final C21664919jo c21664919jo2 = c21667719kG.LIZLLL;
        c466060I9h.LJIIJJI = new InterfaceC444260HNl(c21664919jo2) { // from class: X.19jQ
            public final C21664919jo LIZ;

            {
                this.LIZ = c21664919jo2;
            }

            public final void LIZJ(String str3, String str4) {
                if (C21667519kE.LIZIZ()) {
                    return;
                }
                if (C12ZC.LJIIIIZZ(str4)) {
                    try {
                        this.LIZ.LJ.LJI(CameraPositionSearchWaitTime.DEFAULT, str3, null, str4.getBytes("UTF-8"));
                        return;
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.app1.bdinstall.BDInstallNetworkClientWrapper", "sendResponse2DevTools", "java/lang/Throwable", ProfileManager.VERSION);
                        return;
                    }
                }
                this.LIZ.LJ.LJI(-1, str3, "BDInstall get response empty", null);
            }

            @Override // X.InterfaceC444260HNl
            public final String get(String str3, Map<String, String> map) {
                String string;
                if (C21667519kE.LIZIZ()) {
                    string = "";
                } else {
                    string = UUID.randomUUID().toString();
                    this.LIZ.LJ.LJIIIIZZ(str3, string, null, 0, map);
                }
                String str4 = this.LIZ.getNetClient().get(str3, map);
                LIZJ(string, str4);
                return str4;
            }

            @Override // X.InterfaceC444260HNl
            public final byte[] LIZ(String str3, Map map, byte[] bArr) {
                String str4;
                String strLIZIZ = LIZIZ(str3, map, bArr);
                byte[] bArrLIZ = this.LIZ.getNetClient().LIZ(str3, map, bArr);
                if (bArrLIZ != null) {
                    str4 = new String(bArrLIZ);
                } else {
                    str4 = "";
                }
                LIZJ(strLIZIZ, str4);
                return bArrLIZ;
            }

            public final String LIZIZ(String str3, Map map, byte[] bArr) {
                if (C21667519kE.LIZIZ()) {
                    return "";
                }
                String string = UUID.randomUUID().toString();
                this.LIZ.LJ.LJII(str3, string, map, bArr);
                return string;
            }

            @Override // X.InterfaceC444260HNl
            public final String post(String str3, Map map, byte[] bArr) {
                String strLIZIZ = LIZIZ(str3, map, bArr);
                String strPost = this.LIZ.getNetClient().post(str3, map, bArr);
                LIZJ(strLIZIZ, strPost);
                return strPost;
            }
        };
        c466060I9h.LJIJI = c21658919iq.LJIILLIIL;
        c466060I9h.LJIIZILJ = c21658919iq.LJIILJJIL;
        c466060I9h.LJIILL = c21658919iq.LJIIL;
        c466060I9h.LJIJ = c21658919iq.LJIILL;
        c466060I9h.LJIILLIIL = c21658919iq.LJIIZILJ;
        c466060I9h.LJJ = c21658919iq.LJIIIZ;
        c466060I9h.LJFF = false;
        c466060I9h.LJIILIIL = c21658919iq.LJJI;
        c466060I9h.LJIILJJIL = c21658919iq.LJIJ;
        C440250H8a.LIZIZ = Boolean.valueOf(c21665019jp.LJ());
        c466060I9h.LIZJ = c21658919iq.LJJIFFI;
        c466060I9h.LJIIIIZZ = c21667719kG.LIZJ;
        c466060I9h.LJJIJL = c21658919iq.LJIJJ;
        c466060I9h.LJJIZ = c21658919iq.LJJIIZI;
        c466060I9h.LJJIL = false;
        c466060I9h.LJJIJIL = true;
        c466060I9h.LJJJ = null;
        c466060I9h.LJJIJLIJ = true;
        if (interfaceC21673219l9 != null) {
            interfaceC21673219l9.LIZ(c21667719kG.LIZ);
        }
        synchronized (C21667719kG.class) {
            C466050I9g c466050I9gLIZ = c21667719kG.LIZ.LIZ();
            ((C466190I9u) c21667719kG.LIZIZ()).LJII(c466050I9gLIZ, c0ibu);
            c21667719kG.LIZ = null;
            c21667719kG.LIZIZ = c466050I9gLIZ;
        }
        if (interfaceC21673219l9 != null) {
            interfaceC21673219l9.LIZIZ();
        }
        this.w = new C21667919kI(c21664919jo, looper);
        if (c21664919jo.LLJILJILJ() > 0) {
            this.s = new C21661919jK(this, C21657919ig.LIZJ(c21664919jo.LJIIIZ, C21663019jV.LIZIZ(c21664919jo, "sampling_list")));
        }
        if (c21665019jp.LIZIZ.LIZIZ) {
            this.o = true;
            transmitHandler2.sendEmptyMessage(1);
            transmitHandler2.sendEmptyMessageDelayed(2, 200L);
        }
        transmitHandler2.sendEmptyMessage(25);
        transmitHandler2.sendEmptyMessage(10);
        c21665019jp.LIZIZ.getClass();
        if (c21664919jo.LJJJ && AppLog.getInstance() == c21664919jo) {
            transmitHandler2.sendEmptyMessageDelayed(24, ImSdkSlowDbOpCostLimitSettings.DEFAULT);
        }
    }

    public final void LJIIJJI(AbstractC21665319js abstractC21665319js, Iterator<AbstractC21665319js> it, InterfaceC21673419lB interfaceC21673419lB, MonitorKey monitorKey, EventStage eventStage, String str, String str2) {
        if (interfaceC21673419lB.LIZIZ(monitorKey, str, str2)) {
            it.remove();
            if (abstractC21665319js.s > 0) {
                C21667419kD.LIZIZ(this.c.LJJJJL, eventStage, abstractC21665319js);
            }
            this.c.LJJJJL.LJ(StatsCountKeys.FILTER_DROP_EVENT_COUNT, 1);
            if (interfaceC21673419lB instanceof C21661919jK) {
                this.c.LJJJJL.LJ(StatsCountKeys.SAMPLING_DROP_EVENT_COUNT, 1);
                C20469814wX.LIZJ.LIZIZ(ExceptionType.InterruptionSampling, abstractC21665319js.LJIIIZ());
            } else {
                C20469814wX.LIZJ.LIZIZ(ExceptionType.InterruptionEventList, abstractC21665319js.LJIIIZ());
            }
            this.c.LJJLIL.LJFF(0, y, "event:{} is match filter:{} drop!", str, interfaceC21673419lB);
        }
    }
}
