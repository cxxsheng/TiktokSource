package com.bytedance.android.live.revlink.impl.multianchor.ui;

import X.AbstractC20964916uC;
import X.C05F3;
import X.C0XNL;
import X.C1295704vQ;
import X.C1621630sBy;
import X.C173R;
import X.C176G;
import X.C20881916go;
import X.C20901916k2;
import X.C20964516u8;
import X.C20965216uF;
import X.C20983016x7;
import X.C210030170v;
import X.C210031170w;
import X.C946800adX;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC20964616u9;
import X.InterfaceC20984416xL;
import X.InterfaceC210160175v;
import Y.AObjectS204S0200000_43;
import Y.AObjectS332S0100000_43;
import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.android.live.revlink.impl.constants.RandomMatchCheckSource;
import com.bytedance.android.live.revlink.impl.pk.randompkcheck.RandomPKCheckFragment;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.v2;
import java.text.SimpleDateFormat;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes39.dex */
public final class MultiAnchorRandomView extends ConstraintLayout {
    public static final /* synthetic */ int k = 0;
    public final View a;
    public final TextView b;
    public final TextView c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final TextView g;
    public final Drawable h;
    public boolean i;
    public InterfaceC210160175v j;

    public final InterfaceC210160175v getLogCallback() {
        return this.j;
    }

    private final C20881916go getMatchContext() {
        return C20901916k2.LJJIJIIJI();
    }

    private final InterfaceC20964616u9 getMatchService() {
        return C20901916k2.LJJIJIL();
    }

    private final MetricAffectingSpan getNumberSpan() {
        return new MetricAffectingSpan() { // from class: X.0Bvb
            @Override // android.text.style.CharacterStyle
            public final void updateDrawState(TextPaint textPaint) {
                Typeface typefaceCreateFromAsset = Typeface.createFromAsset(this.a.a.getContext().getAssets(), "fonts/clarity_mono_bold.otf");
                if (textPaint != null) {
                    textPaint.setTypeface(typefaceCreateFromAsset);
                    textPaint.setFakeBoldText(false);
                    textPaint.setTextSize(C1621630sBy.LIZJ(16.0f));
                    textPaint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FE2C55"));
                }
            }

            @Override // android.text.style.MetricAffectingSpan
            public final void updateMeasureState(TextPaint paint) {
                Intrinsics.checkNotNullParameter(paint, "paint");
                paint.setTypeface(Typeface.createFromAsset(this.a.a.getContext().getAssets(), "fonts/clarity_mono_bold.otf"));
                paint.setFakeBoldText(false);
                paint.setTextSize(C1621630sBy.LIZJ(16.0f));
                paint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FE2C55"));
            }
        };
    }

    private final MetricAffectingSpan getTextSpan() {
        return new MetricAffectingSpan() { // from class: X.0XD1
            @Override // android.text.style.CharacterStyle
            public final void updateDrawState(TextPaint textPaint) {
                if (textPaint != null) {
                    textPaint.baselineShift = -C1621630sBy.LIZJ(1.0f);
                }
            }

            @Override // android.text.style.MetricAffectingSpan
            public final void updateMeasureState(TextPaint paint) {
                Intrinsics.checkNotNullParameter(paint, "paint");
                paint.baselineShift = -C1621630sBy.LIZJ(1.0f);
            }
        };
    }

    public final boolean E1() {
        AbstractC20964916uC matchStatus = getMatchStatus();
        if (matchStatus != null) {
            return matchStatus.LIZ;
        }
        return false;
    }

    private final long getCountDownTime() {
        InterfaceC1162204Zt<Long> interfaceC1162204ZtBl1;
        C20881916go matchContext = getMatchContext();
        if (matchContext != null && (interfaceC1162204ZtBl1 = matchContext.bl1()) != null) {
            return interfaceC1162204ZtBl1.getValue().longValue();
        }
        return 0L;
    }

    private final AbstractC20964916uC getMatchStatus() {
        InterfaceC1162204Zt<AbstractC20964916uC> interfaceC1162204ZtCl1;
        C20881916go matchContext = getMatchContext();
        if (matchContext != null && (interfaceC1162204ZtCl1 = matchContext.cl1()) != null) {
            return interfaceC1162204ZtCl1.getValue();
        }
        return null;
    }

    private final InterfaceC20984416xL getSelfAutoMatchInfo() {
        InterfaceC1162704Zy<InterfaceC20984416xL> interfaceC1162704ZyFl1;
        C20881916go matchContext = getMatchContext();
        if (matchContext != null && (interfaceC1162704ZyFl1 = matchContext.fl1()) != null) {
            return interfaceC1162704ZyFl1.getValue();
        }
        return null;
    }

