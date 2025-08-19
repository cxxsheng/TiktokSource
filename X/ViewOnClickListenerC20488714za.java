package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogApiConfigManager;
import com.bytedance.ug.sdk.luckydog.api.task.pendant.CounterPendantState;
import com.bytedance.ug.sdk.luckydog.api.task.pendant.PendantStyle;
import com.bytedance.ug.sdk.luckydog.api.util.ImagePreloadManager;
import com.bytedance.ug.sdk.luckydog.task.newTimer.counter.pendant.LuckyDogCounterPendantViewWrapper;
import com.bytedance.ug.sdk.tools.lifecycle.LifecycleSDK;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.14za, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class ViewOnClickListenerC20488714za extends AbstractC20489414zh implements View.OnClickListener {
    public final TransmitHandler b;
    public CounterPendantState c;
    public final ArrayList<Integer> d;
    public Integer e;
    public Boolean f;
    public Integer g;
    public Integer h;
    public final C20473914xC i;
    public final PendantStyle j;
    public final LuckyDogCounterPendantViewWrapper k;
    public final boolean l;

    /* renamed from: m, reason: collision with root package name */
    public HashMap f4155m;

    public final View LIZIZ(int i) {
        if (this.f4155m == null) {
            this.f4155m = new HashMap();
        }
        View view = (View) this.f4155m.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
        this.f4155m.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // X.AbstractC20489414zh
    public PendantStyle getPendantStyle() {
        return this.j;
    }

    private final int getTimingTextLength() {
        Integer numValueOf;
        C1234470i7W c1234470i7WLIZJ = this.i.LIZJ();
        if (c1234470i7WLIZJ != null) {
            numValueOf = Integer.valueOf(c1234470i7WLIZJ.LIZJ());
        } else {
            numValueOf = null;
        }
        if (numValueOf == null) {
            return 2;
        }
        if (numValueOf.intValue() >= 100) {
            return 3;
        }
        if (numValueOf.intValue() >= 10) {
            return 2;
        }
        return 1;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZJ(this, view);
        } else {
            OperateMonitor.onClick(view, ViewOnClickListenerC20488714za.class.getName());
            LIZJ(this, view);
        }
    }

    @Override // X.AbstractC20489414zh, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.ta.newTimer.counter.pen1.LuckyCounterPendantView", "com_bytedance_ug_sdk_luckydog_task_newTimer_counter_pendant_LuckyCounterPendantView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final GradientDrawable LIZLLL(List<Integer> list) {
        float[] fArr;
        LuckyDogLogger.i("LuckyCounterPendantView", "generateBackground() called");
        GradientDrawable gradientDrawable = new GradientDrawable();
        if (list.size() == 1) {
            gradientDrawable.setColor(list.get(0).intValue());
        } else {
            gradientDrawable.setColors(CollectionsKt___CollectionsKt.toIntArray(list));
        }
        float fDip2Px = UIUtils.dip2Px(getContext(), 20.0f);
        if (this.j == PendantStyle.ALL_RADIUS) {
            fArr = new float[]{fDip2Px, fDip2Px, fDip2Px, fDip2Px, fDip2Px, fDip2Px, fDip2Px, fDip2Px};
        } else if (this.l) {
            fArr = new float[]{0.0f, 0.0f, fDip2Px, fDip2Px, fDip2Px, fDip2Px, 0.0f, 0.0f};
        } else {
            fArr = new float[]{fDip2Px, fDip2Px, 0.0f, 0.0f, 0.0f, 0.0f, fDip2Px, fDip2Px};
        }
        gradientDrawable.setCornerRadii(fArr);
        return gradientDrawable;
    }

    @Override // X.AbstractC20489414zh
    public final void LIZ(final CounterPendantState counterPendantState, final int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("refreshPendantView() called; pendantState = ");
        sb.append(counterPendantState);
        sb.append(", time = ");
        sb.append(i);
        LuckyDogLogger.i("LuckyCounterPendantView", StringBuilderCache.release(sb));
        this.c = counterPendantState;
        this.b.post(new Runnable() { // from class: X.14yt
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Map<Integer, C20484514yu> mapLJIIJJI;
                C20484514yu c20484514yu;
                String strLIZLLL;
                String strLIZ;
                Map<Integer, C20484514yu> mapLJIIJJI2;
                C20484514yu c20484514yu2;
                String strLIZLLL2;
                Map<Integer, C20484514yu> mapLJIIJJI3;
                C20484514yu c20484514yu3;
                Map<Integer, C20484514yu> mapLJIIJJI4;
                C20484514yu c20484514yu4;
                String strLIZLLL3;
                String strLIZLLL4;
                Map<Integer, C20484514yu> mapLJIIJJI5;
                C20484514yu c20484514yu5;
                Map<Integer, C20484514yu> mapLJIIJJI6;
                C20484514yu c20484514yu6;
                String strLIZLLL5;
                String strLIZ2;
                String strLIZLLL6;
                Map<Integer, C20484514yu> mapLJIIJJI7;
                C20484514yu c20484514yu7;
                Map<Integer, C20484514yu> mapLJIIJJI8;
                C20484514yu c20484514yu8;
                int iLIZ = this.a.i.LIZ();
                int iLJIIIZ = this.a.i.LJIIIZ();
                String str = "";
                switch (C20484214yr.LIZ[counterPendantState.ordinal()]) {
                    case 1:
                        this.a.LJI(0, 0, 8);
                        ViewOnClickListenerC20488714za viewOnClickListenerC20488714za = this.a;
                        C20489014zd c20489014zdLJII = viewOnClickListenerC20488714za.i.LJII();
                        if (c20489014zdLJII == null || (mapLJIIJJI8 = c20489014zdLJII.LJIIJJI()) == null || (c20484514yu8 = mapLJIIJJI8.get(Integer.valueOf(CounterPendantState.PENDANT_STATE_GUIDE.getState()))) == null || (strLIZ2 = c20484514yu8.LIZ()) == null) {
                            strLIZ2 = "";
                        }
                        CounterPendantState counterPendantState2 = CounterPendantState.PENDANT_STATE_GUIDE;
                        viewOnClickListenerC20488714za.LJFF(strLIZ2, counterPendantState2);
                        C20489014zd c20489014zdLJII2 = this.a.i.LJII();
                        if (c20489014zdLJII2 == null || (mapLJIIJJI7 = c20489014zdLJII2.LJIIJJI()) == null || (c20484514yu7 = mapLJIIJJI7.get(Integer.valueOf(counterPendantState2.getState()))) == null || (strLIZLLL6 = c20484514yu7.LIZLLL()) == null) {
                            strLIZLLL6 = "";
                        }
                        TextView luckydog_pendant_tv_content = (TextView) this.a.LIZIZ(R.id.p_x_res_0x7f0a6bdc);
                        Intrinsics.checkExpressionValueIsNotNull(luckydog_pendant_tv_content, "luckydog_pendant_tv_content");
                        luckydog_pendant_tv_content.setText(StringsKt__StringsJVMKt.replace$default(strLIZLLL6, "&&", String.valueOf(iLJIIIZ), false, 4, (Object) null));
                        break;
                    case 2:
                        this.a.LJI(8, 0, 8);
                        TextView luckydog_pendant_tv_content2 = (TextView) this.a.LIZIZ(R.id.p_x_res_0x7f0a6bdc);
                        Intrinsics.checkExpressionValueIsNotNull(luckydog_pendant_tv_content2, "luckydog_pendant_tv_content");
                        C20489014zd c20489014zdLJII3 = this.a.i.LJII();
                        if (c20489014zdLJII3 != null && (mapLJIIJJI6 = c20489014zdLJII3.LJIIJJI()) != null && (c20484514yu6 = mapLJIIJJI6.get(Integer.valueOf(CounterPendantState.PENDANT_STATE_NEED_LOGIN.getState()))) != null && (strLIZLLL5 = c20484514yu6.LIZLLL()) != null) {
                            str = strLIZLLL5;
                        }
                        luckydog_pendant_tv_content2.setText(str);
                        break;
                    case 3:
                        this.a.LJI(8, 0, 0);
                        ViewOnClickListenerC20488714za viewOnClickListenerC20488714za2 = this.a;
                        CounterPendantState counterPendantState3 = CounterPendantState.PENDANT_STATE_COUNTING_UNFOLD;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(iLIZ);
                        sb2.append('/');
                        sb2.append(iLJIIIZ);
                        viewOnClickListenerC20488714za2.LJII(counterPendantState3, false, -1, StringBuilderCache.release(sb2));
                        break;
                    case 4:
                        this.a.LJI(8, 0, 0);
                        this.a.LJII(CounterPendantState.PENDANT_STATE_TIMING_UNFOLD, true, i, "");
                        break;
                    case 5:
                        this.a.LJI(8, 8, 0);
                        C20489014zd c20489014zdLJII4 = this.a.i.LJII();
                        if (c20489014zdLJII4 != null && (mapLJIIJJI5 = c20489014zdLJII4.LJIIJJI()) != null && (c20484514yu5 = mapLJIIJJI5.get(Integer.valueOf(CounterPendantState.PENDANT_STATE_COUNTING_FOLD.getState()))) != null) {
                            strLIZLLL4 = c20484514yu5.LIZLLL();
                        } else {
                            strLIZLLL4 = null;
                        }
                        TextView luckydog_pendant_folded_content = (TextView) this.a.LIZIZ(R.id.p_u_res_0x7f0a6bd9);
                        Intrinsics.checkExpressionValueIsNotNull(luckydog_pendant_folded_content, "luckydog_pendant_folded_content");
                        if (strLIZLLL4 != null) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append(iLIZ);
                            sb3.append('/');
                            sb3.append(iLJIIIZ);
                            String strReplace$default = StringsKt__StringsJVMKt.replace$default(strLIZLLL4, "&&", StringBuilderCache.release(sb3), false, 4, (Object) null);
                            if (strReplace$default != null) {
                                str = strReplace$default;
                            }
                        }
                        luckydog_pendant_folded_content.setText(str);
                        break;
                    case 6:
                        this.a.LJI(8, 8, 0);
                        C20489014zd c20489014zdLJII5 = this.a.i.LJII();
                        if (c20489014zdLJII5 != null && (mapLJIIJJI4 = c20489014zdLJII5.LJIIJJI()) != null && (c20484514yu4 = mapLJIIJJI4.get(Integer.valueOf(CounterPendantState.PENDANT_STATE_TIMING_FOLD.getState()))) != null && (strLIZLLL3 = c20484514yu4.LIZLLL()) != null) {
                            str = strLIZLLL3;
                        }
                        TextView luckydog_pendant_folded_content2 = (TextView) this.a.LIZIZ(R.id.p_u_res_0x7f0a6bd9);
                        Intrinsics.checkExpressionValueIsNotNull(luckydog_pendant_folded_content2, "luckydog_pendant_folded_content");
                        luckydog_pendant_folded_content2.setText(this.a.LJ(i, str));
                        break;
                    case 7:
                        this.a.LJI(0, 0, 8);
                        ViewOnClickListenerC20488714za viewOnClickListenerC20488714za3 = this.a;
                        C20489014zd c20489014zdLJII6 = viewOnClickListenerC20488714za3.i.LJII();
                        if (c20489014zdLJII6 == null || (mapLJIIJJI3 = c20489014zdLJII6.LJIIJJI()) == null || (c20484514yu3 = mapLJIIJJI3.get(Integer.valueOf(CounterPendantState.PENDANT_STATE_FINISH_UNFOLD.getState()))) == null || (strLIZ = c20484514yu3.LIZ()) == null) {
                            strLIZ = "";
                        }
                        CounterPendantState counterPendantState4 = CounterPendantState.PENDANT_STATE_FINISH_UNFOLD;
                        viewOnClickListenerC20488714za3.LJFF(strLIZ, counterPendantState4);
                        TextView luckydog_pendant_tv_content3 = (TextView) this.a.LIZIZ(R.id.p_x_res_0x7f0a6bdc);
                        Intrinsics.checkExpressionValueIsNotNull(luckydog_pendant_tv_content3, "luckydog_pendant_tv_content");
                        C20489014zd c20489014zdLJII7 = this.a.i.LJII();
                        if (c20489014zdLJII7 != null && (mapLJIIJJI2 = c20489014zdLJII7.LJIIJJI()) != null && (c20484514yu2 = mapLJIIJJI2.get(Integer.valueOf(counterPendantState4.getState()))) != null && (strLIZLLL2 = c20484514yu2.LIZLLL()) != null) {
                            str = strLIZLLL2;
                        }
                        luckydog_pendant_tv_content3.setText(str);
                        break;
                    case 8:
                        this.a.LJI(8, 8, 0);
                        TextView luckydog_pendant_folded_content3 = (TextView) this.a.LIZIZ(R.id.p_u_res_0x7f0a6bd9);
                        Intrinsics.checkExpressionValueIsNotNull(luckydog_pendant_folded_content3, "luckydog_pendant_folded_content");
                        C20489014zd c20489014zdLJII8 = this.a.i.LJII();
                        if (c20489014zdLJII8 != null && (mapLJIIJJI = c20489014zdLJII8.LJIIJJI()) != null && (c20484514yu = mapLJIIJJI.get(Integer.valueOf(CounterPendantState.PENDANT_STATE_FINISH_FOLD.getState()))) != null && (strLIZLLL = c20484514yu.LIZLLL()) != null) {
                            str = strLIZLLL;
                        }
                        luckydog_pendant_folded_content3.setText(str);
                        break;
                }
            }
        });
    }

    public final void LJFF(String str, final CounterPendantState counterPendantState) {
        if (str.length() > 0) {
            ImagePreloadManager.getInstance().fetchImage(str, true, new ImagePreloadManager.Callback() { // from class: X.14zj
                @Override // com.bytedance.ug.sdk.luckydog.api.util.ImagePreloadManager.Callback
                public final void onError() {
                    ImageView luckydog_pendant_iv_icon = (ImageView) this.LIZ.LIZIZ(R.id.p_v_res_0x7f0a6bda);
                    Intrinsics.checkExpressionValueIsNotNull(luckydog_pendant_iv_icon, "luckydog_pendant_iv_icon");
                    luckydog_pendant_iv_icon.setVisibility(8);
                }

                @Override // com.bytedance.ug.sdk.luckydog.api.util.ImagePreloadManager.Callback
                public final void onSuccess(String str2) {
                    if (this.LIZ.c != counterPendantState) {
                        return;
                    }
                    Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(str2);
                    ImageView luckydog_pendant_iv_icon = (ImageView) this.LIZ.LIZIZ(R.id.p_v_res_0x7f0a6bda);
                    Intrinsics.checkExpressionValueIsNotNull(luckydog_pendant_iv_icon, "luckydog_pendant_iv_icon");
                    luckydog_pendant_iv_icon.setVisibility(0);
                    ((ImageView) this.LIZ.LIZIZ(R.id.p_v_res_0x7f0a6bda)).setImageBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile);
                }
            });
            return;
        }
        ImageView luckydog_pendant_iv_icon = (ImageView) LIZIZ(R.id.p_v_res_0x7f0a6bda);
        Intrinsics.checkExpressionValueIsNotNull(luckydog_pendant_iv_icon, "luckydog_pendant_iv_icon");
        luckydog_pendant_iv_icon.setVisibility(8);
    }

    public final String LJ(int i, String str) {
        String str2;
        int timingTextLength = getTimingTextLength();
        if (timingTextLength == 3) {
            str2 = String.format("%03d", Arrays.copyOf(new Object[]{Integer.valueOf(i)}, 1));
            Intrinsics.checkExpressionValueIsNotNull(str2, "java.lang.String.format(format, *args)");
        } else if (timingTextLength == 2) {
            str2 = String.format("%02d", Arrays.copyOf(new Object[]{Integer.valueOf(i)}, 1));
            Intrinsics.checkExpressionValueIsNotNull(str2, "java.lang.String.format(format, *args)");
        } else {
            str2 = String.format("%d", Arrays.copyOf(new Object[]{Integer.valueOf(i)}, 1));
            Intrinsics.checkExpressionValueIsNotNull(str2, "java.lang.String.format(format, *args)");
        }
        return StringsKt__StringsJVMKt.replace$default(str, "&&", str2, false, 4, (Object) null);
    }

    public static void LIZJ(ViewOnClickListenerC20488714za viewOnClickListenerC20488714za, View view) {
        String strLIZJ;
        C20489014zd c20489014zdLJII;
        Map<Integer, C20484514yu> mapLJIIJJI;
        C20484514yu c20484514yu;
        String strLIZJ2;
        C20489014zd c20489014zdLJII2;
        Map<Integer, C20484514yu> mapLJIIJJI2;
        C20484514yu c20484514yu2;
        String strLIZJ3;
        C20489014zd c20489014zdLJII3;
        Map<Integer, C20484514yu> mapLJIIJJI3;
        C20484514yu c20484514yu3;
        String strLIZJ4;
        C20489014zd c20489014zdLJII4;
        Map<Integer, C20484514yu> mapLJIIJJI4;
        C20484514yu c20484514yu4;
        LuckyDogCounterPendantViewWrapper luckyDogCounterPendantViewWrapper = viewOnClickListenerC20488714za.k;
        CounterPendantState counterPendantState = viewOnClickListenerC20488714za.c;
        luckyDogCounterPendantViewWrapper.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("doClick() called; pendantState: ");
        sb.append(counterPendantState);
        LuckyDogLogger.i("LuckyDogPendantViewWrapper", StringBuilderCache.release(sb));
        int i = C20484114yq.LJFF[counterPendantState.ordinal()];
        String simpleName = null;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    String str = "";
                    if (i != 4) {
                        if (i != 5) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("忽略不消费点击事件的状态：");
                            sb2.append(counterPendantState);
                            LuckyDogLogger.i("LuckyDogPendantViewWrapper", StringBuilderCache.release(sb2));
                        } else {
                            C20473914xC c20473914xC = luckyDogCounterPendantViewWrapper.a;
                            if (c20473914xC == null || (c20489014zdLJII4 = c20473914xC.LJII()) == null || (mapLJIIJJI4 = c20489014zdLJII4.LJIIJJI()) == null || (c20484514yu4 = mapLJIIJJI4.get(Integer.valueOf(CounterPendantState.PENDANT_STATE_FINISH_FOLD.getState()))) == null || (strLIZJ3 = c20484514yu4.LIZJ()) == null) {
                                strLIZJ3 = "";
                            }
                            if (TextUtils.isEmpty(strLIZJ3)) {
                                C20473914xC c20473914xC2 = luckyDogCounterPendantViewWrapper.a;
                                if (c20473914xC2 != null && (c20489014zdLJII3 = c20473914xC2.LJII()) != null && (mapLJIIJJI3 = c20489014zdLJII3.LJIIJJI()) != null && (c20484514yu3 = mapLJIIJJI3.get(Integer.valueOf(CounterPendantState.PENDANT_STATE_FINISH_UNFOLD.getState()))) != null && (strLIZJ4 = c20484514yu3.LIZJ()) != null) {
                                    str = strLIZJ4;
                                }
                                strLIZJ3 = str;
                            }
                            luckyDogCounterPendantViewWrapper.LJFF(strLIZJ3);
                        }
                    } else {
                        C20473914xC c20473914xC3 = luckyDogCounterPendantViewWrapper.a;
                        if (c20473914xC3 == null || (c20489014zdLJII2 = c20473914xC3.LJII()) == null || (mapLJIIJJI2 = c20489014zdLJII2.LJIIJJI()) == null || (c20484514yu2 = mapLJIIJJI2.get(Integer.valueOf(CounterPendantState.PENDANT_STATE_FINISH_UNFOLD.getState()))) == null || (strLIZJ = c20484514yu2.LIZJ()) == null) {
                            strLIZJ = "";
                        }
                        if (TextUtils.isEmpty(strLIZJ)) {
                            C20473914xC c20473914xC4 = luckyDogCounterPendantViewWrapper.a;
                            if (c20473914xC4 != null && (c20489014zdLJII = c20473914xC4.LJII()) != null && (mapLJIIJJI = c20489014zdLJII.LJIIJJI()) != null && (c20484514yu = mapLJIIJJI.get(Integer.valueOf(CounterPendantState.PENDANT_STATE_FINISH_FOLD.getState()))) != null && (strLIZJ2 = c20484514yu.LIZJ()) != null) {
                                str = strLIZJ2;
                            }
                            strLIZJ = str;
                        }
                        luckyDogCounterPendantViewWrapper.LJFF(strLIZJ);
                    }
                } else {
                    luckyDogCounterPendantViewWrapper.LJIIJJI(CounterPendantState.PENDANT_STATE_COUNTING_UNFOLD);
                }
            } else {
                luckyDogCounterPendantViewWrapper.LJIIJJI(CounterPendantState.PENDANT_STATE_TIMING_UNFOLD);
            }
        } else {
            LuckyDogApiConfigManager.INSTANCE.login(LifecycleSDK.getTopActivity(), "lucky", "lucky_new_counter_timer", null);
            luckyDogCounterPendantViewWrapper.LJIILIIL("login", true);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb3 = new StringBuilder();
                sb3.append(System.currentTimeMillis());
                sb3.append(",2,");
                sb3.append(viewOnClickListenerC20488714za.toString());
                sb3.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb3.append(simpleName);
                sb3.append(',');
                sb3.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb3.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.ta.newTimer.counter.pen1.LuckyCounterPendantView", "com_bytedance_ug_sdk_luckydog_task_newTimer_counter_pendant_LuckyCounterPendantView_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final void LJI(int i, int i2, int i3) {
        ImageView luckydog_pendant_iv_icon = (ImageView) LIZIZ(R.id.p_v_res_0x7f0a6bda);
        Intrinsics.checkExpressionValueIsNotNull(luckydog_pendant_iv_icon, "luckydog_pendant_iv_icon");
        luckydog_pendant_iv_icon.setVisibility(i);
        View luckydog_pendant_unfolded_content = LIZIZ(R.id.p_y_res_0x7f0a6bdd);
        Intrinsics.checkExpressionValueIsNotNull(luckydog_pendant_unfolded_content, "luckydog_pendant_unfolded_content");
        luckydog_pendant_unfolded_content.setVisibility(i2);
        View luckydog_pendant_folded_content = LIZIZ(R.id.p_u_res_0x7f0a6bd9);
        Intrinsics.checkExpressionValueIsNotNull(luckydog_pendant_folded_content, "luckydog_pendant_folded_content");
        luckydog_pendant_folded_content.setVisibility(i3);
    }

    public final void LJII(CounterPendantState counterPendantState, boolean z, int i, String str) {
        String strLIZLLL;
        boolean z2;
        Map<Integer, C20484514yu> mapLJIIJJI;
        C20484514yu c20484514yu;
        C20489014zd c20489014zdLJII = this.i.LJII();
        if (c20489014zdLJII == null || (mapLJIIJJI = c20489014zdLJII.LJIIJJI()) == null || (c20484514yu = mapLJIIJJI.get(Integer.valueOf(counterPendantState.getState()))) == null || (strLIZLLL = c20484514yu.LIZLLL()) == null) {
            strLIZLLL = "";
        }
        if (strLIZLLL.length() > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) strLIZLLL, "&&", 0, false, 6, (Object) null);
            if (iIndexOf$default >= 0 && iIndexOf$default < strLIZLLL.length()) {
                String strSubstring = strLIZLLL.substring(0, iIndexOf$default);
                Intrinsics.checkExpressionValueIsNotNull(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                TextView luckydog_pendant_tv_content = (TextView) LIZIZ(R.id.p_x_res_0x7f0a6bdc);
                Intrinsics.checkExpressionValueIsNotNull(luckydog_pendant_tv_content, "luckydog_pendant_tv_content");
                luckydog_pendant_tv_content.setText(strSubstring);
                String strSubstring2 = strLIZLLL.substring(iIndexOf$default, strLIZLLL.length());
                Intrinsics.checkExpressionValueIsNotNull(strSubstring2, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                if (z) {
                    TextView luckydog_pendant_folded_content = (TextView) LIZIZ(R.id.p_u_res_0x7f0a6bd9);
                    Intrinsics.checkExpressionValueIsNotNull(luckydog_pendant_folded_content, "luckydog_pendant_folded_content");
                    luckydog_pendant_folded_content.setText(LJ(i, strSubstring2));
                    return;
                } else {
                    TextView luckydog_pendant_folded_content2 = (TextView) LIZIZ(R.id.p_u_res_0x7f0a6bd9);
                    Intrinsics.checkExpressionValueIsNotNull(luckydog_pendant_folded_content2, "luckydog_pendant_folded_content");
                    luckydog_pendant_folded_content2.setText(StringsKt__StringsJVMKt.replace$default(strSubstring2, "&&", str, false, 4, (Object) null));
                    return;
                }
            }
            View luckydog_pendant_folded_content3 = LIZIZ(R.id.p_u_res_0x7f0a6bd9);
            Intrinsics.checkExpressionValueIsNotNull(luckydog_pendant_folded_content3, "luckydog_pendant_folded_content");
            luckydog_pendant_folded_content3.setVisibility(8);
            TextView luckydog_pendant_tv_content2 = (TextView) LIZIZ(R.id.p_x_res_0x7f0a6bdc);
            Intrinsics.checkExpressionValueIsNotNull(luckydog_pendant_tv_content2, "luckydog_pendant_tv_content");
            luckydog_pendant_tv_content2.setText(strLIZLLL);
            return;
        }
        View luckydog_pendant_folded_content4 = LIZIZ(R.id.p_u_res_0x7f0a6bd9);
        Intrinsics.checkExpressionValueIsNotNull(luckydog_pendant_folded_content4, "luckydog_pendant_folded_content");
        luckydog_pendant_folded_content4.setVisibility(8);
        TextView luckydog_pendant_tv_content3 = (TextView) LIZIZ(R.id.p_x_res_0x7f0a6bdc);
        Intrinsics.checkExpressionValueIsNotNull(luckydog_pendant_tv_content3, "luckydog_pendant_tv_content");
        luckydog_pendant_tv_content3.setText(strLIZLLL);
    }

    public ViewOnClickListenerC20488714za(Context context, C20473914xC c20473914xC, PendantStyle pendantStyle, LuckyDogCounterPendantViewWrapper luckyDogCounterPendantViewWrapper, boolean z) throws Throwable {
        Object objCreateFailure;
        Object objCreateFailure2;
        Boolean boolValueOf;
        Object objCreateFailure3;
        int iLIZIZ;
        Integer num;
        float fIntValue;
        String strLIZ;
        String strLIZ2;
        String strLJIILIIL;
        String string;
        String strLJIILIIL2;
        List<String> listLJIIL;
        super(context);
        this.i = c20473914xC;
        this.j = pendantStyle;
        this.k = luckyDogCounterPendantViewWrapper;
        this.l = z;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "LuckyCounterPendantView_<init>_mHandler");
        this.b = transmitHandler;
        this.c = CounterPendantState.UNKNOW;
        this.d = new ArrayList<>();
        this.f = Boolean.FALSE;
        LuckyDogLogger.i("LuckyCounterPendantView", "initData() called;");
        String string2 = null;
        try {
            C20489014zd c20489014zdLJII = c20473914xC.LJII();
            if (c20489014zdLJII != null && (listLJIIL = c20489014zdLJII.LJIIL()) != null) {
                for (String str : listLJIIL) {
                    if (!TextUtils.isEmpty(str)) {
                        ArrayList<Integer> arrayList = this.d;
                        if (str != null) {
                            arrayList.add(Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(StringsKt__StringsKt.trim((CharSequence) str).toString())));
                        } else {
                            throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
                        }
                    }
                }
                objCreateFailure = Unit.INSTANCE;
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.ta.newTimer.counter.pen1.LuckyCounterPendantView", "ind", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            String message = thM1869exceptionOrNullimpl.getMessage();
            LuckyDogLogger.i("LuckyCounterPendantView", message == null ? "" : message);
        }
        try {
            C20489014zd c20489014zdLJII2 = this.i.LJII();
            if (c20489014zdLJII2 != null) {
                strLJIILIIL = c20489014zdLJII2.LJIILIIL();
            } else {
                strLJIILIIL = null;
            }
            if (!TextUtils.isEmpty(strLJIILIIL)) {
                C20489014zd c20489014zdLJII3 = this.i.LJII();
                if (c20489014zdLJII3 != null && (strLJIILIIL2 = c20489014zdLJII3.LJIILIIL()) != null) {
                    string = StringsKt__StringsKt.trim((CharSequence) strLJIILIIL2).toString();
                } else {
                    string = null;
                }
                this.e = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(string));
            }
            objCreateFailure2 = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure2);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.ug.sd.luc.ta.newTimer.counter.pen1.LuckyCounterPendantView", "ind", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure2 = ResultKt.createFailure(th2);
            Result.m1866constructorimpl(objCreateFailure2);
        }
        Throwable thM1869exceptionOrNullimpl2 = Result.m1869exceptionOrNullimpl(objCreateFailure2);
        if (thM1869exceptionOrNullimpl2 != null) {
            String message2 = thM1869exceptionOrNullimpl2.getMessage();
            LuckyDogLogger.i("LuckyCounterPendantView", message2 == null ? "" : message2);
        }
        C20489014zd c20489014zdLJII4 = this.i.LJII();
        if (c20489014zdLJII4 != null) {
            boolValueOf = Boolean.valueOf(c20489014zdLJII4.LJI());
        } else {
            boolValueOf = null;
        }
        this.f = boolValueOf;
        try {
            C20489014zd c20489014zdLJII5 = this.i.LJII();
            if (c20489014zdLJII5 != null) {
                strLIZ = c20489014zdLJII5.LIZ();
            } else {
                strLIZ = null;
            }
            if (!TextUtils.isEmpty(strLIZ)) {
                C20489014zd c20489014zdLJII6 = this.i.LJII();
                if (c20489014zdLJII6 != null && (strLIZ2 = c20489014zdLJII6.LIZ()) != null) {
                    string2 = StringsKt__StringsKt.trim((CharSequence) strLIZ2).toString();
                }
                this.g = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(string2));
            }
            objCreateFailure3 = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure3);
        } catch (Throwable th3) {
            CatcherTrace.reportThrowable(th3, "c.b.ug.sd.luc.ta.newTimer.counter.pen1.LuckyCounterPendantView", "ind", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure3 = ResultKt.createFailure(th3);
            Result.m1866constructorimpl(objCreateFailure3);
        }
        Throwable thM1869exceptionOrNullimpl3 = Result.m1869exceptionOrNullimpl(objCreateFailure3);
        if (thM1869exceptionOrNullimpl3 != null) {
            String message3 = thM1869exceptionOrNullimpl3.getMessage();
            LuckyDogLogger.i("LuckyCounterPendantView", message3 != null ? message3 : "");
        }
        C20489014zd c20489014zdLJII7 = this.i.LJII();
        if (c20489014zdLJII7 != null) {
            iLIZIZ = (int) c20489014zdLJII7.LIZIZ();
        } else {
            iLIZIZ = 0;
        }
        this.h = Integer.valueOf(iLIZIZ);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d235f, this, true);
        LuckyDogLogger.i("LuckyCounterPendantView", "setBackGround() called");
        if (!this.d.isEmpty()) {
            if (!Intrinsics.areEqual(this.f, Boolean.FALSE) && this.g != null && (num = this.h) != null && num.intValue() > 0) {
                Integer num2 = this.g;
                if (num2 != null) {
                    int iIntValue = num2.intValue();
                    LuckyDogLogger.i("LuckyCounterPendantView", "setBackGround() 同时绘制边框和背景颜色");
                    LayerDrawable layerDrawable = new LayerDrawable(new GradientDrawable[]{LIZLLL(CollectionsKt__CollectionsKt.arrayListOf(Integer.valueOf(iIntValue))), LIZLLL(this.d)});
                    Context context2 = getContext();
                    Integer num3 = this.h;
                    if (num3 != null) {
                        fIntValue = num3.intValue();
                    } else {
                        fIntValue = 0.0f;
                    }
                    int iDip2Px = (int) UIUtils.dip2Px(context2, fIntValue);
                    if (iDip2Px > 0) {
                        if (this.j == PendantStyle.ALL_RADIUS) {
                            layerDrawable.setLayerInset(1, iDip2Px, iDip2Px, iDip2Px, iDip2Px);
                        } else if (this.l) {
                            layerDrawable.setLayerInset(1, 0, iDip2Px, iDip2Px, iDip2Px);
                        } else {
                            layerDrawable = layerDrawable;
                            layerDrawable.setLayerInset(1, iDip2Px, iDip2Px, 0, iDip2Px);
                        }
                    }
                    View luckydog_pendant_main_ll = LIZIZ(R.id.p_w_res_0x7f0a6bdb);
                    Intrinsics.checkExpressionValueIsNotNull(luckydog_pendant_main_ll, "luckydog_pendant_main_ll");
                    luckydog_pendant_main_ll.setBackground(layerDrawable);
                }
            } else {
                LuckyDogLogger.i("LuckyCounterPendantView", "setBackGround() 没有边框，直接生成背景");
                View luckydog_pendant_main_ll2 = LIZIZ(R.id.p_w_res_0x7f0a6bdb);
                Intrinsics.checkExpressionValueIsNotNull(luckydog_pendant_main_ll2, "luckydog_pendant_main_ll");
                luckydog_pendant_main_ll2.setBackground(LIZLLL(this.d));
            }
        }
        Integer num4 = this.e;
        if (num4 != null) {
            int iIntValue2 = num4.intValue();
            ((TextView) LIZIZ(R.id.p_x_res_0x7f0a6bdc)).setTextColor(iIntValue2);
            ((TextView) LIZIZ(R.id.p_u_res_0x7f0a6bd9)).setTextColor(iIntValue2);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, this);
    }
}
