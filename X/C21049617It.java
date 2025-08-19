package X;

import android.view.View;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.interactivity.medialink.ui.window.UILayout;
import com.bytedance.android.livesdk.interactivity.medialink.ui.window.WindowLayoutType;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17It, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21049617It {
    public boolean LIZIZ;
    public boolean LIZJ;
    public int LIZLLL;
    public boolean LJ;
    public final Map<InterfaceC21050817Jf, View> LIZ = new LinkedHashMap();
    public UILayout LJFF = UILayout.Normal;
    public WindowLayoutType LJI = WindowLayoutType.Normal;

    public final void LIZIZ() {
        Iterator it = ((LinkedHashMap) this.LIZ).entrySet().iterator();
        while (it.hasNext()) {
            LIZ((InterfaceC21050817Jf) ((Map.Entry) it.next()).getKey());
        }
    }

    public final void LIZJ(C17J6 c17j6) {
        if (c17j6 == null) {
            return;
        }
        this.LIZ.put(c17j6, c17j6.LIZ);
        c17j6.LJIIIZ = this;
        LIZ(c17j6);
    }

    public final void LIZ(InterfaceC21050817Jf iComponent) {
        boolean z;
        Intrinsics.checkNotNullParameter(iComponent, "iComponent");
        View view = (View) ((LinkedHashMap) this.LIZ).get(iComponent);
        if (view == null) {
            return;
        }
        boolean z2 = true;
        if ((!this.LIZIZ || iComponent.LJ()) && ((!this.LIZJ || iComponent.LJFF()) && ((this.LIZIZ || iComponent.LJII()) && iComponent.LIZLLL(this.LIZLLL) && ((this.LJ || iComponent.LJI()) && iComponent.LIZ(this.LJFF) && iComponent.LJIIIIZZ(this.LJI) && iComponent.LIZIZ())))) {
            z = true;
        } else {
            z = false;
        }
        if (view.getVisibility() != 0) {
            z2 = false;
        }
        if (z2 != z) {
            UtilityKotlinExtentionsKt.LJJIFFI(view, z);
            iComponent.LIZJ(z);
        }
    }
}
