package Y;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.pad_impl.channel.child.page.PadChildrenGridTabFragment;
import com.ss.android.ugc.aweme.pad_impl.channel.cinema.page.PadCinemaGridTabFragment;
import com.ss.android.ugc.aweme.pad_impl.channel.common.page.PadChannelSecondPageFragment;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public class ASListenerS12S0200000_38 extends RecyclerView.OnScrollListener {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
        switch (this.$t) {
            case 0:
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                break;
            case 1:
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                break;
            case 2:
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                break;
            default:
                super.onScrollStateChanged(recyclerView, i);
                break;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
        switch (this.$t) {
            case 0:
                onScrolled$0(this, recyclerView, i, i2);
                break;
            case 1:
                onScrolled$1(this, recyclerView, i, i2);
                break;
            case 2:
                onScrolled$2(this, recyclerView, i, i2);
                break;
            default:
                super.onScrolled(recyclerView, i, i2);
                break;
        }
    }

    public ASListenerS12S0200000_38(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }

    public static final void onScrolled$0(ASListenerS12S0200000_38 aSListenerS12S0200000_38, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        ((PadChildrenGridTabFragment) aSListenerS12S0200000_38.l0).RV(((RecyclerView) aSListenerS12S0200000_38.l1).computeVerticalScrollOffset());
    }

    public static final void onScrolled$1(ASListenerS12S0200000_38 aSListenerS12S0200000_38, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        if (!((PadCinemaGridTabFragment) aSListenerS12S0200000_38.l0).G && !TiktokSkinHelper.isNightMode()) {
            PadCinemaGridTabFragment padCinemaGridTabFragment = (PadCinemaGridTabFragment) aSListenerS12S0200000_38.l0;
            int iPx2dip = UIUtils.px2dip(padCinemaGridTabFragment.getContext(), ((RecyclerView) aSListenerS12S0200000_38.l1).computeVerticalScrollOffset());
            if (iPx2dip >= 0) {
                if (iPx2dip < 101) {
                    if (1 != 0) {
                        View view = padCinemaGridTabFragment.q;
                        if (view != null) {
                            view.setAlpha(iPx2dip / 100);
                            return;
                        }
                        return;
                    }
                    if (iPx2dip <= 100) {
                        if (iPx2dip >= 0) {
                            return;
                        }
                    }
                }
                View view2 = padCinemaGridTabFragment.q;
                if (view2 == null) {
                    return;
                }
                view2.setAlpha(1.0f);
                return;
            }
            View view3 = padCinemaGridTabFragment.q;
            if (view3 == null) {
                return;
            }
            view3.setAlpha(0.0f);
        }
    }

    public static final void onScrolled$2(ASListenerS12S0200000_38 aSListenerS12S0200000_38, RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        PadChannelSecondPageFragment padChannelSecondPageFragment = (PadChannelSecondPageFragment) aSListenerS12S0200000_38.l0;
        int iPx2dip = UIUtils.px2dip(padChannelSecondPageFragment.getContext(), ((RecyclerView) aSListenerS12S0200000_38.l1).computeVerticalScrollOffset());
        if (iPx2dip >= 0) {
            if (iPx2dip < 101) {
                if (1 != 0) {
                    View view = padChannelSecondPageFragment.q;
                    if (view != null) {
                        view.setAlpha((100 - iPx2dip) / 100);
                        return;
                    }
                    return;
                }
                if (iPx2dip <= 100) {
                    if (iPx2dip >= 0) {
                        return;
                    }
                }
            }
            View view2 = padChannelSecondPageFragment.q;
            if (view2 == null) {
                return;
            }
            view2.setAlpha(0.0f);
            return;
        }
        View view3 = padChannelSecondPageFragment.q;
        if (view3 == null) {
            return;
        }
        view3.setAlpha(1.0f);
    }
}
