package X;

import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.collection.WeakContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.04MM, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C04MM {
    public final WeakContainer<C04ML> LIZ = new WeakContainer<>();
    public final C1121004Jx LIZIZ;
    public boolean LIZJ;

    public final void LIZ() {
        if (this.LIZJ) {
            return;
        }
        try {
            C1121004Jx c1121004Jx = this.LIZIZ;
            if (c1121004Jx != null) {
                c1121004Jx.enable();
                this.LIZJ = true;
            }
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ut.scr34", "sttra", "java/lang/IllegalStateException", ProfileManager.VERSION);
            Logger.throwException(e);
        }
    }

    public C04MM(Context context) {
        try {
            this.LIZIZ = new C1121004Jx(this, context.getApplicationContext());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ut.scr34", "<i", "java/lang/Exception", ProfileManager.VERSION);
            Logger.throwException(e);
        }
    }
}
