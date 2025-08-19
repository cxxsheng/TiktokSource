package X;

import Y.ACListenerS41S0200000_29;
import android.content.Context;
import android.content.res.Configuration;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.dsp.playpage.playerview.common.MDMusicInfoView;
import com.ss.android.ugc.aweme.dsp.playpage.playerview.common.MDSeekTimeView;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0m1e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1384590m1e extends FrameLayout {
    public InterfaceC2193541AmL a;
    public final MDMusicInfoView b;
    public final MDSeekTimeView c;
    public final ArrayList<Pair<String, InterfaceC1384620m1h>> d;
    public final AbstractC2193471AmE e;
    public C2194521Anv f;
    public final TextView g;
    public int h;
    public int i;

    public final void LIZ() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.b, R.id.lub).requestFocus();
        this.e.LJIL();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        C2194521Anv c2194521Anv;
        Iterator<Pair<String, InterfaceC1384620m1h>> it = this.d.iterator();
        while (it.hasNext()) {
            it.next().getSecond().onAttach();
        }
        if (this.h == -1 && this.i != 1 && (c2194521Anv = this.f) != null) {
            setDataSource(c2194521Anv);
        }
        this.i = 2;
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        Iterator<Pair<String, InterfaceC1384620m1h>> it = this.d.iterator();
        while (it.hasNext()) {
            it.next().getSecond().onDetach();
        }
        this.i = 3;
        super.onDetachedFromWindow();
    }

    public final void setPosition(int i) {
        this.e.f = i;
        this.i = 1;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        Iterator<Pair<String, InterfaceC1384620m1h>> it = this.d.iterator();
        while (it.hasNext()) {
            it.next().getSecond().onConfigurationChanged(configuration);
        }
        super.onConfigurationChanged(configuration);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.pla9.pla140.MDPlayerView", "com_ss_android_ugc_aweme_dsp_playpage_playerview_MDPlayerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void setPageIndex(int i) {
        this.h = i;
        this.b.setPageIndex(i);
        this.c.setPageIndex(i);
        Iterator<Pair<String, InterfaceC1384620m1h>> it = this.d.iterator();
        while (it.hasNext()) {
            it.next().getSecond().setPageIndex(i);
        }
    }

    public void setPlayPage(InterfaceC2193541AmL playPage) {
        Intrinsics.checkNotNullParameter(playPage, "playPage");
        this.a = playPage;
        this.b.setPlayPage(playPage);
        this.c.setPlayPage(playPage);
        Iterator<Pair<String, InterfaceC1384620m1h>> it = this.d.iterator();
        while (it.hasNext()) {
            it.next().getSecond().LJIILIIL(playPage);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00b9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setDataSource(X.C2194581Ao1 r6) {
        /*
            Method dump skipped, instructions count: 238
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1384590m1e.setDataSource(X.1Ao1):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1384590m1e(Context context) throws Throwable {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        ArrayList<Pair<String, InterfaceC1384620m1h>> arrayList = new ArrayList<>();
        this.d = arrayList;
        this.h = -1;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d245d, this, true);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.qzb);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        MDMusicInfoView mDMusicInfoView = (MDMusicInfoView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.b = mDMusicInfoView;
        new C20279914Gs();
        if (C20279914Gs.LJI(context) == 3) {
            ViewGroup.LayoutParams layoutParams = mDMusicInfoView.getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams.bottomMargin = (int) (getResources().getDimension(R.dimen.__res_0x7f070765) - UIUtils.dip2Px(context, 10.0f));
            }
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.xm7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.c = (MDSeekTimeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.wr3);
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        Intrinsics.checkNotNull(textView);
        C2189431Afi.LIZLLL(R.color.__res_0x7f060035, textView);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "apply(...)");
        this.g = textView;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS41S0200000_29(context, this, 36));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._47b_res_0x7f0ac9ee);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        C2193081Alb c2193081Alb = new C2193081Alb((ViewStub) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4);
        this.e = c2193081Alb;
        arrayList.add(new Pair<>("2", c2193081Alb));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._46g_res_0x7f0ac9c9);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        arrayList.add(new Pair<>(ProfileManager.VERSION, new C1364480lVD((ViewStub) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5)));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._45q_res_0x7f0ac9a9);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        arrayList.add(new Pair<>("3", new C1363270lTG((ViewStub) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, mDMusicInfoView)));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._45r_res_0x7f0ac9aa);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        arrayList.add(new Pair<>("4", new C1363270lTG((ViewStub) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, mDMusicInfoView)));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0m1g
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                Iterator<Pair<String, InterfaceC1384620m1h>> it = this.a.d.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (it.hasNext()) {
                    Pair<String, InterfaceC1384620m1h> next = it.next();
                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                    next.getSecond().LIZJ();
                }
            }
        });
        C831880WdT.LIZ(context, context, new InterfaceC831900WdV() { // from class: X.0m1f
            @Override // X.InterfaceC831900WdV
            public final void LIZ(Configuration configuration) {
                Iterator<Pair<String, InterfaceC1384620m1h>> it = this.LIZ.d.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (it.hasNext()) {
                    Pair<String, InterfaceC1384620m1h> next = it.next();
                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                    next.getSecond().LIZJ();
                }
            }
        });
    }
}
