package X;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.badge.DuxBadgeView;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dJJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1049580dJJ extends RecyclerView.ViewHolder {
    public final C1055690dTA a;
    public final View b;
    public final ImageView c;
    public final TextView d;
    public final DuxBadgeView e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1049580dJJ(View itemView, C1055690dTA inputContext) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(inputContext, "inputContext");
        this.a = inputContext;
        this.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.k05);
        this.c = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.icon);
        this.d = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.title);
        this.e = (DuxBadgeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ke1);
    }
}
