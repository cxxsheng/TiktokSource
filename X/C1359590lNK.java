package X;

import Y.ACListenerS40S0100000_2;
import Y.ACListenerS66S0100000_29;
import Y.AConsumerS116S0100000_29;
import Y.AObjectS166S0100000_29;
import Y.ATListenerS635S0100000_29;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.shortvideo.sticker.widget.tablayout.TabLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.effect.model.ProviderEffect;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.android.ugc.tools.infosticker.view.internal.IInfoStickerDragCloseView$Event;
import com.ss.android.ugc.tools.infosticker.view.internal.main.ConstantWidthTextView;
import com.ss.android.ugc.tools.infosticker.view.internal.main.InfoStickerProviderEntranceView;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.android.ugc.tools.view.base.BaseTransitionView;
import com.ss.android.ugc.tools.view.widget.CukaieToast;
import com.ss.ugc.effectplatform.model.net.InfoStickerEffect;
import com.xiaomi.mipush.sdk.MiPushMessage;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0lNK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1359590lNK implements InterfaceC1372970liu {
    public final ViewGroup LIZ;
    public final LifecycleOwner LIZIZ;
    public final InterfaceC1354280lEl LIZJ;
    public final C1359520lND LIZLLL;
    public final C1359620lNN LJ;
    public BaseTransitionView LJFF;
    public C1359730lNY LJI;
    public InfoStickerProviderEntranceView LJII;
    public C1359650lNQ LJIIIIZZ;
    public C1375690lnI LJIIIZ;
    public View LJIIJ;
    public View LJIIJJI;
    public ViewGroup LJIIL;
    public final Lazy LJIILIIL;
    public final Lazy LJIILJJIL;
    public final Lazy LJIILL;
    public final Lazy LJIILLIIL;
    public final Lazy LJIIZILJ;
    public final Lazy LJIJ;
    public final Lazy LJIJI;
    public boolean LJIJJ;
    public boolean LJIJJLI;
    public final long LJIL;
    public final PublishSubject LJJ;
    public final PublishSubject LJJI;
    public final PublishSubject LJJIFFI;
    public final PublishSubject LJJII;
    public final PublishSubject LJJIII;
    public final PublishSubject LJJIIJ;
    public final PublishSubject LJJIIJZLJL;
    public final PublishSubject LJJIIZ;
    public final PublishSubject LJJIIZI;
    public final CompositeDisposable LJJIJ;
    public ViewGroup LJJIJIIJI;

    @Override // X.InterfaceC1372970liu
    public final Observable<C1359570lNI> LIZ() {
        Observable observableHide = this.LJJIIZ.hide();
        Intrinsics.checkNotNullExpressionValue(observableHide, "hide(...)");
        return observableHide;
    }

    @Override // X.InterfaceC1372970liu
    public final boolean LIZIZ() {
        BaseTransitionView baseTransitionView = this.LJFF;
        if (baseTransitionView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("transitionView");
            baseTransitionView = null;
        }
        return baseTransitionView.LIZ();
    }

    @Override // X.InterfaceC1372970liu
    public final Observable<Pair<C1355640lGx, Integer>> LIZLLL() {
        Observable observableHide = this.LJJI.hide();
        Intrinsics.checkNotNullExpressionValue(observableHide, "hide(...)");
        return observableHide;
    }

    @Override // X.InterfaceC1372970liu
    public final Observable<Pair<InfoStickerEffect, Boolean>> LJ() {
        Observable observableHide = this.LJJIII.hide();
        Intrinsics.checkNotNullExpressionValue(observableHide, "hide(...)");
        return observableHide;
    }

    @Override // X.InterfaceC1372970liu
    public final Observable<Pair<ProviderEffect, Boolean>> LJFF() {
        Observable observableHide = this.LJJIIJ.hide();
        Intrinsics.checkNotNullExpressionValue(observableHide, "hide(...)");
        return observableHide;
    }

    @Override // X.InterfaceC1372970liu
    public final Observable<Boolean> LJI() {
        Observable observableHide = this.LJJ.hide();
        Intrinsics.checkNotNullExpressionValue(observableHide, "hide(...)");
        return observableHide;
    }

    @Override // X.InterfaceC1372970liu
    public final Observable<Pair<Boolean, String>> LJII() {
        Observable observableHide = this.LJJIFFI.hide();
        Intrinsics.checkNotNullExpressionValue(observableHide, "hide(...)");
        return observableHide;
    }

    @Override // X.InterfaceC1372970liu
    public final Observable<Pair<Boolean, String>> LJIIIIZZ() {
        Observable observableHide = this.LJJII.hide();
        Intrinsics.checkNotNullExpressionValue(observableHide, "hide(...)");
        return observableHide;
    }

    @Override // X.InterfaceC1372970liu
    public final Observable<Pair<InfoStickerEffect, Boolean>> LJIIIZ() {
        Observable observableHide = this.LJJIIJZLJL.hide();
        Intrinsics.checkNotNullExpressionValue(observableHide, "hide(...)");
        return observableHide;
    }

    @Override // X.InterfaceC1372970liu
    public final void LIZJ() {
        LJIIJJI(true);
        C1359650lNQ c1359650lNQ = this.LJIIIIZZ;
        if (c1359650lNQ != null) {
            c1359650lNQ.LJI();
            getClass();
        }
    }

    @Override // X.InterfaceC1372970liu
    public final void hide() {
        BaseTransitionView baseTransitionView = null;
        if (this.LIZLLL.LIZJ) {
            BaseTransitionView baseTransitionView2 = this.LJFF;
            if (baseTransitionView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("transitionView");
                baseTransitionView2 = null;
            }
            baseTransitionView2.LIZJ(null);
            return;
        }
        BaseTransitionView baseTransitionView3 = this.LJFF;
        if (baseTransitionView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("transitionView");
        } else {
            baseTransitionView = baseTransitionView3;
        }
        baseTransitionView.LJ();
    }

    @Override // X.InterfaceC1372970liu
    public final void show() throws Resources.NotFoundException {
        Activity activity;
        Activity activity2;
        InterfaceC700280RSd interfaceC700280RSdBV0;
        if (!this.LJIJJ) {
            ViewGroup content = this.LJJIJIIJI;
            if (content == null) {
                Intrinsics.throwUninitializedPropertyAccessException(MiPushMessage.KEY_CONTENT);
                content = null;
            }
            Intrinsics.checkNotNullParameter(content, "content");
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(content, R.id.lvg);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            ViewPager viewPager = (ViewPager) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(content, R.id.y5k);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
            TabLayout tabLayout = (TabLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(content, R.id.luu);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
            tabLayout.setTabMargin(0);
            C1359600lNL c1359600lNL = this.LIZLLL.LJIIZILJ;
            Drawable drawableLJIIJ = LJIIJ(c1359600lNL.LJ);
            if (drawableLJIIJ != null) {
                viewPager.setBackground(drawableLJIIJ);
            }
            Drawable drawableLJIIJ2 = LJIIJ(c1359600lNL.LIZLLL);
            if (drawableLJIIJ2 != null) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(content, R.id.y5l);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setBackground(drawableLJIIJ2);
            }
            Function1<? super ViewPager, Unit> function1 = c1359600lNL.LJFF;
            if (function1 != null) {
                function1.invoke(viewPager);
            }
            Function1<? super TabLayout, Unit> function12 = c1359600lNL.LJI;
            if (function12 != null) {
                function12.invoke(tabLayout);
            }
            boolean z = this.LIZLLL.LJIIIZ;
            getClass();
            getClass();
            C1359730lNY c1359730lNY = new C1359730lNY(viewPager, tabLayout, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, z);
            getClass();
            CompositeDisposable compositeDisposable = this.LJJIJ;
            Observable<Pair<C1355640lGx, Integer>> observableHide = c1359730lNY.LJIIIIZZ.hide();
            Intrinsics.checkNotNullExpressionValue(observableHide, "hide(...)");
            AConsumerS116S0100000_29 aConsumerS116S0100000_29 = new AConsumerS116S0100000_29(this, 181);
            C0MAT c0mat = C567970M9g.LIZ;
            compositeDisposable.add(observableHide.subscribe(aConsumerS116S0100000_29, c0mat));
            c1359730lNY.LIZJ.setVisibility(0);
            if (c1359730lNY.LJII.getCount() > 0) {
                c1359730lNY.LIZ.setCurrentItem(0, false);
            }
            this.LJI = c1359730lNY;
            ViewGroup content2 = this.LJJIJIIJI;
            if (content2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(MiPushMessage.KEY_CONTENT);
                content2 = null;
            }
            Intrinsics.checkNotNullParameter(content2, "content");
            ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(content2, R.id.lu2);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(content2, R.id.lu__res_0x7f0a5026);
            Drawable drawableLJIIJ3 = LJIIJ(this.LIZLLL.LJIIZILJ.LIZIZ);
            if (drawableLJIIJ3 != null) {
                viewGroup.setBackground(drawableLJIIJ3);
            }
            Drawable drawableLJIIJ4 = LJIIJ(this.LIZLLL.LJIIZILJ.LIZJ);
            if (drawableLJIIJ4 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5.setBackground(drawableLJIIJ4);
            }
            Intrinsics.checkNotNull(viewGroup);
            ALambdaS860S0100000_29 aLambdaS860S0100000_29 = new ALambdaS860S0100000_29(this, 1273);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5);
            Context context = content2.getContext();
            if (context instanceof Activity) {
                activity = (Activity) context;
            } else {
                activity = null;
            }
            C1359520lND c1359520lND = this.LIZLLL;
            InfoStickerProviderEntranceView infoStickerProviderEntranceView = new InfoStickerProviderEntranceView(viewGroup, aLambdaS860S0100000_29, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, activity, c1359520lND.LJIILJJIL, c1359520lND.LJIILLIIL, c1359520lND.LJIJI);
            this.LJII = infoStickerProviderEntranceView;
            CompositeDisposable compositeDisposable2 = this.LJJIJ;
            Intrinsics.checkNotNull(infoStickerProviderEntranceView);
            compositeDisposable2.add(infoStickerProviderEntranceView.LIZIZ().subscribe(new AConsumerS116S0100000_29(this, 182), c0mat));
            ViewGroup content3 = this.LJJIJIIJI;
            if (content3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(MiPushMessage.KEY_CONTENT);
                content3 = null;
            }
            Intrinsics.checkNotNullParameter(content3, "content");
            this.LJIIL = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(content3, R.id.lu2);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(content3, R.id.lu__res_0x7f0a5026);
            Drawable drawableLJIIJ5 = LJIIJ(this.LIZLLL.LJIIZILJ.LIZIZ);
            if (drawableLJIIJ5 != null) {
                ViewGroup viewGroup2 = this.LJIIL;
                Intrinsics.checkNotNull(viewGroup2);
                viewGroup2.setBackground(drawableLJIIJ5);
            }
            Drawable drawableLJIIJ6 = LJIIJ(this.LIZLLL.LJIIZILJ.LIZJ);
            if (drawableLJIIJ6 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6.setBackground(drawableLJIIJ6);
            }
            ViewGroup viewGroup3 = this.LJIIL;
            Intrinsics.checkNotNull(viewGroup3);
            ALambdaS860S0100000_29 aLambdaS860S0100000_292 = new ALambdaS860S0100000_29(this, 1276);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6);
            Context context2 = content3.getContext();
            if (context2 instanceof Activity) {
                activity2 = (Activity) context2;
            } else {
                activity2 = null;
            }
            C1359520lND c1359520lND2 = this.LIZLLL;
            String str = c1359520lND2.LJIILJJIL;
            boolean z2 = c1359520lND2.LJII;
            Function1<? super String, Unit> function13 = c1359520lND2.LJIIIIZZ;
            getClass();
            C1359650lNQ c1359650lNQ = new C1359650lNQ(viewGroup3, aLambdaS860S0100000_292, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, activity2, str, z2, function13, this.LIZLLL.LIZIZ);
            this.LJIIIIZZ = c1359650lNQ;
            CompositeDisposable compositeDisposable3 = this.LJJIJ;
            Intrinsics.checkNotNull(c1359650lNQ);
            compositeDisposable3.add(c1359650lNQ.LJFF().subscribe(new AConsumerS116S0100000_29(this, 165), c0mat));
            C1359650lNQ c1359650lNQ2 = this.LJIIIIZZ;
            if (c1359650lNQ2 instanceof C1359650lNQ) {
                Intrinsics.checkNotNull(c1359650lNQ2, "null cannot be cast to non-null type com.ss.android.ugc.tools.infosticker.view.internal.main.InfoStickerSearchPanelView");
                Observable<Unit> observableHide2 = c1359650lNQ2.LJIILLIIL.hide();
                Intrinsics.checkNotNullExpressionValue(observableHide2, "hide(...)");
                Disposable disposableSubscribe = observableHide2.subscribe(new AConsumerS116S0100000_29(this, 166), c0mat);
                Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
                this.LJJIJ.add(disposableSubscribe);
            }
            boolean z3 = this.LIZLLL.LIZLLL;
            ViewGroup content4 = this.LJJIJIIJI;
            if (content4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(MiPushMessage.KEY_CONTENT);
                content4 = null;
            }
            C1359730lNY mainPager = this.LJI;
            Intrinsics.checkNotNull(mainPager);
            Intrinsics.checkNotNullParameter(content4, "content");
            Intrinsics.checkNotNullParameter(mainPager, "mainPager");
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(content4, R.id.y3p);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
            C1375690lnI c1375690lnI = new C1375690lnI(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, mainPager.LIZ, z3);
            this.LJIIIZ = c1375690lnI;
            if (z3) {
                Intrinsics.checkNotNull(c1375690lnI);
                c1375690lnI.LIZ(false);
                CompositeDisposable compositeDisposable4 = this.LJJIJ;
                C1375690lnI c1375690lnI2 = this.LJIIIZ;
                Intrinsics.checkNotNull(c1375690lnI2);
                Observable<IInfoStickerDragCloseView$Event> observableHide3 = c1375690lnI2.LIZIZ.hide();
                Intrinsics.checkNotNullExpressionValue(observableHide3, "hide(...)");
                compositeDisposable4.add(observableHide3.subscribe(new AConsumerS116S0100000_29(this, 173), c0mat));
            }
            final ViewGroup content5 = this.LJJIJIIJI;
            if (content5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(MiPushMessage.KEY_CONTENT);
                content5 = null;
            }
            Intrinsics.checkNotNullParameter(content5, "content");
            InterfaceC1367580laD interfaceC1367580laD = new InterfaceC1367580laD() { // from class: X.0WdY
                @Override // X.InterfaceC1367580laD
                public final void setVisibility(boolean z4) {
                }

                @Override // X.InterfaceC1367580laD
                public final void LIZ(View.OnClickListener observer) {
                    Intrinsics.checkNotNullParameter(observer, "observer");
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(content5, R.id.y5v);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, observer);
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8.setImportantForAccessibility(1);
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8.setContentDescription(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8.getContext().getResources().getString(R.string.__res_0x7f110109));
                        C1473905j4.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8);
                    }
                }
            };
            if (this.LIZLLL.LJ) {
                Intrinsics.checkNotNull(interfaceC1367580laD);
                interfaceC1367580laD.LIZ(new ACListenerS66S0100000_29(this, 68));
            }
            InterfaceC1354280lEl interfaceC1354280lEl = this.LIZJ;
            if (interfaceC1354280lEl != null && (interfaceC700280RSdBV0 = interfaceC1354280lEl.BV0()) != null) {
                interfaceC700280RSdBV0.LJIILIIL().observe(this.LIZIZ, new AObjectS166S0100000_29(this, 260));
                interfaceC700280RSdBV0.bH().observe(this.LIZIZ, new AObjectS166S0100000_29(this, 261));
            }
            this.LJIJJ = true;
        }
        if (this.LIZLLL.LIZJ) {
            BaseTransitionView baseTransitionView = this.LJFF;
            if (baseTransitionView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("transitionView");
                baseTransitionView = null;
            }
            baseTransitionView.LIZLLL(null);
        } else {
            BaseTransitionView baseTransitionView2 = null;
            BaseTransitionView baseTransitionView3 = this.LJFF;
            if (baseTransitionView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("transitionView");
            } else {
                baseTransitionView2 = baseTransitionView3;
            }
            baseTransitionView2.LJFF();
        }
        getClass();
    }

    public final Drawable LJIIJ(int i) {
        if (i == 0) {
            return null;
        }
        return this.LIZ.getContext().getResources().getDrawable(i);
    }

    public final void onDragEvent(IInfoStickerDragCloseView$Event iInfoStickerDragCloseView$Event) {
        C1359650lNQ c1359650lNQ;
        if (iInfoStickerDragCloseView$Event == IInfoStickerDragCloseView$Event.DRAGGING) {
            if (this.LIZLLL.LJI && (c1359650lNQ = this.LJIIIIZZ) != null) {
                c1359650lNQ.LIZLLL();
                return;
            }
            return;
        }
        if (iInfoStickerDragCloseView$Event != IInfoStickerDragCloseView$Event.CLOSE) {
            return;
        }
        BaseTransitionView baseTransitionView = this.LJFF;
        if (baseTransitionView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("transitionView");
            baseTransitionView = null;
        }
        baseTransitionView.LJ();
    }

    public final void LJIIJJI(boolean z) {
        boolean z2;
        int i;
        if (z) {
            getClass();
        }
        final C1359650lNQ c1359650lNQ = this.LJIIIIZZ;
        if (c1359650lNQ != null) {
            if (!z) {
                getClass();
                z2 = false;
            } else {
                z2 = true;
            }
            ViewGroup viewGroup = c1359650lNQ.LIZ;
            if (z2) {
                i = 0;
            } else {
                i = 8;
            }
            viewGroup.setVisibility(i);
            if (z2 && c1359650lNQ.LJIIJ == null) {
                final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(c1359650lNQ.LIZ.getContext()), R.layout.__res_0x7f0d3746, c1359650lNQ.LIZ, true);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.wdj);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                ViewGroup viewGroup2 = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                c1359650lNQ.LJIIIZ = viewGroup2;
                ConstantWidthTextView constantWidthTextView = null;
                if (c1359650lNQ.LJIIIIZZ) {
                    if (viewGroup2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("searchContainer");
                        viewGroup2 = null;
                    }
                    viewGroup2.setBackgroundResource(R.drawable.__res_0x7f0840d6);
                }
                c1359650lNQ.LJIJI.getClass();
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.x9v);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
                c1359650lNQ.LJIIJ = (EditText) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.btn_clear);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
                c1359650lNQ.LJIIJJI = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._28l_res_0x7f0abd81);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
                c1359650lNQ.LJIIL = (ConstantWidthTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
                TimonTransmit.android_view_View_post(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new Runnable() { // from class: X.0lO2
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Rect rect = new Rect();
                        ConstantWidthTextView constantWidthTextView2 = c1359650lNQ.LJIIL;
                        ConstantWidthTextView constantWidthTextView3 = null;
                        if (constantWidthTextView2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("actionButton");
                            constantWidthTextView2 = null;
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getHitRect(constantWidthTextView2, rect);
                        int i2 = rect.top;
                        Context context = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        rect.top = i2 - ((int) UIUtils.dip2Px(context, 16.0f));
                        int i3 = rect.bottom;
                        Context context2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getContext();
                        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                        rect.bottom = i3 + ((int) UIUtils.dip2Px(context2, 16.0f));
                        int i4 = rect.left;
                        Context context3 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getContext();
                        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                        rect.left = i4 - ((int) UIUtils.dip2Px(context3, 16.0f));
                        int i5 = rect.right;
                        Context context4 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getContext();
                        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                        rect.right = i5 + ((int) UIUtils.dip2Px(context4, 16.0f));
                        View view = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
                        ConstantWidthTextView constantWidthTextView4 = c1359650lNQ.LJIIL;
                        if (constantWidthTextView4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("actionButton");
                        } else {
                            constantWidthTextView3 = constantWidthTextView4;
                        }
                        view.setTouchDelegate(new TouchDelegate(rect, constantWidthTextView3));
                    }
                });
                EditText editText = c1359650lNQ.LJIIJ;
                if (editText == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("searchEditView");
                    editText = null;
                }
                editText.clearFocus();
                EditText editText2 = c1359650lNQ.LJIIJ;
                if (editText2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("searchEditView");
                    editText2 = null;
                }
                editText2.setCursorVisible(false);
                String str = c1359650lNQ.LJ;
                if (str != null) {
                    EditText editText3 = c1359650lNQ.LJIIJ;
                    if (editText3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("searchEditView");
                        editText3 = null;
                    }
                    editText3.setHint(str);
                }
                c1359650lNQ.LJIJI.getClass();
                EditText editText4 = c1359650lNQ.LJIIJ;
                if (editText4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("searchEditView");
                    editText4 = null;
                }
                editText4.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: X.0lNW
                    @Override // android.widget.TextView.OnEditorActionListener
                    public final boolean onEditorAction(TextView textView, int i2, KeyEvent keyEvent) {
                        String string;
                        if (i2 != 3) {
                            return false;
                        }
                        C1359650lNQ c1359650lNQ2 = c1359650lNQ;
                        EditText editText5 = c1359650lNQ2.LJIIJ;
                        if (editText5 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("searchEditView");
                            editText5 = null;
                        }
                        Editable text = editText5.getText();
                        if (text != null && (string = text.toString()) != null && string.length() != 0) {
                            c1359650lNQ2.LJII(string);
                            c1359650lNQ2.LIZ();
                        } else {
                            C1773190w8Q c1773190w8Q = CukaieToast.LJ;
                            Context context = c1359650lNQ2.LIZ.getContext();
                            c1773190w8Q.getClass();
                            C1773190w8Q.LIZ(R.string.__res_0x7f11b499, 0, context).LIZ();
                        }
                        getClass();
                        return true;
                    }
                });
                EditText editText5 = c1359650lNQ.LJIIJ;
                if (editText5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("searchEditView");
                    editText5 = null;
                }
                editText5.addTextChangedListener(c1359650lNQ.LJIJJ);
                EditText editText6 = c1359650lNQ.LJIIJ;
                if (editText6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("searchEditView");
                    editText6 = null;
                }
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(editText6, new ATListenerS635S0100000_29(c1359650lNQ, 19));
                View view = c1359650lNQ.LJIIJJI;
                if (view == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("clearQueryButton");
                    view = null;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS40S0100000_2(c1359650lNQ, 4491));
                ConstantWidthTextView constantWidthTextView2 = c1359650lNQ.LJIIL;
                if (constantWidthTextView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("actionButton");
                } else {
                    constantWidthTextView = constantWidthTextView2;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(constantWidthTextView, new ACListenerS66S0100000_29(c1359650lNQ, 67));
                c1359650lNQ.LJIILJJIL.debounce(600L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS116S0100000_29(c1359650lNQ, 158), C567970M9g.LIZ);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0lNN] */
    public C1359590lNK(ViewGroup root, Scene lifecycleOwner, InterfaceC1354280lEl interfaceC1354280lEl, Function1 function1) throws Throwable {
        InterfaceC700280RSd interfaceC700280RSdBV0;
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.LIZ = root;
        this.LIZIZ = lifecycleOwner;
        this.LIZJ = interfaceC1354280lEl;
        BaseTransitionView baseTransitionView = null;
        C1359520lND c1359520lND = new C1359520lND(null);
        this.LIZLLL = c1359520lND;
        this.LJ = new Object() { // from class: X.0lNN
            {
                UIUtils.dip2Px(44.0f);
                new C1359170lMe(4, null, 14);
                C706770RhA.LJI(CukaieManifest.LIZ());
                UIUtils.dip2Px(75.0f);
            }
        };
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.LJIILIIL = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS860S0100000_29(this, OpenOptimizeTakePhotoMaxH.OPTION_H));
        this.LJIILJJIL = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS860S0100000_29(this, 1279));
        this.LJIILL = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS860S0100000_29(this, 1270));
        this.LJIILLIIL = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS860S0100000_29(this, 1277));
        this.LJIIZILJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS860S0100000_29(this, 1278));
        this.LJIJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS847S0100000_16(this, 1296));
        this.LJIJI = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS860S0100000_29(this, 1281));
        this.LJIL = 250L;
        PublishSubject publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.LJJ = publishSubjectCreate;
        PublishSubject publishSubjectCreate2 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate2, "create(...)");
        this.LJJI = publishSubjectCreate2;
        PublishSubject publishSubjectCreate3 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate3, "create(...)");
        this.LJJIFFI = publishSubjectCreate3;
        PublishSubject publishSubjectCreate4 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate4, "create(...)");
        this.LJJII = publishSubjectCreate4;
        PublishSubject publishSubjectCreate5 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate5, "create(...)");
        this.LJJIII = publishSubjectCreate5;
        PublishSubject publishSubjectCreate6 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate6, "create(...)");
        this.LJJIIJ = publishSubjectCreate6;
        PublishSubject publishSubjectCreate7 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate7, "create(...)");
        this.LJJIIJZLJL = publishSubjectCreate7;
        PublishSubject publishSubjectCreate8 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate8, "create(...)");
        this.LJJIIZ = publishSubjectCreate8;
        PublishSubject publishSubjectCreate9 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate9, "create(...)");
        this.LJJIIZI = publishSubjectCreate9;
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.LJJIJ = compositeDisposable;
        function1.invoke(c1359520lND);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(root.getContext()), R.layout.__res_0x7f0d3736, root, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        this.LJJIJIIJI = viewGroup;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException(MiPushMessage.KEY_CONTENT);
            viewGroup = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.luk);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new View.OnClickListener() { // from class: X.04im
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, ViewOnClickListenerC1217304im.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(ViewOnClickListenerC1217304im viewOnClickListenerC1217304im, View view) {
                String simpleName;
                viewOnClickListenerC1217304im.getClass();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC1217304im.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.t.inf3.v.in.main1.InfoStickerNewView$initContentView$1$1", "com_ss_android_ugc_tools_infosticker_view_internal_main1_InfoStickerNewView$initContentView$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        Drawable drawableLJIIJ = LJIIJ(c1359520lND.LJIIZILJ.LIZ);
        if (drawableLJIIJ != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackground(drawableLJIIJ);
        }
        this.LJIIJJI = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ViewGroup viewGroup2 = this.LJJIJIIJI;
        if (viewGroup2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(MiPushMessage.KEY_CONTENT);
            viewGroup2 = null;
        }
        root.addView(viewGroup2);
        ViewGroup viewGroup3 = this.LJJIJIIJI;
        if (viewGroup3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(MiPushMessage.KEY_CONTENT);
            viewGroup3 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup3, R.id.b1d);
        this.LJIIJ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new View.OnTouchListener() { // from class: X.0lNO
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    return true;
                }
            });
        }
        ViewGroup content = this.LJJIJIIJI;
        if (content == null) {
            Intrinsics.throwUninitializedPropertyAccessException(MiPushMessage.KEY_CONTENT);
            content = null;
        }
        Intrinsics.checkNotNullParameter(content, "content");
        BaseTransitionView baseTransitionView2 = new BaseTransitionView(content, this.LJIIJ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(content, R.id.y3p), new ALambdaS913S0100000_29(this, 1211));
        this.LJFF = baseTransitionView2;
        compositeDisposable.add(baseTransitionView2.LJI().subscribe(new AConsumerS116S0100000_29(this, 176), C567970M9g.LIZ));
        BaseTransitionView baseTransitionView3 = this.LJFF;
        if (baseTransitionView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("transitionView");
        } else {
            baseTransitionView = baseTransitionView3;
        }
        baseTransitionView.LJ();
        if (interfaceC1354280lEl != null && (interfaceC700280RSdBV0 = interfaceC1354280lEl.BV0()) != null) {
            interfaceC700280RSdBV0.HU();
        }
        lifecycleOwner.getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0lNM
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    onDestroy();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
            public final void onDestroy() {
                if (!this.a.LJJIJ.isDisposed()) {
                    this.a.LJJIJ.dispose();
                }
                getClass();
            }
        });
    }
}
