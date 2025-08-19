package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.pia.core.api.bridge.PiaMethod;
import com.bytedance.pia.core.tracing.OnlineTracing;
import com.bytedance.pia.core.worker.Worker;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.1GBr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2332441GBr implements C1GD2<C1GDK, C2332801GDb> {
    public static final PiaMethod<C1GDK, C2332801GDb> LIZ = new PiaMethod<>("pia.internal.worker.create", PiaMethod.Scope.Render, new C1G1G() { // from class: X.1GDo
        @Override // X.C1G1G
        public final Object create() {
            return new C2332441GBr();
        }

        @Override // X.C1G1G
        public final Object create(Object obj) {
            return create();
        }
    });

    @Override // X.C1GD2
    public final void LIZ(final C1GCT c1gct, Object obj, C1GCX c1gcx, C2332751GCw c2332751GCw) {
        C1GDK c1gdk = (C1GDK) obj;
        String str = c1gdk.LIZ;
        if (str == null) {
            c2332751GCw.accept(new PiaMethod.InvalidParamsError("Parameter 'url' is required!"));
            return;
        }
        final C2332391GBm c2332391GBm = (C2332391GBm) c1gct.LIZIZ;
        C2332341GBh c2332341GBh = new C2332341GBh();
        c2332341GBh.LIZJ = c2332391GBm;
        c2332341GBh.LJII = c1gdk.LIZJ;
        c2332341GBh.LIZ = c1gdk.LIZIZ;
        c2332341GBh.LIZIZ = str;
        c2332341GBh.LJIIIIZZ = c2332391GBm.LJIILJJIL;
        C1GC2 c1gc2LIZ = c2332341GBh.LIZ();
        if (c1gc2LIZ == null) {
            c2332751GCw.accept(new PiaMethod.Error(-10001));
            return;
        }
        try {
            Worker worker = new Worker(c1gc2LIZ);
            worker.LJI();
            final String strLIZJ = c2332391GBm.LIZJ(worker);
            if (strLIZJ == null) {
                c2332751GCw.accept(new PiaMethod.Error(-10002));
                return;
            }
            worker.LIZLLL.LIZJ(new InterfaceC1508420pFN() { // from class: X.1GC3
                @Override // X.InterfaceC1508420pFN
                public final void accept(Object obj2) {
                    C2332391GBm c2332391GBm2 = c2332391GBm;
                    InterfaceC1508370pFI interfaceC1508370pFI = c1gct;
                    final String str2 = strLIZJ;
                    final JsonObject jsonObject = (JsonObject) obj2;
                    if (jsonObject != null) {
                        OnlineTracing onlineTracing = c2332391GBm2.LJIJ;
                        onlineTracing.getClass();
                        if (!onlineTracing.LIZLLL() && jsonObject.has("t")) {
                            float asFloat = jsonObject.get("t").getAsFloat();
                            if (asFloat == 10.0f) {
                                onlineTracing.LIZIZ("NBF");
                                onlineTracing.LJI(1);
                            } else if (asFloat == 11.0f) {
                                onlineTracing.LIZIZ("NDF");
                                onlineTracing.LJI(2);
                                try {
                                    if (jsonObject.get("p").getAsJsonObject().get("response").getAsJsonObject().get("statusCode").getAsFloat() == 1.0f) {
                                        onlineTracing.LJIIIZ = 0;
                                    } else {
                                        onlineTracing.LJIIIZ = 8;
                                    }
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.b.pi.co.tracing.OnlineTracing", "handlerWorkerMessage", "java/lang/Throwable", ProfileManager.VERSION);
                                    onlineTracing.LJIIIZ = 8;
                                }
                            }
                        }
                        interfaceC1508370pFI.LIZ(new Object(str2, jsonObject) { // from class: X.1GDc

                            @SerializedName("worker")
                            public String LIZ;

                            @SerializedName("message")
                            public JsonObject LIZIZ;

                            {
                                this.LIZ = str2;
                                this.LIZIZ = jsonObject;
                            }
                        }, "pia.internal.worker.onMessage");
                    }
                }
            });
            worker.LJFF(new InterfaceC1508420pFN() { // from class: X.1GD1
                @Override // X.InterfaceC1508420pFN
                public final void accept(Object obj2) {
                    C2332391GBm c2332391GBm2 = c2332391GBm;
                    InterfaceC1508370pFI interfaceC1508370pFI = c1gct;
                    final String str2 = strLIZJ;
                    final String str3 = (String) obj2;
                    if (str3 != null) {
                        c2332391GBm2.LJIJ.LJIIIZ = 2;
                        interfaceC1508370pFI.LIZ(new Object(str2, str3) { // from class: X.1GDq

                            @SerializedName("worker")
                            public String LIZ;

                            @SerializedName("error")
                            public String LIZIZ;

                            {
                                this.LIZ = str2;
                                this.LIZIZ = str3;
                            }
                        }, "pia.internal.worker.onError");
                    }
                }
            });
            c1gcx.accept(new Object(strLIZJ) { // from class: X.1GDb

                @SerializedName("worker")
                public final String LIZ;

                {
                    this.LIZ = strLIZJ;
                }
            });
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pi.co.br.met1.wor5", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            if (th instanceof PiaMethod.Error) {
                c2332751GCw.accept(th);
            } else {
                c2332751GCw.accept(new PiaMethod.Error(-10002, th.toString()));
            }
        }
    }
}
