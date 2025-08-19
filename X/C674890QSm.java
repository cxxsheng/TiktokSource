package X;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QSm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C674890QSm extends RecyclerView.ViewHolder implements Observer<String> {
    public static final /* synthetic */ int f = 0;
    public final View a;
    public final C674900QSn b;
    public String c;
    public final RemoteImageView d;
    public final TextView e;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        boolean zAreEqual = Intrinsics.areEqual(obj, this.c);
        this.a.setSelected(zAreEqual);
        this.e.setSelected(zAreEqual);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C674890QSm(View view, C674900QSn tabsAdapter) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(tabsAdapter, "tabsAdapter");
        this.a = view;
        this.b = tabsAdapter;
        this.c = "";
        this.d = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zup);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zuq);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.e = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }
}
