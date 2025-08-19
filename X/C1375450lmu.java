package X;

import Y.ACListenerS17S0101000_29;
import Y.AObjectS166S0100000_29;
import Y.AObjectS59S1100000_16;
import Y.ATListenerS254S0000000_29;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.infoSticker.category.InfoStickerCategoryViewModel;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.net.NetUtils;
import com.ss.android.ugc.aweme.sticker.transition.ChooseInfoStickerTransition;
import com.ss.android.ugc.tools.utils.MobUtilsKt;
import com.ss.android.ugc.tools.view.style.StyleTabLayout;
import com.ss.android.ugc.tools.view.widget.ViewPagerBottomSheetBehavior;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;

/* renamed from: X.0lmu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1375450lmu implements InterfaceC727030SXa {
    public final FragmentActivity LIZ;
    public final FrameLayout LIZIZ;
    public final VideoPublishEditModel LIZJ;
    public C1375460lmv LIZLLL;
    public InterfaceC1375510ln0 LJ;
    public final C0GX3 LJFF;
    public final C1375520ln1 LJI = new C0GR3() { // from class: X.0ln1
        @Override // X.C0GR3
        public final boolean onKeyDown(int i, KeyEvent keyEvent) {
            C1375450lmu c1375450lmu = this.a;
            if (i == 4) {
                c1375450lmu.hideStickerView();
                return true;
            }
            c1375450lmu.getClass();
            return false;
        }
    };
    public boolean LJII;
    public final InterfaceC1366820lYz LJIIIIZZ;

    @Override // X.InterfaceC727030SXa
    public final void hideStickerView() {
        C1375460lmv c1375460lmv = this.LIZLLL;
        if (c1375460lmv != null) {
            ChooseInfoStickerTransition chooseInfoStickerTransition = c1375460lmv.d;
            if (chooseInfoStickerTransition != null) {
                chooseInfoStickerTransition.endTransition(new C696830REw());
            }
            c1375460lmv.j.setState(5);
            int i = C1365670lX8.LIZ;
        }
    }

    @Override // X.InterfaceC727030SXa
    public final void LJIILLIIL() throws Throwable {
        if (this.LIZLLL == null) {
            C1354650lFM c1354650lFMLIZJ = LIZJ(this.LIZ);
            VideoPublishEditModel videoPublishEditModel = this.LIZJ;
            c1354650lFMLIZJ.g = videoPublishEditModel;
            C1375460lmv c1375460lmv = new C1375460lmv(this.LIZ, this.LIZIZ, videoPublishEditModel, this.LJIIIIZZ, new C1375480lmx(this));
            this.LIZLLL = c1375460lmv;
            c1375460lmv.i = this.LJII;
        }
        CreativeMonitorExperiment.LJII(MobUtilsKt.LJJJLZIJ(this.LIZJ, "click_prop_entrance"), new AObjectS59S1100000_16(this, 0));
        final C1375460lmv c1375460lmv2 = this.LIZLLL;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(c1375460lmv2.b);
        if (c1375460lmv2.e == null) {
            C0R66.LIZLLL(c1375460lmv2.b, c1375460lmv2.a).getLifecycle().addObserver(c1375460lmv2);
            EventBus.getDefault().register(c1375460lmv2);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(c1375460lmv2.a), R.layout.__res_0x7f0d02f3, c1375460lmv2.b, false);
            c1375460lmv2.e = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.y3p);
            StyleTabLayout styleTabLayout = (StyleTabLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1375460lmv2.e, R.id.y5k);
            c1375460lmv2.h = styleTabLayout;
            styleTabLayout.setTabMargin(0);
            ViewPager viewPager = (ViewPager) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1375460lmv2.e, R.id.viewpager);
            C1366850lZ2 c1366850lZ2 = new C1366850lZ2(c1375460lmv2.a.getSupportFragmentManager(), viewPager, c1375460lmv2.k);
            c1375460lmv2.g = c1366850lZ2;
            c1366850lZ2.b = c1375460lmv2.i;
            viewPager.setAdapter(c1366850lZ2);
            viewPager.setOffscreenPageLimit(3);
            viewPager.addOnPageChangeListener(new C2235351CUg(c1375460lmv2.h));
            StyleTabLayout styleTabLayout2 = c1375460lmv2.h;
            if (styleTabLayout2 != null) {
                styleTabLayout2.a = new C1367350lZq(c1375460lmv2, viewPager);
            }
            C1366850lZ2 c1366850lZ22 = c1375460lmv2.g;
            c1375460lmv2.h.removeAllTabs();
            int i = 0;
            while (true) {
                c1366850lZ22.getClass();
                if (i >= 2) {
                    break;
                }
                StyleTabLayout styleTabLayout3 = c1375460lmv2.h;
                C1374850llw c1374850llwNewTab = styleTabLayout3.newTab();
                C1369710lde c1369710lde = new C1369710lde(c1366850lZ22.a.getContext());
                c1369710lde.setText(c1366850lZ22.d.LJFF(i));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1369710lde, new ACListenerS17S0101000_29(c1366850lZ22, i, 1));
                c1374850llwNewTab.LJ = c1369710lde;
                c1374850llwNewTab.LIZJ();
                styleTabLayout3.addTab(c1374850llwNewTab);
                i++;
            }
            viewPager.setCurrentItem(0);
            ViewPagerBottomSheetBehavior viewPagerBottomSheetBehaviorFrom = ViewPagerBottomSheetBehavior.from(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            c1375460lmv2.j = viewPagerBottomSheetBehaviorFrom;
            viewPagerBottomSheetBehaviorFrom.setBottomSheetCallback(new AbstractC2260801DUd() { // from class: X.0lmz
                @Override // X.AbstractC2260801DUd
                public final void LIZIZ(View view, float f) {
                }

                @Override // X.AbstractC2260801DUd
                public final void LIZJ(View view, int i2) {
                    if (i2 == 4) {
                        ChooseInfoStickerTransition chooseInfoStickerTransition = c1375460lmv2.d;
                        if (chooseInfoStickerTransition != null) {
                            chooseInfoStickerTransition.LIZ.LIZ();
                            chooseInfoStickerTransition.LIZ();
                            return;
                        }
                        return;
                    }
                    if (i2 != 1) {
                        return;
                    }
                    c1375460lmv2.getClass();
                    int i3 = C1365670lX8.LIZ;
                }
            });
            c1375460lmv2.j.setupViewPager(viewPager);
            ChooseInfoStickerTransition chooseInfoStickerTransition = new ChooseInfoStickerTransition(c1375460lmv2.b, c1375460lmv2.e, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            c1375460lmv2.d = chooseInfoStickerTransition;
            chooseInfoStickerTransition.setTransitionListener(new C0SKB() { // from class: X.0lmw
                @Override // X.C0SKB, com.ss.android.ugc.aweme.transition.ITransition
                public final void onShowEnd() {
                    GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(c1375460lmv2.e, null);
                }

                @Override // X.C0SKB, com.ss.android.ugc.aweme.transition.ITransition
                public final void LIZ() {
                    InterfaceC1375540ln3 interfaceC1375540ln3 = c1375460lmv2.c;
                    if (interfaceC1375540ln3 != null) {
                        C1375480lmx c1375480lmx = (C1375480lmx) interfaceC1375540ln3;
                        InterfaceC1375510ln0 interfaceC1375510ln0 = c1375480lmx.LIZ.LJ;
                        if (interfaceC1375510ln0 != null) {
                            interfaceC1375510ln0.LLZILL();
                        }
                        C1375450lmu c1375450lmu = c1375480lmx.LIZ;
                        C0GX3 c0gx3 = c1375450lmu.LJFF;
                        if (c0gx3 != null) {
                            c0gx3.LJJIJIIJIL(c1375450lmu.LJI);
                        }
                    }
                    c1375460lmv2.getClass();
                    FragmentActivity fragmentActivity = c1375460lmv2.a;
                    if (fragmentActivity != null) {
                        C1354650lFM c1354650lFMLIZJ2 = C1375450lmu.LIZJ(fragmentActivity);
                        c1354650lFMLIZJ2.a.getClass();
                        c1354650lFMLIZJ2.l = false;
                    }
                }

                @Override // X.C0SKB, com.ss.android.ugc.aweme.transition.ITransition
                public final void LIZIZ() {
                    FragmentActivity fragmentActivity;
                    InterfaceC1375540ln3 interfaceC1375540ln3 = c1375460lmv2.c;
                    if (interfaceC1375540ln3 != null) {
                        C1375480lmx c1375480lmx = (C1375480lmx) interfaceC1375540ln3;
                        InterfaceC1375510ln0 interfaceC1375510ln0 = c1375480lmx.LIZ.LJ;
                        if (interfaceC1375510ln0 != null) {
                            interfaceC1375510ln0.a2();
                        }
                        C1375450lmu c1375450lmu = c1375480lmx.LIZ;
                        C0GX3 c0gx3 = c1375450lmu.LJFF;
                        if (c0gx3 != null) {
                            c0gx3.LJJLIL(c1375450lmu.LJI);
                        }
                    }
                    c1375460lmv2.getClass();
                    if (NetUtils.LIZLLL(c1375460lmv2.a) && (fragmentActivity = c1375460lmv2.a) != null) {
                        C1354650lFM c1354650lFMLIZJ2 = C1375450lmu.LIZJ(fragmentActivity);
                        c1354650lFMLIZJ2.l = true;
                        c1354650lFMLIZJ2.al1();
                    }
                    GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(c1375460lmv2.e, new ATListenerS254S0000000_29(1));
                }
            });
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1375460lmv2.e, R.id.y5v), new AbstractViewOnClickListenerC1395280mIt() { // from class: X.0lmy
                @Override // X.AbstractViewOnClickListenerC1395280mIt
                public final void LIZ(View view) {
                    ChooseInfoStickerTransition chooseInfoStickerTransition2 = c1375460lmv2.d;
                    if (chooseInfoStickerTransition2 != null) {
                        chooseInfoStickerTransition2.endTransition(new C696830REw());
                    }
                }
            });
            LIZJ(c1375460lmv2.a).Yk1().observe(c1375460lmv2.a, new AObjectS166S0100000_29(c1375460lmv2, 156));
        }
        c1375460lmv2.g.c = c1375460lmv2.f.enableLyricSticker();
        c1375460lmv2.d.startTransition(new C696830REw());
        c1375460lmv2.j.setState(3);
    }

    @Override // X.InterfaceC727030SXa
    public final void LIZ(C0SWJ c0swj) {
        this.LJ = c0swj;
    }

    public static InfoStickerCategoryViewModel LIZIZ(FragmentActivity fragmentActivity) {
        return (InfoStickerCategoryViewModel) ViewModelProviders.of(fragmentActivity).get(InfoStickerCategoryViewModel.class);
    }

    public static C1354650lFM LIZJ(FragmentActivity fragmentActivity) {
        C1358050lKq factory = C1358050lKq.LIZ(fragmentActivity.getApplication());
        Intrinsics.checkNotNullParameter(factory, "factory");
        ViewModelProvider viewModelProviderOf = ViewModelProviders.of(fragmentActivity, factory);
        Intrinsics.checkNotNullExpressionValue(viewModelProviderOf, "of(...)");
        return (C1354650lFM) viewModelProviderOf.get(C1354650lFM.class);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0ln1] */
    public C1375450lmu(AppCompatActivity appCompatActivity, C0GX3 c0gx3, C424950Geg c424950Geg, FrameLayout frameLayout, VideoPublishEditModel videoPublishEditModel) {
        this.LIZ = appCompatActivity;
        this.LJFF = c0gx3;
        this.LIZIZ = frameLayout;
        this.LJIIIIZZ = c424950Geg;
        this.LIZJ = videoPublishEditModel;
        LIZJ(appCompatActivity).g = videoPublishEditModel;
        LIZJ(appCompatActivity).Zk1();
    }
}
