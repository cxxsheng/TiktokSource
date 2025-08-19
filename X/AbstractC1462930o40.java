package X;

import android.view.View;
import com.bytedance.android.live.broadcastgame.api.model.InteractEntranceCell;
import com.bytedance.android.live.broadcastgame.openplatform.feature_panel.viewmodel.AbsOpenFeaturePanelViewModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0o40, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public abstract class AbstractC1462930o40<VM extends AbsOpenFeaturePanelViewModel> implements InterfaceC1463240o4V {
    public long LIZ;

    public abstract void LJ(View view, C1462500o3J c1462500o3J, int i, C1462100o2f c1462100o2f);

    public abstract C1462500o3J LJFF(InteractEntranceCell interactEntranceCell, boolean z, int i);

    public static long LIZLLL() {
        return System.currentTimeMillis() / 1000;
    }

    @Override // X.InterfaceC1463520o4x
    public final C1462500o3J LIZIZ(InteractEntranceCell data, boolean z, int i, boolean z2) {
        Intrinsics.checkNotNullParameter(data, "data");
        C1462940o41 c1462940o41 = data.v;
        c1462940o41.LIZIZ = i;
        c1462940o41.LIZJ = z;
        data.getClass();
        return LJFF(data, z, i);
    }

    @Override // X.InterfaceC1462830o3q
    public final void LIZ(View view, C1462500o3J icon, int i, C1462100o2f c1462100o2f) {
        boolean z;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(icon, "icon");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.LIZ > 500) {
            z = false;
        } else {
            z = true;
        }
        this.LIZ = jCurrentTimeMillis;
        if (z) {
            return;
        }
        this.LIZ = System.currentTimeMillis();
        LJ(view, icon, i, c1462100o2f);
    }
}
