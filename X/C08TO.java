package X;

import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.teen.profile.intro.widget.TeenAgeScopeSelectView;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08TO, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08TO {
    public final View LIZ;
    public final C1308050k2C LIZIZ;
    public final ArrayList<TeenAgeScopeSelectView> LIZJ;

    /* JADX WARN: Multi-variable type inference failed */
    public C08TO(View rootView, C1308050k2C viewModel) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.LIZ = rootView;
        this.LIZIZ = viewModel;
        this.LIZJ = CollectionsKt__CollectionsKt.arrayListOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id._4l5_res_0x7f0ac690), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id._4l6_res_0x7f0ac691), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id._4l7_res_0x7f0ac692));
    }
}
