package X;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08P1, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08P1 extends RecyclerView.ViewHolder {
    public final TextView a;
    public Function3<? super Integer, ? super Long, ? super String, Unit> b;
    public final /* synthetic */ C08P0 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C08P1(C08P0 c08p0, View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.c = c08p0;
        this.a = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zsv);
    }
}
