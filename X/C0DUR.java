package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.SecKillCountDownTimer;
import com.bytedance.android.ecom.arch.slice.action.SlcCommonAction;
import com.bytedance.android.ecom.arch.slice.render.context.SlcTemplateContext;
import com.bytedance.android.ecom.arch.slice.render.elements.ISlcViewManager;
import com.bytedance.android.ecom.arch.slice.render.util.SlcDimensExtensionsKt;
import com.bytedance.android.ecom.arch.slice.render.util.SlcViewExtensionsKt;
import com.bytedance.android.ecom.arch.slice.render.widget.roundcorner.SlcRoundFrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.new_cart.utils.CartSettingUtils;
import com.bytedance.android.shopping.utils.LargeFontModeUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0DUR, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DUR extends SlcRoundFrameLayout {
    public final SlcTemplateContext c;
    public Map<Integer, View> d;
    public final long e;
    public final long f;
    public final long g;
    public final long h;
    public final List<TextView> i;
    public SecKillCountDownTimer j;
    public int k;
    public long l;

    /* renamed from: m, reason: collision with root package name */
    public long f1518m;
    public long n;
    public String o;
    public Map<String, ? extends Object> p;
    public boolean q;
    public int r;

    public final SlcTemplateContext getSlcTemplateContext() {
        return this.c;
    }

    public final List<TextView> getTextViewList() {
        return this.i;
    }

    public final SecKillCountDownTimer getTimer() {
        return this.j;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        SecKillCountDownTimer secKillCountDownTimer = this.j;
        if (secKillCountDownTimer != null) {
            secKillCountDownTimer.cancel();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (!this.q) {
            setVisibility(8);
        } else {
            LIZLLL(this.k, this.l, this.f1518m, this.n, this.o, this.p, this.r);
        }
    }

    public final void setTimer(SecKillCountDownTimer secKillCountDownTimer) {
        this.j = secKillCountDownTimer;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        return super.dispatchHoverEvent(motionEvent);
    }

    public final View LIZIZ(int i) {
        if (this.d == null) {
            this.d = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.d.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.d.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.widget.roundcorner.SlcRoundFrameLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.new7.sl.wid.CountDownView", "com_bytedance_android_shopping_new_cart_slice_widgets_CountDownView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0DUR(Context context, SlcTemplateContext slcTemplateContext) throws Throwable {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(slcTemplateContext, "slcTemplateContext");
        this.c = slcTemplateContext;
        this.d = new LinkedHashMap();
        this.e = 86400000L;
        this.f = 3600000L;
        this.g = 60000L;
        this.h = 1000L;
        ArrayList arrayList = new ArrayList();
        this.i = arrayList;
        setVisibility(8);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d0c67, this, true);
        arrayList.add(LIZIZ(R.id.fpi));
        arrayList.add(LIZIZ(R.id.fo__res_0x7f0a2919));
        arrayList.add(LIZIZ(R.id.kvo));
        arrayList.add(LIZIZ(R.id.kvn));
        arrayList.add(LIZIZ(R.id.rcq));
        arrayList.add(LIZIZ(R.id.rcp));
        arrayList.add(LIZIZ(R.id.xk__res_0x7f0a9a36));
        arrayList.add(LIZIZ(R.id.xk3));
        this.k = 14;
        this.o = "";
    }

    public final void LIZJ(long j, String fontColor, int i, long j2, Map map) {
        Object obj;
        String str;
        Object obj2;
        String str2;
        Object obj3;
        String str3;
        String str4;
        Number numberValueOf;
        Intrinsics.checkNotNullParameter(fontColor, "fontColor");
        if (j < 0) {
            setVisibility(8);
            return;
        }
        setVisibility(0);
        Iterator it = ((ArrayList) this.i).iterator();
        while (it.hasNext()) {
            TextView textView = (TextView) it.next();
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(fontColor));
            if (CartSettingUtils.LIZIZ()) {
                numberValueOf = Float.valueOf(i * RangesKt___RangesKt.coerceAtMost(1.15f, LargeFontModeUtil.LIZ()));
            } else {
                numberValueOf = Integer.valueOf(i);
            }
            textView.setTextSize(0, SlcDimensExtensionsKt.slcSpFloat(numberValueOf, this.c.getTemplateDisplayMetrics()));
        }
        TextView textView2 = (TextView) LIZIZ(R.id.fo__res_0x7f0a2919);
        Object obj4 = null;
        if (map != null) {
            obj = map.get("day_suffix");
        } else {
            obj = null;
        }
        if (!(obj instanceof String) || (str = (String) obj) == null) {
            str = "天";
        }
        textView2.setText(str);
        TextView textView3 = (TextView) LIZIZ(R.id.kvn);
        if (map != null) {
            obj2 = map.get("hours_suffix");
        } else {
            obj2 = null;
        }
        if (obj2 instanceof String) {
            str2 = (String) obj2;
        } else {
            str2 = null;
        }
        String str5 = Constants.COLON_SEPARATOR;
        if (str2 == null) {
            str2 = Constants.COLON_SEPARATOR;
        }
        textView3.setText(str2);
        TextView textView4 = (TextView) LIZIZ(R.id.rcp);
        if (map != null) {
            obj3 = map.get("minutes_suffix");
        } else {
            obj3 = null;
        }
        if ((obj3 instanceof String) && (str4 = (String) obj3) != null) {
            str5 = str4;
        }
        textView4.setText(str5);
        TextView textView5 = (TextView) LIZIZ(R.id.xk3);
        if (map != null) {
            obj4 = map.get("seconds_suffix");
        }
        if (!(obj4 instanceof String) || (str3 = (String) obj4) == null) {
            str3 = "";
        }
        textView5.setText(str3);
        if (j2 != 1) {
            long j3 = this.e;
            if (j / j3 != 0) {
                ((TextView) LIZIZ(R.id.fpi)).setText(String.valueOf((int) Math.ceil((j * 1.0d) / j3)));
                LIZIZ(R.id.fpi).setVisibility(0);
                LIZIZ(R.id.fo__res_0x7f0a2919).setVisibility(0);
                LIZIZ(R.id.kvo).setVisibility(8);
                LIZIZ(R.id.kvn).setVisibility(8);
                LIZIZ(R.id.rcp).setVisibility(8);
                LIZIZ(R.id.rcq).setVisibility(8);
                LIZIZ(R.id.xk3).setVisibility(8);
                LIZIZ(R.id.xk__res_0x7f0a9a36).setVisibility(8);
                return;
            }
        }
        long j4 = this.f;
        long j5 = j / j4;
        long j6 = j % j4;
        long j7 = this.g;
        long j8 = (j % j7) / this.h;
        LIZIZ(R.id.fo__res_0x7f0a2919).setVisibility(8);
        LIZIZ(R.id.fpi).setVisibility(8);
        TextView textView6 = (TextView) LIZIZ(R.id.kvo);
        textView6.setText(StringsKt__StringsKt.padStart(String.valueOf(j5), 2, '0'));
        textView6.setVisibility(0);
        TextView textView7 = (TextView) LIZIZ(R.id.rcq);
        textView7.setText(StringsKt__StringsKt.padStart(String.valueOf(j6 / j7), 2, '0'));
        textView7.setVisibility(0);
        TextView textView8 = (TextView) LIZIZ(R.id.xk__res_0x7f0a9a36);
        textView8.setText(StringsKt__StringsKt.padStart(String.valueOf(j8), 2, '0'));
        textView8.setVisibility(0);
        LIZIZ(R.id.kvo).setVisibility(0);
        LIZIZ(R.id.kvn).setVisibility(0);
        LIZIZ(R.id.rcp).setVisibility(0);
        LIZIZ(R.id.rcq).setVisibility(0);
        LIZIZ(R.id.xk3).setVisibility(0);
        LIZIZ(R.id.xk__res_0x7f0a9a36).setVisibility(0);
    }

    public final void LIZLLL(final int i, long j, long j2, final long j3, final String fontColor, final Map<String, ? extends Object> map, final int i2) {
        Intrinsics.checkNotNullParameter(fontColor, "fontColor");
        this.k = i;
        this.l = j;
        this.f1518m = j2;
        this.n = j3;
        this.o = fontColor;
        this.p = map;
        this.q = true;
        this.r = i2;
        SecKillCountDownTimer secKillCountDownTimer = this.j;
        if (secKillCountDownTimer != null) {
            secKillCountDownTimer.cancel();
        }
        this.j = null;
        final long jMax = Math.max(0L, (j * 1000) - (System.currentTimeMillis() - j2));
        SecKillCountDownTimer secKillCountDownTimer2 = new SecKillCountDownTimer(jMax, TimeUnit.SECONDS.toMillis(1L), new SecKillCountDownTimer.CountDownTimerListener() { // from class: X.0DUS
            @Override // com.bytedance.android.ec.core.utils.SecKillCountDownTimer.CountDownTimerListener
            public final void onStart() {
                C0DUR c0dur = this.a;
                int i3 = i;
                c0dur.LIZJ(jMax, fontColor, i3, j3, map);
            }

            @Override // com.bytedance.android.ec.core.utils.SecKillCountDownTimer.CountDownTimerListener
            public final void onFinish() {
                this.a.LIZJ(0L, fontColor, i, j3, map);
                if (i2 == 2) {
                    ISlcViewManager slcViewManager = SlcViewExtensionsKt.getSlcViewManager(this.a);
                    if (slcViewManager != null) {
                        slcViewManager.getTemplateContext().dispatchAction(new SlcCommonAction("cartRefresh", MapsKt__MapsKt.emptyMap()), this.a, slcViewManager.getDataCtx(), null);
                        return;
                    }
                    return;
                }
                ISlcViewManager slcViewManager2 = SlcViewExtensionsKt.getSlcViewManager(this.a);
                if (slcViewManager2 == null) {
                    return;
                }
                slcViewManager2.getTemplateContext().dispatchAction(new SlcCommonAction("cartCountDownHide", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("count_down_hide", Boolean.TRUE))), this.a, slcViewManager2.getDataCtx(), null);
            }

            @Override // com.bytedance.android.ec.core.utils.SecKillCountDownTimer.CountDownTimerListener
            public final void onTick(long j4) {
                this.a.LIZJ(j4, fontColor, i, j3, map);
            }
        });
        secKillCountDownTimer2.start();
        this.j = secKillCountDownTimer2;
    }
}
