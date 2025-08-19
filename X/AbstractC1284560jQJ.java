package X;

import com.bytedance.apm.data.ITypeData;
import com.bytedance.apm.thread.AsyncEventManager;
import com.bytedance.services.slardar.config.IConfigListener;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.LinkedList;
import org.json.JSONObject;

/* renamed from: X.0jQJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public abstract class AbstractC1284560jQJ<T extends ITypeData> implements IConfigListener {
    public static int f = 1000;
    public static boolean g = true;
    public static boolean h;
    public final LinkedList<T> a = new LinkedList<>();
    public volatile boolean b;
    public volatile boolean c;
    public boolean d;
    public InterfaceC1284100jPZ e;

    public boolean LIZ(T t2) {
        return true;
    }

    public abstract void LIZJ(T t2);

    public void LJ(T t2) {
    }

    @Override // com.bytedance.services.slardar.config.IConfigListener
    public void onRefresh(JSONObject jSONObject, boolean z) {
    }

    @Override // com.bytedance.services.slardar.config.IConfigListener
    public final void onReady() {
        this.b = true;
        AsyncEventManager.getInstance().post(new Runnable() { // from class: X.0H5g
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                LinkedList linkedList;
                synchronized (this.a.a) {
                    linkedList = new LinkedList(this.a.a);
                    this.a.a.clear();
                }
                Iterator it = linkedList.iterator();
                while (it.hasNext()) {
                    this.a.LIZJ((ITypeData) it.next());
                }
            }
        });
    }

    public final void LIZIZ(final T t2) {
        if (!AsyncEventManager.getInstance().inWorkThread()) {
            AsyncEventManager.getInstance().post(new Runnable() { // from class: X.0jRv
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.b.LIZLLL(t2);
                }
            });
        } else {
            LIZLLL(t2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0067 A[Catch: all -> 0x006e, TryCatch #1 {, blocks: (B:13:0x0019, B:15:0x0023, B:17:0x002f, B:19:0x0033, B:20:0x003f, B:23:0x0045, B:25:0x005c, B:26:0x0067, B:27:0x006c), top: B:34:0x0019, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(T r7) {
        /*
            r6 = this;
            boolean r0 = r6.LIZ(r7)
            if (r0 != 0) goto L7
            return
        L7:
            r6.LJ(r7)
            boolean r0 = r6.b
            if (r0 == 0) goto L12
            r6.LIZJ(r7)
        L11:
            return
        L12:
            java.lang.String r4 = "apm_cache_buffer_full:"
            if (r7 == 0) goto L11
            java.util.LinkedList<T extends com.bytedance.apm.data.ITypeData> r5 = r6.a
            monitor-enter(r5)
            java.util.LinkedList<T extends com.bytedance.apm.data.ITypeData> r0 = r6.a     // Catch: java.lang.Throwable -> L6e
            int r1 = r0.size()     // Catch: java.lang.Throwable -> L6e
            int r0 = X.AbstractC1284560jQJ.f     // Catch: java.lang.Throwable -> L6e
            if (r1 <= r0) goto L67
            java.util.LinkedList<T extends com.bytedance.apm.data.ITypeData> r0 = r6.a     // Catch: java.lang.Throwable -> L6e
            java.lang.Object r3 = r0.poll()     // Catch: java.lang.Throwable -> L6e
            com.bytedance.apm.data.ITypeData r3 = (com.bytedance.apm.data.ITypeData) r3     // Catch: java.lang.Throwable -> L6e
            boolean r0 = X.AbstractC1284560jQJ.h     // Catch: java.lang.Throwable -> L6e
            if (r0 == 0) goto L3f
            boolean r0 = r6.c     // Catch: java.lang.Throwable -> L6e
            if (r0 != 0) goto L3f
            com.bytedance.apm.MonitorCoreExceptionManager r1 = com.bytedance.apm.MonitorCoreExceptionManager.getInstance()     // Catch: java.lang.Throwable -> L6e
            java.lang.String r0 = "apm_cache_buffer_full"
            r1.ensureNotReachHere(r0)     // Catch: java.lang.Throwable -> L6e
            r0 = 1
            r6.c = r0     // Catch: java.lang.Throwable -> L6e
        L3f:
            boolean r0 = X.AbstractC1284560jQJ.g     // Catch: java.lang.Throwable -> L6e
            if (r0 == 0) goto L67
            if (r3 == 0) goto L67
            java.lang.String r2 = "apm_debug"
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L5b java.lang.Throwable -> L6e
            r1.<init>(r4)     // Catch: java.lang.Exception -> L5b java.lang.Throwable -> L6e
            org.json.JSONObject r0 = r3.packLog()     // Catch: java.lang.Exception -> L5b java.lang.Throwable -> L6e
            r1.append(r0)     // Catch: java.lang.Exception -> L5b java.lang.Throwable -> L6e
            java.lang.String r0 = r1.toString()     // Catch: java.lang.Exception -> L5b java.lang.Throwable -> L6e
            X.C1285410jRg.LIZIZ(r2, r0)     // Catch: java.lang.Exception -> L5b java.lang.Throwable -> L6e
            goto L67
        L5b:
            r4 = move-exception
            java.lang.String r3 = "c.b.apm.dat.BaseDataPipeline"
            java.lang.String r2 = "ca"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> L6e
        L67:
            java.util.LinkedList<T extends com.bytedance.apm.data.ITypeData> r0 = r6.a     // Catch: java.lang.Throwable -> L6e
            r0.add(r7)     // Catch: java.lang.Throwable -> L6e
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L6e
            return
        L6e:
            r0 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L6e
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC1284560jQJ.LIZLLL(com.bytedance.apm.data.ITypeData):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0069  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(final java.lang.String r8, final java.lang.String r9, org.json.JSONObject r10, boolean r11, boolean r12, boolean r13) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 269
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC1284560jQJ.LJFF(java.lang.String, java.lang.String, org.json.JSONObject, boolean, boolean, boolean):void");
    }
}
