package X;

import X.C0XNL;
import X.C1072380du5;
import X.C1301504wM;
import X.C1301604wN;
import X.C1301704wO;
import X.C1690690tzM;
import X.InterfaceC1036180cxh;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS61S0100000_24;
import Y.AObjectS162S0100000_24;
import android.content.Context;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.dux.popover.DuxPopoverLayout;
import com.bytedance.dux.popover.menu.PopoverMenuLinearLayout;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.control.speed.experiment.PinchLongPressHotAreaOptAB;
import com.ss.android.ugc.aweme.familiar.feed.pinch.experiment.PinchLargeFontExperiment;
import com.ss.android.ugc.aweme.feed.long_press_panel.ab.LongPressPanelSpeedOptimize;
import com.ss.android.ugc.aweme.feed.utils.DPlayerFeedUtilsKt;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenDelegate;
import com.ss.android.ugc.aweme.pinch.ui.PinchMoreView;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Triple;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS116S0201000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0du5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1072380du5 extends AbstractC1072510duI implements InterfaceC1072480duF {
    public final C1072390du6 A;
    public Observer<C1I11> B;
    public final AObjectS162S0100000_24 C;
    public final AObjectS162S0100000_24 D;
    public final AObjectS162S0100000_24 E;
    public final ViewGroup k;
    public final View l;

    /* renamed from: m, reason: collision with root package name */
    public ImageView f2900m;
    public View n;
    public View o;
    public TextView p;
    public View q;
    public View r;
    public View s;

    /* renamed from: t, reason: collision with root package name */
    public PinchMoreView f2901t;
    public final int u;
    public final int v;
    public boolean w;
    public boolean x;
    public DuxPopover y;
    public final List<Float> z;

    @Override // X.InterfaceC1072480duF
    public final void LJI() {
    }

    @Override // X.AbstractC1072510duI
    public final void LJIIL() {
        Fragment fragment;
        C1658410t9I c1658410t9I = this.f;
        if (c1658410t9I != null) {
            C1658270t94 c1658270t94 = this.b;
            if (c1658270t94 != null) {
                fragment = c1658270t94.LIZIZ;
            } else {
                fragment = null;
            }
            c1658410t9I.V30(fragment, new AObjectS162S0100000_24(this, 115));
        }
    }

    @Override // X.AbstractC1072510duI
    public final void LJIIJJI() {
        FragmentActivity fragmentActivity;
        Fragment fragment;
        MutableLiveData<C1681970tlI> mutableLiveDataLJJIII;
        Fragment fragment2;
        InterfaceC1658360t9D interfaceC1658360t9D = this.g;
        Fragment fragment3 = null;
        if (interfaceC1658360t9D != null) {
            C1658270t94 c1658270t94 = this.b;
            if (c1658270t94 != null) {
                fragment2 = c1658270t94.LIZIZ;
            } else {
                fragment2 = null;
            }
            interfaceC1658360t9D.pm0(fragment2, new AObjectS162S0100000_24(this, 114));
        }
        InterfaceC1658360t9D interfaceC1658360t9D2 = this.g;
        if (interfaceC1658360t9D2 != null) {
            C1658270t94 c1658270t942 = this.b;
            if (c1658270t942 != null) {
                fragment3 = c1658270t942.LIZIZ;
            }
            interfaceC1658360t9D2.c4(fragment3, this.D);
        }
        C1658270t94 c1658270t943 = this.b;
        if (c1658270t943 != null && (fragmentActivity = c1658270t943.LIZ) != null && (fragment = c1658270t943.LIZIZ) != null && (mutableLiveDataLJJIII = IPadMultiScreenDelegate.INSTANCE.LJJIII(fragmentActivity)) != null) {
            mutableLiveDataLJJIII.observe(fragment, this.C);
        }
    }

    @Override // X.AbstractC1072510duI
    public final void LJIILLIIL() {
        FragmentActivity fragmentActivity;
        DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
        Observer<C1I11> observer = this.B;
        duxWindowAdaptManager.getClass();
        DuxWindowAdaptManager.LJIJJ(observer);
        C1658270t94 c1658270t94 = this.b;
        if (c1658270t94 != null && (fragmentActivity = c1658270t94.LIZ) != null) {
            MutableLiveData<C1681970tlI> mutableLiveDataLJJIII = IPadMultiScreenDelegate.INSTANCE.LJJIII(fragmentActivity);
            if (mutableLiveDataLJJIII != null) {
                mutableLiveDataLJJIII.removeObserver(this.C);
            }
            this.k.setVisibility(8);
        }
    }

    @Override // X.AbstractC1072510duI
    public final void LJIILJJIL() {
        final FragmentActivity fragmentActivity;
        Fragment fragment;
        NextLiveData<Triple<String, String, Float>> nextLiveData;
        Fragment fragment2;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        ViewGroup.LayoutParams layoutParams3;
        ViewGroup.LayoutParams layoutParams4;
        WeakHandler weakHandler;
        this.k.setVisibility(0);
        C1658270t94 c1658270t94 = this.b;
        if (c1658270t94 != null && (weakHandler = c1658270t94.LIZLLL) != null) {
            this.n = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.l, R.id.b_0_res_0x7f0a12c2);
            this.f2900m = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.l, R.id.b_1_res_0x7f0a12c3);
            View view = this.n;
            if (view != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS16S0200000_2(this, weakHandler, 860));
            }
            View view2 = this.n;
            if (view2 != null) {
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view2, new ViewOnTouchListenerC840150Wqo());
            }
            if (PinchLongPressHotAreaOptAB.LIZ()) {
                PinchMoreView pinchMoreView = (PinchMoreView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.l, R.id.b91);
                this.f2901t = pinchMoreView;
                if (pinchMoreView != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(pinchMoreView, new ACListenerS16S0200000_2(pinchMoreView, weakHandler, 862));
                    GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(pinchMoreView, new ViewOnTouchListenerC2204408db(0.5f, 1.0f));
                }
                PinchMoreView pinchMoreView2 = this.f2901t;
                if (pinchMoreView2 != null) {
                    pinchMoreView2.setVisibility(0);
                }
            } else {
                PinchMoreView pinchMoreView3 = this.f2901t;
                if (pinchMoreView3 != null) {
                    pinchMoreView3.setVisibility(8);
                }
            }
        }
        this.o = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.l, R.id.b_9);
        if (!C1669500tRB.LIZJ(this.h, this.i)) {
            View view3 = this.o;
            if (view3 != null) {
                view3.setVisibility(8);
            }
        } else {
            View view4 = this.o;
            if (view4 != null) {
                view4.setVisibility(0);
            }
            this.p = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.l, R.id.b__);
            this.q = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.l, R.id.b___res_0x7f0a12f5);
            C1658270t94 c1658270t942 = this.b;
            if (c1658270t942 != null && (fragmentActivity = c1658270t942.LIZ) != null) {
                C1656390t62 c1656390t62 = (C1656390t62) ViewModelProviders.of(fragmentActivity).get(C1656390t62.class);
                LJIJ(null);
                C1658270t94 c1658270t943 = this.b;
                if (c1658270t943 != null && (fragment = c1658270t943.LIZIZ) != null && c1656390t62 != null && (nextLiveData = c1656390t62.a) != null) {
                    nextLiveData.observe(fragment, this.E);
                }
                View view5 = this.o;
                if (view5 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view5, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.pinch.inner.presenter.PadPinchVideoButtonBarPresenter$initSpeed$2
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view6) throws Throwable {
                            ViewEventTracker.onViewClick(view6);
                            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                LIZ(this, view6);
                            } else {
                                OperateMonitor.onClick(view6, PadPinchVideoButtonBarPresenter$initSpeed$2.class.getName());
                                LIZ(this, view6);
                            }
                        }

                        public static void LIZ(PadPinchVideoButtonBarPresenter$initSpeed$2 padPinchVideoButtonBarPresenter$initSpeed$2, View view6) throws Throwable {
                            Float fValueOf;
                            ISimPlayer.IVideoInfoProvider videoInfoProvider;
                            boolean z;
                            String strRelease;
                            C1072380du5 c1072380du5 = padPinchVideoButtonBarPresenter$initSpeed$2.a;
                            String simpleName = null;
                            int width = 0;
                            if (c1072380du5.x) {
                                c1072380du5.x = false;
                                DuxPopover duxPopover = c1072380du5.y;
                                if (duxPopover != null) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(duxPopover);
                                }
                            } else {
                                View view7 = c1072380du5.o;
                                if (view7 != null) {
                                    view7.performHapticFeedback(0, 1);
                                }
                                C1301704wO c1301704wO = new C1301704wO(fragmentActivity);
                                List<Float> list = padPinchVideoButtonBarPresenter$initSpeed$2.a.z;
                                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                                Iterator<T> it = list.iterator();
                                while (it.hasNext()) {
                                    float fFloatValue = ((Number) it.next()).floatValue();
                                    if (fFloatValue % 1 == 0.0f) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    if (z) {
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append((int) fFloatValue);
                                        sb.append('x');
                                        strRelease = StringBuilderCache.release(sb);
                                    } else {
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append(fFloatValue * 1.0d);
                                        sb2.append('x');
                                        strRelease = StringBuilderCache.release(sb2);
                                    }
                                    arrayList.add(strRelease);
                                }
                                List list2 = CollectionsKt___CollectionsKt.toList(arrayList);
                                List listReversed = CollectionsKt___CollectionsKt.reversed(padPinchVideoButtonBarPresenter$initSpeed$2.a.z);
                                List listReversed2 = CollectionsKt___CollectionsKt.reversed(list2);
                                C1072380du5 c1072380du52 = padPinchVideoButtonBarPresenter$initSpeed$2.a;
                                int i = 0;
                                for (Object obj : listReversed2) {
                                    int i2 = i + 1;
                                    if (i < 0) {
                                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                                    }
                                    String str = (String) obj;
                                    Float f = (Float) CollectionsKt___CollectionsKt.getOrNull(listReversed, i);
                                    C1690690tzM.LIZJ().getClass();
                                    ISimPlayer iSimPlayerLJI = DPlayerFeedUtilsKt.LJI();
                                    if (iSimPlayerLJI != null && (videoInfoProvider = iSimPlayerLJI.getVideoInfoProvider()) != null) {
                                        fValueOf = Float.valueOf(videoInfoProvider.getSpeed());
                                    } else {
                                        fValueOf = null;
                                    }
                                    c1301704wO.LIZIZ.add(new C1301504wM(str, Intrinsics.areEqual(f, fValueOf), new ALambdaS116S0201000_24(listReversed, (List<Float>) i, (int) c1072380du52, (C1072380du5) 4)));
                                    i = i2;
                                }
                                C1301604wN c1301604wN = new C1301604wN(c1301704wO.LIZ);
                                c1301604wN.b = c1301704wO.LIZIZ;
                                c1301604wN.setOrientation(1);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c1301604wN, new LinearLayout.LayoutParams(-2, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 52, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
                                Iterator<C1301504wM> it2 = c1301604wN.b.iterator();
                                int i3 = 0;
                                while (it2.hasNext()) {
                                    C1301504wM next = it2.next();
                                    int i4 = i3 + 1;
                                    if (i3 < 0) {
                                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                                    }
                                    C1301504wM c1301504wM = next;
                                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(c1301604wN.getContext()), R.layout.__res_0x7f0d10b0, c1301604wN, false);
                                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type com.bytedance.dux.popover.menu.PopoverMenuLinearLayout");
                                    PopoverMenuLinearLayout popoverMenuLinearLayout = (PopoverMenuLinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(popoverMenuLinearLayout, new ACListenerS16S0200000_2(c1301504wM, c1301604wN, 861));
                                    popoverMenuLinearLayout.setForceDark(true);
                                    AppCompatTextView appCompatTextView = (AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(popoverMenuLinearLayout, R.id._2y8_res_0x7f0abc03);
                                    appCompatTextView.setTypeface(null, 1);
                                    if (i3 == 0) {
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(popoverMenuLinearLayout, R.id.vag).setVisibility(4);
                                        popoverMenuLinearLayout.setIndexPos(PopoverMenuLinearLayout.Index.FIRST);
                                    } else if (i3 == c1301604wN.b.size() - 1) {
                                        popoverMenuLinearLayout.setIndexPos(PopoverMenuLinearLayout.Index.LAST);
                                    }
                                    CharSequence charSequence = c1301504wM.LIZ;
                                    if (charSequence != null) {
                                        appCompatTextView.setText(charSequence);
                                    }
                                    c1301604wN.addView(popoverMenuLinearLayout);
                                    if (c1301504wM.LIZIZ) {
                                        popoverMenuLinearLayout.setPressed(true);
                                    }
                                    i3 = i4;
                                }
                                C1072380du5 c1072380du53 = padPinchVideoButtonBarPresenter$initSpeed$2.a;
                                DuxPopover.Builder builder = new DuxPopover.Builder(fragmentActivity);
                                builder.setUseDefaultView(false);
                                builder.setNeedArrow(false);
                                builder.setView(c1301604wN);
                                final C1072380du5 c1072380du54 = padPinchVideoButtonBarPresenter$initSpeed$2.a;
                                InterfaceC1036180cxh interfaceC1036180cxh = new InterfaceC1036180cxh() { // from class: X.0du7
                                    @Override // X.InterfaceC1036180cxh
                                    public final void bubbleShow() {
                                        c1072380du54.x = true;
                                    }
                                };
                                builder.getClass();
                                builder.LJIJJLI = interfaceC1036180cxh;
                                final C1072380du5 c1072380du55 = padPinchVideoButtonBarPresenter$initSpeed$2.a;
                                builder.setOnDismissListener(new DuxPopover.OnBubbleDismissListener() { // from class: X.0du8
                                    @Override // com.bytedance.dux.popover.DuxPopover.OnBubbleDismissListener
                                    public final void bubbleDismiss() {
                                        c1072380du55.x = false;
                                    }
                                });
                                builder.setBgColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#393B44"));
                                builder.LJJIIJ = true;
                                c1072380du53.y = builder.build();
                                int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 90, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                                View view8 = padPinchVideoButtonBarPresenter$initSpeed$2.a.o;
                                if (view8 != null) {
                                    width = view8.getWidth();
                                }
                                int i5 = iRoundToInt - width;
                                C1072380du5 c1072380du56 = padPinchVideoButtonBarPresenter$initSpeed$2.a;
                                DuxPopover duxPopover2 = c1072380du56.y;
                                if (duxPopover2 != null) {
                                    duxPopover2.LJIJ(c1072380du56.o, 48, 0.0f, -(DuxPopoverLayout.C + i5));
                                }
                            }
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    String strLIZ = v2.LIZ();
                                    StringBuilder sb3 = new StringBuilder();
                                    sb3.append(System.currentTimeMillis());
                                    sb3.append(",2,");
                                    sb3.append(padPinchVideoButtonBarPresenter$initSpeed$2.toString());
                                    sb3.append(',');
                                    if (view6 != null) {
                                        simpleName = view6.getClass().getSimpleName();
                                    }
                                    sb3.append(simpleName);
                                    sb3.append(',');
                                    sb3.append(strLIZ);
                                    C0XNL.LIZJ.LIZ(sb3.toString());
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pin.inn1.pre.PadPinchVideoButtonBarPresenter$initSpeed$2", "com_ss_android_ugc_aweme_pinch_inner_presenter_PadPinchVideoButtonBarPresenter$initSpeed$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                    });
                }
            }
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.l, R.id.b6e);
        this.r = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS61S0100000_24(this, 125));
        }
        View view6 = this.r;
        if (view6 != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view6, new ViewOnTouchListenerC840150Wqo());
        }
        this.s = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.l, R.id.b6f);
        if (PinchLargeFontExperiment.LIZ()) {
            PinchMoreView pinchMoreView4 = this.f2901t;
            if (pinchMoreView4 != null && (layoutParams4 = pinchMoreView4.getLayoutParams()) != null) {
                float f = 23;
                layoutParams4.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                layoutParams4.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
            ImageView imageView = this.f2900m;
            if (imageView != null && (layoutParams3 = imageView.getLayoutParams()) != null) {
                float f2 = 23;
                layoutParams3.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                layoutParams3.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
            TextView textView = this.p;
            if (textView != null) {
                textView.setTextSize(17.0f);
            }
            View view7 = this.q;
            if (view7 != null && (layoutParams2 = view7.getLayoutParams()) != null) {
                float f3 = 23;
                layoutParams2.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                layoutParams2.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
            View view8 = this.s;
            if (view8 != null && (layoutParams = view8.getLayoutParams()) != null) {
                float f4 = 23;
                layoutParams.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                layoutParams.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
            View view9 = this.l;
            if (view9 != null) {
                view9.requestLayout();
            }
        }
        C1658270t94 c1658270t944 = this.b;
        if (c1658270t944 != null && (fragment2 = c1658270t944.LIZIZ) != null) {
            DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
            C1227850hwq c1227850hwq = new C1227850hwq(fragment2);
            C1072390du6 c1072390du6 = this.A;
            duxWindowAdaptManager.getClass();
            this.B = DuxWindowAdaptManager.LJ(c1227850hwq, true, c1072390du6);
        }
    }

    public final void LJIIZILJ(boolean z) {
        this.w = z;
        String string = null;
        if (z) {
            ImageView imageView = this.f2900m;
            if (imageView != null) {
                imageView.setImageResource(this.v);
            }
            View view = this.n;
            if (view != null) {
                Context context = this.e;
                if (context != null) {
                    string = context.getString(R.string.__res_0x7f112cc6);
                }
                view.setContentDescription(string);
                return;
            }
            return;
        }
        ImageView imageView2 = this.f2900m;
        if (imageView2 != null) {
            C1008903qG.LIZ(imageView2, this.u, Integer.valueOf(R.color.ConstTextInverse));
        }
        View view2 = this.n;
        if (view2 == null) {
            return;
        }
        Context context2 = this.e;
        if (context2 != null) {
            string = context2.getString(R.string.__res_0x7f112cca);
        }
        view2.setContentDescription(string);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00bf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIJ(java.lang.Float r9) {
        /*
            r8 = this;
            X.0t94 r0 = r8.b
            r5 = 0
            r4 = 4
            r3 = 0
            if (r0 == 0) goto Lda
            androidx.fragment.app.FragmentActivity r7 = r0.LIZ
            if (r7 == 0) goto Lda
            android.view.ViewGroup r0 = r8.k
            if (r0 == 0) goto Lda
            int r2 = r0.getWidth()
            com.bytedance.dux.window.DuxWindowAdaptManager r0 = com.bytedance.dux.window.DuxWindowAdaptManager.INSTANCE
            r0.getClass()
            com.bytedance.dux.window.bean.AvailableWindowSize r0 = com.bytedance.dux.window.DuxWindowAdaptManager.LJI(r3)
            int r0 = r0.LIZJ
            if (r2 == 0) goto L22
            if (r0 > r2) goto L23
        L22:
            r2 = r0
        L23:
            com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenDelegate r1 = com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenDelegate.INSTANCE
            androidx.lifecycle.MutableLiveData r0 = r1.LJIIIIZZ(r7)
            if (r0 == 0) goto Ld7
            java.lang.Object r0 = r0.getValue()
        L2f:
            r6 = 1
            if (r0 == 0) goto Lbf
            androidx.lifecycle.MutableLiveData r0 = r1.LJIIIIZZ(r7)
            if (r0 == 0) goto Lbd
            java.lang.Object r1 = r0.getValue()
            java.lang.Float r1 = (java.lang.Float) r1
        L3e:
            r0 = 0
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto Lbf
        L45:
            r6 = 4
        L46:
            if (r9 != 0) goto L63
            com.ss.android.ugc.aweme.video.IPlayerManager r0 = X.C1690690tzM.LIZJ()
            r0.getClass()
            com.ss.android.ugc.aweme.video.simplayer.ISimPlayer r0 = com.ss.android.ugc.aweme.feed.utils.DPlayerFeedUtilsKt.LJI()
            if (r0 == 0) goto Lbb
            com.ss.android.ugc.aweme.video.simplayer.ISimPlayer$IVideoInfoProvider r0 = r0.getVideoInfoProvider()
            if (r0 == 0) goto Lbb
            float r0 = r0.getSpeed()
            java.lang.Float r9 = java.lang.Float.valueOf(r0)
        L63:
            if (r6 != r4) goto Laa
            java.lang.StringBuilder r7 = com.bytedance.memoryx.StringBuilderCache.get()
            if (r9 == 0) goto L83
            float r2 = r9.floatValue()
            java.text.DecimalFormat r1 = new java.text.DecimalFormat
            java.lang.String r0 = "####.####"
            r1.<init>(r0)
            java.lang.Float r0 = java.lang.Float.valueOf(r2)
            java.lang.String r3 = r1.format(r0)
            java.lang.String r0 = "format(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
        L83:
            r7.append(r3)
            r0 = 120(0x78, float:1.68E-43)
            r7.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r7)
        L8f:
            android.widget.TextView r0 = r8.p
            if (r0 == 0) goto L96
            r0.setText(r1)
        L96:
            if (r6 != r4) goto La2
            android.view.View r1 = r8.q
            if (r1 == 0) goto La1
            r0 = 8
            r1.setVisibility(r0)
        La1:
            return
        La2:
            android.view.View r0 = r8.q
            if (r0 == 0) goto La1
            r0.setVisibility(r5)
            return
        Laa:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r9)
            java.lang.String r0 = "倍速"
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            goto L8f
        Lbb:
            r9 = r3
            goto L63
        Lbd:
            r1 = r3
            goto L3e
        Lbf:
            r0 = 704(0x2c0, float:9.87E-43)
            float r1 = (float) r0
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            float r0 = android.util.TypedValue.applyDimension(r6, r1, r0)
            int r0 = kotlin.math.MathKt__MathJVMKt.roundToInt(r0)
            if (r2 < r0) goto L45
            r6 = 3
            goto L46
        Ld7:
            r0 = r3
            goto L2f
        Lda:
            r6 = 0
            goto L46
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1072380du5.LJIJ(java.lang.Float):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.0du6] */
    public C1072380du5(View rootView, ViewGroup parentView) {
        super(rootView);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        this.k = parentView;
        this.l = LayoutInflater.from(this.e).inflate(R.layout.__res_0x7f0d10ae, parentView);
        this.u = R.drawable.__res_0x7f082e2a;
        this.v = R.drawable.__res_0x7f081e55;
        this.z = LongPressPanelSpeedOptimize.LIZ();
        this.A = new InterfaceC1297170jke() { // from class: X.0du6
            @Override // X.InterfaceC1297170jke
            public final void onChange(C1I11 windowSizeUpdate) {
                Intrinsics.checkNotNullParameter(windowSizeUpdate, "windowSizeUpdate");
                this.LIZ.LJIJ(null);
            }
        };
        this.C = new AObjectS162S0100000_24(this, 117);
        this.D = new AObjectS162S0100000_24(this, 116);
        this.E = new AObjectS162S0100000_24(this, 113);
    }
}
