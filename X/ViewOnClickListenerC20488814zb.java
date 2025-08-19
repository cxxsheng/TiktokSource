package X;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.net.Uri;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.LuckyDogSDK;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogAppLog;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogApiConfigManager;
import com.bytedance.ug.sdk.luckydog.api.task.pendant.AbsLuckyDogPendantView;
import com.bytedance.ug.sdk.luckydog.api.task.pendant.PendantState;
import com.bytedance.ug.sdk.luckydog.api.task.pendant.PendantStyle;
import com.bytedance.ug.sdk.luckydog.api.util.SharePrefHelper;
import com.bytedance.ug.sdk.tools.lifecycle.LifecycleSDK;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.14zb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class ViewOnClickListenerC20488814zb extends AbsLuckyDogPendantView implements View.OnClickListener {
    public final TransmitHandler c;
    public PendantState d;
    public final ArrayList<Integer> e;
    public Integer f;
    public int g;
    public Boolean h;
    public Integer i;
    public Integer j;
    public boolean k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public String f4156m;
    public final RunnableC20490014zn n;
    public final Context o;
    public final C20473814xB p;
    public final PendantStyle q;
    public boolean r;
    public final boolean s;

    /* renamed from: t, reason: collision with root package name */
    public final InterfaceC20488614zZ f4157t;
    public HashMap u;

    @Override // com.bytedance.ug.sdk.luckydog.api.task.pendant.AbsLuckyDogPendantView
    public final void _$_clearFindViewByIdCache() {
        HashMap map = this.u;
        if (map != null) {
            map.clear();
        }
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.task.pendant.AbsLuckyDogPendantView
    public final View _$_findCachedViewById(int i) {
        if (this.u == null) {
            this.u = new HashMap();
        }
        View view = (View) this.u.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
        this.u.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final Context getCtx() {
        return this.o;
    }

    public final Context getPluginResourceContext() {
        return getContext();
    }

    public final boolean LIZJ() {
        LuckyDogApiConfigManager.INSTANCE.getClass();
        int i = LuckyDogApiConfigManager.LJIJJ;
        if (i != 2329 && i != 8663) {
            return false;
        }
        return true;
    }

    public final void LIZLLL() {
        QmiHandler.removeCallbacks2(this.c, this.n);
        this.c.postDelayed(this.n, this.g * 1000);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, ViewOnClickListenerC20488814zb.class.getName());
            LIZ(this, view);
        }
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.task.pendant.AbsLuckyDogPendantView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.ta.newTimer.pen1.LuckyPendantView", "com_bytedance_ug_sdk_luckydog_task_newTimer_pendant_LuckyPendantView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final GradientDrawable LIZIZ(List<Integer> list) {
        float[] fArr;
        LuckyDogLogger.i("LuckyPendantView", "generateBackground() called");
        GradientDrawable gradientDrawable = new GradientDrawable();
        if (list.size() == 1) {
            gradientDrawable.setColor(list.get(0).intValue());
        } else {
            gradientDrawable.setColors(CollectionsKt___CollectionsKt.toIntArray(list));
        }
        float fDip2Px = UIUtils.dip2Px(getContext(), 20.0f);
        if (this.q == PendantStyle.ALL_RADIUS) {
            fArr = new float[]{fDip2Px, fDip2Px, fDip2Px, fDip2Px, fDip2Px, fDip2Px, fDip2Px, fDip2Px};
        } else if (this.s) {
            fArr = new float[]{0.0f, 0.0f, fDip2Px, fDip2Px, fDip2Px, fDip2Px, 0.0f, 0.0f};
        } else {
            fArr = new float[]{fDip2Px, fDip2Px, 0.0f, 0.0f, 0.0f, 0.0f, fDip2Px, fDip2Px};
        }
        gradientDrawable.setCornerRadii(fArr);
        return gradientDrawable;
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.task.pendant.AbsLuckyDogPendantView
    public final void refreshPendantView(final PendantState pendantState, final int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("refreshPendantView() called; pendantState = ");
        sb.append(pendantState);
        sb.append(", time = ");
        sb.append(i);
        LuckyDogLogger.i("LuckyPendantView", StringBuilderCache.release(sb));
        if (this.d == PendantState.NEED_LOGIN && pendantState == PendantState.COUNT_DOWN) {
            LuckyDogLogger.i("LuckyPendantView", "refreshPendantView() 从登录切到倒计时态，将挂件展开");
            this.r = false;
            LIZLLL();
        }
        this.d = pendantState;
        if (pendantState == PendantState.FINISHED && this.k) {
            LuckyDogLogger.i("LuckyPendantView", "refreshPendantView() 首次完成态，展开挂件一次");
            this.r = false;
            LIZLLL();
            this.k = false;
        }
        this.c.post(new Runnable() { // from class: X.14zc
            public CallbackRunnable _d_p;

            /* JADX WARN: Removed duplicated region for block: B:110:0x0253  */
            /* JADX WARN: Removed duplicated region for block: B:154:0x0380  */
            /* JADX WARN: Removed duplicated region for block: B:163:0x03a1  */
            /* JADX WARN: Removed duplicated region for block: B:198:0x0442  */
            /* JADX WARN: Removed duplicated region for block: B:207:0x0463  */
            /* JADX WARN: Removed duplicated region for block: B:46:0x00eb  */
            /* JADX WARN: Removed duplicated region for block: B:55:0x010c  */
            /* JADX WARN: Removed duplicated region for block: B:88:0x01e0  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() {
                /*
                    Method dump skipped, instructions count: 1128
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.RunnableC20488914zc.run():void");
            }
        });
    }

    public static void LIZ(ViewOnClickListenerC20488814zb viewOnClickListenerC20488814zb, View view) throws JSONException {
        String simpleName;
        int i;
        String string;
        Map<String, C20484614yv> mapLJIIJJI;
        C20484614yv c20484614yv;
        Map<String, C20484614yv> mapLJIIJJI2;
        C20484614yv c20484614yv2;
        int i2 = C20489714zk.LIZ[viewOnClickListenerC20488814zb.d.ordinal()];
        int i3 = 1;
        if (i2 != 1) {
            i = 0;
            if (i2 != 2) {
                if (i2 == 3) {
                    LuckyDogLogger.i("LuckyPendantView", "doClick() finished跳转");
                    if (viewOnClickListenerC20488814zb.r) {
                        i = 4;
                    } else {
                        i = 3;
                    }
                    C20489114ze c20489114zeLIZLLL = viewOnClickListenerC20488814zb.p.LIZLLL();
                    if (c20489114zeLIZLLL != null && (mapLJIIJJI2 = c20489114zeLIZLLL.LJIIJJI()) != null && (c20484614yv2 = mapLJIIJJI2.get("3")) != null) {
                        string = c20484614yv2.LIZIZ();
                    } else {
                        string = null;
                    }
                    if (TextUtils.isEmpty(string)) {
                        C20489114ze c20489114zeLIZLLL2 = viewOnClickListenerC20488814zb.p.LIZLLL();
                        if (c20489114zeLIZLLL2 != null && (mapLJIIJJI = c20489114zeLIZLLL2.LJIIJJI()) != null && (c20484614yv = mapLJIIJJI.get("4")) != null) {
                            string = c20484614yv.LIZIZ();
                        } else {
                            string = null;
                        }
                    }
                    TransmitHandler transmitHandler = C20465214vn.LIZ;
                    String pref = SharePrefHelper.getInstance("luckydog_task_union.prefs").getPref("key_flow_data", "");
                    if (!TextUtils.isEmpty(pref)) {
                        try {
                            JSONObject jSONObject = new JSONObject(pref);
                            Uri.Builder builderBuildUpon = Uri.parse(string).buildUpon();
                            Iterator<String> itKeys = jSONObject.keys();
                            Intrinsics.checkExpressionValueIsNotNull(itKeys, "reflowSchemaExtra.keys()");
                            while (itKeys.hasNext()) {
                                String next = itKeys.next();
                                String string2 = JSONObjectProtectorUtils.getString(jSONObject, next);
                                if (string2 != null) {
                                    builderBuildUpon.appendQueryParameter(next, string2);
                                }
                            }
                            string = builderBuildUpon.build().toString();
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.ta.newTimer.pen1.LuckyPendantView", "docl", "java/lang/Throwable", ProfileManager.VERSION);
                            LuckyDogLogger.i("LuckyPendantView", th.getLocalizedMessage());
                        }
                    }
                    Context topActivity = LifecycleSDK.getTopActivity();
                    if ((topActivity != null || (topActivity = LuckyDogApiConfigManager.INSTANCE.getAppContext()) != null) && !TextUtils.isEmpty(string)) {
                        boolean zOpenSchema = LuckyDogSDK.openSchema(topActivity, string);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("doClick() 跳转依赖的参数不为空，执行跳转，跳转结果 res = ");
                        sb.append(zOpenSchema);
                        LuckyDogLogger.i("LuckyPendantView", StringBuilderCache.release(sb));
                        String str = viewOnClickListenerC20488814zb.l;
                        String str2 = viewOnClickListenerC20488814zb.f4156m;
                        JSONObject jSONObject2 = new JSONObject();
                        try {
                            jSONObject2.put("activity_name", str);
                            jSONObject2.put("pendant_status", i);
                            jSONObject2.put("cross_token", str2);
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.api.uti.LuckyDogEventHelper", "sendNewPendantJumpEvent", "org/json/JSONException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                        LuckyDogAppLog.onAppLogEvent("luckydog_time_pendant_complete_jump", jSONObject2);
                    }
                    InterfaceC20488614zZ interfaceC20488614zZ = viewOnClickListenerC20488814zb.f4157t;
                    if (interfaceC20488614zZ != null) {
                        interfaceC20488614zZ.LJIIJJI();
                    }
                }
            } else {
                if (viewOnClickListenerC20488814zb.r) {
                    viewOnClickListenerC20488814zb.r = false;
                    AbsLuckyDogPendantView.refreshPendantView$default(viewOnClickListenerC20488814zb, viewOnClickListenerC20488814zb.d, 0, 2, null);
                    i3 = 2;
                }
                viewOnClickListenerC20488814zb.LIZLLL();
                i = i3;
            }
            simpleName = null;
        } else {
            LuckyDogLogger.i("LuckyPendantView", "doClick() called; 跳转到登录");
            simpleName = null;
            LuckyDogApiConfigManager.INSTANCE.login(LifecycleSDK.getTopActivity(), "lucky", "lucky_new_timer", null);
            i = 5;
        }
        String str3 = viewOnClickListenerC20488814zb.l;
        String str4 = viewOnClickListenerC20488814zb.f4156m;
        JSONObject jSONObject3 = new JSONObject();
        try {
            jSONObject3.put("activity_name", str3);
            jSONObject3.put("pendant_status", i);
            jSONObject3.put("cross_token", str4);
        } catch (JSONException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ug.sd.luc.api.uti.LuckyDogEventHelper", "sendNewPendantClickEvent", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
        LuckyDogAppLog.onAppLogEvent("luckydog_time_pendant_click", jSONObject3);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(viewOnClickListenerC20488814zb.toString());
                sb2.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb2.append(simpleName);
                sb2.append(',');
                sb2.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb2.toString());
            }
        } catch (Exception e3) {
            CatcherTrace.reportThrowable(e3, "c.b.ug.sd.luc.ta.newTimer.pen1.LuckyPendantView", "com_bytedance_ug_sdk_luckydog_task_newTimer_pendant_LuckyPendantView_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Type inference failed for: r0v12, types: [X.14zn] */
    public ViewOnClickListenerC20488814zb(Context context, C20473814xB c20473814xB, JSONObject jSONObject, PendantStyle pendantStyle, boolean z, boolean z2, InterfaceC20488614zZ interfaceC20488614zZ) throws Throwable {
        String strOptString;
        Object objCreateFailure;
        Object objCreateFailure2;
        Boolean boolValueOf;
        Object objCreateFailure3;
        int iLIZIZ;
        Integer num;
        float fIntValue;
        String strLIZ;
        String strLIZ2;
        int iLIZLLL;
        String strLJIILIIL;
        String string;
        String strLJIILIIL2;
        List<String> listLJIIL;
        String strOptString2;
        super(context);
        this.o = context;
        this.p = c20473814xB;
        this.q = pendantStyle;
        this.r = z;
        this.s = z2;
        this.f4157t = interfaceC20488614zZ;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "LuckyPendantView_<init>_mHandler");
        this.c = transmitHandler;
        this.d = PendantState.UNKNOWN;
        this.e = new ArrayList<>();
        this.g = 5;
        this.h = Boolean.FALSE;
        this.k = true;
        this.n = new Runnable() { // from class: X.14zn
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ViewOnClickListenerC20488814zb viewOnClickListenerC20488814zb = this.a;
                viewOnClickListenerC20488814zb.r = true;
                AbsLuckyDogPendantView.refreshPendantView$default(viewOnClickListenerC20488814zb, viewOnClickListenerC20488814zb.d, 0, 2, null);
            }
        };
        LuckyDogLogger.i("LuckyPendantView", "initData() called;");
        String string2 = null;
        if (jSONObject == null) {
            strOptString = null;
        } else {
            try {
                strOptString = jSONObject.optString("activity_id", "");
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.ta.newTimer.pen1.LuckyPendantView", "ind", "java/lang/Throwable", ProfileManager.VERSION);
                LuckyDogLogger.i("LuckyPendantView", th.getLocalizedMessage());
            }
        }
        this.l = strOptString;
        if (jSONObject == null) {
            strOptString2 = null;
        } else {
            strOptString2 = jSONObject.optString("cross_token", "");
        }
        this.f4156m = strOptString2;
        try {
            C20489114ze c20489114zeLIZLLL = this.p.LIZLLL();
            if (c20489114zeLIZLLL != null && (listLJIIL = c20489114zeLIZLLL.LJIIL()) != null) {
                for (String str : listLJIIL) {
                    if (!TextUtils.isEmpty(str)) {
                        ArrayList<Integer> arrayList = this.e;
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
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.ug.sd.luc.ta.newTimer.pen1.LuckyPendantView", "ind", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th2);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            String message = thM1869exceptionOrNullimpl.getMessage();
            LuckyDogLogger.i("LuckyPendantView", message == null ? "" : message);
        }
        try {
            C20489114ze c20489114zeLIZLLL2 = this.p.LIZLLL();
            if (c20489114zeLIZLLL2 != null) {
                strLJIILIIL = c20489114zeLIZLLL2.LJIILIIL();
            } else {
                strLJIILIIL = null;
            }
            if (!TextUtils.isEmpty(strLJIILIIL)) {
                C20489114ze c20489114zeLIZLLL3 = this.p.LIZLLL();
                if (c20489114zeLIZLLL3 != null && (strLJIILIIL2 = c20489114zeLIZLLL3.LJIILIIL()) != null) {
                    string = StringsKt__StringsKt.trim((CharSequence) strLJIILIIL2).toString();
                } else {
                    string = null;
                }
                this.f = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(string));
            }
            objCreateFailure2 = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure2);
        } catch (Throwable th3) {
            CatcherTrace.reportThrowable(th3, "c.b.ug.sd.luc.ta.newTimer.pen1.LuckyPendantView", "ind", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure2 = ResultKt.createFailure(th3);
            Result.m1866constructorimpl(objCreateFailure2);
        }
        Throwable thM1869exceptionOrNullimpl2 = Result.m1869exceptionOrNullimpl(objCreateFailure2);
        if (thM1869exceptionOrNullimpl2 != null) {
            String message2 = thM1869exceptionOrNullimpl2.getMessage();
            LuckyDogLogger.i("LuckyPendantView", message2 == null ? "" : message2);
        }
        C20489114ze c20489114zeLIZLLL4 = this.p.LIZLLL();
        if (c20489114zeLIZLLL4 != null && (iLIZLLL = c20489114zeLIZLLL4.LIZLLL()) > 0) {
            this.g = iLIZLLL;
        }
        C20489114ze c20489114zeLIZLLL5 = this.p.LIZLLL();
        if (c20489114zeLIZLLL5 != null) {
            boolValueOf = Boolean.valueOf(c20489114zeLIZLLL5.LJ());
        } else {
            boolValueOf = null;
        }
        this.h = boolValueOf;
        try {
            C20489114ze c20489114zeLIZLLL6 = this.p.LIZLLL();
            if (c20489114zeLIZLLL6 != null) {
                strLIZ = c20489114zeLIZLLL6.LIZ();
            } else {
                strLIZ = null;
            }
            if (!TextUtils.isEmpty(strLIZ)) {
                C20489114ze c20489114zeLIZLLL7 = this.p.LIZLLL();
                if (c20489114zeLIZLLL7 != null && (strLIZ2 = c20489114zeLIZLLL7.LIZ()) != null) {
                    string2 = StringsKt__StringsKt.trim((CharSequence) strLIZ2).toString();
                }
                this.i = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(string2));
            }
            objCreateFailure3 = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure3);
        } catch (Throwable th4) {
            CatcherTrace.reportThrowable(th4, "c.b.ug.sd.luc.ta.newTimer.pen1.LuckyPendantView", "ind", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure3 = ResultKt.createFailure(th4);
            Result.m1866constructorimpl(objCreateFailure3);
        }
        Throwable thM1869exceptionOrNullimpl3 = Result.m1869exceptionOrNullimpl(objCreateFailure3);
        if (thM1869exceptionOrNullimpl3 != null) {
            String message3 = thM1869exceptionOrNullimpl3.getMessage();
            LuckyDogLogger.i("LuckyPendantView", message3 != null ? message3 : "");
        }
        C20489114ze c20489114zeLIZLLL8 = this.p.LIZLLL();
        if (c20489114zeLIZLLL8 != null) {
            iLIZIZ = (int) c20489114zeLIZLLL8.LIZIZ();
        } else {
            iLIZIZ = 0;
        }
        this.j = Integer.valueOf(iLIZIZ);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getPluginResourceContext()), R.layout.__res_0x7f0d235f, this, true);
        LuckyDogLogger.i("LuckyPendantView", "setBackGround() called; ");
        if (!this.e.isEmpty()) {
            if (!Intrinsics.areEqual(this.h, Boolean.FALSE) && this.i != null && (num = this.j) != null && num.intValue() > 0) {
                Integer num2 = this.i;
                if (num2 != null) {
                    int iIntValue = num2.intValue();
                    LuckyDogLogger.i("LuckyPendantView", "setBackGround() 同时绘制边框和背景颜色");
                    LayerDrawable layerDrawable = new LayerDrawable(new GradientDrawable[]{LIZIZ(CollectionsKt__CollectionsKt.arrayListOf(Integer.valueOf(iIntValue))), LIZIZ(this.e)});
                    Context context2 = getContext();
                    Integer num3 = this.j;
                    if (num3 != null) {
                        fIntValue = num3.intValue();
                    } else {
                        fIntValue = 0.0f;
                    }
                    int iDip2Px = (int) UIUtils.dip2Px(context2, fIntValue);
                    if (iDip2Px > 0) {
                        if (this.q == PendantStyle.ALL_RADIUS) {
                            layerDrawable.setLayerInset(1, iDip2Px, iDip2Px, iDip2Px, iDip2Px);
                        } else if (this.s) {
                            layerDrawable.setLayerInset(1, 0, iDip2Px, iDip2Px, iDip2Px);
                        } else {
                            layerDrawable = layerDrawable;
                            layerDrawable.setLayerInset(1, iDip2Px, iDip2Px, 0, iDip2Px);
                        }
                    }
                    View luckydog_pendant_main_ll = _$_findCachedViewById(R.id.p_w_res_0x7f0a6bdb);
                    Intrinsics.checkExpressionValueIsNotNull(luckydog_pendant_main_ll, "luckydog_pendant_main_ll");
                    luckydog_pendant_main_ll.setBackground(layerDrawable);
                }
            } else {
                LuckyDogLogger.i("LuckyPendantView", "setBackGround() 没有边框，直接生成背景");
                View luckydog_pendant_main_ll2 = _$_findCachedViewById(R.id.p_w_res_0x7f0a6bdb);
                Intrinsics.checkExpressionValueIsNotNull(luckydog_pendant_main_ll2, "luckydog_pendant_main_ll");
                luckydog_pendant_main_ll2.setBackground(LIZIZ(this.e));
            }
        }
        Integer num4 = this.f;
        if (num4 != null) {
            int iIntValue2 = num4.intValue();
            ((TextView) _$_findCachedViewById(R.id.p_x_res_0x7f0a6bdc)).setTextColor(iIntValue2);
            ((TextView) _$_findCachedViewById(R.id.p_u_res_0x7f0a6bd9)).setTextColor(iIntValue2);
        }
        if (!this.r) {
            LIZLLL();
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, this);
    }
}
