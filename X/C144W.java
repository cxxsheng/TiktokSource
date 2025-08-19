package X;

import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* renamed from: X.144W, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C144W {
    public static final C23583095u LIZLLL = new C23583095u();
    public double LIZ;
    public boolean LIZIZ;
    public String LIZJ = "";

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public final void onEventFirstTimePlayCompleted(C19890412lH c19890412lH) {
        if (c19890412lH != null) {
            this.LIZIZ = true;
        }
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public final void onEventCurrentPlayDuration(C19890512lI c19890512lI) {
        if (c19890512lI != null) {
            this.LIZ = c19890512lI.LIZIZ;
            String str = c19890512lI.LIZ;
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.LIZJ = str;
        }
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public final void onEventPageSelected(C20107913fG c20107913fG) {
        if (c20107913fG != null) {
            this.LIZ = 0.0d;
            this.LIZIZ = false;
        }
    }
}
