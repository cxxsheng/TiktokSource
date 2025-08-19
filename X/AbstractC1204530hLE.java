package X;

import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.partshow.SearchAiPartShowActivity;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hLE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public abstract class AbstractC1204530hLE {
    public final FragmentActivity LIZ;
    public final C1202610hI8 LIZIZ;
    public final float LIZJ;
    public final Function0<View> LIZLLL;
    public final Lazy LJ;

    public abstract void LIZLLL(View view, float f);

    public abstract void LJ(View view, int i);

    public final C1204110hKY LIZIZ() {
        return (C1204110hKY) this.LJ.getValue();
    }

    public final boolean LIZJ() {
        C1204110hKY c1204110hKYLIZIZ = LIZIZ();
        if (c1204110hKYLIZIZ != null) {
            return c1204110hKYLIZIZ.Yk1();
        }
        return false;
    }

    public final float LIZ(float f) {
        float windowContentHeight = ScreenUtils.getWindowContentHeight(this.LIZ);
        float f2 = this.LIZJ;
        return windowContentHeight * (f2 + ((1 - f2) * f));
    }

    public static void LJFF(int i, View view) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.kg__res_0x7f0a473a);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
        layoutParams.height = i;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, layoutParams);
    }

    public AbstractC1204530hLE(SearchAiPartShowActivity activity, C1202610hI8 c1202610hI8, Function0 function0) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = activity;
        this.LIZIZ = c1202610hI8;
        this.LIZJ = 0.7f;
        this.LIZLLL = function0;
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 515));
    }
}
