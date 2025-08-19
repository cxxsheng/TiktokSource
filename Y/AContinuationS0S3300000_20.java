package Y;

import X.C0XSC;
import X.C853040XRr;
import X.C853050XRs;
import X.C853060XRt;
import X.C853070XRu;
import android.view.View;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.dux.popover.DuxPopover;
import com.ss.android.ugc.aweme.sidebar.IHomePageBubbleListener;
import com.ss.android.ugc.aweme.sidebar.SideBarMobHelper;
import com.ss.android.ugc.aweme.sidebar.bubble.BaseSideBarBubbleManager;
import kotlin.Unit;

/* loaded from: classes14.dex */
public class AContinuationS0S3300000_20 implements Continuation {
    public final int $t;
    public Object l3;
    public Object l4;
    public Object l5;
    public String s0;
    public String s1;
    public String s2;

    @Override // bolts.Continuation
    public final Object then(Task task) {
        switch (this.$t) {
            case 0:
                return then$0(this, task);
            case 1:
                return then$1(this, task);
            case 2:
                return then$2(this, task);
            case 3:
                return then$3(this, task);
            default:
                return null;
        }
    }

    public static final Object then$0(AContinuationS0S3300000_20 aContinuationS0S3300000_20, Task task) {
        DuxPopover duxPopoverLIZ = ((BaseSideBarBubbleManager) ((C853040XRr) aContinuationS0S3300000_20.l3).d.getValue()).LIZ(aContinuationS0S3300000_20.s0, aContinuationS0S3300000_20.s1, (IHomePageBubbleListener) aContinuationS0S3300000_20.l4, aContinuationS0S3300000_20.s2);
        if (duxPopoverLIZ != null) {
            C0XSC c0xscLIZIZ = ((BaseSideBarBubbleManager) ((C853040XRr) aContinuationS0S3300000_20.l3).d.getValue()).LIZIZ((View) aContinuationS0S3300000_20.l5, duxPopoverLIZ);
            duxPopoverLIZ.show((View) aContinuationS0S3300000_20.l5, c0xscLIZIZ.LIZ, true, c0xscLIZIZ.LIZLLL, c0xscLIZIZ.LIZIZ, c0xscLIZIZ.LIZJ);
            SideBarMobHelper.LJJ(0, 0, aContinuationS0S3300000_20.s0, aContinuationS0S3300000_20.s2);
        } else {
            SideBarMobHelper.LJJ(1, 99, aContinuationS0S3300000_20.s0, aContinuationS0S3300000_20.s2);
        }
        SideBarMobHelper.LJII(aContinuationS0S3300000_20.s1, aContinuationS0S3300000_20.s0);
        return Unit.INSTANCE;
    }

    public static final Object then$1(AContinuationS0S3300000_20 aContinuationS0S3300000_20, Task task) {
        DuxPopover duxPopoverLIZ = ((BaseSideBarBubbleManager) ((C853060XRt) aContinuationS0S3300000_20.l3).d.getValue()).LIZ(aContinuationS0S3300000_20.s0, aContinuationS0S3300000_20.s1, (IHomePageBubbleListener) aContinuationS0S3300000_20.l4, aContinuationS0S3300000_20.s2);
        if (duxPopoverLIZ != null) {
            C0XSC c0xscLIZIZ = ((BaseSideBarBubbleManager) ((C853060XRt) aContinuationS0S3300000_20.l3).d.getValue()).LIZIZ((View) aContinuationS0S3300000_20.l5, duxPopoverLIZ);
            duxPopoverLIZ.show((View) aContinuationS0S3300000_20.l5, c0xscLIZIZ.LIZ, true, c0xscLIZIZ.LIZLLL, c0xscLIZIZ.LIZIZ, c0xscLIZIZ.LIZJ);
            SideBarMobHelper.LJJ(0, 0, aContinuationS0S3300000_20.s0, aContinuationS0S3300000_20.s2);
        } else {
            SideBarMobHelper.LJJ(1, 99, aContinuationS0S3300000_20.s0, aContinuationS0S3300000_20.s2);
        }
        SideBarMobHelper.LJII(aContinuationS0S3300000_20.s1, aContinuationS0S3300000_20.s0);
        return Unit.INSTANCE;
    }

    public static final Object then$2(AContinuationS0S3300000_20 aContinuationS0S3300000_20, Task task) {
        DuxPopover duxPopoverLIZ = ((BaseSideBarBubbleManager) ((C853070XRu) aContinuationS0S3300000_20.l3).c.getValue()).LIZ(aContinuationS0S3300000_20.s0, aContinuationS0S3300000_20.s1, (IHomePageBubbleListener) aContinuationS0S3300000_20.l4, aContinuationS0S3300000_20.s2);
        if (duxPopoverLIZ != null) {
            C0XSC c0xscLIZIZ = ((BaseSideBarBubbleManager) ((C853070XRu) aContinuationS0S3300000_20.l3).c.getValue()).LIZIZ((View) aContinuationS0S3300000_20.l5, duxPopoverLIZ);
            duxPopoverLIZ.show((View) aContinuationS0S3300000_20.l5, c0xscLIZIZ.LIZ, true, c0xscLIZIZ.LIZLLL, c0xscLIZIZ.LIZIZ, c0xscLIZIZ.LIZJ);
            SideBarMobHelper.LJJ(0, 0, aContinuationS0S3300000_20.s0, aContinuationS0S3300000_20.s2);
        } else {
            SideBarMobHelper.LJJ(1, 99, aContinuationS0S3300000_20.s0, aContinuationS0S3300000_20.s2);
        }
        SideBarMobHelper.LJII(aContinuationS0S3300000_20.s1, aContinuationS0S3300000_20.s0);
        return Unit.INSTANCE;
    }

    public static final Object then$3(AContinuationS0S3300000_20 aContinuationS0S3300000_20, Task task) {
        DuxPopover duxPopoverLIZ = ((BaseSideBarBubbleManager) ((C853050XRs) aContinuationS0S3300000_20.l3).e.getValue()).LIZ(aContinuationS0S3300000_20.s0, aContinuationS0S3300000_20.s1, (IHomePageBubbleListener) aContinuationS0S3300000_20.l4, aContinuationS0S3300000_20.s2);
        if (duxPopoverLIZ != null) {
            C0XSC c0xscLIZIZ = ((BaseSideBarBubbleManager) ((C853050XRs) aContinuationS0S3300000_20.l3).e.getValue()).LIZIZ((View) aContinuationS0S3300000_20.l5, duxPopoverLIZ);
            duxPopoverLIZ.show((View) aContinuationS0S3300000_20.l5, c0xscLIZIZ.LIZ, true, c0xscLIZIZ.LIZLLL, c0xscLIZIZ.LIZIZ, c0xscLIZIZ.LIZJ);
            SideBarMobHelper.LJJ(0, 0, aContinuationS0S3300000_20.s0, aContinuationS0S3300000_20.s2);
        } else {
            SideBarMobHelper.LJJ(1, 99, aContinuationS0S3300000_20.s0, aContinuationS0S3300000_20.s2);
        }
        SideBarMobHelper.LJII(aContinuationS0S3300000_20.s1, aContinuationS0S3300000_20.s0);
        return Unit.INSTANCE;
    }

    public AContinuationS0S3300000_20(Object obj, String str, String str2, Object obj2, String str3, Object obj3, int i) {
        this.$t = i;
        this.l3 = obj;
        this.s0 = str;
        this.s1 = str2;
        this.l4 = obj2;
        this.s2 = str3;
        this.l5 = obj3;
    }
}
