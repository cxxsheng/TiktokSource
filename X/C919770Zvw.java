package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.logsdk.format.Spm;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Zvw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C919770Zvw implements InterfaceC919800Zvz {
    public final C919780Zvx LIZ;
    public final Map<Class<? extends AbstractC919760Zvv>, AbstractC919760Zvv> LIZIZ = new LinkedHashMap();
    public boolean LIZJ;

    @Override // X.InterfaceC919800Zvz
    public final boolean isDestroyed() {
        return this.LIZJ;
    }

    public C919770Zvw(C919780Zvx c919780Zvx) {
        this.LIZ = c919780Zvx;
    }

    @Override // X.InterfaceC919800Zvz
    public final void LIZ(Class<? extends AbstractC919760Zvv> task, Map<String, ? extends Object> extra) {
        AbstractC919760Zvv abstractC919760Zvv;
        String spm;
        String spm2;
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(extra, "extra");
        if (this.LIZIZ.containsKey(task) && (abstractC919760Zvv = (AbstractC919760Zvv) ((LinkedHashMap) this.LIZIZ).get(task)) != null) {
            C919780Zvx c919780Zvx = this.LIZ;
            if (c919780Zvx != null && C919780Zvx.LIZ() && !abstractC919760Zvv.isIgnored() && (spm2 = abstractC919760Zvv.getSpm()) != null && !Intrinsics.areEqual(spm2, "")) {
                Spm.Companion.getClass();
                Spm spmLIZ = C1614140rzt.LIZ(spm2);
                if (!extra.isEmpty()) {
                    HashMap map = new HashMap();
                    map.putAll(extra);
                    spmLIZ.args(map);
                }
                spmLIZ.addArg("state", "before");
                spmLIZ.businessId(c919780Zvx.a);
                C928320a9j.LIZ(spmLIZ, "room_enter");
            }
            abstractC919760Zvv.LIZ(extra);
            C919780Zvx c919780Zvx2 = this.LIZ;
            if (c919780Zvx2 != null && C919780Zvx.LIZ() && !abstractC919760Zvv.isIgnored() && (spm = abstractC919760Zvv.getSpm()) != null && !Intrinsics.areEqual(spm, "")) {
                Spm.Companion.getClass();
                Spm spmLIZ2 = C1614140rzt.LIZ(spm);
                try {
                    Map<String, Object> propertyParams = abstractC919760Zvv.getPropertyParams();
                    if (propertyParams != null) {
                        HashMap map2 = new HashMap();
                        map2.putAll(propertyParams);
                        spmLIZ2.args(map2);
                    }
                } catch (IllegalStateException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.ch.r.log.roo16", "ltaaf", "java/lang/IllegalStateException", ProfileManager.VERSION);
                    ALogger.w("", e);
                } catch (NullPointerException e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.a.li.ch.r.log.roo16", "ltaaf", "java/lang/NullPointerException", ProfileManager.VERSION);
                    ALogger.w("", e2);
                }
                spmLIZ2.addArg("state", "after");
                spmLIZ2.businessId(c919780Zvx2.a);
                C928320a9j.LIZ(spmLIZ2, "room_enter");
            }
        }
    }
}
