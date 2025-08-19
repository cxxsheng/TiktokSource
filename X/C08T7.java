package X;

import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08T7, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08T7 extends RecyclerView.ViewHolder {
    public static final /* synthetic */ int e = 0;
    public final C08T5 a;
    public final ImageView b;
    public final View c;
    public final SimpleDraweeView d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C08T7(C08T5 c08t5, View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = c08t5;
        this.b = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._l);
        this.c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._n);
        this.d = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._m);
    }
}
