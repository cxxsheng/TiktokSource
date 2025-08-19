package X;

import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarBroadcastFunction;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nza, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1460190nza {
    public static final /* synthetic */ int LJIILLIIL = 0;
    public boolean LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public boolean LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;
    public boolean LJIIIZ;
    public boolean LJIIJ;
    public boolean LJIIJJI;
    public boolean LJIIL;
    public boolean LJIILIIL;
    public boolean LJIILJJIL;
    public ToolbarBroadcastFunction LJIILL = ToolbarBroadcastFunction.COMMERCE;

    public final int LJ() {
        if (!LiveFlavorUtils.isDouyin || !this.LJIIIZ) {
            return 0;
        }
        return 1;
    }

    public final int LJI() {
        if (!LiveFlavorUtils.isDouyin || !this.LJIIIIZZ) {
            return 0;
        }
        return 1;
    }

    public final int LIZLLL() {
        if (!LiveFlavorUtils.isDouyinOrHuoshan) {
            return 0;
        }
        if (LIZ()) {
            if (this.LJIILL != ToolbarBroadcastFunction.GROUP_PURCHASE) {
                return 0;
            }
        } else if (this.LJIILIIL || !this.LJIILJJIL) {
            return 0;
        }
        return 1;
    }

    public final int LJII() {
        if (!LiveFlavorUtils.isDouyin) {
            return 0;
        }
        if (LIZ()) {
            if (this.LJIILL != ToolbarBroadcastFunction.TRANSFORM_WIDGET) {
                return 0;
            }
        } else if (!this.LJIILIIL) {
            return 0;
        }
        return 1;
    }

    public final int LJIIIIZZ() {
        if (!C06TQ.LIZ().booleanValue() || !this.LIZLLL || LJIIIZ() != 0) {
            return 0;
        }
        return 1;
    }

    public final boolean LIZ() {
        if (!this.LJIILIIL && !this.LJI && !this.LJIIJ && !this.LJIIL && !this.LJIIJJI && !this.LJIIIZ && !this.LJIIIIZZ && !this.LJIILJJIL && !this.LJII) {
            return true;
        }
        return false;
    }

    public final int LIZIZ() {
        if (LIZ()) {
            if (this.LJIILL != ToolbarBroadcastFunction.COMMERCE) {
                return 0;
            }
        } else if (!this.LJII && !this.LJIILIIL && !this.LJI && !this.LJIIL && !this.LJIIIIZZ) {
            if ((this.LJIIJJI && !this.LJIIJ) || !this.LIZIZ || this.LJIIIZ || this.LJIILJJIL) {
                return 0;
            }
        } else {
            return 0;
        }
        return 1;
    }

    public final int LIZJ() {
        if (!LiveFlavorUtils.isDouyinOrHuoshan) {
            return 0;
        }
        if (LIZ()) {
            if (this.LJIILL != ToolbarBroadcastFunction.GAME_PROMOTE) {
                return 0;
            }
        } else if (this.LJIIJ || this.LJIILIIL || this.LJI || this.LJIIIIZZ || this.LJIIL || !this.LIZJ || this.LJIIIZ || this.LJIILJJIL || this.LJII) {
            return 0;
        }
        return 1;
    }

    public final int LJFF() {
        if (!LiveFlavorUtils.isDouyin) {
            return 0;
        }
        if (LIZ()) {
            if (this.LJIILL != ToolbarBroadcastFunction.MINI_APP || !this.LIZ) {
                return 0;
            }
        } else {
            if (LIZIZ() != 0 || this.LJII || !this.LIZ || this.LJIILIIL || this.LJIIL) {
                return 0;
            }
            if ((this.LJIIJJI && !this.LJI) || this.LJIIIIZZ || this.LJIIIZ || this.LJIILJJIL) {
                return 0;
            }
        }
        return 1;
    }

    public final int LJIIIZ() {
        if (!C06TQ.LIZ().booleanValue()) {
            return 0;
        }
        if (LIZ()) {
            if (this.LJIILL != ToolbarBroadcastFunction.WELFARE || !this.LIZLLL) {
                return 0;
            }
        } else {
            if (this.LJIILIIL || this.LJI || this.LJIIIIZZ || this.LJIIJ) {
                return 0;
            }
            if ((this.LJIIJJI && !this.LJIIL) || !this.LIZLLL || this.LJIIIZ || this.LJIILJJIL || this.LJII) {
                return 0;
            }
        }
        return 1;
    }

    public final String toString() {
        return "hasCommercePermission=" + this.LIZIZ + ", hasCommerce=" + this.LJIIJ + ", hasTransformWidgetPermission=" + this.LJ + ", hasAddTransformWidget=" + this.LJIILIIL + ", hasMiniAppPermission=" + this.LIZ + ", hasMinApp=" + this.LJI + ", hasMixMiniApp=" + this.LJIIIZ + " hasWelfarePermission=" + this.LIZLLL + ", hasWelfare=" + this.LJIIL + ", hasGamePromotePermission=" + this.LIZJ + ", hasGamePromote=" + this.LJIIJJI + ",  hasGroupPurchasePermission=" + this.LJFF + ",  lastTriggered=" + this.LJIILL;
    }

    public final void LJIIJ(ToolbarBroadcastFunction toolbarBroadcastFunction) {
        Intrinsics.checkNotNullParameter(toolbarBroadcastFunction, "<set-?>");
        this.LJIILL = toolbarBroadcastFunction;
    }
}
