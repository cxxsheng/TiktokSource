package X;

import Y.ACListenerS40S0100000_2;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.ugc.android.editor.components.album.data.model.MediaItem;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS621S0200000_46;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1ASg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2183871ASg {
    public final ViewGroup LIZ;
    public final LifecycleOwner LIZIZ;
    public final C2183891ASi LIZJ;
    public final Function1<Boolean, Unit> LIZLLL;
    public ViewGroup LJ;
    public ViewPager LJFF;
    public C2183861ASf LJI;
    public List<MediaItem> LJII;
    public final C2183881ASh LJIIIIZZ;

    public final void LIZ(int i, List list) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.LJII = list;
        ViewGroup viewGroup = this.LIZ;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d0f53, viewGroup, true);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup2 = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        this.LJ = viewGroup2;
        ViewPager viewPager = null;
        if (viewGroup2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentView");
            viewGroup2 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.cdi), new ACListenerS40S0100000_2(this, 4494));
        ViewGroup viewGroup3 = this.LJ;
        if (viewGroup3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentView");
            viewGroup3 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup3, R.id.ugo);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        ViewPager viewPager2 = (ViewPager) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.LJFF = viewPager2;
        if (viewPager2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("preViewViewPager");
            viewPager2 = null;
        }
        viewPager2.addOnPageChangeListener(this.LJIIIIZZ);
        ViewGroup content = this.LJ;
        if (content == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentView");
            content = null;
        }
        Intrinsics.checkNotNullParameter(content, "content");
        C2183861ASf c2183861ASf = new C2183861ASf(new ALambdaS621S0200000_46(this, content, 4));
        this.LJI = c2183861ASf;
        ((ArrayList) c2183861ASf.b).clear();
        ((ArrayList) c2183861ASf.b).addAll(list);
        ViewPager viewPager3 = this.LJFF;
        if (viewPager3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("preViewViewPager");
            viewPager3 = null;
        }
        C2183861ASf c2183861ASf2 = this.LJI;
        if (c2183861ASf2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pagerAdapter");
            c2183861ASf2 = null;
        }
        viewPager3.setAdapter(c2183861ASf2);
        if (i > 0) {
            ViewPager viewPager4 = this.LJFF;
            if (viewPager4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("preViewViewPager");
            } else {
                viewPager = viewPager4;
            }
            viewPager.setCurrentItem(i);
        } else if (i == 0) {
            onPageSelected(0);
        }
        Function1<Boolean, Unit> function1 = this.LIZLLL;
        if (function1 != null) {
            function1.invoke(Boolean.TRUE);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.1ASh] */
    public C2183871ASg(ViewGroup root, LifecycleOwner lifecycleOwner, C2183891ASi materialPreViewModel, Function1<? super Boolean, Unit> function1) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(materialPreViewModel, "materialPreViewModel");
        this.LIZ = root;
        this.LIZIZ = lifecycleOwner;
        this.LIZJ = materialPreViewModel;
        this.LIZLLL = function1;
        this.LJIIIIZZ = new ViewPager.SimpleOnPageChangeListener() { // from class: X.1ASh
            @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageSelected(int i) {
                MediaItem mediaItem;
                List<MediaItem> list = this.a.LJII;
                if (list != null && (mediaItem = list.get(i)) != null) {
                    C2183891ASi c2183891ASi = this.a.LIZJ;
                    c2183891ASi.getClass();
                    c2183891ASi.b.setValue(mediaItem);
                }
            }

            @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrollStateChanged(int i) {
                boolean z;
                C2183891ASi c2183891ASi = this.a.LIZJ;
                if (i == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (!Intrinsics.areEqual(c2183891ASi.a.getValue(), Boolean.valueOf(z))) {
                    c2183891ASi.a.setValue(Boolean.valueOf(z));
                }
            }
        };
    }
}
