package X;

import android.view.View;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.commercialize.model.SearchCommerceInfoStruct;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05ls, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1491305ls extends RecyclerView.ViewHolder {
    public final Function1<String, Unit> a;
    public final Function1<SearchCommerceInfoStruct, Unit> b;
    public final Function1<SearchCommerceInfoStruct, Unit> c;
    public final RemoteImageView d;
    public final DmtTextView e;
    public final DmtTextView f;
    public final DmtTextView g;
    public final RelativeLayout h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C1491305ls(View itemView, Function1<? super String, Unit> click, Function1<? super SearchCommerceInfoStruct, Unit> mobViewMoreShow, Function1<? super SearchCommerceInfoStruct, Unit> mobViewMoreClick) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(click, "click");
        Intrinsics.checkNotNullParameter(mobViewMoreShow, "mobViewMoreShow");
        Intrinsics.checkNotNullParameter(mobViewMoreClick, "mobViewMoreClick");
        this.a = click;
        this.b = mobViewMoreShow;
        this.c = mobViewMoreClick;
        this.d = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._4lv_res_0x7f0ac686);
        this.e = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._4lw_res_0x7f0ac687);
        this.f = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._4lu_res_0x7f0ac685);
        this.g = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._4lt_res_0x7f0ac684);
        this.h = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.n_4);
    }
}
