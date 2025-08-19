package X;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.popover.DuxPopoverLayout;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0hUM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1210190hUM extends ViewOutlineProvider {
    public final /* synthetic */ DuxPopoverLayout LIZ;

    public C1210190hUM(DuxPopoverLayout duxPopoverLayout) {
        this.LIZ = duxPopoverLayout;
    }

    @Override // android.view.ViewOutlineProvider
    public final void getOutline(View view, Outline outline) {
        DuxPopoverLayout duxPopoverLayout = this.LIZ;
        duxPopoverLayout.LIZ(duxPopoverLayout.getMWidth(), this.LIZ.getMHeight());
        if (outline != null) {
            try {
                outline.setConvexPath(this.LIZ.getFullPath());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.specificbiz.con.car.q.tex.men.AiLongPressPopupHandler$show$2", "getOutline", "java/lang/Exception", ProfileManager.VERSION);
                C1200500hEj.LJ("AiPopupHandler", "set convex path failed.", null);
            }
        }
    }
}
