package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xww, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public abstract class AbstractC1842950xww<T> extends AbstractC1843740xyD<AbstractC1843000xx1<T>, T> {
    public View A;
    public boolean B;
    public final LifecycleOwner y;
    public final int z;

    public Function3<Integer, Integer, View, Unit> LLLLZLLLI() {
        return null;
    }

    public boolean LLLZ() {
        return false;
    }

    public boolean LLLZI() {
        return false;
    }

    public abstract AbstractC1843000xx1 LLLZIIL(ViewGroup viewGroup, LifecycleOwner lifecycleOwner);

    @Override // X.AbstractC1843740xyD, X.AbstractC1334170kiK, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return super.getItemCount();
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [boolean, int] */
    @Override // X.AbstractC1843740xyD
    public final int LLLLZIL() {
        ?? LLLZI = LLLZI();
        int i = LLLZI;
        if (LLLZ()) {
            i = LLLZI + 1;
        }
        if (this.A != null) {
            return i + 1;
        }
        return i;
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        return super.getItemViewType(i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1842950xww(LifecycleOwner owner) {
        super(null);
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.y = owner;
        this.z = (int) UIUtils.dip2Px(C1740710vI2.LIZJ(), 40.0f);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [boolean, int] */
    public final void LLLLZLLIL(View headerView) {
        Intrinsics.checkNotNullParameter(headerView, "headerView");
        ?? LLLZI = LLLZI();
        int i = LLLZI;
        if (LLLZ()) {
            i = LLLZI + 1;
        }
        View view = this.A;
        if (view == null) {
            this.A = headerView;
            notifyItemInserted(i);
        } else {
            if (Intrinsics.areEqual(view, headerView)) {
                return;
            }
            this.A = headerView;
            notifyItemChanged(i);
        }
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public int getBasicItemViewType(int i) {
        if (LLLZI() && i == 0) {
            return 2147483645;
        }
        if (LLLZ()) {
            if (!LLLZI() || i != 1) {
                if (!LLLZI() && i == 0) {
                    return 2147483646;
                }
            } else {
                return 2147483646;
            }
        }
        if (i < LLLLZIL()) {
            return UserPublishActiveness.INVALID_VALUE;
        }
        return super.getBasicItemViewType(i);
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (i < LLLLZIL()) {
            return;
        }
        AbstractC1843000xx1 holder2 = (AbstractC1843000xx1) holder;
        Intrinsics.checkNotNullParameter(holder2, "holder");
        try {
            ViewGroup.LayoutParams layoutParams = holder2.itemView.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            if (i == getItemCount() - 1) {
                marginLayoutParams.setMargins(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, this.z);
            } else {
                marginLayoutParams.setMargins(marginLayoutParams.leftMargin, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, 0);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.sea7.ada.bas184", "adjlayp", "java/lang/Throwable", ProfileManager.VERSION);
            th.getMessage();
            IMLog iMLog = IMLog.LIZ;
        }
        T item = getItem(i);
        if (item != null) {
            holder2.h2(i, item, getItem(i - 1));
            holder2.a = LLLLZLLLI();
        }
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        switch (i) {
            case 2147483645:
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1a21, parent, false);
                Function3<Integer, Integer, View, Unit> function3LLLLZLLLI = LLLLZLLLI();
                if (function3LLLLZLLLI != null) {
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    function3LLLLZLLLI.invoke(2147483645, 0, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                }
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                return new C397060Fan(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            case 2147483646:
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1a1f, parent, false);
                Function3<Integer, Integer, View, Unit> function3LLLLZLLLI2 = LLLLZLLLI();
                if (function3LLLLZLLLI2 != null) {
                    Integer numValueOf = Integer.valueOf(LLLZI() ? 1 : 0);
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
                    function3LLLLZLLLI2.invoke(2147483646, numValueOf, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
                }
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
                return new C397060Fan(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
            case UserPublishActiveness.INVALID_VALUE /* 2147483647 */:
                View view = this.A;
                if (view != null) {
                    view.setTag(R.id.lbl, Integer.valueOf(LLLLZIL() - 1));
                }
                View view2 = this.A;
                Intrinsics.checkNotNull(view2);
                return new C397060Fan(view2);
            default:
                return LLLZIIL(parent, this.y);
        }
    }
}
