package X;

import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.core.utils.SecKillCountDownTimer;
import com.bytedance.android.ecom.arch.slice.action.SlcCommonAction;
import com.bytedance.android.ecom.arch.slice.render.elements.ISlcViewManager;
import com.bytedance.android.ecom.arch.slice.render.util.SlcViewExtensionsKt;
import com.bytedance.android.ecom.arch.slice.render.widget.roundcorner.SlcRoundFrameLayout;
import com.bytedance.android.replay.ReplayContext;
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
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0DUV, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DUV extends SlcRoundFrameLayout {
    public Map<Integer, View> c;
    public final List<TextView> d;
    public SecKillCountDownTimer e;
    public int f;
    public long g;
    public long h;
    public String i;
    public Map<String, ? extends Object> j;
    public String k;

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        SecKillCountDownTimer secKillCountDownTimer = this.e;
        if (secKillCountDownTimer != null) {
            secKillCountDownTimer.cancel();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        LIZLLL(this.f, this.g, this.h, this.i, this.j, this.k);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        return super.dispatchHoverEvent(motionEvent);
    }

    public final View LIZIZ(int i) {
        if (this.c == null) {
            this.c = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.c.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.c.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.buy.sl.cou5.BuyNowCountDownView", "com_bytedance_android_shopping_buynow_slice_countdown_BuyNowCountDownView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0DUV(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = new LinkedHashMap();
        ArrayList arrayList = new ArrayList();
        this.d = arrayList;
        setVisibility(8);
        ShoppingAsyncInflater.Companion.get(context).getView(R.layout.__res_0x7f0d05f0, this, true);
        arrayList.add(LIZIZ(R.id.fpi));
        arrayList.add(LIZIZ(R.id.fo__res_0x7f0a2919));
        arrayList.add(LIZIZ(R.id.kvo));
        arrayList.add(LIZIZ(R.id.kvn));
        arrayList.add(LIZIZ(R.id.rcq));
        arrayList.add(LIZIZ(R.id.rcp));
        arrayList.add(LIZIZ(R.id.xk__res_0x7f0a9a36));
        arrayList.add(LIZIZ(R.id.xk3));
        this.f = 14;
        this.i = "";
    }

    public final void LIZJ(long j, String str, int i, long j2, Map map) {
        Object obj;
        String str2;
        Object obj2;
        String str3;
        Object obj3;
        String str4;
        String str5;
        boolean z;
        Object objCreateFailure;
        Integer num;
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        float fFloatValue;
        Object objCreateFailure2;
        Float floatOrNull;
        Integer intOrNull;
        Integer intOrNull2;
        Integer intOrNull3;
        if (j < 0) {
            setVisibility(8);
            return;
        }
        setVisibility(0);
        Iterator it = ((ArrayList) this.d).iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                break;
            }
            TextView textView = (TextView) it.next();
            if (str != null && StringsKt__StringsJVMKt.startsWith$default(str, "rgba", false, 2, null)) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(str, "rgba(", "", false, 4, (Object) null), ")", "", false, 4, (Object) null), new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSplit$default, 10));
                Iterator it2 = listSplit$default.iterator();
                while (it2.hasNext()) {
                    arrayList.add(StringsKt__StringsKt.trim((CharSequence) it2.next()).toString());
                }
                List list = CollectionsKt___CollectionsKt.toList(arrayList);
                String str6 = (String) CollectionsKt___CollectionsKt.getOrNull(list, 0);
                if (str6 != null && (intOrNull3 = StringsKt__StringNumberConversionsKt.toIntOrNull(str6)) != null) {
                    iIntValue = intOrNull3.intValue();
                } else {
                    iIntValue = 0;
                }
                String str7 = (String) CollectionsKt___CollectionsKt.getOrNull(list, 1);
                if (str7 != null && (intOrNull2 = StringsKt__StringNumberConversionsKt.toIntOrNull(str7)) != null) {
                    iIntValue2 = intOrNull2.intValue();
                } else {
                    iIntValue2 = 0;
                }
                String str8 = (String) CollectionsKt___CollectionsKt.getOrNull(list, 2);
                if (str8 != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str8)) != null) {
                    iIntValue3 = intOrNull.intValue();
                } else {
                    iIntValue3 = 0;
                }
                String str9 = (String) CollectionsKt___CollectionsKt.getOrNull(list, 3);
                if (str9 != null && (floatOrNull = StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(str9)) != null) {
                    fFloatValue = floatOrNull.floatValue();
                } else {
                    fFloatValue = 0.0f;
                }
                try {
                    objCreateFailure2 = Integer.valueOf(Color.argb((int) (255 * fFloatValue), iIntValue, iIntValue2, iIntValue3));
                    Result.m1866constructorimpl(objCreateFailure2);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.sh.con.ui.v.vie30", "safpacol", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure2 = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure2);
                }
                if (Result.m1872isFailureimpl(objCreateFailure2)) {
                    objCreateFailure2 = null;
                }
                num = (Integer) objCreateFailure2;
            } else if (str != null && StringsKt__StringsJVMKt.startsWith$default(str, "#", false, 2, null)) {
                try {
                    objCreateFailure = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str));
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.a.sh.con.ui.v.vie30", "safpacol", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th2);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (Result.m1872isFailureimpl(objCreateFailure)) {
                    objCreateFailure = null;
                }
                num = (Integer) objCreateFailure;
            } else {
                textView.setTextSize(i);
            }
            if (num != null) {
                textView.setTextColor(num.intValue());
            }
            textView.setTextSize(i);
        }
        Object obj4 = null;
        TextView textView2 = (TextView) LIZIZ(R.id.fo__res_0x7f0a2919);
        if (map != null) {
            obj = map.get("day_suffix");
        }
        if (!(obj instanceof String) || (str2 = (String) obj) == null) {
            str2 = "天";
        }
        textView2.setText(str2);
        TextView textView3 = (TextView) LIZIZ(R.id.kvn);
        if (map != null) {
            obj2 = map.get("hours_suffix");
        } else {
            obj2 = null;
        }
        if (obj2 instanceof String) {
            str3 = (String) obj2;
        } else {
            str3 = null;
        }
        String str10 = Constants.COLON_SEPARATOR;
        if (str3 == null) {
            str3 = Constants.COLON_SEPARATOR;
        }
        textView3.setText(str3);
        TextView textView4 = (TextView) LIZIZ(R.id.rcp);
        if (map != null) {
            obj3 = map.get("minutes_suffix");
        } else {
            obj3 = null;
        }
        if ((obj3 instanceof String) && (str5 = (String) obj3) != null) {
            str10 = str5;
        }
        textView4.setText(str10);
        TextView textView5 = (TextView) LIZIZ(R.id.xk3);
        if (map != null) {
            obj4 = map.get("seconds_suffix");
        }
        if (!(obj4 instanceof String) || (str4 = (String) obj4) == null) {
            str4 = "";
        }
        textView5.setText(str4);
        if (j2 != 1 && j / 86400000 != 0) {
            ((TextView) LIZIZ(R.id.fpi)).setText(String.valueOf((int) ((j * 1.0d) / 86400000)));
            ((TextView) LIZIZ(R.id.kvo)).setText(StringsKt__StringsKt.padStart(String.valueOf((j % 86400000) / 3600000), 2, '0'));
            ((TextView) LIZIZ(R.id.rcq)).setText(StringsKt__StringsKt.padStart(String.valueOf((j % 3600000) / 60000), 2, '0'));
            ((TextView) LIZIZ(R.id.xk__res_0x7f0a9a36)).setText(StringsKt__StringsKt.padStart(String.valueOf((j % 60000) / 1000), 2, '0'));
            LIZIZ(R.id.fpi).setVisibility(0);
            LIZIZ(R.id.fo__res_0x7f0a2919).setVisibility(0);
            LIZIZ(R.id.kvo).setVisibility(0);
            LIZIZ(R.id.kvn).setVisibility(0);
            LIZIZ(R.id.rcp).setVisibility(0);
            LIZIZ(R.id.rcq).setVisibility(0);
            LIZIZ(R.id.xk3).setVisibility(0);
            LIZIZ(R.id.xk__res_0x7f0a9a36).setVisibility(0);
            return;
        }
        LIZIZ(R.id.fo__res_0x7f0a2919).setVisibility(8);
        LIZIZ(R.id.fpi).setVisibility(8);
        TextView textView6 = (TextView) LIZIZ(R.id.kvo);
        textView6.setText(StringsKt__StringsKt.padStart(String.valueOf(j / 3600000), 2, '0'));
        textView6.setVisibility(0);
        TextView textView7 = (TextView) LIZIZ(R.id.rcq);
        textView7.setText(StringsKt__StringsKt.padStart(String.valueOf((j % 3600000) / 60000), 2, '0'));
        textView7.setVisibility(0);
        TextView textView8 = (TextView) LIZIZ(R.id.xk__res_0x7f0a9a36);
        textView8.setText(StringsKt__StringsKt.padStart(String.valueOf((j % 60000) / 1000), 2, '0'));
        textView8.setVisibility(0);
        LIZIZ(R.id.kvo).setVisibility(0);
        LIZIZ(R.id.kvn).setVisibility(0);
        LIZIZ(R.id.rcp).setVisibility(0);
        LIZIZ(R.id.rcq).setVisibility(0);
        LIZIZ(R.id.xk3).setVisibility(0);
        LIZIZ(R.id.xk__res_0x7f0a9a36).setVisibility(0);
    }

    public final void LIZLLL(final int i, long j, final long j2, final String fontColor, final Map<String, ? extends Object> map, final String str) {
        Intrinsics.checkNotNullParameter(fontColor, "fontColor");
        this.f = i;
        this.g = j;
        this.h = j2;
        this.i = fontColor;
        this.j = map;
        this.k = str;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        final long millis = timeUnit.toMillis(j) - System.currentTimeMillis();
        SecKillCountDownTimer secKillCountDownTimer = this.e;
        if (secKillCountDownTimer != null) {
            secKillCountDownTimer.cancel();
        }
        this.e = null;
        SecKillCountDownTimer secKillCountDownTimer2 = new SecKillCountDownTimer(millis, timeUnit.toMillis(1L), new SecKillCountDownTimer.CountDownTimerListener() { // from class: X.0DUX
            @Override // com.bytedance.android.ec.core.utils.SecKillCountDownTimer.CountDownTimerListener
            public final void onStart() {
                C0DUV c0duv = this.a;
                int i2 = i;
                c0duv.LIZJ(millis, fontColor, i2, j2, map);
            }

            @Override // com.bytedance.android.ec.core.utils.SecKillCountDownTimer.CountDownTimerListener
            public final void onFinish() {
                ISlcViewManager slcViewManager;
                this.a.LIZJ(0L, fontColor, i, j2, map);
                String str2 = str;
                if (str2 != null && str2.length() != 0 && (slcViewManager = SlcViewExtensionsKt.getSlcViewManager(this.a)) != null) {
                    String str3 = str;
                    if (str3 == null) {
                        str3 = "";
                    }
                    slcViewManager.getTemplateContext().dispatchAction(new SlcCommonAction(str3, MapsKt__MapsKt.emptyMap()), this.a, slcViewManager.getDataCtx(), null);
                }
            }

            @Override // com.bytedance.android.ec.core.utils.SecKillCountDownTimer.CountDownTimerListener
            public final void onTick(long j3) {
                this.a.LIZJ(j3, fontColor, i, j2, map);
            }
        });
        secKillCountDownTimer2.start();
        this.e = secKillCountDownTimer2;
    }
}
