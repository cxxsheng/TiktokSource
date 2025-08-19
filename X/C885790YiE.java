package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.search.abtest.experiment.ClickRecomStyleOptEnableExperiment;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YiE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public class C885790YiE extends C885810YiG {
    public final boolean h;

    @Override // X.C885810YiG
    public final String LLLLIL() {
        return "dual";
    }

    @Override // X.C885810YiG, androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return 3;
    }

    public C885790YiE(boolean z) {
        this.h = z;
    }

    @Override // X.C885810YiG
    public int LLLLJI(C885780YiD holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        return (int) UIUtils.dip2Px(holder.itemView.getContext(), 159.0f);
    }

    @Override // X.C885810YiG
    public final C885780YiD LLLLLIL(ViewGroup parent) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d305f, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C885780YiD(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "dual", this.h);
    }

    @Override // X.C885810YiG, androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        onBindViewHolder((C885780YiD) viewHolder, i);
    }

    @Override // X.C885810YiG, androidx.recyclerview.widget.RecyclerView.Adapter
    public final /* bridge */ /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return LLLLLIL(viewGroup);
    }

    @Override // X.C885810YiG
    /* renamed from: LLLLL */
    public final void onBindViewHolder(C885780YiD holder, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onBindViewHolder(holder, i);
        if (ClickRecomStyleOptEnableExperiment.LIZ() && Intrinsics.areEqual("dual", "dual") && this.h) {
            holder.c.setVisibility(8);
            C864730XpM.LJII((int) C850710XIs.LIZIZ(8), holder.a);
        }
    }
}
