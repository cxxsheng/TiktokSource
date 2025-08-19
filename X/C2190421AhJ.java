package X;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AhJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2190421AhJ extends RecyclerView.ViewHolder {
    public final View a;
    public final TextView b;
    public final /* synthetic */ C2190401AhH c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2190421AhJ(C2190401AhH c2190401AhH, View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.c = c2190401AhH;
        this.a = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.root_view);
        this.b = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.tv_name);
    }
}