    public final void Q1() {
        this.b.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11a753));
        this.d.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11a74c));
        this.d.setCompoundDrawablesWithIntrinsicBounds(this.h, (Drawable) null, (Drawable) null, (Drawable) null);
        this.c.setVisibility(4);
        this.g.setVisibility(8);
    }

    public final void setLogCallback(InterfaceC210160175v interfaceC210160175v) {
        this.j = interfaceC210160175v;
    }

    public final void D1(boolean z) {
        C20964516u8 c20964516u8LJJIJIIJIL;
        C20964516u8 c20964516u8LJJIJIIJIL2 = C20901916k2.LJJIJIIJIL();
        if (c20964516u8LJJIJIIJIL2 != null) {
            c20964516u8LJJIJIIJIL2.LIZIZ(4);
        }
        if (z && (c20964516u8LJJIJIIJIL = C20901916k2.LJJIJIIJIL()) != null) {
            c20964516u8LJJIJIIJIL.LIZ(4);
        }
        InterfaceC20964616u9 matchService = getMatchService();
        if (matchService != null) {
            matchService.ld(0, "disable");
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.rev.im.mul1.ui.MultiAnchorRandomView", "com_bytedance_android_live_revlink_impl_multianchor_ui_MultiAnchorRandomView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void T1(C173R item) {
        Intrinsics.checkNotNullParameter(item, "item");
        this.b.getPaint().setFakeBoldText(true);
        this.c.setTypeface(Typeface.createFromAsset(this.a.getContext().getAssets(), "fonts/clarity_mono_bold.otf"));
        InterfaceC20984416xL interfaceC20984416xL = item.LIZ;
        if (E1()) {
            P1(RangesKt___RangesKt.coerceAtLeast(getCountDownTime(), 0L), interfaceC20984416xL);
        } else {
            L1(interfaceC20984416xL);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.e, C05F3.LIZ(500L, new AObjectS204S0200000_43(this, interfaceC20984416xL, 57)));
        this.g.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FE2C55"));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.g, C05F3.LIZ(500L, new AObjectS332S0100000_43(this, 347)));
    }

    public final void L1(InterfaceC20984416xL matchInfo) {
        String strRelease;
        Intrinsics.checkNotNullParameter(matchInfo, "matchInfo");
        long waitSec = matchInfo.getWaitSec();
        this.b.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11a725));
        this.c.setVisibility(4);
        TextView textView = this.d;
        int length = String.valueOf(waitSec).length();
        if (waitSec < 60) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(' ');
            sb.append(waitSec);
            sb.append(" 秒");
            strRelease = StringBuilderCache.release(sb);
        } else {
            long j = 60;
            long j2 = waitSec % j;
            long j3 = waitSec / j;
            if (j2 != 0) {
                j3++;
            }
            length = String.valueOf(j3).length();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(' ');
            sb2.append(j3);
            sb2.append(" 分钟");
            strRelease = StringBuilderCache.release(sb2);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) C1621630sBy.LJJIIJ(R.string.__res_0x7f11a74e, strRelease));
        spannableStringBuilder.setSpan(getTextSpan(), 0, 5, 34);
        int i = length + 5;
        spannableStringBuilder.setSpan(getNumberSpan(), 5, i, 34);
        spannableStringBuilder.setSpan(getTextSpan(), i, spannableStringBuilder.length(), 34);
        textView.setText(spannableStringBuilder);
        this.d.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
        this.e.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11a744));
        this.e.setSelected(false);
        this.g.setVisibility(8);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MultiAnchorRandomView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static Unit I1(MultiAnchorRandomView multiAnchorRandomView, View it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (!multiAnchorRandomView.i) {
            return Unit.INSTANCE;
        }
        InterfaceC20964616u9 matchService = multiAnchorRandomView.getMatchService();
        if (matchService != null) {
            matchService.K2();
        }
        C20964516u8 c20964516u8LJJIJIIJIL = C20901916k2.LJJIJIIJIL();
        if (c20964516u8LJJIJIIJIL != null) {
            c20964516u8LJJIJIIJIL.LJIIIZ(4);
        }
        return Unit.INSTANCE;
    }

    public final void V1(int i, long j) {
        AbstractC20964916uC matchStatus = getMatchStatus();
        if (matchStatus != null && matchStatus.LIZJ) {
            return;
        }
        if (1 <= j && j < i) {
            this.g.setVisibility(8);
        }
        if (j <= 0) {
            this.b.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11a753));
            this.d.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11a754));
            this.c.setVisibility(4);
            this.g.setVisibility(0);
        }
    }

    public final void P1(long j, InterfaceC20984416xL matchInfo) {
        boolean z;
        AbstractC20964916uC matchStatus;
        AbstractC20964916uC matchStatus2;
        Intrinsics.checkNotNullParameter(matchInfo, "matchInfo");
        long waitSec = matchInfo.getWaitSec();
        int iLIZ = (int) C20983016x7.LIZ(matchInfo);
        AbstractC20964916uC matchStatus3 = getMatchStatus();
        if (matchStatus3 != null) {
            z = matchStatus3.LIZJ;
        } else {
            z = false;
        }
        if (z) {
            Q1();
            if (1 <= j && j < iLIZ) {
                this.g.setVisibility(8);
            }
        } else {
            int i = R.string.__res_0x7f11a755;
            if (waitSec > 60) {
                this.b.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11a753));
                TextView textView = this.d;
                AbstractC20964916uC matchStatus4 = getMatchStatus();
                if ((matchStatus4 != null && matchStatus4.LIZJ) || (matchStatus2 = getMatchStatus()) == null || !(matchStatus2 instanceof C20965216uF)) {
                    i = R.string.__res_0x7f11a74b;
                }
                textView.setText(C1621630sBy.LJJIII(i));
                this.c.setVisibility(4);
                this.g.setVisibility(0);
                V1(iLIZ, j);
            } else if (1 <= waitSec && waitSec < 60) {
                this.b.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11a752));
                TextView textView2 = this.d;
                AbstractC20964916uC matchStatus5 = getMatchStatus();
                if ((matchStatus5 != null && matchStatus5.LIZJ) || (matchStatus = getMatchStatus()) == null || !(matchStatus instanceof C20965216uF)) {
                    i = R.string.__res_0x7f11a74b;
                }
                textView2.setText(C1621630sBy.LJJIII(i));
                this.c.setVisibility(0);
                TextView textView3 = this.c;
                SimpleDateFormat simpleDateFormat = C946800adX.LIZ;
                StringBuilder sb = new StringBuilder();
                long j2 = 60;
                long j3 = j / j2;
                long j4 = j - (j2 * j3);
                if (j3 < 10) {
                    sb.append("0");
                }
                sb.append(j3);
                sb.append(Constants.COLON_SEPARATOR);
                if (j4 < 10) {
                    sb.append("0");
                }
                sb.append(j4);
                String string = sb.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                textView3.setText(string);
                this.g.setVisibility(0);
                this.d.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
                V1(iLIZ, j);
            } else if (j <= 0) {
                this.b.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11a753));
                this.d.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11a754));
                this.c.setVisibility(4);
                this.g.setVisibility(0);
            }
        }
        this.e.setText(C1621630sBy.LJJIII(R.string.__res_0x7f119c5f));
        this.e.setSelected(true);
        AbstractC20964916uC matchStatus6 = getMatchStatus();
        if (matchStatus6 != null && (matchStatus6 instanceof C20965216uF)) {
            this.g.setVisibility(8);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiAnchorRandomView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d3ced, this);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        this.a = viewInflate;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.qk__res_0x7f0a6e1c);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.b = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.qk__res_0x7f0a6e1e);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.c = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.qk7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.d = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.qkd);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.e = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.qke);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.f = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.qk6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.g = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        this.h = C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086a8f);
        this.i = true;
    }

    public static Unit H1(MultiAnchorRandomView multiAnchorRandomView, InterfaceC20984416xL interfaceC20984416xL, View it) {
        FragmentManager supportFragmentManager;
        InterfaceC20984416xL interfaceC20984416xL2 = interfaceC20984416xL;
        Intrinsics.checkNotNullParameter(it, "it");
        if (!multiAnchorRandomView.i) {
            return Unit.INSTANCE;
        }
        if (multiAnchorRandomView.E1()) {
            multiAnchorRandomView.D1(true);
        } else {
            C210030170v.d.getClass();
            if (!C210031170w.LIZIZ()) {
                C176G c176g = RandomPKCheckFragment.Companion;
                RandomMatchCheckSource randomMatchCheckSource = RandomMatchCheckSource.MultiPKUserListFragment;
                Boolean bool = Boolean.FALSE;
                c176g.getClass();
                RandomPKCheckFragment randomPKCheckFragmentLIZ = C176G.LIZ(randomMatchCheckSource, null, bool, "");
                FragmentActivity fragmentActivityLIZIZ = C1295704vQ.LIZIZ(multiAnchorRandomView.a.getContext());
                if (fragmentActivityLIZIZ != null && (supportFragmentManager = fragmentActivityLIZIZ.getSupportFragmentManager()) != null) {
                    randomPKCheckFragmentLIZ.show(supportFragmentManager, "random_pk_check_fragment");
                }
                return Unit.INSTANCE;
            }
            InterfaceC20964616u9 matchService = multiAnchorRandomView.getMatchService();
            if (matchService != null) {
                InterfaceC20984416xL selfAutoMatchInfo = multiAnchorRandomView.getSelfAutoMatchInfo();
                if (selfAutoMatchInfo != null) {
                    interfaceC20984416xL2 = selfAutoMatchInfo;
                }
                matchService.sg(interfaceC20984416xL2, 4, false, 0, "", new AObjectS332S0100000_43(multiAnchorRandomView, 348));
            }
        }
        return Unit.INSTANCE;
    }
}
