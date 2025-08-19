package X;

import Y.ACListenerS26S0200000_13;
import Y.ACListenerS43S0200000_31;
import Y.AUListenerS227S0100000_44;
import android.animation.ArgbEvaluator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.ViewCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.commercialize.service.ISendTrackService;
import com.ss.android.ugc.aweme.feed.model.AwemeTextLabelModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19Eb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21547019Eb extends AbstractC21547119Ec {
    public DmtTextView e;
    public View f;
    public int g;
    public int h = -1;
    public final RunnableC21547519Eg i = new Runnable() { // from class: X.19Eg
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() throws Resources.NotFoundException {
            C21547019Eb c21547019Eb = this.a;
            int i = c21547019Eb.g - 1;
            c21547019Eb.g = i;
            if (i == c21547019Eb.h) {
                c21547019Eb.d0(300L);
            }
            this.a.c0();
            final C21547019Eb c21547019Eb2 = this.a;
            int i2 = c21547019Eb2.g;
            if (i2 < 0) {
                ThreadUtils.runOnUiThread(new Runnable() { // from class: X.19Eq
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        c21547019Eb2.close();
                    }
                });
            } else if (i2 == 0) {
                ThreadUtils.LIZJ(100L, new Runnable() { // from class: X.19Ef
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Long l;
                        final C21547019Eb c21547019Eb3 = c21547019Eb2;
                        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.19Er
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                c21547019Eb3.close();
                            }
                        });
                        C1570610qrg c1570610qrg = c21547019Eb2.c;
                        if (c1570610qrg != null && (l = c1570610qrg.s) != null && l.longValue() == 75) {
                            return;
                        }
                        c21547019Eb2.U("show_over", null);
                    }
                });
            } else {
                ThreadUtils.LIZJ(1000L, this);
            }
        }
    };
    public final C21547319Ee j = new ByteXGenericLifecycleObserver() { // from class: X.19Ee
        @Override // androidx.lifecycle.LifecycleEventObserver
        public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
            if (event == Lifecycle.Event.ON_RESUME) {
                onResume();
            } else if (event == Lifecycle.Event.ON_PAUSE) {
                onPause();
            }
        }

        @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
        public final void onPause() {
            ThreadUtils.LIZ(this.a.i);
        }

        @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
        public final void onResume() {
            QLiveData<Boolean> qLiveData;
            C21547619Eh c21547619Eh = this.a.a;
            if (c21547619Eh != null && (qLiveData = c21547619Eh.a) != null && Intrinsics.areEqual(qLiveData.getValue(), Boolean.TRUE)) {
                ThreadUtils.LIZ(this.a.i);
                ThreadUtils.runOnUiThread(this.a.i);
            }
        }
    };

    @Override // X.AbstractC21547119Ec
    public final boolean b0(C1570610qrg model) {
        Intrinsics.checkNotNullParameter(model, "model");
        return true;
    }

    @Override // X.AbstractC21547119Ec
    public final void X() {
        Y(0, "show_result", "time out");
        ThreadUtils.runOnUiThread(new RunnableC21547219Ed(this, "time out"));
    }

    public final void c0() throws Resources.NotFoundException {
        String string;
        Context context;
        Resources resources;
        DmtTextView dmtTextView = this.e;
        if (dmtTextView != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.g);
            DmtTextView dmtTextView2 = this.e;
            if (dmtTextView2 != null && (context = dmtTextView2.getContext()) != null && (resources = context.getResources()) != null) {
                string = resources.getString(R.string.__res_0x7f1178a2);
            } else {
                string = null;
            }
            sb.append(string);
            dmtTextView.setText(StringBuilderCache.release(sb));
        }
    }

    @Override // X.AbstractC21547119Ec
    public final void V(C1570610qrg model) {
        Intrinsics.checkNotNullParameter(model, "model");
        View view = this.f;
        if (view != null) {
            view.setVisibility(8);
        }
        ThreadUtils.LIZ(this.i);
    }

    public final void d0(long j) {
        ValueAnimator valueAnimatorOfObject = ObjectAnimator.ofObject(new ArgbEvaluator(), 0, Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(AppContextManager.INSTANCE.getApplicationContext(), R.color.__res_0x7f06184b)));
        valueAnimatorOfObject.addUpdateListener(new AUListenerS227S0100000_44(this, 7));
        valueAnimatorOfObject.setDuration(j);
        valueAnimatorOfObject.start();
    }

    @Override // X.AbstractC21547119Ec
    public final void W(C1570610qrg model) throws Resources.NotFoundException {
        int iIntValue;
        int iIntValue2;
        String str;
        QLiveData<Integer> qLiveData;
        Integer value;
        Intrinsics.checkNotNullParameter(model, "model");
        View view = this.f;
        int iIntValue3 = 0;
        if (view != null) {
            view.setVisibility(0);
        }
        Integer num = model.f3438m;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 5;
        }
        this.g = iIntValue;
        Integer num2 = model.n;
        if (num2 != null) {
            iIntValue2 = num2.intValue();
        } else {
            iIntValue2 = -1;
        }
        this.h = iIntValue2;
        if (this.g == iIntValue2) {
            d0(0L);
        }
        View view2 = this.f;
        if (view2 != null) {
            view2.setBackgroundColor(0);
        }
        c0();
        ThreadUtils.LIZ(this.i);
        ThreadUtils.LIZJ(1000L, this.i);
        C21547619Eh c21547619Eh = this.a;
        if (c21547619Eh != null && (qLiveData = c21547619Eh.e) != null && (value = qLiveData.getValue()) != null) {
            iIntValue3 = value.intValue();
        }
        C1570610qrg c1570610qrg = this.c;
        if (c1570610qrg != null && (str = c1570610qrg.e) != null) {
            C1570200qr1 c1570200qr1LIZ = C1572940qvR.LIZ(new C1572920qvP("result_ad", "show_result", str, c1570610qrg.f, "0", null, "search_ad_egg"));
            c1570200qr1LIZ.LJIILIIL.LIZJ(1, "result");
            c1570200qr1LIZ.LJIILIIL.LIZJ(Integer.valueOf(iIntValue3), "is_preload");
            c1570200qr1LIZ.LIZIZ();
        }
        Long l = model.s;
        if (l != null && l.longValue() == 75) {
            U("othershow", "popup_window");
            return;
        }
        U("show", null);
        ISendTrackService.LIZ.getClass();
        C930390aD4.LIZ().LIZ("show", model.k, Long.valueOf(Long.parseLong(model.LIZ())), model.f);
    }

    @Override // X.AbstractC21547119Ec
    public final void T(C1570610qrg model) {
        int i;
        String whiteTextColor;
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        String whiteBgColor;
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2;
        ConstraintLayout.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(model, "model");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id._4m3_res_0x7f0ac6b6);
        Long l = model.s;
        if (l != null && l.longValue() == 75) {
            ViewGroup.LayoutParams layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
            if ((layoutParams2 instanceof ConstraintLayout.LayoutParams) && (layoutParams = (ConstraintLayout.LayoutParams) layoutParams2) != null) {
                Integer num = model.q;
                if (num != null) {
                    ((ViewGroup.MarginLayoutParams) layoutParams).width = (int) C085A.LIZIZ(num.intValue());
                }
                Integer num2 = model.r;
                if (num2 != null) {
                    ((ViewGroup.MarginLayoutParams) layoutParams).height = (int) C085A.LIZIZ(num2.intValue());
                }
                layoutParams.topToTop = 0;
                layoutParams.bottomToBottom = 0;
                layoutParams.leftToLeft = 0;
                layoutParams.rightToRight = 0;
                layoutParams.setMargins(0, 0, 0, 0);
            } else {
                layoutParams = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, layoutParams);
        }
        this.e = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.w5s);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.hks);
        this.f = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS26S0200000_13(model, this, 97));
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.iv_close);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, new ACListenerS26S0200000_13(model, this, 98));
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS43S0200000_31(this, model, 3));
        }
        model.d.getLifecycle().removeObserver(this.j);
        model.d.getLifecycle().addObserver(this.j);
        AppCompatTextView appCompatTextView = (AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.xkx);
        if (appCompatTextView != null) {
            if (model.g == null) {
                i = 8;
            } else {
                i = 0;
            }
            appCompatTextView.setVisibility(i);
            AwemeTextLabelModel awemeTextLabelModel = model.g;
            if (awemeTextLabelModel != null) {
                appCompatTextView.setText(awemeTextLabelModel.getLabelName());
                if (TiktokSkinHelper.isNightMode()) {
                    whiteTextColor = awemeTextLabelModel.getTextColor();
                } else {
                    whiteTextColor = awemeTextLabelModel.getWhiteTextColor();
                }
                try {
                    iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(whiteTextColor);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.eg.im.q.sea.sea197", "biadlab", "java/lang/Exception", ProfileManager.VERSION);
                    iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = ViewCompat.MEASURED_STATE_MASK;
                }
                appCompatTextView.setTextColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
                if (TiktokSkinHelper.isNightMode()) {
                    whiteBgColor = awemeTextLabelModel.getBgColor();
                } else {
                    whiteBgColor = awemeTextLabelModel.getWhiteBgColor();
                }
                try {
                    iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(whiteBgColor);
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com1.eg.im.q.sea.sea197", "biadlab", "java/lang/Exception", ProfileManager.VERSION);
                    iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2 = -1;
                }
                float fDp2px = UnitUtils.dp2px(2.0d);
                appCompatTextView.setBackgroundDrawable(ViewUtils.LIZJ(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2, UnitUtils.dp2px(0.5d), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(appCompatTextView.getContext(), R.color.__res_0x7f06184c), new float[]{fDp2px, fDp2px, fDp2px, fDp2px}));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(appCompatTextView, null);
            }
        }
    }
}
