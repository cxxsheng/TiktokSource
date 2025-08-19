package X;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.LocationStateOptAB;
import com.ss.android.ugc.aweme.ml.api.MLCommonService;
import com.ss.android.ugc.aweme.plugin.xground.player.api.CloudGameInfo;
import com.ss.android.ugc.aweme.plugin.xground.player.api.CloudGamePlayer;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.LocationStateHelper;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.utils.VideoBrightHelper;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0jn7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public abstract class AbstractActivityC1298700jn7 extends AppCompatActivity {
    public static AbstractActivityC1298700jn7 d;
    public CloudGameInfo a;
    public CloudGamePlayer b;
    public CloudGameInfo c;

    public void Y3() {
    }

    public void Z3(CloudGameInfo cloudGameInfo) {
        Intrinsics.checkNotNullParameter(cloudGameInfo, "cloudGameInfo");
    }

    public void a4(CloudGameInfo cloudGameInfo) {
        Intrinsics.checkNotNullParameter(cloudGameInfo, "cloudGameInfo");
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        d = null;
        super.onDestroy();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.plu.xg.gro4.ui.BaseGroundPlayActivity", "com_ss_android_ugc_aweme_plugin_xground_ground_ui_BaseGroundPlayActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        CloudGamePlayer cloudGamePlayer = this.b;
        if (cloudGamePlayer != null) {
            cloudGamePlayer.dispatchKeyEvent(keyEvent);
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    public void X3(CloudGameInfo cloudGameInfo) {
        int i;
        Intrinsics.checkNotNullParameter(cloudGameInfo, "cloudGameInfo");
        this.a = cloudGameInfo;
        if (cloudGameInfo.isLandScape()) {
            i = 1;
        } else {
            i = 0;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_setRequestedOrientation(this, i ^ 1);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        C1485205kt.LIZ(this);
        super.onCreate(bundle);
        if (!W3(getIntent())) {
            TrackerAttributionWrapper.mobClickHelperOnEventV3("cl_g_enter_fail", (Map<String, String>) MapsKt__MapsKt.mutableMapOf(TuplesKt.to("fail_reason", "params_parse_failed")), "com.ss.android.ugc.aweme.plugin.xground.ground.ui.BaseGroundPlayActivity", "com.ss.android.ugc.aweme.plugin.xground.ground.ui.BaseGroundPlayActivity", "com_ss_android_ugc_aweme_plugin_xground_ground_ui_BaseGroundPlayActivity__onCreate$___twin___", "(Landroid/os/Bundle;)V", "0");
            finish();
        }
        d = this;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z) {
        if (LocationStateOptAB.isCacheEnable()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("window-focus: ");
            sb.append(z);
            LocationStateHelper.dispatchStateChanged(StringBuilderCache.release(sb));
        }
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            super.onWindowFocusChanged(z);
            if (z) {
                C1485205kt.LIZ(this);
                return;
            }
            return;
        }
        if (PlayerSettingCenter.getHandleBrightOnWindowFocusChanged()) {
            VideoBrightHelper.getInstance().recoverSystemAdjust(this, z);
        }
        MLCommonService.instance().onWindowFocusChanged(this, z);
        SplashAdServices.getSplashServiceV2().onWindowFocusChanged(this, z);
        super.onWindowFocusChanged(z);
        if (!z) {
            return;
        }
        C1485205kt.LIZ(this);
    }

    public final boolean W3(Intent intent) {
        String string;
        boolean z;
        String string2;
        String id;
        String string3;
        String enterFrom = null;
        if (intent != null) {
            Bundle extras = intent.getExtras();
            if (extras != null) {
                string = extras.getString("cloud_game_info");
            } else {
                string = null;
            }
            Bundle extras2 = intent.getExtras();
            if (extras2 != null && (string3 = extras2.getString("cloud_game_is_boe")) != null) {
                z = Boolean.parseBoolean(string3);
            } else {
                z = false;
            }
            if (StringUtilsKt.isNonNullOrEmpty(string)) {
                try {
                    JSONObject jSONObject = new JSONObject(string);
                    String strOptString = jSONObject.optString("id");
                    String strOptString2 = jSONObject.optString(MiPushMessage.KEY_EXTRA);
                    Intrinsics.checkNotNull(strOptString);
                    CloudGameInfo cloudGameInfo = new CloudGameInfo(strOptString, strOptString2, z);
                    Bundle extras3 = intent.getExtras();
                    if (extras3 != null) {
                        string2 = extras3.getString("core");
                    } else {
                        string2 = null;
                    }
                    cloudGameInfo.LJIIJ = string2;
                    CloudGameInfo cloudGameInfo2 = this.a;
                    if (cloudGameInfo2 != null) {
                        id = cloudGameInfo2.getId();
                    } else {
                        id = null;
                    }
                    if (!TextUtils.equals(id, cloudGameInfo.getId())) {
                        if (this.a == null) {
                            X3(cloudGameInfo);
                            return true;
                        }
                        CloudGameInfo cloudGameInfo3 = this.c;
                        if (cloudGameInfo3 != null && !TextUtils.equals(cloudGameInfo3.getId(), cloudGameInfo.getId())) {
                            Z3(cloudGameInfo);
                            return true;
                        }
                        X3(cloudGameInfo);
                        return true;
                    }
                    CloudGameInfo cloudGameInfo4 = this.a;
                    if (cloudGameInfo4 != null) {
                        enterFrom = cloudGameInfo4.getEnterFrom();
                    }
                    if (!TextUtils.equals(enterFrom, cloudGameInfo.getEnterFrom())) {
                        a4(cloudGameInfo);
                    }
                    Y3();
                    return true;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.plu.xg.gro4.ui.bas151", "prp", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }
        return false;
    }
}
