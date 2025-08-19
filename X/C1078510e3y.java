package X;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.ugc.aweme.BtnUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0e3y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1078510e3y extends RecyclerView.ViewHolder {
    public final String a;
    public final Function2<Integer, BtnUnit, Unit> b;
    public final TextView c;
    public final SmartImageView d;
    public final View e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C1078510e3y(View itemView, String str, Function2<? super Integer, ? super BtnUnit, Unit> mobClick) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(mobClick, "mobClick");
        this.a = str;
        this.b = mobClick;
        this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._3js_res_0x7f0abfe4);
        this.d = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.nto);
        this.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._4fj_res_0x7f0ac588);
    }
}
