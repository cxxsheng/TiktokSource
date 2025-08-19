package com.bytedance.android.live.liveinteract.revenue.fight.view;

import X.C0Q6W;
import X.C0XNL;
import X.C1621630sBy;
import X.C306630BtK;
import X.C306670BtO;
import X.C307690Bv2;
import X.C309360Bxj;
import X.InterfaceC307730Bv6;
import Y.AConsumerS94S0100000_6;
import android.content.Context;
import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.revenue.fight.TeamFightContext;
import com.bytedance.android.live.liveinteract.voicechat.fight.view.FightTitleTextView;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.view.NoPaddingTextView;
import com.bytedance.android.livesdk.utils.TimeUtil;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class TeamFightTitleLayout extends LinearLayout {
    public boolean a;
    public boolean b;
    public final ViewGroup c;
    public final FightTitleTextView d;
    public final NoPaddingTextView e;
    public final View f;
    public final HSImageView g;
    public Disposable h;

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Disposable disposable = this.h;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (!Intrinsics.areEqual(C309360Bxj.LJIIJ().isAnchor(), Boolean.TRUE)) {
            Disposable disposable = this.h;
            if (disposable != null) {
                disposable.dispose();
            }
            Disposable disposableSubscribe = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().observeCurrentUserAttr().observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 337), 159));
            Disposable disposable2 = this.h;
            if (disposable2 != null) {
                disposable2.dispose();
            }
            this.h = disposableSubscribe;
            if (C306670BtO.LIZIZ()) {
                TeamFightContext.j.getClass();
                if (C306630BtK.LJ()) {
                    this.b = true;
                }
            }
        }
        TeamFightContext.j.getClass();
        if (C306630BtK.LJ()) {
            LIZ();
        }
    }

    public final void LIZ() {
        if (this.b) {
            UtilityKotlinExtentionsKt.LJIJI(this.c);
            UtilityKotlinExtentionsKt.LJIJI(this.d);
            UtilityKotlinExtentionsKt.LJIJI(this.e);
            UtilityKotlinExtentionsKt.LJIL(this.f);
            UtilityKotlinExtentionsKt.LJIL(this.g);
            View view = this.f;
            int iLIZJ = C1621630sBy.LIZJ(72.0f);
            String string = this.d.getText().toString();
            TextPaint textPaint = new TextPaint();
            textPaint.setTextSize(C1621630sBy.LIZIZ(11.0f));
            float fMeasureText = textPaint.measureText(string);
            float fMeasureText2 = this.d.getPaint().measureText(string);
            if (fMeasureText2 > fMeasureText && fMeasureText > 0.0f) {
                iLIZJ = (int) (iLIZJ * (fMeasureText2 / fMeasureText));
            }
            UIUtils.updateLayout(view, iLIZJ, -3);
            this.g.setBackgroundResource(R.drawable.__res_0x7f085f98);
            return;
        }
        UtilityKotlinExtentionsKt.LJIJI(this.f);
        UtilityKotlinExtentionsKt.LJIJI(this.g);
        UtilityKotlinExtentionsKt.LJIJI(this.e);
        UtilityKotlinExtentionsKt.LJIL(this.d);
        UtilityKotlinExtentionsKt.LJIL(this.c);
        this.d.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11b0f7));
        this.c.setBackgroundResource(R.drawable.__res_0x7f087206);
        UIUtils.updateLayout(this.c, C1621630sBy.LIZJ(68.0f), -3);
    }

    public final void setStartMode(boolean z) {
        this.a = z;
    }

    public final void LIZIZ(long j) {
        UIUtils.setViewVisibility(this.e, 0);
        this.e.setText(TimeUtil.LIZLLL(j));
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.rev1.fig.v.TeamFightTitleLayout", "com_bytedance_android_live_liveinteract_revenue_fight_view_TeamFightTitleLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setFightingState(long j) {
        this.a = false;
        this.c.setAlpha(1.0f);
        UtilityKotlinExtentionsKt.LJIJI(this.f);
        UtilityKotlinExtentionsKt.LJIJI(this.g);
        UtilityKotlinExtentionsKt.LJIL(this.d);
        this.d.setPkTitle(C1621630sBy.LJJIII(R.string.__res_0x7f11b0d2));
        this.d.setTextSize(2, 12.0f);
        LayoutParamExtensionsKt.LJIIL(this.d, C1621630sBy.LIZJ(2.0f));
        UtilityKotlinExtentionsKt.LJIL(this.c);
        this.c.setAlpha(1.0f);
        this.c.setBackgroundResource(R.drawable.__res_0x7f087206);
        UIUtils.updateLayout(this.c, -2, -3);
        if (this.b) {
            UtilityKotlinExtentionsKt.LJIJI(this.f);
            UtilityKotlinExtentionsKt.LJIJI(this.g);
        }
        LIZIZ(j);
    }

    public final void setPenalState(long j) {
        String strLJJIII;
        this.a = false;
        this.c.setAlpha(1.0f);
        UtilityKotlinExtentionsKt.LJIJI(this.f);
        UtilityKotlinExtentionsKt.LJIJI(this.g);
        UtilityKotlinExtentionsKt.LJIL(this.c);
        this.c.setAlpha(1.0f);
        this.c.setBackgroundResource(R.drawable.__res_0x7f087206);
        UtilityKotlinExtentionsKt.LJIL(this.d);
        FightTitleTextView fightTitleTextView = this.d;
        Map map = (Map) ((Map) C0Q6W.LLJLILLLLZIIL.getValue(null, C0Q6W.LIZ[151])).get("7");
        if (map == null || (strLJJIII = (String) map.get("4")) == null) {
            strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a242);
            Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
        }
        fightTitleTextView.setPkTitle(strLJJIII);
        LayoutParamExtensionsKt.LJIIL(this.d, C1621630sBy.LIZJ(2.0f));
        if (this.b) {
            UtilityKotlinExtentionsKt.LJIJI(this.f);
            UtilityKotlinExtentionsKt.LJIJI(this.g);
        }
        LIZIZ(j);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TeamFightTitleLayout(Context context, AttributeSet attributeSet) throws Throwable {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        setClipChildren(false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d4191, this, true);
        setOrientation(0);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._0qk_res_0x7f0aae00);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.f = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._0n7_res_0x7f0aad9f);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.c = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._1_m_res_0x7f0ab7d2);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        FightTitleTextView fightTitleTextView = (FightTitleTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.d = fightTitleTextView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.yep);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        NoPaddingTextView noPaddingTextView = (NoPaddingTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.e = noPaddingTextView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._0ql_res_0x7f0aae01);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.g = (HSImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        fightTitleTextView.setTypeface(Typeface.DEFAULT);
        fightTitleTextView.getPaint().setFakeBoldText(true);
        fightTitleTextView.setGradient(false);
        fightTitleTextView.setTextSize(2, 12.0f);
        InterfaceC307730Bv6 interfaceC307730Bv6 = new InterfaceC307730Bv6() { // from class: X.0Bv1
            @Override // X.InterfaceC307730Bv6
            public final MetricAffectingSpan LIZ() {
                return new MetricAffectingSpan() { // from class: X.0Bv4
                    @Override // android.text.style.CharacterStyle
                    public final void updateDrawState(TextPaint paint) {
                        Intrinsics.checkNotNullParameter(paint, "paint");
                        paint.setTypeface(Typeface.DEFAULT);
                        paint.setFakeBoldText(true);
                        paint.setTextSize(C1621630sBy.LJJIJIIJIL(12.0f));
                        paint.baselineShift = -((int) C1621630sBy.LJJIJIIJIL(1.0f));
                    }

                    @Override // android.text.style.MetricAffectingSpan
                    public final void updateMeasureState(TextPaint paint) {
                        Intrinsics.checkNotNullParameter(paint, "paint");
                        paint.setTypeface(Typeface.DEFAULT);
                        paint.setFakeBoldText(true);
                        paint.setTextSize(C1621630sBy.LJJIJIIJIL(12.0f));
                        paint.baselineShift = -((int) C1621630sBy.LJJIJIIJIL(1.0f));
                    }
                };
            }
        };
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        C307690Bv2 c307690Bv2 = new C307690Bv2(context2);
        fightTitleTextView.f = interfaceC307730Bv6;
        fightTitleTextView.g = c307690Bv2;
        noPaddingTextView.setTypeface(Typeface.createFromAsset(getContext().getAssets(), "fonts/clarity_mono_bold.otf"));
        noPaddingTextView.setPadding(0, 0, 0, C1621630sBy.LIZJ(1.0f));
    }
}
