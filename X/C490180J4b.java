package X;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.bytedance.bdp.appbase.context.BdpAppContext;

/* renamed from: X.0J4b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C490180J4b {
    public final FrameLayout LIZ;
    public final View LIZIZ;
    public View LIZJ;
    public View LIZLLL;
    public TextView LJ;
    public C0J4Q LJFF;
    public final BdpAppContext LJI;

    public final boolean LIZ() {
        View view = this.LIZJ;
        if (view != null && view.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    public C490180J4b(BdpAppContext bdpAppContext, FrameLayout frameLayout, View view) {
        this.LIZ = frameLayout;
        this.LIZIZ = view;
        this.LJI = bdpAppContext;
    }
}
