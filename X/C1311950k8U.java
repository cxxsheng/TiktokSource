package X;

import androidx.fragment.app.FragmentActivity;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment;
import com.ss.android.ugc.aweme.teen.homepage.api.viewmodel.HomePageTabActivityVM;
import com.ss.android.ugc.aweme.teen.homepage.api.viewmodel.HomePageTabActivityVMKt;
import com.ss.android.ugc.aweme.teen.homepage.ui.fragment.TeenHomePageFragment;
import com.ss.android.ugc.aweme.teen.launch.util.TeenLaunchTaskUtils;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.ALambdaS140S0110000_28;
import kotlin.jvm.internal.ALambdaS859S0100000_28;

/* renamed from: X.0k8U, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1311950k8U {
    public final TeenAmeBaseFragment LIZ;
    public final Lazy LIZIZ = C0XUE.LIZJ(HomePageTabActivityVM.class, new ALambdaS859S0100000_28(this, 836));
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 838));
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 839));
    public final Lazy LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 840));
    public final Lazy LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 841));
    public final Lazy LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 837));

    public C1311950k8U(TeenHomePageFragment teenHomePageFragment) {
        this.LIZ = teenHomePageFragment;
    }

    public static void LIZ(C1311950k8U c1311950k8U) {
        boolean z;
        FragmentActivity activity;
        if (HomePageTabActivityVMKt.getRecommendTabIsSelected((HomePageTabActivityVM) c1311950k8U.LIZIZ.getValue()) && HomePageTabActivityVMKt.getRecommendC2IsSelected((HomePageTabActivityVM) c1311950k8U.LIZIZ.getValue()) && !TiktokSkinHelper.isNightMode()) {
            z = true;
        } else {
            z = false;
        }
        TeenAmeBaseFragment teenAmeBaseFragment = c1311950k8U.LIZ;
        if (teenAmeBaseFragment != null && (activity = teenAmeBaseFragment.getActivity()) != null) {
            ImmersionBar immersionBarWith = ImmersionBar.with(activity);
            immersionBarWith.statusBarDarkFont(z);
            immersionBarWith.init();
        }
        TeenLaunchTaskUtils.LIZIZ(new ALambdaS140S0110000_28(c1311950k8U, z, 8), AFLambdaS326S0000000_28.get$arr$(601));
    }
}
