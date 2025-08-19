package X;

import android.content.res.Configuration;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livehostapi.business.depend.share.ShareParams;
import com.bytedance.android.livehostapi.business.depend.share.ShareScreenOrientation;
import com.bytedance.android.livesdk.chatroom.event.LiveEvent;
import com.bytedance.android.livesdk.chatroom.ui.VideoViewParams;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.vs.model.MatchShareParam;
import com.bytedance.android.livesdk.vs.model.PublishParam;
import com.bytedance.android.livesdk.vs.model.SearchPanelParam;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0s6F, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public abstract class AbstractActivityC1618080s6F extends AppCompatActivity {
    public C1302750jte a;
    public C1297800jlf b;
    public AtomicBoolean c;
    public MatchShareParam d;

    public abstract C1297800jlf X3();

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        RxBus.LIZJ().LIZ(new LiveEvent(47));
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.sha36", "com_bytedance_android_live_ShareBaseActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        RxBus.LIZJ().LIZ(new LiveEvent(48));
        RxBus.LIZJ().LIZ(new LiveEvent(56));
        AtomicBoolean atomicBoolean = this.c;
        if (atomicBoolean != null) {
            if (atomicBoolean.get()) {
                RxBus.LIZJ().LIZ(new C1139804Rd(1, "source_landscape_match_share", 0));
            } else {
                RxBus.LIZJ().LIZ(new C1139804Rd(2, "source_landscape_match_share", 0));
            }
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            try {
                PadCommonServiceImpl.LIZJ().setOrientationForBehind(this, configuration);
            } catch (ClassCastException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.sha36", "INVOKESPECIAL_com_bytedance_android_live_ShareBaseActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onConfigurationChanged", "java/lang/ClassCastException", ProfileManager.VERSION);
                ALog.e("PadLancet", "setOrientationForBehind error:can't cast to Activity");
            }
        }
        if (this.a != null) {
            if (configuration.orientation == 2) {
                this.b.c.postValue(Integer.valueOf(ShareScreenOrientation.Landscape.getStatus()));
            } else {
                this.b.c.postValue(Integer.valueOf(ShareScreenOrientation.Portrait.getStatus()));
            }
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        C1505605oB.LIZJ(getWindow());
        if (this.d == null) {
            this.d = C1617850s5s.LIZ;
        }
        RxBus.LIZJ().LIZ(new LiveEvent(47));
        RxBus.LIZJ().LIZ(new LiveEvent(32));
        this.b = X3();
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        if (C1618010s68.LIZ.getValue().booleanValue()) {
            PluginProperty<String> pluginProperty = LivePluginProperties.MATCH_MOMENT_SHARE_DATA;
            String json = GsonProtectorUtils.toJson(GsonHelper.get(), this.d);
            pluginProperty.getClass();
            C289910BHu.LJ(pluginProperty, json);
            return;
        }
        bundle.putString("KEY_SHARE_PARAM_ENTER_FROM", this.d.a);
        bundle.putString("KEY_SHARE_PARAM_ORIGIN_COLLECT_ID", this.d.b);
        bundle.putParcelableArrayList("KEY_SHARE_PARAM_TOTAL_COLLECTION", (ArrayList) this.d.d);
        bundle.putParcelable("KEY_SHARE_PARAM_VIDEO_PARAM", this.d.e);
        bundle.putLong("KEY_SHARE_PARAM_RECORD_DURATION", this.d.h);
        bundle.putString("KEY_SHARE_PARAM_FINAL_SHARE_COLLECTION_ID", this.d.c);
        bundle.putString("KEY_CONTENT_TYPE", this.d.f6917m);
        bundle.putSerializable("KEY_SHARE_LOG_PARAM", this.d.n);
        if (C1621630sBy.LJJIIZI()) {
            bundle.putInt("KEY_SHARE_PARAM_INDEX", this.d.k);
        } else {
            bundle.putInt("KEY_SHARE_PARAM_INDEX", 1);
        }
        try {
            bundle.putString("KEY_SHARE_PARAM_EPISODE", GsonHelper.get().toJson(this.d.g, Episode.class));
            bundle.putString("KEY_SHARE_PARAM_ROOM", GsonHelper.get().toJson(this.d.getRoom(), Room.class));
            bundle.putString("KEY_SEARCH_PANEL_PARAM", GsonHelper.get().toJson(this.d.j, SearchPanelParam.class));
            bundle.putString("KEY_PUBLISH_PARAM", GsonHelper.get().toJson(this.d.l, PublishParam.class));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.sha36", "osains1sta1", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @Override // android.app.Activity
    public final void onRestoreInstanceState(Bundle bundle) {
        super.onRestoreInstanceState(bundle);
        if (C1618010s68.LIZ.getValue().booleanValue()) {
            try {
                this.d = (MatchShareParam) GsonHelper.get().fromJson(LivePluginProperties.MATCH_MOMENT_SHARE_DATA.LIZ(), new TypeToken<ShareParams>() { // from class: X.0s6I
                }.getType());
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.sha36", "ores7ins1sta1", "java/lang/Exception", ProfileManager.VERSION);
                ALogger.e("ShareBaseActivity", e.getMessage());
                finish();
                return;
            }
        }
        MatchShareParam matchShareParam = C1617850s5s.LIZ;
        this.d = matchShareParam;
        if (matchShareParam == null) {
            MatchShareParam matchShareParam2 = new MatchShareParam();
            C1617850s5s.LIZ = matchShareParam2;
            this.d = matchShareParam2;
        }
        this.d.a = bundle.getString("KEY_SHARE_PARAM_ENTER_FROM");
        this.d.b = bundle.getString("KEY_SHARE_PARAM_ORIGIN_COLLECT_ID");
        this.d.d = bundle.getParcelableArrayList("KEY_SHARE_PARAM_TOTAL_COLLECTION");
        this.d.e = (VideoViewParams) bundle.getParcelable("KEY_SHARE_PARAM_VIDEO_PARAM");
        this.d.h = bundle.getLong("KEY_SHARE_PARAM_RECORD_DURATION");
        this.d.c = bundle.getString("KEY_SHARE_PARAM_FINAL_SHARE_COLLECTION_ID");
        this.d.k = bundle.getInt("KEY_SHARE_PARAM_INDEX");
        MatchShareParam matchShareParam3 = this.d;
        String string = bundle.getString("KEY_CONTENT_TYPE", "");
        matchShareParam3.getClass();
        Intrinsics.checkNotNullParameter(string, "<set-?>");
        matchShareParam3.f6917m = string;
        try {
            if (bundle.getSerializable("KEY_SHARE_LOG_PARAM") != null) {
                MatchShareParam matchShareParam4 = this.d;
                HashMap<String, String> map = (HashMap) bundle.getSerializable("KEY_SHARE_LOG_PARAM");
                matchShareParam4.getClass();
                Intrinsics.checkNotNullParameter(map, "<set-?>");
                matchShareParam4.n = map;
            }
            Type type = new TypeToken<Episode>() { // from class: X.0s6G
            }.getType();
            this.d.g = (Episode) GsonHelper.get().fromJson(bundle.getString("KEY_SHARE_PARAM_EPISODE"), type);
            this.d.setRoom((IRoom) GsonHelper.get().fromJson(bundle.getString("KEY_SHARE_PARAM_ROOM"), new TypeToken<Room>() { // from class: X.0s6H
            }.getType()));
            Type type2 = new TypeToken<SearchPanelParam>() { // from class: X.0s5y
            }.getType();
            this.d.j = (SearchPanelParam) GsonHelper.get().fromJson(bundle.getString("KEY_SEARCH_PANEL_PARAM"), type2);
            Type type3 = new TypeToken<PublishParam>() { // from class: X.0s5z
            }.getType();
            if (GsonHelper.get().fromJson(bundle.getString("KEY_SEARCH_PANEL_PARAM"), type3) != null) {
                MatchShareParam matchShareParam5 = this.d;
                PublishParam publishParam = (PublishParam) GsonHelper.get().fromJson(bundle.getString("KEY_SEARCH_PANEL_PARAM"), type3);
                matchShareParam5.getClass();
                Intrinsics.checkNotNullParameter(publishParam, "<set-?>");
                matchShareParam5.l = publishParam;
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.l.sha36", "ores7ins1sta1", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
    }

    public final void W3(Boolean bool, C1302750jte c1302750jte) {
        if (this.d == null) {
            finish();
            return;
        }
        if (getSupportFragmentManager().findFragmentById(R.id.hkp) != null) {
            return;
        }
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.replace(R.id.hkp, c1302750jte);
        if (bool.booleanValue()) {
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        } else {
            fragmentTransactionBeginTransaction.commit();
        }
    }
}
