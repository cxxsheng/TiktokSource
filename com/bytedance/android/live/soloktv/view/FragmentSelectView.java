package com.bytedance.android.live.soloktv.view;

import X.C0XNL;
import X.C346610Dbc;
import X.InterfaceC653610Pdc;
import Y.ATListenerS2S0200001_15;
import android.content.Context;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.soloktv.view.FragmentSelectView;
import com.bytedance.android.live.soloktv.viewmodel.PracticeSongViewModel;
import com.bytedance.android.livesdk.ktvapi.config.ScrollLyricConfigV2;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS540S0200000_15;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes8.dex */
public final class FragmentSelectView extends FrameLayout {
    public final View a;
    public final View b;
    public final TextView c;
    public final TextView d;
    public final ViewGroup e;
    public final View f;
    public final NotInterceptMoveNestedScrollView g;
    public long h;
    public long i;
    public int j;
    public int k;
    public final float l;

    /* renamed from: m, reason: collision with root package name */
    public final ScrollLyricConfigV2 f6198m;
    public final float n;
    public final SimpleDateFormat o;
    public final RectF p;
    public final int q;
    public boolean r;
    public Function0<Unit> s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f6199t;

    public final Function0<Unit> getSegmentChangeCallback() {
        return this.s;
    }

    public final int getSelectEndIndex() {
        return this.k;
    }

    public final long getSelectEndTime() {
        return this.i;
    }

    public final int getSelectStartIndex() {
        return this.j;
    }

    public final long getSelectStartTime() {
        return this.h;
    }

    public final InterfaceC653610Pdc getLyricService() {
        return (InterfaceC653610Pdc) this.f6199t.getValue();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        InterfaceC653610Pdc lyricService = getLyricService();
        if (lyricService != null) {
            lyricService.reset();
        }
    }

    public final float getLastLineBottom() {
        int iLJFF;
        InterfaceC653610Pdc lyricService = getLyricService();
        if (lyricService != null) {
            iLJFF = lyricService.LJFF();
        } else {
            iLJFF = 0;
        }
        return iLJFF * this.l;
    }

    public final SegmentSelectResult getSelectResult() {
        long selectStartTime = getSelectStartTime();
        long selectEndTime = getSelectEndTime();
        if (this.r) {
            long j = selectEndTime - selectStartTime;
            int i = PracticeSongViewModel.C;
            int i2 = PracticeSongViewModel.C;
            if (j > i2) {
                selectEndTime = i2 + selectStartTime;
            }
        }
        return new SegmentSelectResult(getSelectStartIndex(), getSelectEndIndex(), selectStartTime, selectEndTime);
    }

    public final void LIZ() {
        long jLJI;
        RectF rectF = this.p;
        float f = rectF.top;
        float f2 = this.n;
        float f3 = f - f2;
        float f4 = rectF.bottom - f2;
        View view = this.a;
        if (view != null) {
            LayoutParamExtensionsKt.LJIILJJIL((int) f3, view);
        }
        View view2 = this.b;
        if (view2 != null) {
            LayoutParamExtensionsKt.LJIILJJIL((int) f4, view2);
        }
        RectF rectF2 = this.p;
        float f5 = rectF2.top;
        float f6 = this.l;
        int i = (int) (f5 / f6);
        this.j = i;
        float f7 = f6 / 2.0f;
        if (f5 % f6 > f7) {
            this.j = i + 1;
        }
        float f8 = rectF2.bottom;
        int i2 = (int) (f8 / f6);
        this.k = i2;
        if (f8 % f6 > f7) {
            this.k = i2 + 1;
        }
        InterfaceC653610Pdc lyricService = getLyricService();
        long jLJIIIZ = 0;
        if (lyricService != null) {
            jLJI = lyricService.LJI(this.j);
        } else {
            jLJI = 0;
        }
        this.h = jLJI;
        InterfaceC653610Pdc lyricService2 = getLyricService();
        if (lyricService2 != null) {
            jLJIIIZ = lyricService2.LJIIIZ(this.k - 1);
        }
        this.i = jLJIIIZ;
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0PeK
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                FragmentSelectView fragmentSelectView = this.a;
                TextView textView = fragmentSelectView.c;
                if (textView != null) {
                    textView.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f11af95, fragmentSelectView.o.format(Long.valueOf(fragmentSelectView.h))));
                }
                FragmentSelectView fragmentSelectView2 = this.a;
                TextView textView2 = fragmentSelectView2.d;
                if (textView2 != null) {
                    textView2.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f11af94, fragmentSelectView2.o.format(Long.valueOf(fragmentSelectView2.i))));
                }
            }
        });
        InterfaceC653610Pdc lyricService3 = getLyricService();
        if (lyricService3 != null) {
            lyricService3.LJ(this.q, this.p);
        }
    }

    public final void setSegmentChangeCallback(Function0<Unit> function0) {
        this.s = function0;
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.sol.v.FragmentSelectView", "com_bytedance_android_live_soloktv_view_FragmentSelectView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FragmentSelectView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.l = UtilityKotlinExtentionsKt.LJIIIZ(44);
        ScrollLyricConfigV2 scrollLyricConfigV2 = new ScrollLyricConfigV2();
        scrollLyricConfigV2.LIZ();
        this.f6198m = scrollLyricConfigV2;
        this.o = new SimpleDateFormat("mm:ss", Locale.US);
        this.p = new RectF();
        this.q = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#19ffffff");
        ATListenerS2S0200001_15 aTListenerS2S0200001_15 = new ATListenerS2S0200001_15(this, 1);
        ATListenerS2S0200001_15 aTListenerS2S0200001_152 = new ATListenerS2S0200001_15(this, 0);
        this.f6199t = LazyKt__LazyJVMKt.lazy(new ALambdaS540S0200000_15(this, context, 39));
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d416a, this);
        float dimension = getResources().getDimension(R.dimen.__res_0x7f070d7d) / 2.0f;
        this.n = dimension;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.yym);
        this.a = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.hp6);
        this.b = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.yyn);
        this.d = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.hp7);
        this.e = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.qbm);
        this.f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.xn4);
        NotInterceptMoveNestedScrollView notInterceptMoveNestedScrollView = (NotInterceptMoveNestedScrollView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.sr_);
        this.g = notInterceptMoveNestedScrollView;
        if (notInterceptMoveNestedScrollView != null) {
            int i = (int) dimension;
            ((ArrayList) notInterceptMoveNestedScrollView.a).add(new C346610Dbc(R.id.yym, i, i));
            int i2 = (int) dimension;
            ((ArrayList) notInterceptMoveNestedScrollView.a).add(new C346610Dbc(R.id.hp6, i2, i2));
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, aTListenerS2S0200001_15);
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, aTListenerS2S0200001_152);
        }
    }
}
