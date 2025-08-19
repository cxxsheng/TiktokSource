package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.pia.core.api.bridge.PiaMethod;
import com.bytedance.pia.core.setting.Config;
import com.bytedance.pia.core.setting.Settings;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.Lazy;

/* renamed from: X.1GBw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2332491GBw implements C1GD2<Void, C1GAD> {
    public static final PiaMethod<Void, C1GAD> LIZ = new PiaMethod<>("pia.internal.setting.get", PiaMethod.Scope.All, new C1G1G() { // from class: X.1GDl
        @Override // X.C1G1G
        public final Object create() {
            return new C2332491GBw();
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
            Lazy<Settings> lazy = Settings.LJJIII;
            c1gcx.accept(new Object((Map) C19869612hv.LIZ().LJIL.getValue(), (Map) C19869612hv.LIZ().LJJ.getValue(), c2332391GBm.LIZLLL) { // from class: X.1GAD

                @SerializedName("base")
                public Map<String, Boolean> LIZ;

                @SerializedName("feature")
                public Map<String, Boolean> LIZIZ;

                @SerializedName("pageSetting")
                public Config LIZJ;

                {
                    this.LIZ = map;
                    this.LIZIZ = map;
                    this.LIZJ = config;
                }
            });
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pi.co.br.met1.set38", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            c2332751GCw.accept(new PiaMethod.Error(th.toString()));
        }
    }
}
