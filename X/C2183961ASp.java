package X;

import Y.ACListenerS40S0100000_2;
import Y.AObjectS182S0100000_46;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.google.android.material.tabs.TabLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.ugc.android.editor.components.album.data.model.LocalMediaCategory;
import com.ss.ugc.android.editor.components.album.view.adapter.MaterialListViewAdapter;
import com.ss.ugc.android.editor.components.album.viewmodel.MaterialDataViewModel;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1ASp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2183961ASp {
    public final ViewGroup LIZ;
    public final LifecycleOwner LIZIZ;
    public final C2184001ASt LIZJ;
    public final C2183901ASj LIZLLL;
    public final C2184051ASy LJ;
    public final List<PagerAdapter> LJFF;
    public final Function0<Unit> LJI;
    public boolean LJII;
    public long LJIIIIZZ;
    public ViewGroup LJIIIZ;
    public ViewPager LJIIJ;
    public final Lazy LJIIJJI;
    public final Lazy LJIIL;
    public final Lazy LJIILIIL;
    public final Function1<LocalMediaCategory.Type, C2183951ASo> LJIILJJIL;

    public final void LIZ() throws Throwable {
        ViewGroup viewGroup = this.LIZ;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d0f4d, viewGroup, true);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup2 = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        this.LJIIIZ = viewGroup2;
        ViewGroup viewGroup3 = null;
        if (viewGroup2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentView");
            viewGroup2 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.ql6);
        ViewPager viewPager = (ViewPager) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        viewPager.setOffscreenPageLimit(3);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "apply(...)");
        this.LJIIJ = viewPager;
        ViewGroup viewGroup4 = this.LJIIIZ;
        if (viewGroup4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentView");
            viewGroup4 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup4, R.id.szl);
        TabLayout tabLayout = (TabLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        ViewPager viewPager2 = this.LJIIJ;
        if (viewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewPager");
            viewPager2 = null;
        }
        tabLayout.setupWithViewPager(viewPager2);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "apply(...)");
        ViewGroup viewGroup5 = this.LJIIIZ;
        if (viewGroup5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentView");
        } else {
            viewGroup3 = viewGroup5;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup3, R.id.bji), new ACListenerS40S0100000_2(this, 4495));
        this.LIZJ.c.observe(this.LIZIZ, new AObjectS182S0100000_46(this, ReportExperiment.MASK_REPORT));
        this.LJII = true;
    }

    public final C2183951ASo LIZIZ(ViewGroup viewGroup, LocalMediaCategory.Type type, long j) throws Throwable {
        MaterialDataViewModel materialDataViewModel = new MaterialDataViewModel(this.LIZIZ, type, this.LIZJ.b);
        Context context = viewGroup.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        LifecycleOwner lifecycleOwner = this.LIZIZ;
        C2184051ASy c2184051ASy = this.LJ;
        C2183951ASo c2183951ASo = new C2183951ASo(context, lifecycleOwner, c2184051ASy, new MaterialListViewAdapter(c2184051ASy, this.LIZLLL, j), materialDataViewModel, this.LIZLLL);
        c2183951ASo.LIZIZ();
        c2183951ASo.LJ.Yk1(c2183951ASo.LIZ);
        return c2183951ASo;
    }

    public C2183961ASp(ViewGroup root, LifecycleOwner lifecycleOwner, C2184001ASt albumModel, C2183901ASj c2183901ASj, C2184051ASy materialListViewConfig, Function0 function0) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(albumModel, "albumModel");
        Intrinsics.checkNotNullParameter(materialListViewConfig, "materialListViewConfig");
        this.LIZ = root;
        this.LIZIZ = lifecycleOwner;
        this.LIZJ = albumModel;
        this.LIZLLL = c2183901ASj;
        this.LJ = materialListViewConfig;
        this.LJFF = null;
        this.LJI = function0;
        this.LJIIIIZZ = -1L;
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 1037));
        this.LJIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 1039));
        this.LJIILIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 1038));
        this.LJIILJJIL = new ALambdaS930S0100000_46(this, 820);
    }
}
