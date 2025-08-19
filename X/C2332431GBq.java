package X;

import Y.ARunnableS47S1200000_50;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pia.core.api.bridge.PiaMethod;
import com.bytedance.pia.core.utils.ThreadUtil;
import com.bytedance.pia.core.worker.Worker;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import java.lang.ref.WeakReference;

/* renamed from: X.1GBq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2332431GBq implements C1GD2<C2332731GCu, C1GDT> {
    public static final PiaMethod<C2332731GCu, C1GDT> LIZ = new PiaMethod<>("pia.internal.worker.runTask", PiaMethod.Scope.Render, new C1G1G() { // from class: X.1GDi
        @Override // X.C1G1G
        public final Object create() {
            return new C2332431GBq();
        }

        @Override // X.C1G1G
        public final Object create(Object obj) {
            return create();
        }
    });

    @Override // X.C1GD2
    public final void LIZ(C1GCT c1gct, Object obj, final C1GCX c1gcx, final C2332751GCw c2332751GCw) {
        String str;
        long jLongValue;
        C2332731GCu c2332731GCu = (C2332731GCu) obj;
        if (c2332731GCu.LIZ == null) {
            c2332751GCw.accept(new PiaMethod.InvalidParamsError("Parameter 'url' is required!"));
            return;
        }
        if (!TextUtils.isEmpty(c2332731GCu.LIZIZ)) {
            str = c2332731GCu.LIZIZ;
        } else {
            str = "RunTask";
        }
        Long l = c2332731GCu.LJ;
        if (l != null) {
            if (l.longValue() >= 0 && c2332731GCu.LJ.longValue() <= 600) {
                jLongValue = c2332731GCu.LJ.longValue();
            } else {
                c2332751GCw.accept(new PiaMethod.InvalidParamsError("Parameter 'execute_time_limit' should be in range 0~600!"));
                return;
            }
        } else {
            jLongValue = 30;
        }
        Object jsonObject = c2332731GCu.LIZLLL;
        if (jsonObject != null && !(jsonObject instanceof JsonNull)) {
            if (!(jsonObject instanceof JsonObject)) {
                c2332751GCw.accept(new PiaMethod.InvalidParamsError("Parameters 'params' must be an object!"));
                return;
            }
        } else {
            jsonObject = new JsonObject();
        }
        C2332381GBl c2332381GBl = c1gct.LIZIZ;
        C2332341GBh c2332341GBh = new C2332341GBh();
        c2332341GBh.LIZJ = c2332381GBl;
        c2332341GBh.LJII = str;
        c2332341GBh.LIZ = c2332731GCu.LIZJ;
        c2332341GBh.LIZIZ = c2332731GCu.LIZ;
        c2332341GBh.LJ = new InterfaceC1508420pFN() { // from class: X.1GDQ
            @Override // X.InterfaceC1508420pFN
            public final void accept(Object obj2) {
                c1gcx.accept(new Object((JsonObject) obj2) { // from class: X.1GDT

                    @SerializedName("result")
                    public final JsonObject LIZ;

                    {
                        this.LIZ = jsonObject;
                    }
                });
            }
        };
        c2332341GBh.LJIIIIZZ = c2332381GBl.LJIILJJIL;
        C1GC2 c1gc2LIZ = c2332341GBh.LIZ();
        if (c1gc2LIZ == null) {
            c2332751GCw.accept(new PiaMethod.Error(-10001));
            return;
        }
        Object obj2 = c2332381GBl.get(c1gc2LIZ.LIZJ);
        if (obj2 instanceof String) {
            Object obj3 = c2332381GBl.get((String) obj2);
            if ((obj3 instanceof Worker) && ((Worker) obj3).LIZ()) {
                c2332751GCw.accept(new PiaMethod.Error(-10005));
                return;
            }
        }
        try {
            final Worker worker = new Worker(c1gc2LIZ);
            String strLIZJ = c1gct.LIZIZ.LIZJ(worker);
            C2332381GBl c2332381GBl2 = c1gct.LIZIZ;
            String string = worker.LJIIIIZZ.toString();
            if (TextUtils.isEmpty(string)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("javascript:");
                sb.append(worker.LJIIIZ);
                string = StringBuilderCache.release(sb);
            }
            c2332381GBl2.LIZ(strLIZJ, string);
            ThreadUtil.LIZ().postDelayed(new ARunnableS47S1200000_50(new WeakReference(c1gct.LIZIZ), strLIZJ, c2332751GCw, 0), jLongValue * 1000);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("!function(a){globalThis._pia_task_={params:a,callback:function(a){NativeModules.get(\"BaseModule\").terminateWithResult(a)}}}(");
            sb2.append(jsonObject);
            sb2.append(")");
            worker.LIZJ(StringBuilderCache.release(sb2));
            worker.LJI();
            worker.LIZLLL.LIZJ(new InterfaceC1508420pFN() { // from class: X.1GD8
                @Override // X.InterfaceC1508420pFN
                public final void accept(Object obj4) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("[RunTask] unhandled message: ");
                    sb3.append(obj4);
                    C1GBK.LJFF(StringBuilderCache.release(sb3));
                }
            });
            worker.LJFF(new InterfaceC1508420pFN() { // from class: X.1GD3
                @Override // X.InterfaceC1508420pFN
                public final void accept(Object obj4) {
                    InterfaceC1508420pFN interfaceC1508420pFN = c2332751GCw;
                    Worker worker2 = worker;
                    interfaceC1508420pFN.accept(new PiaMethod.Error(-10007, (String) obj4));
                    worker2.LJII(null);
                }
            });
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pi.co.br.met1.wor14", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            if (th instanceof PiaMethod.Error) {
                c2332751GCw.accept(th);
            } else {
                c2332751GCw.accept(new PiaMethod.Error(th.toString()));
            }
        }
    }
}
