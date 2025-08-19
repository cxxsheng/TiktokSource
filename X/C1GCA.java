package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.pia.core.api.bridge.PiaMethod;
import com.bytedance.pia.core.plugins.BootPlugin;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonArray;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.1GCA, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1GCA implements C1GD2<Void, C1GDS> {
    public static final PiaMethod<Void, C1GDS> LIZ = new PiaMethod<>("pia.internal.boot.get", PiaMethod.Scope.All, new C1G1G() { // from class: X.1GDg
        @Override // X.C1G1G
        public final Object create() {
            return new C1GCA();
        }

        @Override // X.C1G1G
        public final Object create(Object obj) {
            return create();
        }
    });

    @Override // X.C1GD2
    public final void LIZ(C1GCT c1gct, Object obj, C1GCX c1gcx, C2332751GCw c2332751GCw) {
        try {
            C2332391GBm c2332391GBm = (C2332391GBm) c1gct.LIZIZ;
            AbstractC2332661GCn abstractC2332661GCnLJFF = c2332391GBm.LJFF("boot");
            if (abstractC2332661GCnLJFF instanceof BootPlugin) {
                c2332391GBm.LJIJ.LJI(0);
                final JsonArray jsonArray = ((BootPlugin) abstractC2332661GCnLJFF).LIZJ;
                c1gcx.accept(new Object(jsonArray) { // from class: X.1GDS

                    @SerializedName("results")
                    public JsonArray LIZ;

                    {
                        this.LIZ = jsonArray;
                    }
                });
            } else {
                c2332391GBm.LJIJ.LJIIIZ = 4;
                c2332751GCw.accept(new PiaMethod.Error());
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pi.co.br.met1.boo17", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            C2332381GBl c2332381GBl = c1gct.LIZIZ;
            if (c2332381GBl instanceof C2332391GBm) {
                c2332381GBl.LJIJ.LJIIIZ = 4;
            }
            c2332751GCw.accept(new PiaMethod.Error(th.toString()));
        }
    }
}
