package X;

import O.O;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QKU, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0QKU extends AbstractC1444980nb3 {
    public final C0QKV<? extends Widget> LIZ;

    @Override // X.C0QKM
    public final C0QKL LIZIZ() {
        return new C0QKL() { // from class: X.0QKT
            @Override // X.C0QKL
            public final boolean LIZIZ() {
                return true;
            }

            @Override // X.C0QKL
            public final <T extends InterfaceC1445080nbD> Widget LIZ(T t2) {
                try {
                    ALogger.e("EasyWidgetCommonDesc", O.C("Create ", this.LIZ.LIZ.LIZ, " Instance."));
                    return (Widget) this.LIZ.LIZ.LIZIZ.newInstance();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.bro.pre2.v2.com3.des2.EasyWidgetCommonDesc$getLoadInfo$1", "createWidget", "java/lang/Exception", ProfileManager.VERSION);
                    ALogger.e("EasyWidgetCommonDesc", O.C("Create ", this.LIZ.LIZ.LIZ, " Instance Error."));
                    return null;
                }
            }
        };
    }

    @Override // X.AbstractC1444980nb3
    public final String LIZJ() {
        return this.LIZ.LIZ;
    }

    public C0QKU(C0QKV<? extends Widget> easyConfig) {
        Intrinsics.checkNotNullParameter(easyConfig, "easyConfig");
        this.LIZ = easyConfig;
    }
}
