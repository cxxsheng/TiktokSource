package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lab.model.DouLabType;
import com.ss.android.ugc.aweme.lab.model.data.Idea;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xaJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1828920xaJ extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final C1828960xaN a;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        int iLIZIZ;
        if (this.a.LIZ() != 0) {
            if (this.a.LIZIZ() != 0) {
                return this.a.LIZIZ() + this.a.LIZ() + 2;
            }
            iLIZIZ = this.a.LIZIZ() + this.a.LIZ();
        } else {
            if (this.a.LIZIZ() == 0) {
                return 1;
            }
            iLIZIZ = this.a.LIZIZ();
        }
        return 1 + iLIZIZ;
    }

    public C1828920xaJ(C1828960xaN douLabList) {
        Intrinsics.checkNotNullParameter(douLabList, "douLabList");
        this.a = douLabList;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (i == 0) {
            return -1;
        }
        if (this.a.LIZ() == 0) {
            return 0;
        }
        if (this.a.LIZIZ() == 0 && 0 == 0) {
            if (this.a.LIZ() == 1 && i == 1) {
                return 5;
            }
            if (i == 1) {
                return 3;
            }
            if (i == getItemCount() - 1) {
                return 4;
            }
            return 2;
        }
        if (i <= this.a.LIZIZ()) {
            return 0;
        }
        if (i == this.a.LIZIZ() + 1) {
            return 1;
        }
        if (this.a.LIZ() == 1 && i == this.a.LIZIZ() + 2) {
            return 5;
        }
        if (i == this.a.LIZIZ() + 2) {
            return 3;
        }
        if (i == getItemCount() - 1) {
            return 4;
        }
        return 2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (holder instanceof ViewOnClickListenerC1828880xaF) {
            int itemViewType = getItemViewType(i);
            if (itemViewType != 0) {
                if (itemViewType != 2 && itemViewType != 3 && itemViewType != 4 && itemViewType != 5) {
                    return;
                }
                if (this.a.LIZIZ() != 0) {
                    ((ViewOnClickListenerC1828880xaF) holder).i2((Idea) ((ArrayList) this.a.LIZ).get(i - 2), DouLabType.INNER, itemViewType);
                    return;
                } else {
                    ((ViewOnClickListenerC1828880xaF) holder).i2((Idea) ((ArrayList) this.a.LIZ).get(i - 1), DouLabType.INNER, itemViewType);
                    return;
                }
            }
            ((ViewOnClickListenerC1828880xaF) holder).i2((Idea) ((ArrayList) this.a.LIZ).get(i - 1), DouLabType.OUTER, itemViewType);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i != -1) {
            if (i != 1) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d32f6, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                return new ViewOnClickListenerC1828880xaF(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            }
            final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d32f5, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "inflate(...)");
            return new RecyclerView.ViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2) { // from class: X.0xaL
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
                    Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "view");
                }
            };
        }
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d32f4, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, "inflate(...)");
        return new RecyclerView.ViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3) { // from class: X.0xaK
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3);
                Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, "view");
            }
        };
    }
}
