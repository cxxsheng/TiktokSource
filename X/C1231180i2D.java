package X;

import Y.AObjectS130S0300000_26;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.listen.experiment.ListenAwemeLargeFontExperiment;
import com.ss.android.ugc.aweme.listen.utils.ListenAwemeCommonExtKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0i2D, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1231180i2D extends RecyclerView.ViewHolder {
    public final Fragment a;
    public AObjectS130S0300000_26 b;
    public final Lazy c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1231180i2D(Fragment fragment, View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = fragment;
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 360));
        View view2 = this.itemView;
        float f = ListenAwemeCommonExtKt.LIZ;
        if (ListenAwemeLargeFontExperiment.LIZ() && view2 != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.n5i);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            ListenAwemeCommonExtKt.LJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, null, null, null);
        }
    }
}
