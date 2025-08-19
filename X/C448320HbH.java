package X;

import android.content.Context;
import com.bytedance.common.support.PushCommonSupport;
import com.ss.alive.monitor.services.impl.AssociationStartMonitorEventServiceImpl;

/* renamed from: X.0HbH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C448320HbH implements InterfaceC448990HcM {
    public static volatile C448320HbH LIZIZ;
    public static volatile C448260HbB LIZJ;
    public static volatile AssociationStartMonitorEventServiceImpl LIZLLL;
    public Context LIZ;

    public static InterfaceC448990HcM LIZJ() {
        if (LIZIZ == null) {
            synchronized (C448320HbH.class) {
                if (LIZIZ == null) {
                    LIZIZ = new C448320HbH();
                }
            }
        }
        return LIZIZ;
    }

    public final InterfaceC448390HbO LIZ() {
        if (LIZLLL == null) {
            synchronized (this) {
                if (LIZLLL == null) {
                    Context context = this.LIZ;
                    if (context == null) {
                        context = PushCommonSupport.getInstance().getPushConfigurationService().getPushCommonConfiguration().mApplication;
                    }
                    LIZLLL = new AssociationStartMonitorEventServiceImpl(context);
                }
            }
        }
        return LIZLLL;
    }

    public final InterfaceC448980HcL LIZIZ(Context context) {
        this.LIZ = context;
        if (LIZJ == null) {
            synchronized (this) {
                if (LIZJ == null) {
                    LIZJ = new C448260HbB(context);
                }
            }
        }
        return LIZJ;
    }
}
