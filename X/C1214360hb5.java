package X;

import Y.ADListenerS219S0300000_26;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.feelgood.ADFeelgoodDialog;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Calendar;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0hb5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1214360hb5 {
    public InterfaceC1214190hao LIZ;
    public C1214390hb8 LIZIZ;
    public ADFeelgoodDialog LIZJ;
    public TransmitHandler LIZLLL;
    public TransmitHandler LJ;
    public final C1214380hb7 LJFF = new ByteXGenericLifecycleObserver() { // from class: X.0hb7
        @Override // androidx.lifecycle.LifecycleEventObserver
        public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
            if (event == Lifecycle.Event.ON_STOP) {
                onStop();
            } else if (event == Lifecycle.Event.ON_DESTROY) {
                onDestroy();
            }
        }

        @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
        public void onStop() {
            TransmitHandler transmitHandler = this.a.LIZLLL;
            if (transmitHandler != null) {
                QmiHandler.removeCallbacksAndMessages2(transmitHandler, null);
                this.a.LIZLLL = null;
            }
        }

        @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
        public void onDestroy() {
            C1214360hb5 c1214360hb5 = this.a;
            c1214360hb5.LJI = false;
            TransmitHandler transmitHandler = c1214360hb5.LIZLLL;
            if (transmitHandler != null) {
                QmiHandler.removeCallbacksAndMessages2(transmitHandler, null);
                c1214360hb5.LIZLLL = null;
            }
            ADFeelgoodDialog aDFeelgoodDialog = c1214360hb5.LIZJ;
            if (aDFeelgoodDialog != null) {
                aDFeelgoodDialog.emptyWebView();
                C0WDF.LIZ(c1214360hb5.LIZJ);
                c1214360hb5.LIZJ = null;
            }
        }
    };
    public boolean LJI;

    public final void LIZ(C1196760h8h c1196760h8h, C807750Vfe c807750Vfe) {
        String str;
        if (TextUtils.isEmpty(this.LIZIZ.LIZJ)) {
            this.LIZIZ.LIZJ = C1214410hbA.LIZ();
        }
        TransmitHandler transmitHandler = this.LIZLLL;
        if (transmitHandler != null) {
            QmiHandler.removeCallbacksAndMessages2(transmitHandler, null);
            this.LIZLLL = null;
        }
        if ((this.LIZJ == null || !this.LJI) && c1196760h8h.LIZ != null) {
            this.LJI = true;
            ADFeelgoodDialog aDFeelgoodDialog = new ADFeelgoodDialog(c1196760h8h.LIZ, this.LIZIZ, c1196760h8h);
            this.LIZJ = aDFeelgoodDialog;
            aDFeelgoodDialog.setOpenEventCallBack(c807750Vfe);
            this.LIZJ.setNeedLoading(c1196760h8h.LIZIZ);
            this.LIZJ.setStatusCallBack(new InterfaceC1221550hmg() { // from class: X.0hbL
                @Override // X.InterfaceC1221550hmg
                public final void LIZ(boolean z) {
                    if (!z) {
                        this.LIZ.LJI = false;
                    }
                }
            });
            this.LIZJ.getWindow().setBackgroundDrawable(new ColorDrawable(c1196760h8h.LIZLLL));
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(this.LIZJ, new ADListenerS219S0300000_26(this, c807750Vfe, c1196760h8h, 1));
            if (c1196760h8h.LIZJ > 0.0d) {
                Calendar calendar = Calendar.getInstance();
                calendar.add(14, (int) Math.ceil(c1196760h8h.LIZJ * 1000.0d));
                this.LIZJ.setRequestTimeoutAt(calendar.getTime());
            }
            if (!"va".equals(this.LIZIZ.LIZIZ)) {
                str = "https://survey.feelgood.cn/embed-survey";
            } else {
                str = "https://ads.tiktok.com/athena/survey/embed-survey";
            }
            this.LIZJ.loadWebUrl(str);
            if (c1196760h8h.LIZIZ) {
                C0WDF.LIZIZ(this.LIZJ);
            }
        }
    }

    public final void LIZIZ(InterfaceC1214530hbM interfaceC1214530hbM, C1196760h8h c1196760h8h) {
        String str;
        if (TextUtils.isEmpty(this.LIZIZ.LIZJ)) {
            this.LIZIZ.LIZJ = C1214410hbA.LIZ();
        }
        TransmitHandler transmitHandler = this.LIZLLL;
        if (transmitHandler != null) {
            QmiHandler.removeCallbacksAndMessages2(transmitHandler, null);
            this.LIZLLL = null;
        }
        if ((this.LIZJ == null || !this.LJI) && c1196760h8h.LIZ != null) {
            this.LJI = true;
            ADFeelgoodDialog aDFeelgoodDialog = new ADFeelgoodDialog(c1196760h8h.LIZ, this.LIZIZ, c1196760h8h);
            this.LIZJ = aDFeelgoodDialog;
            aDFeelgoodDialog.setFeelGoodCallBack(interfaceC1214530hbM);
            this.LIZJ.setNeedLoading(c1196760h8h.LIZIZ);
            this.LIZJ.setStatusCallBack(new InterfaceC1221550hmg() { // from class: X.0hbK
                @Override // X.InterfaceC1221550hmg
                public final void LIZ(boolean z) {
                    if (!z) {
                        this.LIZ.LJI = false;
                    }
                }
            });
            this.LIZJ.getWindow().setBackgroundDrawable(new ColorDrawable(c1196760h8h.LIZLLL));
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(this.LIZJ, new ADListenerS219S0300000_26(this, interfaceC1214530hbM, c1196760h8h, 0));
            if (c1196760h8h.LIZJ > 0.0d) {
                Calendar calendar = Calendar.getInstance();
                calendar.add(14, (int) Math.ceil(c1196760h8h.LIZJ * 1000.0d));
                this.LIZJ.setRequestTimeoutAt(calendar.getTime());
            }
            if (!"va".equals(this.LIZIZ.LIZIZ)) {
                str = "https://survey.feelgood.cn/embed-survey";
            } else {
                str = "https://ads.tiktok.com/athena/survey/embed-survey";
            }
            this.LIZJ.loadWebUrl(str);
            if (c1196760h8h.LIZIZ) {
                C0WDF.LIZIZ(this.LIZJ);
            }
        }
    }

    public final void LIZJ(String str, Map<String, String> map, final InterfaceC1214540hbN interfaceC1214540hbN) throws JSONException {
        if (this.LIZIZ == null || this.LIZ == null) {
            return;
        }
        HashMap map2 = new HashMap();
        if (map != null) {
            map2.putAll(map);
        }
        LIZLLL(str, new InterfaceC1214450hbE() { // from class: X.0hbD
            @Override // X.InterfaceC1214450hbE
            public final void onFail() {
                InterfaceC1214540hbN interfaceC1214540hbN2 = interfaceC1214540hbN;
                if (interfaceC1214540hbN2 != null) {
                    interfaceC1214540hbN2.onFail();
                }
            }

            @Override // X.InterfaceC1214450hbE
            public final void LIZ(C1214500hbJ c1214500hbJ) {
                InterfaceC1214540hbN interfaceC1214540hbN2 = interfaceC1214540hbN;
                if (interfaceC1214540hbN2 != null) {
                    interfaceC1214540hbN2.LIZ(c1214500hbJ);
                }
            }
        }, map2);
    }

    public final void LJ(String str, C1196760h8h c1196760h8h, InterfaceC1214530hbM interfaceC1214530hbM) throws JSONException {
        if (this.LIZIZ == null || this.LIZ == null) {
            return;
        }
        Object obj = c1196760h8h.LIZ;
        if (obj instanceof LifecycleOwner) {
            ((LifecycleOwner) obj).getLifecycle().addObserver(this.LJFF);
        }
        this.LIZIZ.getClass();
        HashMap map = new HashMap();
        Map<String, String> map2 = c1196760h8h.LJ;
        if (map2 != null) {
            map.putAll(map2);
        }
        LIZLLL(str, new C1214370hb6(this, interfaceC1214530hbM, c1196760h8h), map);
    }

    public final void LIZLLL(String str, final InterfaceC1214450hbE interfaceC1214450hbE, Map<String, String> map) throws JSONException {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        C1214390hb8 c1214390hb8;
        String str2;
        String str3;
        C1214390hb8 c1214390hb82 = this.LIZIZ;
        if (c1214390hb82.LIZIZ == null) {
            return;
        }
        if (TextUtils.isEmpty(c1214390hb82.LIZJ)) {
            this.LIZIZ.LIZJ = C1214410hbA.LIZ();
        }
        C1214390hb8 c1214390hb83 = this.LIZIZ;
        if (c1214390hb83 != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("token", c1214390hb83.LIZ);
                jSONObject.put("language", c1214390hb83.LIZJ);
                jSONObject.put("survey_type", "100");
                jSONObject.put("client_env", "2");
                jSONObject.put("device", c1214390hb83.LIZLLL);
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("user_id", c1214390hb83.LJFF);
                jSONObject2.put("user_name", c1214390hb83.LJI);
                jSONObject2.put("web_id", c1214390hb83.LJ);
                jSONObject2.put("os_name", "android");
                jSONObject2.put("os_version", Build.VERSION.RELEASE);
                jSONObject2.put("device_name", Build.MODEL);
                C1214360hb5 c1214360hb5 = C818840VxX.LIZ;
                if (c1214360hb5 != null && (c1214390hb8 = c1214360hb5.LIZIZ) != null) {
                    jSONObject2.put(Constants.EXTRA_KEY_APP_VERSION, c1214390hb8.LJII);
                }
                for (Map.Entry entry : ((HashMap) map).entrySet()) {
                    jSONObject2.put(entry.getKey().toString(), entry.getValue().toString());
                }
                jSONObject.put("user", jSONObject2);
                if (!TextUtils.isEmpty(str)) {
                    LinkedList linkedList = new LinkedList();
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("type", str);
                    jSONObject3.put("cnt", 1);
                    jSONObject3.put("is_custom", 1);
                    linkedList.add(jSONObject3);
                    jSONObject.put("events", linkedList);
                }
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.fee63.ent1.Survey", "formatToJson", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        } else {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
        }
        if (!"va".equals(this.LIZIZ.LIZIZ)) {
            str2 = "https://athena-api.oceanengine.com/athena/survey/platform/action/report/";
        } else {
            str2 = "https://feelgood-api.tiktok.com/athena/survey/platform/action/report/";
        }
        if (!"va".equals(this.LIZIZ.LIZIZ)) {
            str3 = "https://ad.oceanengine.com";
        } else {
            str3 = "https://ads.tiktok.com";
        }
        HashMap map2 = new HashMap();
        map2.put("Content-Type", "application/json; charset=utf-8");
        map2.put("Origin", str3);
        map2.put("Referer", str3);
        map2.put("x-feelgood-api-version", "v2");
        try {
            this.LIZ.LIZ(str2, map2, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, new C1214430hbC(this, interfaceC1214450hbE));
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.fee63.ADFeelGoodManager", "triggerEventAndOpenWithEvent", "java/lang/Exception", ProfileManager.VERSION);
            this.LJ.post(new Runnable(e2) { // from class: X.0hbB
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.onFail();
                }
            });
        }
    }
}
