package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0xfc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public abstract class AbstractC1832210xfc<T> {
    public final boolean LIZ;

    public abstract void LIZIZ(T t2);

    public AbstractC1832210xfc() {
        this(false);
    }

    public AbstractC1832210xfc(boolean z) {
        this.LIZ = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZ(Object obj) {
        if (obj != 0) {
            try {
                LIZIZ(obj);
                return;
            } catch (ClassCastException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha4.blo.dat.DataObserver", "onDataChanged$im_biz_common_impl_release", "java/lang/ClassCastException", ProfileManager.VERSION);
                return;
            }
        }
        LIZIZ(null);
    }
}
