package X;

import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08jl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2242608jl extends RecyclerView.ViewHolder {
    public final SmartImageView a;
    public final ImageView b;
    public final DmtTextView c;
    public final CircleOptions d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2242608jl(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.z_0_res_0x7f0aaae9);
        this.b = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.z_u_res_0x7f0aaae3);
        this.c = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.z_1_res_0x7f0aaaea);
        CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
        builderNewBuilder.cornersRadius(UnitUtils.dp2px(2));
        this.d = builderNewBuilder.build();
    }
}
