package X;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.openplatform.impl.miniappanchor.choose.model.MiniAppEntranceCell;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oKf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1473260oKf extends RecyclerView.ViewHolder {
    public final Function2<MiniAppEntranceCell, Integer, Unit> a;
    public final HSImageView b;
    public final TextView c;
    public final TextView d;
    public final View e;
    public final View f;
    public final View g;
    public final View h;

    public final void h2(MiniAppEntranceCell item, int i) {
        Intrinsics.checkNotNullParameter(item, "item");
        TextView textView = this.d;
        if (textView != null) {
            textView.setText(item.b);
        }
        TextView nameView = this.c;
        Intrinsics.checkNotNullExpressionValue(nameView, "nameView");
        HSImageView iconView = this.b;
        Intrinsics.checkNotNullExpressionValue(iconView, "iconView");
        View redDotView = this.g;
        Intrinsics.checkNotNullExpressionValue(redDotView, "redDotView");
        View doingAreaView = this.e;
        Intrinsics.checkNotNullExpressionValue(doingAreaView, "doingAreaView");
        View boundAreaView = this.f;
        Intrinsics.checkNotNullExpressionValue(boundAreaView, "boundAreaView");
        View actionView = this.h;
        Intrinsics.checkNotNullExpressionValue(actionView, "actionView");
        C945190aaw.LIZ(nameView, iconView, redDotView, doingAreaView, boundAreaView, actionView, this.a, item, i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C1473260oKf(View itemView, Function2<? super MiniAppEntranceCell, ? super Integer, Unit> clickCallback) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(clickCallback, "clickCallback");
        this.a = clickCallback;
        this.b = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.icon);
        this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ob2);
        this.d = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.desc);
        this.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.f_2_res_0x7f0a2d01);
        this.f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.bzz);
        this.g = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.red_dot);
        this.h = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.dj);
    }
}
