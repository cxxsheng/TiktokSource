package X;

import android.app.Activity;
import android.content.Context;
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
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.LuckyDogSDK;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogAppLog;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.manager.LuckyDogApiConfigManager;
import com.bytedance.ug.sdk.luckydog.api.task.pendant.AbsLuckyDogPendantView;
import com.bytedance.ug.sdk.luckydog.api.task.pendant.PendantContent;
import com.bytedance.ug.sdk.luckydog.api.task.pendant.PendantModel;
import com.bytedance.ug.sdk.luckydog.api.task.pendant.PendantState;
import com.bytedance.ug.sdk.luckydog.api.task.pendant.PendantStyle;
import com.bytedance.ug.sdk.luckydog.api.util.ResLoadManager;
import com.bytedance.ug.sdk.luckydog.task.pendant.LuckyDogPendantManager;
import com.bytedance.ug.sdk.tools.lifecycle.LifecycleSDK;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.v2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.14zf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class ViewOnClickListenerC20489214zf extends AbsLuckyDogPendantView implements View.OnClickListener {
    public final TransmitHandler c;
    public PendantState d;
    public boolean e;
    public final ArrayList<Integer> f;
    public Integer g;
    public String h;
    public final HashMap<PendantState, PendantContent> i;
    public int j;
    public boolean k;
    public Boolean l;

    /* renamed from: m, reason: collision with root package name */
    public Integer f4158m;
    public Integer n;
    public final RunnableC20490114zo o;
    public final PendantStyle p;
    public HashMap q;

    @Override // com.bytedance.ug.sdk.luckydog.api.task.pendant.AbsLuckyDogPendantView
    public final void _$_clearFindViewByIdCache() {
        HashMap map = this.q;
        if (map != null) {
            map.clear();
        }
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.task.pendant.AbsLuckyDogPendantView
    public final View _$_findCachedViewById(int i) {
        if (this.q == null) {
            this.q = new HashMap();
        }
        View view = (View) this.q.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
        this.q.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final boolean LIZJ() {
        LuckyDogApiConfigManager.INSTANCE.getClass();
        int i = LuckyDogApiConfigManager.LJIJJ;
        if (i != 2329 && i != 8663) {
            return false;
        }
        return true;
    }

    public final Context getPluginResourceContext() {
        LuckyDogApiConfigManager luckyDogApiConfigManager = LuckyDogApiConfigManager.INSTANCE;
        if (luckyDogApiConfigManager.isPendantInflateFromApplication()) {
            return luckyDogApiConfigManager.getApplication();
        }
        return getContext();
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, ViewOnClickListenerC20489214zf.class.getName());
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
                CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.ta.pen1.LuckyDogPendantView", "com_bytedance_ug_sdk_luckydog_task_pendant_LuckyDogPendantView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final GradientDrawable LIZIZ(List<Integer> list) {
        float[] fArr;
        GradientDrawable gradientDrawable = new GradientDrawable();
        if (list.size() == 1) {
            gradientDrawable.setColor(list.get(0).intValue());
        } else {
            gradientDrawable.setColors(CollectionsKt___CollectionsKt.toIntArray(list));
        }
        float fDip2Px = UIUtils.dip2Px(getContext(), 20.0f);
        if (this.p == PendantStyle.ALL_RADIUS) {
            fArr = new float[]{fDip2Px, fDip2Px, fDip2Px, fDip2Px, fDip2Px, fDip2Px, fDip2Px, fDip2Px};
        } else if (this.k) {
            fArr = new float[]{0.0f, 0.0f, fDip2Px, fDip2Px, fDip2Px, fDip2Px, 0.0f, 0.0f};
        } else {
            fArr = new float[]{fDip2Px, fDip2Px, 0.0f, 0.0f, 0.0f, 0.0f, fDip2Px, fDip2Px};
        }
        gradientDrawable.setCornerRadii(fArr);
        return gradientDrawable;
    }

    @Override // com.bytedance.ug.sdk.luckydog.api.task.pendant.AbsLuckyDogPendantView
    public final void refreshPendantView(final PendantState pendantState, final int i) {
        this.d = pendantState;
        this.c.post(new Runnable() { // from class: X.14zg
            public CallbackRunnable _d_p;

            /* JADX WARN: Removed duplicated region for block: B:108:0x02eb  */
            /* JADX WARN: Removed duplicated region for block: B:135:0x0382  */
            /* JADX WARN: Removed duplicated region for block: B:38:0x00df  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() {
                /*
                    Method dump skipped, instructions count: 902
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.RunnableC20489314zg.run():void");
            }
        });
    }

    public static void LIZ(ViewOnClickListenerC20489214zf viewOnClickListenerC20489214zf, View view) throws JSONException {
        String str;
        String schema;
        viewOnClickListenerC20489214zf.getClass();
        LuckyDogPendantManager luckyDogPendantManager = LuckyDogPendantManager.p;
        PendantState pendantState = viewOnClickListenerC20489214zf.d;
        luckyDogPendantManager.getClass();
        int i = C20489814zl.LIZ[pendantState.ordinal()];
        String simpleName = null;
        if (i != 1) {
            if (i == 3) {
                LuckyDogLogger.i("LuckyDogPendantManager", "onClick FINISHED");
                C20489514zi.LIZIZ(LuckyDogPendantManager.a, "trying");
                Activity topActivity = LifecycleSDK.getTopActivity();
                PendantModel pendantModel = LuckyDogPendantManager.a;
                if (pendantModel != null) {
                    schema = pendantModel.getSchema();
                } else {
                    schema = null;
                }
                if (LuckyDogSDK.openSchema(topActivity, schema)) {
                    C20489514zi.LIZIZ(LuckyDogPendantManager.a, "success");
                }
                luckyDogPendantManager.LIZLLL();
            }
        } else {
            LuckyDogApiConfigManager.INSTANCE.login(LifecycleSDK.getTopActivity(), "", "", null);
        }
        PendantModel pendantModel2 = LuckyDogPendantManager.a;
        JSONObject jSONObject = new JSONObject();
        if (pendantModel2 != null) {
            try {
                JSONObject jSONObjectPut = jSONObject.put("activity_name", pendantModel2.getActivityId());
                if (pendantModel2.getAckedTs() >= pendantModel2.getTargetTs()) {
                    str = "done";
                } else {
                    str = "not_done";
                }
                jSONObjectPut.put("status", str).put("cross_domain_id", pendantModel2.getCrossDomainId());
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.ta.pen1.LuckyDogPendantEventHelper", "onTimePendantClick", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        LuckyDogAppLog.onAppLogEvent("luckydog_time_pendant_click", jSONObject);
        if (viewOnClickListenerC20489214zf.e) {
            viewOnClickListenerC20489214zf.e = false;
            AbsLuckyDogPendantView.refreshPendantView$default(viewOnClickListenerC20489214zf, viewOnClickListenerC20489214zf.d, 0, 2, null);
        }
        QmiHandler.removeCallbacks2(viewOnClickListenerC20489214zf.c, viewOnClickListenerC20489214zf.o);
        viewOnClickListenerC20489214zf.c.postDelayed(viewOnClickListenerC20489214zf.o, viewOnClickListenerC20489214zf.j * 1000);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(viewOnClickListenerC20489214zf.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ug.sd.luc.ta.pen1.LuckyDogPendantView", "com_bytedance_ug_sdk_luckydog_task_pendant_LuckyDogPendantView_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [X.14zo] */
    public ViewOnClickListenerC20489214zf(Context context, PendantModel pendantModel, PendantStyle pendantStyle) throws Throwable {
        Integer num;
        float fIntValue;
        Object objCreateFailure;
        Object objCreateFailure2;
        Object objCreateFailure3;
        List listSplit$default;
        String string;
        super(context);
        this.p = pendantStyle;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "LuckyDogPendantView_<init>_mHandler");
        this.c = transmitHandler;
        this.d = PendantState.UNKNOWN;
        this.f = new ArrayList<>();
        this.i = new HashMap<>();
        this.j = 5;
        this.k = true;
        this.l = Boolean.FALSE;
        this.o = new Runnable() { // from class: X.14zo
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ViewOnClickListenerC20489214zf viewOnClickListenerC20489214zf = this.a;
                viewOnClickListenerC20489214zf.e = true;
                AbsLuckyDogPendantView.refreshPendantView$default(viewOnClickListenerC20489214zf, viewOnClickListenerC20489214zf.d, 0, 2, null);
            }
        };
        if (pendantModel != null) {
            try {
                List<String> bgColor = pendantModel.getBgColor();
                if (bgColor != null) {
                    for (String str : bgColor) {
                        if (!TextUtils.isEmpty(str)) {
                            ArrayList<Integer> arrayList = this.f;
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
                CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.ta.pen1.LuckyDogPendantView", "ind", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                String message = thM1869exceptionOrNullimpl.getMessage();
                LuckyDogLogger.i("LuckyDogPendantView", message == null ? "" : message);
            }
            this.h = pendantModel.getIconUrl();
            try {
                if (!TextUtils.isEmpty(pendantModel.getTextColor())) {
                    String textColor = pendantModel.getTextColor();
                    if (textColor != null) {
                        string = StringsKt__StringsKt.trim((CharSequence) textColor).toString();
                    } else {
                        string = null;
                    }
                    this.g = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(string));
                }
                objCreateFailure2 = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure2);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.ug.sd.luc.ta.pen1.LuckyDogPendantView", "ind", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure2 = ResultKt.createFailure(th2);
                Result.m1866constructorimpl(objCreateFailure2);
            }
            Throwable thM1869exceptionOrNullimpl2 = Result.m1869exceptionOrNullimpl(objCreateFailure2);
            if (thM1869exceptionOrNullimpl2 != null) {
                String message2 = thM1869exceptionOrNullimpl2.getMessage();
                LuckyDogLogger.i("LuckyDogPendantView", message2 == null ? "" : message2);
            }
            List<PendantContent> contents = pendantModel.getContents();
            if (contents != null) {
                for (PendantContent pendantContent : contents) {
                    String status = pendantContent.getStatus();
                    if (status != null) {
                        int iHashCode = status.hashCode();
                        if (iHashCode != -673660814) {
                            if (iHashCode != 95763319) {
                                if (iHashCode == 929166351 && status.equals("require_login")) {
                                    this.i.put(PendantState.NEED_LOGIN, pendantContent);
                                }
                            } else if (status.equals("doing")) {
                                this.i.put(PendantState.COUNT_DOWN, pendantContent);
                            }
                        } else if (status.equals("finished")) {
                            this.i.put(PendantState.FINISHED, pendantContent);
                        }
                    }
                }
            }
            Integer fullDisplayDuration = pendantModel.getFullDisplayDuration();
            if (fullDisplayDuration != null) {
                this.j = fullDisplayDuration.intValue();
            }
            String position = pendantModel.getPosition();
            if (position != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) position, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null)) != null) {
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSplit$default, 10));
                Iterator it = listSplit$default.iterator();
                while (it.hasNext()) {
                    arrayList2.add(Integer.valueOf(Integer.parseInt((String) it.next())));
                }
                if (arrayList2.size() == 4) {
                    if (((Number) arrayList2.get(3)).intValue() != -1) {
                        this.k = true;
                    } else if (((Number) arrayList2.get(1)).intValue() != -1) {
                        this.k = false;
                    } else {
                        this.k = false;
                    }
                }
            }
            this.l = Boolean.valueOf(pendantModel.getHasBorder());
            try {
                if (!TextUtils.isEmpty(pendantModel.getBorderColor())) {
                    String borderColor = pendantModel.getBorderColor();
                    this.f4158m = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(borderColor != null ? StringsKt__StringsKt.trim((CharSequence) borderColor).toString() : null));
                }
                objCreateFailure3 = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure3);
            } catch (Throwable th3) {
                CatcherTrace.reportThrowable(th3, "c.b.ug.sd.luc.ta.pen1.LuckyDogPendantView", "ind", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure3 = ResultKt.createFailure(th3);
                Result.m1866constructorimpl(objCreateFailure3);
            }
            Throwable thM1869exceptionOrNullimpl3 = Result.m1869exceptionOrNullimpl(objCreateFailure3);
            if (thM1869exceptionOrNullimpl3 != null) {
                String message3 = thM1869exceptionOrNullimpl3.getMessage();
                LuckyDogLogger.i("LuckyDogPendantView", message3 != null ? message3 : "");
            }
            this.n = pendantModel.getBorderWidth();
            LuckyDogPendantManager.p.getClass();
            this.e = !LuckyDogPendantManager.b.isEmpty();
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getPluginResourceContext()), R.layout.__res_0x7f0d235f, this, true);
        if (!this.f.isEmpty()) {
            if (!Intrinsics.areEqual(this.l, Boolean.FALSE) && (num = this.f4158m) != null) {
                LayerDrawable layerDrawable = new LayerDrawable(new GradientDrawable[]{LIZIZ(CollectionsKt__CollectionsKt.arrayListOf(Integer.valueOf(num.intValue()))), LIZIZ(this.f)});
                Context context2 = getContext();
                Integer num2 = this.n;
                if (num2 != null) {
                    fIntValue = num2.intValue();
                } else {
                    fIntValue = 0.0f;
                }
                int iDip2Px = (int) UIUtils.dip2Px(context2, fIntValue);
                if (this.p == PendantStyle.ALL_RADIUS) {
                    layerDrawable.setLayerInset(1, iDip2Px, iDip2Px, iDip2Px, iDip2Px);
                } else if (this.k) {
                    layerDrawable.setLayerInset(1, 0, iDip2Px, iDip2Px, iDip2Px);
                } else {
                    layerDrawable = layerDrawable;
                    layerDrawable.setLayerInset(1, iDip2Px, iDip2Px, 0, iDip2Px);
                }
                View luckydog_pendant_main_ll = _$_findCachedViewById(R.id.p_w_res_0x7f0a6bdb);
                Intrinsics.checkExpressionValueIsNotNull(luckydog_pendant_main_ll, "luckydog_pendant_main_ll");
                luckydog_pendant_main_ll.setBackground(layerDrawable);
            } else {
                View luckydog_pendant_main_ll2 = _$_findCachedViewById(R.id.p_w_res_0x7f0a6bdb);
                Intrinsics.checkExpressionValueIsNotNull(luckydog_pendant_main_ll2, "luckydog_pendant_main_ll");
                luckydog_pendant_main_ll2.setBackground(LIZIZ(this.f));
            }
        }
        if (!TextUtils.isEmpty(this.h)) {
            ResLoadManager.showImageWhenUrlLoaded((ImageView) _$_findCachedViewById(R.id.p_v_res_0x7f0a6bda), this.h);
        } else {
            ImageView luckydog_pendant_iv_icon = (ImageView) _$_findCachedViewById(R.id.p_v_res_0x7f0a6bda);
            Intrinsics.checkExpressionValueIsNotNull(luckydog_pendant_iv_icon, "luckydog_pendant_iv_icon");
            luckydog_pendant_iv_icon.setVisibility(8);
        }
        Integer num3 = this.g;
        if (num3 != null) {
            int iIntValue = num3.intValue();
            ((TextView) _$_findCachedViewById(R.id.p_x_res_0x7f0a6bdc)).setTextColor(iIntValue);
            ((TextView) _$_findCachedViewById(R.id.p_u_res_0x7f0a6bd9)).setTextColor(iIntValue);
        }
        if (!this.e) {
            QmiHandler.removeCallbacks2(this.c, this.o);
            this.c.postDelayed(this.o, this.j * 1000);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, this);
    }
}
