package X;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.model.commodity.select.RenderItem;
import com.ss.android.ugc.aweme.search.components.filter.FilterViewModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gr5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1185840gr5 extends RecyclerView.ViewHolder {
    public static final /* synthetic */ int i = 0;
    public final DuxTextView a;
    public final DuxImageView b;
    public final ConstraintLayout c;
    public final DuxImageView d;
    public RenderItem e;
    public Integer f;
    public FilterViewModel g;
    public InterfaceC1185820gr3 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1185840gr5(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.lo__res_0x7f0a4f36);
        this.b = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ooo);
        this.c = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.oow);
        this.d = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.oo8);
    }
}
