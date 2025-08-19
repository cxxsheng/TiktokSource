package X;

import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sync.v4.presistence.DBServiceImplV4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14Zd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20327814Zd {
    public final Context LIZ;

    public final void LIZ() {
        if (!C20328114Zg.LIZJ(this.LIZ).LIZ()) {
            C20328114Zg.LIZJ(this.LIZ).LIZLLL(true);
            ((InterfaceC20327914Ze) C0HKM.LIZ(InterfaceC20327914Ze.class)).LJJLIIIJLLLLLLLZ();
        }
    }

    public final void LIZIZ() {
        try {
            InterfaceC20327914Ze interfaceC20327914Ze = (InterfaceC20327914Ze) C0HKM.LIZ(InterfaceC20327914Ze.class);
            if (interfaceC20327914Ze != null) {
                interfaceC20327914Ze.reset();
            }
            InterfaceC20333014aT dBServiceImplV4 = (InterfaceC20333014aT) C0HKM.LIZ(InterfaceC20333014aT.class);
            if (dBServiceImplV4 == null) {
                dBServiceImplV4 = new DBServiceImplV4(this.LIZ);
            }
            dBServiceImplV4.LJLI();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sy.v4.pro3.WsChannelMsgProcessorV4", "clearDatabase", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public C20327814Zd(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
    }
}
