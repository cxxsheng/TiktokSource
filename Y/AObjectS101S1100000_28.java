package Y;

import X.C1347880l4R;
import X.C1347900l4T;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.widget.MarqueeView;
import kotlin.jvm.functions.Function0;

/* loaded from: classes22.dex */
public class AObjectS101S1100000_28 implements Function0 {
    public final int $t;
    public Object l1;
    public String s0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            default:
                return null;
        }
    }

    public static final Object invoke$0(AObjectS101S1100000_28 aObjectS101S1100000_28) {
        C1347880l4R c1347880l4R = (C1347880l4R) aObjectS101S1100000_28.l1;
        ((MarqueeView) c1347880l4R.b.LJIIJ(R.id.rux).LJJIJIL()).setText(aObjectS101S1100000_28.s0);
        c1347880l4R.b.LJIIJ(R.id.rux).LJJIJIL().invalidate();
        return null;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    public static final Object invoke$1(AObjectS101S1100000_28 aObjectS101S1100000_28) {
        C1347900l4T c1347900l4T = (C1347900l4T) aObjectS101S1100000_28.l1;
        String str = aObjectS101S1100000_28.s0;
        c1347900l4T.getClass();
        str.getClass();
        switch (str.hashCode()) {
            case -2058685350:
                if (str.equals("pausePlayAnimation")) {
                    c1347900l4T.a.LJJJJZ();
                    break;
                }
                break;
            case -1661876786:
                if (str.equals("stopPlayAnimation")) {
                    c1347900l4T.a.LJJLI();
                    break;
                }
                break;
            case 307897710:
                if (str.equals("startPlayAnimation")) {
                    c1347900l4T.a.LJJJJLI();
                    break;
                }
                break;
        }
        return 0;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    public static final Object invoke$2(AObjectS101S1100000_28 aObjectS101S1100000_28) {
        C1347900l4T c1347900l4T = (C1347900l4T) aObjectS101S1100000_28.l1;
        String str = aObjectS101S1100000_28.s0;
        c1347900l4T.getClass();
        str.getClass();
        switch (str.hashCode()) {
            case -2058685350:
                if (str.equals("pausePlayAnimation")) {
                    c1347900l4T.a.LJJJJZ();
                    break;
                }
                break;
            case -1661876786:
                if (str.equals("stopPlayAnimation")) {
                    c1347900l4T.a.LJJLI();
                    break;
                }
                break;
            case 307897710:
                if (str.equals("startPlayAnimation")) {
                    c1347900l4T.a.LJJJJLI();
                    break;
                }
                break;
        }
        return null;
    }

    public AObjectS101S1100000_28(Object obj, String str, int i) {
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
    }
}
