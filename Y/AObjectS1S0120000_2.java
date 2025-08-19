package Y;

import X.C04O6;
import X.C1120104Jo;
import com.bytedance.android.live.platformplayer.layout.LivePlayerWidget;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public class AObjectS1S0120000_2 implements Observer {
    public final int $t;
    public Object l0;
    public boolean z1;
    public boolean z2;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
        }
    }

    public static final void onChanged$0(AObjectS1S0120000_2 aObjectS1S0120000_2, Object obj) {
        if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
            if (C04O6.LJFF() || aObjectS1S0120000_2.z1) {
                ((LivePlayerWidget) aObjectS1S0120000_2.l0).Ti();
                LivePlayerWidget livePlayerWidget = (LivePlayerWidget) aObjectS1S0120000_2.l0;
                C1120104Jo c1120104Jo = livePlayerWidget.H2;
                if (c1120104Jo != null && c1120104Jo.LIZIZ && !aObjectS1S0120000_2.z2) {
                    livePlayerWidget.Di(0);
                }
            }
        }
    }

    public static final void onChanged$1(AObjectS1S0120000_2 aObjectS1S0120000_2, Object obj) {
        LivePlayerWidget livePlayerWidget;
        C1120104Jo c1120104Jo;
        if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
            if ((C04O6.LJFF() || aObjectS1S0120000_2.z1) && (c1120104Jo = (livePlayerWidget = (LivePlayerWidget) aObjectS1S0120000_2.l0).H2) != null && c1120104Jo.LIZIZ && aObjectS1S0120000_2.z2) {
                livePlayerWidget.Di(0);
            }
        }
    }

    public AObjectS1S0120000_2(boolean z, LivePlayerWidget livePlayerWidget, boolean z2, int i) {
        this.$t = i;
        this.z1 = z;
        this.l0 = livePlayerWidget;
        this.z2 = z2;
    }
}
