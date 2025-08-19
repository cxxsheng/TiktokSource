package X;

import O.O;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QKQ, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0QKQ extends AbstractC1444980nb3 {
    public final C0QKS<? extends Widget> LIZ;

    @Override // X.C0QKM
    public final C0QKL LIZIZ() {
        return new C0QKL() { // from class: X.0QKR
            @Override // X.C0QKL
            public final boolean LIZIZ() {
                return true;
            }

            @Override // X.C0QKL
            public final <T extends InterfaceC1445080nbD> Widget LIZ(T t2) {
                try {
                    ALogger.i("EasyWidgetCommonDesc", O.C("Create ", this.LIZ.LIZ.LIZ, " Instance."));
                    return (Widget) this.LIZ.LIZ.LIZIZ.newInstance();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.bro.l.w.EasyWidgetCommonDesc$getLoadInfo$1", "createWidget", "java/lang/Exception", ProfileManager.VERSION);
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

    @Override // X.AbstractC1444980nb3
    public final Integer LJ() {
        return Integer.valueOf(this.LIZ.LIZJ);
    }

    public C0QKQ(C0QKS<? extends Widget> easyConfig) {
        Intrinsics.checkNotNullParameter(easyConfig, "easyConfig");
        this.LIZ = easyConfig;
    }
}
