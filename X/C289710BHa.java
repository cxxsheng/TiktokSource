package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.feed.LiveDrawerFeedCategoryFragment;
import com.ss.android.ugc.aweme.R;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BHa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C289710BHa extends C1ENQ {
    public final AbstractC2284191EMc G;

    @Override // X.C1ENQ
    public final int LLLLLZL(int i) {
        if (i == 1) {
            return R.layout.__res_0x7f0d3b5e;
        }
        if (i == 3) {
            return R.layout.__res_0x7f0d3ca4;
        }
        if (i == 6) {
            return R.layout.__res_0x7f0d3b6e;
        }
        if (i == 19) {
            return R.layout.__res_0x7f0d37cb;
        }
        if (i == 10000001) {
            return R.layout.__res_0x7f0d3b4e;
        }
        if (i == 23) {
            return R.layout.__res_0x7f0d3b5b;
        }
        if (i == 24) {
            return R.layout.__res_0x7f0d3b5a;
        }
        switch (i) {
            case 11:
                return R.layout.__res_0x7f0d3b5c;
            case 12:
                return R.layout.__res_0x7f0d3b4d;
            case 13:
                return R.layout.__res_0x7f0d3b59;
            case 14:
                return R.layout.__res_0x7f0d3b5e;
            default:
                switch (i) {
                    case 1001:
                        return R.layout.__res_0x7f0d3b6e;
                    case 1002:
                        return R.layout.__res_0x7f0d4230;
                    case 1003:
                        return R.layout.__res_0x7f0d4231;
                    case 1004:
                        return R.layout.__res_0x7f0d3cab;
                    default:
                        return -8888;
                }
        }
    }

    @Override // X.C1ENT
    public final int LLLLLL() {
        LiveDrawerFeedCategoryFragment liveDrawerFeedCategoryFragment;
        C1EMX c1emx;
        AbstractC2284191EMc abstractC2284191EMc = this.G;
        if (abstractC2284191EMc instanceof LiveDrawerFeedCategoryFragment) {
            liveDrawerFeedCategoryFragment = (LiveDrawerFeedCategoryFragment) abstractC2284191EMc;
        } else {
            liveDrawerFeedCategoryFragment = null;
        }
        if (liveDrawerFeedCategoryFragment != null && liveDrawerFeedCategoryFragment.u.LJIILIIL() == 5) {
            return R.layout.__res_0x7f0d3b4c;
        }
        AbstractC2284191EMc abstractC2284191EMc2 = this.G;
        if ((abstractC2284191EMc2 instanceof C1EMX) && (c1emx = (C1EMX) abstractC2284191EMc2) != null && c1emx.o.LJIILIIL() == 5) {
            return R.layout.__res_0x7f0d3b4c;
        }
        return R.layout.__res_0x7f0d3b53;
    }

    @Override // X.C1ENQ, X.C1ENT, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        AbstractC2284191EMc abstractC2284191EMc;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        if (holder.getLayoutPosition() == 0 && (abstractC2284191EMc = this.G) != null) {
            abstractC2284191EMc.EV();
        }
    }

    @Override // X.C1ENT
    public final C289740BHd LLLLLILLIL(ViewGroup parent) throws Throwable {
        TextView textView;
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d38ff, parent, false);
        View childAt = null;
        if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate instanceof ViewGroup) && (viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate) != null) {
            childAt = viewGroup.getChildAt(0);
        }
        if ((childAt instanceof TextView) && (textView = (TextView) childAt) != null) {
            textView.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f0623b2));
        }
        return new C289740BHd(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // X.C1ENT
    public final void LLLLLLLLL(int i, RecyclerView.ViewHolder viewHolder) {
        super.LLLLLLLLL(i, viewHolder);
        if (viewHolder instanceof C0BHY) {
            ((C0BHY) viewHolder).bind();
        }
    }

    @Override // X.C1ENT
    public final RecyclerView.ViewHolder LLLLLJIL(int i, ViewGroup viewGroup) throws Throwable {
        if (i == -1091576149) {
            Intrinsics.checkNotNull(viewGroup);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d3b54, viewGroup, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
            C2284441ENb<T> c2284441ENb = this.b;
            Intrinsics.checkNotNullExpressionValue(c2284441ENb, "getViewModel(...)");
            return new C0BHY(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, c2284441ENb);
        }
        return super.LLLLLJIL(i, viewGroup);
    }

    public C289710BHa(Map<Integer, ? extends C0B4K> map, InterfaceC2284511ENi interfaceC2284511ENi, AbstractC2284191EMc abstractC2284191EMc) {
        super(map, interfaceC2284511ENi);
        this.G = abstractC2284191EMc;
    }
}
