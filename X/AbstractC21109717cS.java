package X;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.anya.MVIState;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.gift.platform.business.config.GiftConfigKey;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftAction;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTopVisibleChanged;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ScrollToPositionEffect;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ShowTopicView;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.SmoothScrollEffect;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.UpdateTopViewSource;
import com.bytedance.android.livesdk.gift.platform.core.scope.GiftPanelScope;
import com.bytedance.android.scope.ScopeManager;
import com.ss.android.ugc.aweme.R;
import java.util.Map;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* renamed from: X.17cS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public abstract class AbstractC21109717cS<STATE extends MVIState<?>> extends AbstractC21111417cj<STATE, GiftAction> {
    public final int LJIIJJI;
    public final int LJIIL;
    public final Function0<Boolean> LJIILIIL;
    public int LJIILJJIL;
    public boolean LJIILL;
    public IntRange LJIILLIIL;
    public IntRange LJIIZILJ;
    public final InterfaceC21110517ca LJIJ;
    public final int LJIJI;
    public boolean LJIJJ;
    public final Lazy LJIJJLI;
    public boolean LJIL;
    public boolean LJJ;
    public boolean LJJI;
    public boolean LJJIFFI;
    public final C21110217cX LJJII;
    public final RecyclerView LJJIII;
    public final ImageView LJJIIJ;
    public final TextView LJJIIJZLJL;
    public final View LJJIIZ;
    public long LJJIIZI;
    public final Map<Long, IntRange> LJJIJ;

    @Override // X.AbstractC21111417cj
    public final boolean LJIIZILJ() {
        C1650200sw3.LIZ.getClass();
        return C1650200sw3.LJ.LIZ();
    }

    public final boolean LJIJ() {
        return ((Boolean) this.LJIJJLI.getValue()).booleanValue();
    }

    public final void LJIJJLI() {
        this.LJJIII.setVisibility(0);
        ImageView imageView = this.LJJIIJ;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        View view = this.LJJIIZ;
        if (view != null) {
            view.setVisibility(8);
        }
        TextView textView = this.LJJIIJZLJL;
        if (textView != null) {
            textView.setVisibility(8);
        }
        this.LJJIII.invalidateItemDecorations();
    }

    public final void LJIJI() {
        this.LJJIII.setVisibility(8);
        ImageView imageView = this.LJJIIJ;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        C1650210sw4 c1650210sw4 = C1650210sw4.LIZ;
        c1650210sw4.getClass();
        if (((C1901910zU2) C1650210sw4.LIZJ.getValue(c1650210sw4, C1650210sw4.LIZIZ[0])).LIZJ()) {
            int iIntValue = ((Number) C1644670sn8.LIZ().LIZJ(GiftConfigKey.KEY_GIFT_LIST_EMPTY_ICON, Integer.valueOf(R.drawable.__res_0x7f086780))).intValue();
            ImageView imageView2 = this.LJJIIJ;
            if (imageView2 != null) {
                imageView2.setImageResource(iIntValue);
            }
        }
        TextView textView = this.LJJIIJZLJL;
        if (textView != null) {
            textView.setVisibility(0);
        }
        LJIJJ(this.LJIILJJIL);
    }

    public final void LJIJJ(int i) {
        ImageView imageView;
        Object objLJFF;
        if (i == 5 && (imageView = this.LJJIIJ) != null && imageView.getVisibility() == 0 && C1646450sq0.LIZLLL().length() > 0) {
            View view = this.LJJIIZ;
            if (view != null) {
                view.setVisibility(0);
            }
            C17ZK.j4.getClass();
            GiftPanelScope giftPanelScopeLIZ = C17ZJ.LIZ();
            if (giftPanelScopeLIZ != null) {
                ScopeManager.LIZ.getClass();
                objLJFF = ScopeManager.LJFF(giftPanelScopeLIZ, C1645770sou.class);
            } else {
                objLJFF = null;
            }
            C1645770sou c1645770sou = (C1645770sou) objLJFF;
            if (c1645770sou != null) {
                c1645770sou.LJJLI("livesdk_prop_record_entrance_show", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("entrance_type", "panel")), true);
                return;
            }
            return;
        }
        View view2 = this.LJJIIZ;
        if (view2 == null) {
            return;
        }
        view2.setVisibility(8);
    }

    @Override // com.bytedance.android.anya.BaseMVIView
    public final boolean LIZLLL(InterfaceC1479650oUy e) {
        LinearLayoutManager linearLayoutManager;
        int i;
        int top;
        Intrinsics.checkNotNullParameter(e, "e");
        int i2 = 3;
        boolean z = true;
        if (e instanceof ScrollToPositionEffect) {
            ScrollToPositionEffect scrollToPositionEffect = (ScrollToPositionEffect) e;
            if (scrollToPositionEffect.getPagerPosition() == this.LJIIJJI && scrollToPositionEffect.getCounterPosition() == -1 && scrollToPositionEffect.getTopicPagerPosition() == this.LJIIL) {
                RecyclerView.LayoutManager layoutManager = this.LJJIII.getLayoutManager();
                if (layoutManager instanceof LinearLayoutManager) {
                    if (LJIJ()) {
                        if (this.LJJIFFI) {
                            i2 = 0;
                        }
                        int position = scrollToPositionEffect.getPosition();
                        if ((position < 0 || position > i2) && (scrollToPositionEffect.isDefault() || scrollToPositionEffect.isSearchLocate())) {
                            ((LinearLayoutManager) layoutManager).scrollToPositionWithOffset(scrollToPositionEffect.getPosition(), C1641050shI.LIZIZ(58));
                            return true;
                        }
                    }
                    ((LinearLayoutManager) layoutManager).scrollToPositionWithOffset(scrollToPositionEffect.getPosition(), C1641050shI.LIZIZ(2));
                }
                return true;
            }
        } else if (e instanceof SmoothScrollEffect) {
            SmoothScrollEffect smoothScrollEffect = (SmoothScrollEffect) e;
            if (smoothScrollEffect.getPagerPosition() == this.LJIIJJI && smoothScrollEffect.getCounterPosition() == -1 && smoothScrollEffect.getTopicPagerPosition() == this.LJIIL) {
                RecyclerView.LayoutManager layoutManager2 = this.LJJIII.getLayoutManager();
                if (layoutManager2 instanceof LinearLayoutManager) {
                    layoutManager2.smoothScrollToPosition(this.LJJIII, new RecyclerView.State(), smoothScrollEffect.getPosition());
                }
                return true;
            }
        } else if (e instanceof GiftTopVisibleChanged) {
            if (LJIJ()) {
                GiftTopVisibleChanged giftTopVisibleChanged = (GiftTopVisibleChanged) e;
                if (giftTopVisibleChanged.getVisible() && giftTopVisibleChanged.getSource() != UpdateTopViewSource.SCROLL && giftTopVisibleChanged.getPagerPosition() == this.LJIIJJI) {
                    if (this.LJJIFFI) {
                        i2 = 0;
                    }
                    int selectedPosition = giftTopVisibleChanged.getSelectedPosition();
                    if (selectedPosition < 0 || selectedPosition > i2) {
                        RecyclerView.LayoutManager layoutManager3 = this.LJJIII.getLayoutManager();
                        if ((layoutManager3 instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager3) != null) {
                            int iLIZ = C1215210hcS.LIZ(linearLayoutManager, this.LJJIII, 50, LJIJ());
                            if (iLIZ == 0 && this.LJJIFFI) {
                                i = 4;
                            } else {
                                i = iLIZ + 3;
                            }
                            if (this.LJJIFFI) {
                                View viewFindViewByPosition = linearLayoutManager.findViewByPosition(giftTopVisibleChanged.getSelectedPosition());
                                if (viewFindViewByPosition != null) {
                                    top = viewFindViewByPosition.getTop();
                                } else {
                                    top = 0;
                                }
                                if (top >= C1641050shI.LIZIZ(58)) {
                                    z = false;
                                }
                            }
                            if (iLIZ <= i) {
                                while (true) {
                                    if (iLIZ == giftTopVisibleChanged.getSelectedPosition() && z) {
                                        linearLayoutManager.scrollToPositionWithOffset(giftTopVisibleChanged.getSelectedPosition(), (int) UtilityKotlinExtentionsKt.LJIIIZ(58));
                                    }
                                    if (iLIZ == i) {
                                        break;
                                    }
                                    iLIZ++;
                                }
                            }
                        }
                    }
                }
            }
        } else if (e instanceof ShowTopicView) {
            this.LJIJJ = ((ShowTopicView) e).getVisible();
            return false;
        }
        return false;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0194  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public AbstractC21109717cS(int r10, int r11, android.view.ViewGroup r12, kotlin.jvm.functions.Function0 r13) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 458
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC21109717cS.<init>(int, int, android.view.ViewGroup, kotlin.jvm.functions.Function0):void");
    }
}
