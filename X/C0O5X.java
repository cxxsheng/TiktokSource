package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0O5X, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0O5X extends RecyclerView.ViewHolder {
    public final SimpleDraweeView a;
    public final /* synthetic */ C0O5W b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0O5X(C0O5W c0o5w, View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.b = c0o5w;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vf9);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (SimpleDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }
}
