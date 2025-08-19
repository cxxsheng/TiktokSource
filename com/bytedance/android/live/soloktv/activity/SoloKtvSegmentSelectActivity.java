package com.bytedance.android.live.soloktv.activity;

import X.C071K;
import X.C071L;
import X.C1261510ip8;
import X.C1261570ipE;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.live.soloktv.BaseSoloKtvActivity;
import com.bytedance.android.live.soloktv.fragment.SoloKtvSegmentSelectFragment;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class SoloKtvSegmentSelectActivity extends BaseSoloKtvActivity {
    public static Bitmap d;
    public SoloKtvSegmentSelectFragment c;

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() throws IllegalStateException {
        MediaPlayer mediaPlayer;
        super.onBackPressed();
        SoloKtvSegmentSelectFragment soloKtvSegmentSelectFragment = this.c;
        if (soloKtvSegmentSelectFragment != null && (mediaPlayer = soloKtvSegmentSelectFragment.p) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_MediaPlayerLancet_stop(mediaPlayer);
        }
    }

    @Override // com.bytedance.android.live.soloktv.BaseSoloKtvActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.bytedance.android.live.soloktv.BaseSoloKtvActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.bytedance.android.live.soloktv.BaseSoloKtvActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.l.sol.act.SoloKtvSegmentSelectActivity", "com_bytedance_android_live_soloktv_activity_SoloKtvSegmentSelectActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.l.sol.act.SoloKtvSegmentSelectActivity", "com_bytedance_android_live_soloktv_activity_SoloKtvSegmentSelectActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.android.live.soloktv.BaseSoloKtvActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        SoloKtvSegmentSelectFragment soloKtvSegmentSelectFragment;
        View viewFindViewById;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        String name = SoloKtvSegmentSelectActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, 128);
        }
        Window window2 = getWindow();
        if (window2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window2, 67108864);
        }
        Window window3 = getWindow();
        if (window3 != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window3)) != null) {
            C071L c071l = C071K.LIZJ;
            c071l.LIZ();
            c071l.LIZ();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, OpenOptimizeTakePhotoMaxH.OPTION_H);
        }
        Window window4 = getWindow();
        if (window4 != null) {
            C071K.LIZJ.LIZ();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window4, Integer.MIN_VALUE);
        }
        Window window5 = getWindow();
        if (window5 != null) {
            window5.setStatusBarColor(0);
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d416f);
        Bitmap bitmap = d;
        if (bitmap != null && (viewFindViewById = findViewById(R.id.whl)) != null) {
            viewFindViewById.setBackground(new BitmapDrawable(getResources(), bitmap));
        }
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            String lyricUrl = extras.getString("arg_lyrics_url", "");
            long j = extras.getLong("arg_song_id", 0L);
            int i = extras.getInt("arg_lyric_type", 3);
            long j2 = extras.getLong("arg_start_time", 0L);
            long j3 = extras.getLong("arg_end_time", 0L);
            long j4 = extras.getLong("arg_duration", 0L);
            String title = extras.getString("arg_title", "");
            String string = extras.getString("arg_lyrics_path");
            String string2 = extras.getString("arg_play_file_path");
            boolean z = extras.getBoolean("ARG_IS_DANGEROUS_COPYRIGHT_SONG");
            Fragment fragmentFindFragmentByTag = getSupportFragmentManager().findFragmentByTag("SoloKtvSegmentSelectFragment");
            if (!(fragmentFindFragmentByTag instanceof SoloKtvSegmentSelectFragment) || (soloKtvSegmentSelectFragment = (SoloKtvSegmentSelectFragment) fragmentFindFragmentByTag) == null) {
                int i2 = SoloKtvSegmentSelectFragment.u;
                Intrinsics.checkNotNull(lyricUrl);
                Intrinsics.checkNotNull(title);
                Intrinsics.checkNotNullParameter(lyricUrl, "lyricUrl");
                Intrinsics.checkNotNullParameter(title, "title");
                soloKtvSegmentSelectFragment = new SoloKtvSegmentSelectFragment();
                Bundle bundle2 = new Bundle();
                bundle2.putString("arg_lyrics_url", lyricUrl);
                bundle2.putLong("arg_song_id", j);
                bundle2.putLong("arg_duration", j4);
                bundle2.putInt("arg_lyrics_url", i);
                bundle2.putLong("arg_start_time", j2);
                bundle2.putLong("arg_end_time", j3);
                bundle2.putString("arg_title", title);
                bundle2.putString("arg_lyrics_path", string);
                bundle2.putString("arg_play_file_path", string2);
                bundle2.putBoolean("ARG_IS_DANGEROUS_COPYRIGHT_SONG", z);
                soloKtvSegmentSelectFragment.setArguments(bundle2);
            }
            this.c = soloKtvSegmentSelectFragment;
            FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
            SoloKtvSegmentSelectFragment soloKtvSegmentSelectFragment2 = this.c;
            Intrinsics.checkNotNull(soloKtvSegmentSelectFragment2);
            fragmentTransactionBeginTransaction.replace(R.id.hkp, soloKtvSegmentSelectFragment2, "SoloKtvSegmentSelectFragment");
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), SoloKtvSegmentSelectActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
