package X;

import android.os.Bundle;
import android.os.SystemClock;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.dsp.MDPageKey;
import com.ss.android.ugc.aweme.dsp.MusicDspActivity;
import com.ss.android.ugc.aweme.external.DspParam;
import com.ss.android.ugc.aweme.miniluna.util.lunaactivitytracker.MiniLunaSceneTracker;
import com.ss.android.ugc.aweme.miniluna.vip.TrackVipListener;
import com.ss.android.ugc.aweme.player.player.PageContext;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Stack;
import org.json.JSONException;

/* renamed from: X.1Ajy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public abstract class AbstractActivityC2192071Ajy extends AmeSSActivity {
    public long a = -1;
    public MDPageKey b;
    public PageContext c;
    public DspParam d;
    public boolean e;
    public boolean f;

    public abstract PageContext X3();

    public boolean Y3() {
        return this instanceof MusicDspActivity;
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity
    public final boolean enableAudioFocusIntercept() {
        return false;
    }

    public boolean a4() {
        return this.e;
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        StatusBarUtils.setTransparentSystemUI(this);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        this.f = false;
        super.onPause();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        this.f = true;
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public void finish() {
        MDPageKey mDPageKey;
        if ((this instanceof InterfaceC2192081Ajz) && a4() && (mDPageKey = this.b) != null) {
            Stack<MDPageKey> stack = C2193161Alj.LIZ;
            C2193161Alj.LIZ.remove(mDPageKey);
        }
        super.finish();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        CommentService.LIZ.getClass();
        if (CommentServiceImpl.LLLL().LJJLJ(this)) {
            return;
        }
        super.onBackPressed();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ds.com.arc.MusicDspBaseActivity", "com_ss_android_ugc_aweme_dsp_common_arch_MusicDspBaseActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() throws JSONException {
        if (Y3() && this.a > 0) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("page", "dsp");
            eventMapBuilderNewBuilder.appendParam("duration", SystemClock.elapsedRealtime() - this.a);
            Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
            TrackerAttributionWrapper.mobClickHelperOnEventV3("dsp_stay_time", mapBuilder, "com.ss.android.ugc.aweme.dsp.common.arch.MusicDspBaseActivity", "com.ss.android.ugc.aweme.dsp.common.arch.MusicDspBaseActivity", "logPagStayTime", "()V", "0");
            C19813712Xk.LIZIZ.LIZJ("dsp_stay_time:" + mapBuilder, null);
        }
        MiniLunaSceneTracker.LIZIZ.getValue().LIZ(hashCode());
        TrackVipListener.b.getValue().LIZ();
        super.onDestroy();
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0172  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean Z3() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 385
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractActivityC2192071Ajy.Z3():boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        InterfaceC2192081Ajz interfaceC2192081Ajz;
        MDPageKey mDPageKeyT1;
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        this.d = (DspParam) getIntent().getParcelableExtra("EXTRA_KEY_DSP_PARAM");
        this.e = getIntent().getBooleanExtra("intent_key_is_root", false);
        super.onCreate(bundle);
        this.a = SystemClock.elapsedRealtime();
        if ((this instanceof InterfaceC2192081Ajz) && a4() && (mDPageKeyT1 = (interfaceC2192081Ajz = (InterfaceC2192081Ajz) this).T1()) != null) {
            Stack<MDPageKey> stack = C2193161Alj.LIZ;
            Stack<MDPageKey> stack2 = C2193161Alj.LIZ;
            if (stack2.contains(mDPageKeyT1)) {
                stack2.remove(mDPageKeyT1);
            }
            stack2.push(mDPageKeyT1);
            C2191621AjF.LIZ(mDPageKeyT1).LIZIZ = interfaceC2192081Ajz.getPlayerManager();
        }
        this.b = C2193161Alj.LIZ();
        this.c = X3();
        MiniLunaSceneTracker value = MiniLunaSceneTracker.LIZIZ.getValue();
        int iHashCode = hashCode();
        synchronized (value) {
            ((Set) value.LIZ.getValue()).add(Integer.valueOf(iHashCode));
        }
    }
}
