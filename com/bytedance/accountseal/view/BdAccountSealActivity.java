package com.bytedance.accountseal.view;

import X.C0WBX;
import X.C0WKZ;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C291980BPt;
import X.C823470WBy;
import X.C823480WBz;
import X.C823710WCw;
import X.C825650WKi;
import X.InterfaceC296550Bd4;
import X.InterfaceC823370WBo;
import X.InterfaceC823670WCs;
import X.InterfaceC825660WKj;
import Y.ARunnableS356S0100000_20;
import Y.ARunnableS45S1100000_20;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.webkit.WebSettings;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.accountseal.AccountSealConfig;
import com.bytedance.accountseal.BdAccountSeal;
import com.bytedance.accountseal.domain.RegionType;
import com.bytedance.accountseal.domain.SettingsManager;
import com.bytedance.accountseal.sdk.IProcessor;
import com.bytedance.accountseal.view.BdAccountSealActivity;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public final class BdAccountSealActivity extends AppCompatActivity implements InterfaceC823370WBo {
    public static final /* synthetic */ int i = 0;
    public C0WBX a;
    public SealWebView b;
    public InterfaceC823670WCs c;
    public TransmitHandler d;
    public AccountSealDialog e;
    public boolean f;
    public boolean g;
    public final Map<Integer, View> h = new LinkedHashMap();

    public final View _$_findCachedViewById(int i2) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.h;
        View viewFindViewById = (View) linkedHashMap.get(Integer.valueOf(i2));
        if (viewFindViewById == null) {
            viewFindViewById = findViewById(i2);
            if (viewFindViewById == null) {
                return null;
            }
            linkedHashMap.put(Integer.valueOf(i2), viewFindViewById);
        }
        return viewFindViewById;
    }

    @Override // X.InterfaceC823370WBo
    public final void LJJLL() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("duration", System.currentTimeMillis() - C0WKZ.LIZ);
        C0WKZ.LIZ("self_unpunish_sdk_webView_success", jSONObject);
        this.g = true;
    }

    @Override // X.InterfaceC823370WBo
    public final void LLLFF() {
        this.f = true;
        TransmitHandler transmitHandler = this.d;
        if (transmitHandler != null) {
            transmitHandler.post(new ARunnableS356S0100000_20(this, 16));
        }
    }

    @Override // X.InterfaceC823370WBo
    public final void O() {
        LinkedList<String> linkedList = C0WKZ.LIZIZ;
        JSONArray jSONArray = new JSONArray((Collection) linkedList);
        linkedList.clear();
        C0WKZ.LIZIZ(jSONArray);
        TransmitHandler transmitHandler = this.d;
        if (transmitHandler != null) {
            transmitHandler.post(new ARunnableS356S0100000_20(this, 15));
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        AccountSealDialog accountSealDialog = this.e;
        if (accountSealDialog != null && accountSealDialog.isShowing()) {
            accountSealDialog.dismiss();
        }
        TransmitHandler transmitHandler = this.d;
        if (transmitHandler != null) {
            transmitHandler.postDelayed(new Runnable() { // from class: X.0WCr
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.O();
                }
            }, ImSdkSlowDbOpCostLimitSettings.DEFAULT);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() throws JSONException {
        if (this.g) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("code", 2);
                C823470WBy.LIZ(jSONObject, this.a);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.acc10.v.BdAccountSealActivity", "obacpre6", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.acc10.v.BdAccountSealActivity", "com_bytedance_accountseal_view_BdAccountSealActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.acc10.v.BdAccountSealActivity", "com_bytedance_accountseal_view_BdAccountSealActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // X.InterfaceC823370WBo
    public final void LJJII(String pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        InterfaceC823670WCs interfaceC823670WCs = this.c;
        if (interfaceC823670WCs != null) {
            interfaceC823670WCs.LJJII(pageType);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) throws JSONException {
        boolean z;
        String name = BdAccountSealActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        BdAccountSeal bdAccountSeal = BdAccountSeal.INSTANCE;
        if (bdAccountSeal.getConfig() == null) {
            finish();
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d00c5);
        this.c = C823710WCw.LIZ.remove(Integer.valueOf(getIntent().getIntExtra("request", -1)));
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "BdAccountSealActivity_com_bytedance_accountseal_view_BdAccountSealActivity__onCreate$___twin____mainHandler");
        this.d = transmitHandler;
        RotateAnimation rotateAnimation = new RotateAnimation(0.0f, 360.0f, 1, 0.5f, 1, 0.5f);
        rotateAnimation.setDuration(1000L);
        rotateAnimation.setRepeatCount(-1);
        rotateAnimation.setInterpolator(new LinearInterpolator());
        _$_findCachedViewById(R.id.loading).startAnimation(rotateAnimation);
        SealWebView sealWebView = (SealWebView) _$_findCachedViewById(R.id.container);
        this.b = sealWebView;
        if (sealWebView != null) {
            AccountSealConfig config = bdAccountSeal.getConfig();
            if (config != null && config.LJ == RegionType.REGION_BOE) {
                z = true;
            } else {
                z = false;
            }
            WebSettings settings = sealWebView.getSettings();
            settings.setLoadWithOverviewMode(true);
            settings.setDomStorageEnabled(true);
            settings.setUseWideViewPort(true);
            settings.setSupportZoom(false);
            settings.setAllowFileAccessFromFileURLs(false);
            settings.setLoadsImagesAutomatically(true);
            settings.setDefaultTextEncodingName("utf-8");
            settings.setCacheMode(2);
            settings.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.SINGLE_COLUMN);
            if (z) {
                settings.setMixedContentMode(0);
            }
            sealWebView.setOverScrollMode(2);
            sealWebView.setScrollContainer(false);
            sealWebView.setHorizontalScrollBarEnabled(false);
            sealWebView.setVerticalScrollBarEnabled(false);
            GlobalProxyLancet.com_ss_android_ugc_aweme_bullet_lancet_SSWebViewLancet_setNoNullWebViewClient_com_bytedance_ies_security_lancet_web_WebViewCSRFLancet_setWebViewClient(sealWebView, sealWebView.c);
        }
        SealWebView sealWebView2 = this.b;
        if (sealWebView2 != null) {
            sealWebView2.setCallback(this);
        }
        if (bdAccountSeal.getSettingsManager$seal_cnRelease() != null) {
            C825650WKi.LIZ.LJIIJ(false, new InterfaceC825660WKj() { // from class: X.0WCv
                @Override // X.InterfaceC825660WKj
                public final void LIZ(int i2, long j, String str) throws UnsupportedEncodingException {
                    boolean z2;
                    String string;
                    BdAccountSealActivity bdAccountSealActivity;
                    TransmitHandler transmitHandler2;
                    if (i2 == 200) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    String stringExtra = this.LIZ.getIntent().getStringExtra("uid");
                    String stringExtra2 = this.LIZ.getIntent().getStringExtra("sec_uid");
                    Serializable serializableExtra = this.LIZ.getIntent().getSerializableExtra("theme_mode");
                    if (serializableExtra != null) {
                        BdAccountSeal.NativeThemeMode nativeThemeMode = (BdAccountSeal.NativeThemeMode) serializableExtra;
                        SettingsManager settingsManager$seal_cnRelease = BdAccountSeal.INSTANCE.getSettingsManager$seal_cnRelease();
                        if (settingsManager$seal_cnRelease != null) {
                            C825650WKi c825650WKi = C825650WKi.LIZ;
                            String strLIZJ = C825650WKi.LIZJ("self_unpunish", "url");
                            String strLIZLLL = C825650WKi.LIZLLL("self_unpunish");
                            AccountSealConfig accountSealConfig = settingsManager$seal_cnRelease.LIZ;
                            String strEncode = accountSealConfig.LJIILJJIL;
                            String strEncode2 = accountSealConfig.LJIILIIL;
                            try {
                                strLIZLLL = URLEncoder.encode(strLIZLLL, "utf-8");
                                strEncode = URLEncoder.encode(strEncode, "utf-8");
                                strEncode2 = URLEncoder.encode(strEncode2, "utf-8");
                            } catch (UnsupportedEncodingException e) {
                                CatcherTrace.reportThrowable(e, "c.b.acc10.dom.SettingsManager", "apurp", "java/io/UnsupportedEncodingException", ProfileManager.VERSION);
                            }
                            StringBuilder sb = new StringBuilder(strLIZJ + "?");
                            sb.append("aid=");
                            sb.append(settingsManager$seal_cnRelease.LIZ.LIZ);
                            sb.append("&app_name=");
                            sb.append(settingsManager$seal_cnRelease.LIZ.LJII);
                            sb.append("&ch=null&os_type=0&sdk_version=");
                            settingsManager$seal_cnRelease.LIZ.getClass();
                            settingsManager$seal_cnRelease.LIZ.getClass();
                            sb.append(settingsManager$seal_cnRelease.LIZ.LJIIL);
                            sb.append("&iid=");
                            sb.append(settingsManager$seal_cnRelease.LIZ.LIZLLL);
                            sb.append("&vc=");
                            sb.append(settingsManager$seal_cnRelease.LIZ.LJFF);
                            sb.append("&os_name=");
                            sb.append(settingsManager$seal_cnRelease.LIZ.LJIILLIIL);
                            sb.append("&os_version=");
                            sb.append(settingsManager$seal_cnRelease.LIZ.LJIILL);
                            sb.append("&did=");
                            sb.append(settingsManager$seal_cnRelease.LIZ.LIZJ);
                            sb.append("&region=");
                            sb.append(settingsManager$seal_cnRelease.LIZ.LJ.getRegion());
                            sb.append("&device_brand=");
                            sb.append(strEncode);
                            sb.append("&device_model=");
                            sb.append(strEncode2);
                            sb.append("&host=");
                            sb.append(strLIZLLL);
                            if (!TextUtils.isEmpty(stringExtra)) {
                                sb.append("&uid=");
                                sb.append(stringExtra);
                            }
                            if (!TextUtils.isEmpty(stringExtra2)) {
                                sb.append("&sec_uid=");
                                sb.append(stringExtra2);
                            }
                            sb.append("&douyin_theme_mode=");
                            sb.append(nativeThemeMode.getValue());
                            string = sb.toString();
                        } else {
                            string = null;
                        }
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("getSettings result:");
                        sb2.append(z2);
                        sb2.append(" ,url:");
                        sb2.append(string);
                        StringBuilderCache.release(sb2);
                        if (string != null && (transmitHandler2 = (bdAccountSealActivity = this.LIZ).d) != null) {
                            transmitHandler2.post(new ARunnableS45S1100000_20(bdAccountSealActivity, string, 1));
                            return;
                        }
                        return;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type com.bytedance.accountseal.BdAccountSeal.NativeThemeMode");
                }
            });
        }
        this.a = new C0WBX(this, this.b);
    }

    @Override // X.InterfaceC823370WBo
    public final void G0(int i2, String str) {
        InterfaceC823670WCs interfaceC823670WCs = this.c;
        if (interfaceC823670WCs != null) {
            interfaceC823670WCs.onResult(i2, str);
        }
        TransmitHandler transmitHandler = this.d;
        if (transmitHandler != null) {
            transmitHandler.post(new ARunnableS356S0100000_20(this, 14));
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("收到了unblockResult:");
        sb.append(i2);
        sb.append(", extra:");
        sb.append(str);
        StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC823370WBo
    public final void H1(C823480WBz call, JSONObject config) {
        InterfaceC296550Bd4 interfaceC296550Bd4;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(call, "call");
        AccountSealDialog accountSealDialog = this.e;
        if (accountSealDialog != null && accountSealDialog.isShowing()) {
            accountSealDialog.dismiss();
        }
        AccountSealConfig config2 = BdAccountSeal.INSTANCE.getConfig();
        if (config2 != null && (interfaceC296550Bd4 = config2.LJIIIZ) != null) {
            interfaceC296550Bd4.LIZ(this, config, new C291980BPt(call));
            return;
        }
        AccountSealDialog accountSealDialog2 = new AccountSealDialog(this, config, call);
        this.e = accountSealDialog2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(accountSealDialog2);
    }

    @Override // X.InterfaceC823370WBo
    public final void LJJLIIIJLLLLLLLZ(int i2, String description) throws JSONException {
        Intrinsics.checkNotNullParameter(description, "description");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("code", i2);
        jSONObject.put("msg", description);
        jSONObject.put("duration", System.currentTimeMillis() - C0WKZ.LIZ);
        C0WKZ.LIZ("self_unpunish_sdk_webView_fail", jSONObject);
        G0(4, null);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i2, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i2);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), BdAccountSealActivity.class.getName(), null);
        }
        return super.onKeyDown(i2, keyEvent);
    }

    @Override // X.InterfaceC823370WBo
    public final void LJZI(String verifyType, String str, String str2, String str3, C823480WBz call) {
        Intrinsics.checkNotNullParameter(verifyType, "verifyType");
        Intrinsics.checkNotNullParameter(call, "call");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("收到了invokeVerify,verifyType:");
        sb.append(verifyType);
        sb.append(", scene:");
        sb.append(str2);
        sb.append(", callbackId:");
        sb.append(call.LIZLLL);
        sb.append(",params:");
        sb.append(str);
        StringBuilderCache.release(sb);
        Iterator<IProcessor> it = BdAccountSeal.INSTANCE.getProcessors$seal_cnRelease().iterator();
        while (it.hasNext()) {
            IProcessor next = it.next();
            if (!next.process(this, verifyType, str, str2, str3, call)) {
                Intrinsics.areEqual(next, BdAccountSeal.INSTANCE.getProcessors$seal_cnRelease().getLast());
            } else {
                return;
            }
        }
    }
}
