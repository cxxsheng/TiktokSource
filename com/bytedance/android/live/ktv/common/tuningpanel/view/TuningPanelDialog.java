package com.bytedance.android.live.ktv.common.tuningpanel.view;

import X.C05F3;
import X.C0PYM;
import X.C651330PZw;
import X.C652020Pb3;
import X.InterfaceC650530PWu;
import X.InterfaceC651310PZu;
import X.InterfaceC652080Pb9;
import Y.AObjectS153S0100000_15;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import com.GlobalProxyLancet;
import com.bytedance.android.live.ktv.common.ordersong.theme.KtvOrderSongThemeManager;
import com.bytedance.android.live.ktv.common.tuningpanel.tuningbutton.view.TuningButtonListView;
import com.bytedance.android.live.ktv.common.tuningpanel.tuningeffect.view.TuningEffectListView;
import com.bytedance.android.live.ktv.common.tuningpanel.view.TuningPanelDialog;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class TuningPanelDialog extends DialogFragment {
    public static final C0PYM Companion = new Object() { // from class: X.0PYM
    };
    public FrameLayout adjustContentContainer;
    public FrameLayout adjustPanelOperateArea;
    public final C652020Pb3 config;
    public LinearLayout containerLL;
    public long createTime;
    public View driver;
    public View outside;
    public View rootView;
    public FrameLayout titleArea;

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        InterfaceC652080Pb9 interfaceC652080Pb9 = this.config.LJ;
        if (interfaceC652080Pb9 != null) {
            interfaceC652080Pb9.LIZJ();
        }
    }

    public TuningPanelDialog() {
        this(new C652020Pb3(false, null, null, null, null, null, null, null, null, false, 14335));
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        InterfaceC652080Pb9 interfaceC652080Pb9 = this.config.LJ;
        if (interfaceC652080Pb9 != null) {
            interfaceC652080Pb9.clearData();
        }
        InterfaceC650530PWu interfaceC650530PWu = this.config.LJIIJ;
        if (interfaceC650530PWu != null) {
            interfaceC650530PWu.LJFF();
        }
        InterfaceC651310PZu interfaceC651310PZu = this.config.LJIIJJI;
        if (interfaceC651310PZu != null) {
            interfaceC651310PZu.clearData();
        }
    }

    public TuningPanelDialog(C652020Pb3 config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.config = config;
    }

    @JvmStatic
    public static final TuningPanelDialog newInstance(C652020Pb3 config) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(config, "config");
        return new TuningPanelDialog(config);
    }

    private final void fillAdjustContent(FrameLayout frameLayout) {
        if (getContext() != null && frameLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout);
            C652020Pb3 c652020Pb3 = this.config;
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            frameLayout.addView(new LinearLayout(c652020Pb3, contextRequireContext) { // from class: X.0PbA
                public final Lazy a;
                public final Lazy b;
                public final Lazy c;
                public final Lazy d;
                public final Lazy e;

                private final FrameLayout getAdjustContentArea() {
                    return (FrameLayout) this.c.getValue();
                }

                private final FrameLayout getBottomEntranceArea() {
                    return (FrameLayout) this.e.getValue();
                }

                private final FrameLayout getCustomEntranceArea() {
                    return (FrameLayout) this.b.getValue();
                }

                private final FrameLayout getSoundEffectArea() {
                    return (FrameLayout) this.d.getValue();
                }

                private final FrameLayout getTopSwitchArea() {
                    return (FrameLayout) this.a.getValue();
                }

                @Override // android.view.View
                public final boolean onTouchEvent(MotionEvent motionEvent) {
                    Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                    if (boolValueOf != null) {
                        boolean zBooleanValue = boolValueOf.booleanValue();
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                v2.LIZJ(zBooleanValue, motionEvent, this);
                                return zBooleanValue;
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.l.kt.com.tun.v.TuningContentContainer", "com_bytedance_android_live_ktv_common_tuningpanel_view_TuningContentContainer_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        return zBooleanValue;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    View viewInvoke;
                    FrameLayout soundEffectArea;
                    FrameLayout adjustContentArea;
                    View viewInvoke2;
                    FrameLayout topSwitchArea;
                    super(contextRequireContext, null, 0);
                    Intrinsics.checkNotNullParameter(c652020Pb3, "config");
                    Intrinsics.checkNotNullParameter(contextRequireContext, "context");
                    this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 139));
                    this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 137));
                    this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 135));
                    this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 138));
                    this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 136));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(contextRequireContext), R.layout.__res_0x7f0d3dbd, this, true);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new ViewGroup.LayoutParams(-1, -2));
                    setOrientation(1);
                    if (c652020Pb3.LIZIZ && (topSwitchArea = getTopSwitchArea()) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(topSwitchArea);
                        Context context = getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        topSwitchArea.addView(new TuningButtonListView(c652020Pb3, context));
                    }
                    FrameLayout customEntranceArea = getCustomEntranceArea();
                    if (customEntranceArea != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(customEntranceArea);
                        Function1<ViewGroup, View> function1 = c652020Pb3.LJIIIIZZ;
                        if (function1 != null && (viewInvoke2 = function1.invoke(customEntranceArea)) != null) {
                            customEntranceArea.addView(viewInvoke2);
                        }
                    }
                    if (c652020Pb3.LIZLLL && (adjustContentArea = getAdjustContentArea()) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(adjustContentArea);
                        Context context2 = getContext();
                        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                        adjustContentArea.addView(new C658280Pl9(c652020Pb3, context2));
                    }
                    if (c652020Pb3.LIZJ && (soundEffectArea = getSoundEffectArea()) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(soundEffectArea);
                        Context context3 = getContext();
                        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                        soundEffectArea.addView(new TuningEffectListView(c652020Pb3, context3));
                    }
                    FrameLayout bottomEntranceArea = getBottomEntranceArea();
                    if (bottomEntranceArea != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(bottomEntranceArea);
                        Function1<ViewGroup, View> function12 = c652020Pb3.LJIIIZ;
                        if (function12 != null && (viewInvoke = function12.invoke(bottomEntranceArea)) != null) {
                            bottomEntranceArea.addView(viewInvoke);
                        }
                    }
                }
            });
        }
    }

    private final void fillAdjustPanelOperate(FrameLayout frameLayout) {
        if (getContext() != null && frameLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayout);
            C652020Pb3 c652020Pb3 = this.config;
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            frameLayout.addView(new C651330PZw(c652020Pb3, contextRequireContext));
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.createTime = System.currentTimeMillis();
        setStyle(1, R.style.__res_0x7f120c0d);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        Window window;
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window).setPadding(0, 0, 0, 0);
            window.setLayout(-1, -1);
            window.setGravity(80);
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.setSoftInputMode(48);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        LinearLayout linearLayout;
        ViewTreeObserver viewTreeObserver;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.0Pb8
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    int[] iArr = new int[2];
                    LinearLayout linearLayout2 = this.a.containerLL;
                    if (linearLayout2 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(linearLayout2, iArr);
                    }
                    InterfaceC652080Pb9 interfaceC652080Pb9 = this.a.config.LJ;
                    if (interfaceC652080Pb9 != null) {
                        interfaceC652080Pb9.LJ(iArr);
                    }
                }
            });
        }
        InterfaceC652080Pb9 interfaceC652080Pb9 = this.config.LJ;
        if (interfaceC652080Pb9 != null) {
            interfaceC652080Pb9.LIZ(this, new AObjectS153S0100000_15(this, 33));
        }
        if (this.createTime != 0 && (linearLayout = this.containerLL) != null && (viewTreeObserver = linearLayout.getViewTreeObserver()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0Pb7
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    ViewTreeObserver viewTreeObserver2;
                    LinearLayout linearLayout2 = this.a.containerLL;
                    if (linearLayout2 != null && (viewTreeObserver2 = linearLayout2.getViewTreeObserver()) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver2, this);
                    }
                    TuningPanelDialog tuningPanelDialog = this.a;
                    InterfaceC652080Pb9 interfaceC652080Pb92 = tuningPanelDialog.config.LJ;
                    if (interfaceC652080Pb92 != null) {
                        interfaceC652080Pb92.LIZIZ(tuningPanelDialog.createTime);
                    } else {
                        C649390PSk.LJFF(System.currentTimeMillis() - tuningPanelDialog.createTime, "adjust_music");
                    }
                    this.a.createTime = 0L;
                }
            });
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        LinearLayout linearLayout;
        FrameLayout frameLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        FrameLayout frameLayout2;
        TextView textView;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3dbf, viewGroup, false);
        this.rootView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        if (this.config.LJIIL && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.text)) != null) {
            textView.setTextSize(16.0f);
        }
        View view = this.rootView;
        FrameLayout frameLayout3 = null;
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ssz);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.outside = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view2 = this.rootView;
        if (view2 != null) {
            linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.e02);
        } else {
            linearLayout = null;
        }
        this.containerLL = linearLayout;
        if (linearLayout != null) {
            KtvOrderSongThemeManager.LIZJ(250, linearLayout);
        }
        View view3 = this.rootView;
        if (view3 != null) {
            frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id._0mv_res_0x7f0aad6b);
        } else {
            frameLayout = null;
        }
        this.titleArea = frameLayout;
        View view4 = this.rootView;
        if (view4 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.gj__res_0x7f0a2e9d);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
        }
        this.driver = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View view5 = this.rootView;
        if (view5 != null) {
            frameLayout2 = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id._7e_res_0x7f0a058d);
        } else {
            frameLayout2 = null;
        }
        this.adjustContentContainer = frameLayout2;
        View view6 = this.rootView;
        if (view6 != null) {
            frameLayout3 = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id._7h_res_0x7f0a0590);
        }
        this.adjustPanelOperateArea = frameLayout3;
        fillAdjustContent(this.adjustContentContainer);
        if (this.config.LIZ) {
            fillAdjustPanelOperate(this.adjustPanelOperateArea);
        }
        View view7 = this.outside;
        if (view7 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view7, C05F3.LIZ(500L, new ALambdaS899S0100000_15(this, 103)));
        }
        return this.rootView;
    }
}
