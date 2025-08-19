package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.ScreenUtils;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cez, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C323220Cez {
    public final View LIZ;
    public final Function0<InterfaceC328280Cn9> LIZIZ;
    public final RecyclerView LIZJ;
    public final int LIZLLL;
    public int LJ;
    public int LJFF;
    public boolean LJI;

    /* JADX WARN: Multi-variable type inference failed */
    public C323220Cez(View rootView, Function0<? extends InterfaceC328280Cn9> function0) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.LIZ = rootView;
        this.LIZIZ = function0;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.avj);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LIZJ = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.LIZLLL = ScreenUtils.getScreenWidth2(rootView.getContext());
    }
}
