package X;

import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.collection.WeakContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.1HRh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2361981HRh {
    public int LIZ = 9;
    public final WeakContainer<InterfaceC2362001HRj> LIZIZ = new WeakContainer<>();
    public final C2361991HRi LIZJ;
    public final Context LIZLLL;
    public boolean LJ;

    public final void LIZ() {
        if (this.LJ) {
            return;
        }
        try {
            C2361991HRi c2361991HRi = this.LIZJ;
            if (c2361991HRi != null) {
                c2361991HRi.enable();
                this.LJ = true;
            }
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.videoshop.ful5.scr34", "sttra", "java/lang/IllegalStateException", ProfileManager.VERSION);
            Logger.throwException(e);
        }
    }

    public C2361981HRh(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.LIZLLL = applicationContext;
        try {
            this.LIZJ = new C2361991HRi(this, applicationContext);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.videoshop.ful5.scr34", "<i", "java/lang/Exception", ProfileManager.VERSION);
            Logger.throwException(e);
        }
    }
}
