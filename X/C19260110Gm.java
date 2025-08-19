package X;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10Gm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19260110Gm extends RecyclerView.ViewHolder {
    public final View a;
    public final SmartImageView b;
    public final TextView c;
    public final TextView d;
    public final View e;
    public final DuxTextView f;
    public final SmartImageView g;
    public final CircleOptions h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19260110Gm(Context ctx, View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        this.a = itemView;
        this.b = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.mzb);
        this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._1_4_res_0x7f0ab7bc);
        this.d = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._1_5_res_0x7f0ab7bd);
        this.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.d55);
        this.f = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._260_res_0x7f0abd3d);
        this.g = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.mzc);
        CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(ctx, R.color.BGInput);
        float fDip2Px = UIUtils.dip2Px(ctx, 1.0f);
        builderNewBuilder.LIZJ = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        builderNewBuilder.LIZIZ = fDip2Px;
        builderNewBuilder.cornersRadius(UIUtils.dip2Px(ctx, 8.0f));
        this.h = builderNewBuilder.build();
        CircleOptions.Builder builderNewBuilder2 = CircleOptions.newBuilder();
        builderNewBuilder2.cornersRadius(UIUtils.dip2Px(ctx, 8.0f));
        builderNewBuilder2.build();
    }
}
