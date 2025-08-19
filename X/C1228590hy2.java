package X;

import android.app.Activity;
import android.content.res.Resources;
import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0hy2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1228590hy2 implements InterfaceC1228600hy3 {
    public final Activity LIZ;

    public C1228590hy2(Activity activity) {
        this.LIZ = activity;
    }

    @Override // X.InterfaceC1228600hy3
    public final <T extends View> T LIZ(int i) throws Resources.NotFoundException {
        T t2 = (T) this.LIZ.findViewById(i);
        if (t2 != null) {
            return t2;
        }
        try {
            throw new IllegalArgumentException(" " + this.LIZ.getResources().getResourceName(i) + " view not found");
        } catch (Resources.NotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.sce.ActivityViewFinder", "requireViewById", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
            throw new IllegalArgumentException(" " + i + " view not found");
        }
    }
}
