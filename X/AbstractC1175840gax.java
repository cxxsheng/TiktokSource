package X;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;

/* renamed from: X.0gax, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public abstract class AbstractC1175840gax {
    public View LIZ;
    public InterfaceC1176180gbV LIZIZ;
    public C1175860gaz LIZJ;

    public Bundle LIZ() {
        return null;
    }

    public abstract View LIZIZ();

    public InterfaceC1176180gbV LIZJ() {
        return null;
    }

    public void LIZLLL() {
    }

    public void LJ() {
    }

    public void LJFF() {
    }

    public void LJI() {
        String str;
        C1175860gaz c1175860gaz = this.LIZJ;
        if (c1175860gaz != null && (str = c1175860gaz.LIZIZ) != null && str.length() > 0) {
            FragmentActivity fragmentActivity = null;
            if (1 != 0) {
                Bundle bundleLIZ = LIZ();
                C1175860gaz c1175860gaz2 = this.LIZJ;
                if (c1175860gaz2 != null) {
                    fragmentActivity = c1175860gaz2.LIZ;
                }
                SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(fragmentActivity, str);
                smartRouteBuildRoute.withParam(bundleLIZ);
                smartRouteBuildRoute.open();
            }
        }
    }
}
