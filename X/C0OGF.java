package X;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OGF, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OGF extends RecyclerView.ViewHolder {
    public final C1050803x1 a;
    public final TextView b;
    public final /* synthetic */ C0OGG c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0OGF(C0OGG c0ogg, LinearLayout footView) {
        super(footView);
        Intrinsics.checkNotNullParameter(footView, "footView");
        this.c = c0ogg;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(footView, new ViewGroup.LayoutParams(-1, -2));
        footView.setMinimumHeight(1);
        C1050803x1 c1050803x1 = new C1050803x1(footView.getContext());
        this.a = c1050803x1;
        TextView textView = new TextView(footView.getContext());
        Context context = footView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        textView.setText(PluginResourcesKt.string(context, R.string.__res_0x7f1127b9));
        Context context2 = footView.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        textView.setTextColor(PluginResourcesKt.color(context2, R.color.__res_0x7f06083e));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, new ViewGroup.LayoutParams(-2, UtilityKotlinExtentionsKt.LIZJ(40)));
        textView.setGravity(17);
        this.b = textView;
        footView.setGravity(17);
        footView.addView(c1050803x1);
        footView.addView(textView);
    }
}
