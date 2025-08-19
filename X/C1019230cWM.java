package X;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cWM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public class C1019230cWM extends RecyclerView.ViewHolder {
    public AbstractC1019250cWO a;
    public final /* synthetic */ C1019210cWK b;

    public void h2(boolean z) {
        if (z) {
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.xls)).setTextColor(this.b.f);
        } else {
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.xls)).setTextColor(this.b.g);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1019230cWM(C1019210cWK c1019210cWK, View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.b = c1019210cWK;
    }
}
