package com.bytedance.android.livesdk.chatroom.end;

import X.C1261510ip8;
import X.C1261570ipE;
import X.C1505605oB;
import X.C950980akH;
import Y.ACListenerS0S1200000_2;
import Y.ACListenerS40S0100000_2;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.chatroom.backtrack.LiveVideoPreviewView;
import com.bytedance.android.livesdk.chatroom.backtrack.OnVideoPlayListener;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes23.dex */
public final class LandscapeFullPlayVideoActivity extends AppCompatActivity {
    public static final /* synthetic */ int a = 0;

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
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

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.li.ch.end.LandscapeFullPlayVideoActivity", "com_bytedance_android_livesdk_chatroom_end_LandscapeFullPlayVideoActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.li.ch.end.LandscapeFullPlayVideoActivity", "com_bytedance_android_livesdk_chatroom_end_LandscapeFullPlayVideoActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        HashMap mapLJIIIIZZ;
        String name = LandscapeFullPlayVideoActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        C1505605oB.LIZ(getWindow());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(getWindow(), 1024);
        C1505605oB.LIZ(getWindow());
        Window window = getWindow();
        if (window != null) {
            C1505605oB.LIZIZ(window, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window), 0);
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d3b41);
        View viewFindViewById = findViewById(R.id.hqa);
        if (viewFindViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS40S0100000_2(this, 551));
        }
        final LiveVideoPreviewView liveVideoPreviewView = (LiveVideoPreviewView) findViewById(R.id.hqk);
        if (liveVideoPreviewView != null) {
            final int intExtra = getIntent().getIntExtra("position", 0);
            String stringExtra = getIntent().getStringExtra("play_url");
            String stringExtra2 = getIntent().getStringExtra("click_event");
            String stringExtra3 = getIntent().getStringExtra("click_event_params");
            if (stringExtra3 != null) {
                mapLJIIIIZZ = C950980akH.LJIIIIZZ(stringExtra3);
            } else {
                mapLJIIIIZZ = null;
            }
            TimonTransmit.android_view_View_post(liveVideoPreviewView, new Runnable() { // from class: X.05o8
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    int iMin = Math.min(UIUtils.getScreenWidth(C1621630sBy.LJI()), UIUtils.getScreenHeight(C1621630sBy.LJI()));
                    int measuredWidth = liveVideoPreviewView.getMeasuredWidth();
                    liveVideoPreviewView.setViewSize(measuredWidth, Math.min((int) (((measuredWidth * 1.0f) / 343) * 192), iMin));
                }
            });
            if (stringExtra != null && stringExtra.length() > 0) {
                liveVideoPreviewView.setDataSource(stringExtra);
            }
            liveVideoPreviewView.setRadius(UtilityKotlinExtentionsKt.LJIIJ(2));
            liveVideoPreviewView.setViewBg(null);
            liveVideoPreviewView.setTimeVisible(4);
            liveVideoPreviewView.isAutoPlay = true;
            liveVideoPreviewView.enableSeekBar(false);
            liveVideoPreviewView.proxyOnClickToPause = new ACListenerS0S1200000_2(mapLJIIIIZZ, this, stringExtra2, 6);
            liveVideoPreviewView.playListener = new OnVideoPlayListener() { // from class: X.05o9
                @Override // com.bytedance.android.livesdk.chatroom.backtrack.OnVideoPlayListener
                public final void onError(String reason) {
                    Intrinsics.checkNotNullParameter(reason, "reason");
                }

                @Override // com.bytedance.android.livesdk.chatroom.backtrack.OnVideoPlayListener
                public final void onPrepared() {
                    int i = intExtra;
                    if (i > 0) {
                        liveVideoPreviewView.seekVideo(i);
                    }
                }
            };
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), LandscapeFullPlayVideoActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
