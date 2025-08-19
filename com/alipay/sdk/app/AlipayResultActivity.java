package com.alipay.sdk.app;

import X.C1261510ip8;
import X.C1261570ipE;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import android.view.KeyEvent;
import com.GlobalProxyLancet;
import com.alipay.sdk.m.s.a;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.scene.Scene;
import com.bytedance.squirtle.security.inlet.entry.ExportedComposeEntry;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public class AlipayResultActivity extends Activity {
    public static final ConcurrentHashMap<String, a> a = new ConcurrentHashMap<>();

    public interface a {
        void a(int i, String str, String str2);
    }

    public boolean com_alipay_sdk_app_AlipayResultActivity__onKeyDown$___twin___(int i, KeyEvent keyEvent) {
        return super.onKeyDown(i, keyEvent);
    }

    public void com_alipay_sdk_app_AlipayResultActivity__onResume$___twin___() {
        super.onResume();
    }

    public void com_alipay_sdk_app_AlipayResultActivity__onStart$___twin___() {
        super.onStart();
    }

    public void com_alipay_sdk_app_AlipayResultActivity__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        return com_alipay_sdk_app_AlipayResultActivity_com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_onKeyDown(this, i, keyEvent);
    }

    @Override // android.app.Activity
    public void onResume() {
        com_alipay_sdk_app_AlipayResultActivity_com_ss_android_ugc_aweme_lancet_BstHook_onResume(this);
    }

    @Override // android.app.Activity
    public void onStart() {
        com_alipay_sdk_app_AlipayResultActivity_com_ss_android_ugc_aweme_lancet_BstHook_onStart(this);
    }

    @Override // android.app.Activity
    public void onStop() {
        com_alipay_sdk_app_AlipayResultActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(this);
    }

    public static void com_alipay_sdk_app_AlipayResultActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop(AlipayResultActivity alipayResultActivity) {
        alipayResultActivity.com_alipay_sdk_app_AlipayResultActivity__onStop$___twin___();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(alipayResultActivity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable unused) {
            }
        }
    }

    public static void com_alipay_sdk_app_AlipayResultActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(AlipayResultActivity alipayResultActivity) {
        com_alipay_sdk_app_AlipayResultActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop(alipayResultActivity);
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(alipayResultActivity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable unused) {
        }
    }

    public static void com_alipay_sdk_app_AlipayResultActivity_com_ss_android_ugc_aweme_lancet_BstHook_onResume(AlipayResultActivity alipayResultActivity) {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(alipayResultActivity);
        alipayResultActivity.com_alipay_sdk_app_AlipayResultActivity__onResume$___twin___();
    }

    public static void com_alipay_sdk_app_AlipayResultActivity_com_ss_android_ugc_aweme_lancet_BstHook_onStart(AlipayResultActivity alipayResultActivity) {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(alipayResultActivity);
        alipayResultActivity.com_alipay_sdk_app_AlipayResultActivity__onStart$___twin___();
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        ExportedComposeEntry.onExportedActivityInlet(this);
        INVOKESPECIAL_com_alipay_sdk_app_AlipayResultActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onCreate(this, bundle);
        try {
            Intent intent = getIntent();
            try {
                String stringExtra = intent.getStringExtra("session");
                Bundle bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra = GlobalProxyLancet.com_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra(intent, "result");
                String stringExtra2 = intent.getStringExtra(Scene.SCENE_SERVICE);
                com.alipay.sdk.m.s.a aVarA = a.C0032a.a(stringExtra);
                if (aVarA == null) {
                    finish();
                    return;
                }
                com.alipay.sdk.m.k.a.a(aVarA, "biz", "BSPSession", stringExtra + "|" + SystemClock.elapsedRealtime());
                if (TextUtils.equals("mqpSchemePay", stringExtra2)) {
                    a(stringExtra, bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra);
                    return;
                }
                if ((TextUtils.isEmpty(stringExtra) || bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra == null) && intent.getData() != null) {
                    try {
                        JSONObject jSONObject = new JSONObject(new String(Base64.decode(intent.getData().getQuery(), 2), "UTF-8"));
                        JSONObject jSONObject2 = jSONObject.getJSONObject("result");
                        stringExtra = jSONObject.getString("session");
                        com.alipay.sdk.m.k.a.a(aVarA, "biz", "BSPUriSession", stringExtra);
                        Bundle bundle2 = new Bundle();
                        try {
                            Iterator<String> itKeys = jSONObject2.keys();
                            while (itKeys.hasNext()) {
                                String next = itKeys.next();
                                bundle2.putString(next, jSONObject2.getString(next));
                            }
                            bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra = bundle2;
                        } catch (Throwable th) {
                            th = th;
                            bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra = bundle2;
                            com.alipay.sdk.m.k.a.a(aVarA, "biz", "BSPResEx", th);
                            com.alipay.sdk.m.k.a.a(aVarA, "biz", "ParseSchemeQueryError", th);
                            if (TextUtils.isEmpty(stringExtra)) {
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                }
                if (TextUtils.isEmpty(stringExtra) && bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra != null) {
                    try {
                        com.alipay.sdk.m.k.a.a(aVarA, "biz", "PgReturn", "" + SystemClock.elapsedRealtime());
                        com.alipay.sdk.m.k.a.a(aVarA, "biz", "PgReturnV", bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra.getInt("endCode", -1) + "|" + bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra.getString("memo", Constants.ACCEPT_TIME_SEPARATOR_SERVER));
                        OpenAuthTask.a(stringExtra, 9000, "OK", bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra);
                    } finally {
                        com.alipay.sdk.m.k.a.b(this, aVarA, "", aVarA.d);
                        finish();
                    }
                }
            } catch (Throwable th3) {
                com.alipay.sdk.m.k.a.a((com.alipay.sdk.m.s.a) null, "biz", "BSPSerError", th3);
                com.alipay.sdk.m.k.a.a((com.alipay.sdk.m.s.a) null, "biz", "ParseBundleSerializableError", th3);
                finish();
            }
        } catch (Throwable unused) {
            finish();
        }
    }

    public static void INVOKESPECIAL_com_alipay_sdk_app_AlipayResultActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onCreate(Activity activity, Bundle bundle) {
        super.onCreate(bundle);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            return;
        }
        try {
            PadCommonServiceImpl.LIZJ().setOrientationForBehind(activity, activity.getResources().getConfiguration());
        } catch (ClassCastException unused) {
            ALog.e("PadLancet", "setOrientationForBehind error:can't cast to Activity");
        }
    }

    private void a(String str, Bundle bundle) {
        a aVarRemove = a.remove(str);
        if (aVarRemove == null) {
            return;
        }
        try {
            aVarRemove.a(bundle.getInt("endCode"), bundle.getString("memo"), bundle.getString("result"));
        } finally {
            finish();
        }
    }

    public static boolean com_alipay_sdk_app_AlipayResultActivity_com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_onKeyDown(AlipayResultActivity alipayResultActivity, int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), alipayResultActivity.getClass().getName(), null);
        }
        return alipayResultActivity.com_alipay_sdk_app_AlipayResultActivity__onKeyDown$___twin___(i, keyEvent);
    }
}
