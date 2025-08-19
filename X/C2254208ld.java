package X;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.profile.util.extensions.UtilityKotlinExtentionsKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.ALambdaS835S0100000_4;

/* renamed from: X.08ld, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2254208ld {
    public final VerticalViewPager LIZ;
    public final View LIZIZ;
    public ValueAnimator LIZJ;
    public final float LIZLLL = UtilityKotlinExtentionsKt.getDp(52);
    public final int LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public View LJII;

    public C2254208ld(VerticalViewPager verticalViewPager, View view, FragmentActivity fragmentActivity) {
        Context context;
        this.LIZ = verticalViewPager;
        this.LIZIZ = view;
        int i = C14HE.LJIIL;
        C14HE c14he = C920003bv.LIZ;
        if (verticalViewPager != null) {
            context = verticalViewPager.getContext();
        } else {
            context = null;
        }
        c14he.getClass();
        this.LJ = com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt.LJIIJ(C14HE.LJIIJ(context));
        this.LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(732));
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 535));
    }
}
