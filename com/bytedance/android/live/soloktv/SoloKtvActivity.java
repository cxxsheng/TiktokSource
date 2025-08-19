package com.bytedance.android.live.soloktv;

import X.AbstractC270850Aci;
import X.C071K;
import X.C0C07;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1446110ncs;
import X.C1606010rmm;
import X.C183P;
import X.C183Q;
import X.C289910BHu;
import X.C291160BMp;
import X.C291170BMq;
import X.C313670CBe;
import X.C442650HHg;
import X.C652510Pbq;
import X.C652710PcA;
import X.C653540PdV;
import X.C653580PdZ;
import X.C654920Pfj;
import X.C655530Pgi;
import X.C656220Php;
import X.C658210Pl2;
import X.C662830PsU;
import X.C951570alE;
import X.InterfaceC1162704Zy;
import X.InterfaceC1591810rPs;
import X.InterfaceC1702506eq;
import X.InterfaceC2270621DnN;
import X.InterfaceC655600Pgp;
import Y.AConsumerS102S0100000_15;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.Window;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.ktv.common.karaokestation.model.FirstLevelTab;
import com.bytedance.android.live.soloktv.karaokestation.SoloKtvOrderSongDataContext;
import com.bytedance.android.live.soloktv.karaokestation.model.AddSongSourceType;
import com.bytedance.android.live.soloktv.karaokestation.view.SoloKtvHomeFragment;
import com.bytedance.android.live.soloktv.karaokestation.viewmodel.SoloKtvOrderSongViewModel;
import com.bytedance.android.livehostapi.foundation.depend.NewPluginType;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.realx.base.ContextUtils;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* loaded from: classes8.dex */
public final class SoloKtvActivity extends BaseSoloKtvActivity {
    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        super.onBackPressed();
    }

    @Override // com.bytedance.android.live.soloktv.BaseSoloKtvActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.bytedance.android.live.soloktv.BaseSoloKtvActivity, android.app.Activity
    public final void finish() {
        boolean zBooleanValue;
        ILivePlayerClient currentClient;
        Boolean boolIsAnchor;
        super.finish();
        boolean z = C653540PdV.LIZ;
        if (C1606010rmm.LIZIZ != null && z) {
            InterfaceC1591810rPs interfaceC1591810rPsLJ = C313670CBe.LJ();
            if (interfaceC1591810rPsLJ != null && (boolIsAnchor = interfaceC1591810rPsLJ.isAnchor()) != null) {
                zBooleanValue = boolIsAnchor.booleanValue();
            } else {
                zBooleanValue = false;
            }
            boolean zLIZ = C658210Pl2.LIZ();
            if (!zBooleanValue && !zLIZ && (currentClient = C662830PsU.a.getCurrentClient()) != null) {
                currentClient.unmute("SoloKtvActivity.finish");
            }
        }
    }

    @Override // com.bytedance.android.live.soloktv.BaseSoloKtvActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        boolean zBooleanValue;
        ILivePlayerClient currentClient;
        Boolean boolIsAnchor;
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        if (C1606010rmm.LIZIZ != null) {
            InterfaceC1591810rPs interfaceC1591810rPsLJ = C313670CBe.LJ();
            if (interfaceC1591810rPsLJ != null && (boolIsAnchor = interfaceC1591810rPsLJ.isAnchor()) != null) {
                zBooleanValue = boolIsAnchor.booleanValue();
            } else {
                zBooleanValue = false;
            }
            boolean zLIZ = C658210Pl2.LIZ();
            if (!zBooleanValue && !zLIZ && (currentClient = C662830PsU.a.getCurrentClient()) != null) {
                currentClient.mute("SoloKtvActivity.onResume");
            }
        }
    }

    @Override // com.bytedance.android.live.soloktv.BaseSoloKtvActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.l.sol.sol11", "com_bytedance_android_live_soloktv_SoloKtvActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.l.sol.sol11", "com_bytedance_android_live_soloktv_SoloKtvActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.android.live.soloktv.BaseSoloKtvActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        MusicPanel value;
        super.onDestroy();
        C654920Pfj.c = "0";
        HashMap map = new HashMap();
        C653580PdZ.G.getClass();
        map.put("duration", String.valueOf(C652510Pbq.LIZ().d));
        String str = C652510Pbq.LIZ().f;
        if (str == null) {
            str = "";
        }
        map.put("leave_page", str);
        C652510Pbq.LIZ().d = 0L;
        C652510Pbq.LIZ().e = null;
        C652710PcA.LJJI(false, map);
        InterfaceC1162704Zy<MusicPanel> interfaceC1162704ZyAl1 = C652510Pbq.LIZ().al1();
        if (interfaceC1162704ZyAl1 != null && (value = interfaceC1162704ZyAl1.getValue()) != null) {
            map.put("from_request_type", value.getFromRequestType());
        }
        MiddlewareLiveLogger.inst().sendLog("livesdk_solo_ktv_duration", map, IRoom.class);
        MiddlewareLiveLogger.inst().removeSendLogFilter("SoloParamLogInjectorId");
        C652510Pbq.LIZ().h = null;
        C652510Pbq.LIZ().el1("");
    }

    @Override // com.bytedance.android.live.soloktv.BaseSoloKtvActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) throws NumberFormatException {
        String str;
        String str2;
        C655530Pgi c655530Pgi;
        Object obj;
        String str3;
        Object obj2;
        Long l;
        long jLongValue;
        Object obj3;
        int i;
        Object obj4;
        String str4;
        Object obj5;
        long j;
        Object obj6;
        Object obj7;
        String str5;
        Object obj8;
        String str6;
        String str7;
        String str8;
        String str9;
        String name = SoloKtvActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        if (C1606010rmm.LIZIZ == null) {
            finish();
            return;
        }
        getWindow().setSoftInputMode(32);
        Window window = getWindow();
        if (window != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 67108864);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()), 8192);
        Window window2 = getWindow();
        if (window2 != null) {
            C071K.LIZJ.LIZ();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window2, Integer.MIN_VALUE);
        }
        Window window3 = getWindow();
        if (window3 != null) {
            window3.setStatusBarColor(0);
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d0165);
        C655530Pgi c655530PgiLIZ = null;
        try {
            Bundle extras = getIntent().getExtras();
            if (extras != null) {
                obj = extras.get("source");
            } else {
                obj = null;
            }
            if (obj instanceof String) {
                str3 = (String) obj;
            } else {
                str3 = null;
            }
            C653580PdZ.G.getClass();
            C653580PdZ c653580PdZLIZ = C652510Pbq.LIZ();
            if (str3 == null) {
                str3 = "";
            }
            c653580PdZLIZ.el1(str3);
            Bundle extras2 = getIntent().getExtras();
            if (extras2 != null) {
                obj2 = extras2.get("song_id");
            } else {
                obj2 = null;
            }
            if (obj2 instanceof Long) {
                l = (Long) obj2;
            } else {
                l = null;
            }
            long j2 = 0;
            if (l == null) {
                jLongValue = 0;
            } else {
                jLongValue = l.longValue();
            }
            Bundle extras3 = getIntent().getExtras();
            if (extras3 != null) {
                obj3 = extras3.get("first_level_tab_ser");
            } else {
                obj3 = null;
            }
            if (!(obj3 instanceof String) || (str9 = (String) obj3) == null) {
                i = 0;
            } else {
                i = Integer.parseInt(str9);
            }
            Bundle extras4 = getIntent().getExtras();
            if (extras4 != null) {
                obj4 = extras4.get("tab_name");
            } else {
                obj4 = null;
            }
            if (!(obj4 instanceof String) || (str4 = (String) obj4) == null) {
                str4 = "recommend";
            }
            Bundle extras5 = getIntent().getExtras();
            if (extras5 != null) {
                obj5 = extras5.get("jump_music_id");
            } else {
                obj5 = null;
            }
            if (!(obj5 instanceof String) || (str8 = (String) obj5) == null) {
                j = 0;
            } else {
                j = Long.parseLong(str8);
            }
            Bundle extras6 = getIntent().getExtras();
            if (extras6 != null) {
                obj6 = extras6.get("inplace_song_collection_id");
            } else {
                obj6 = null;
            }
            if ((obj6 instanceof String) && (str7 = (String) obj6) != null) {
                j2 = Long.parseLong(str7);
            }
            Bundle extras7 = getIntent().getExtras();
            if (extras7 != null) {
                obj7 = extras7.get("live_type");
            } else {
                obj7 = null;
            }
            if (!(obj7 instanceof String) || (str5 = (String) obj7) == null) {
                str5 = "";
            }
            Bundle extras8 = getIntent().getExtras();
            if (extras8 != null) {
                obj8 = extras8.get("function_type");
            } else {
                obj8 = null;
            }
            if (!(obj8 instanceof String) || (str6 = (String) obj8) == null) {
                str6 = "";
            }
            C652510Pbq.LIZ().h = new C655530Pgi(j, j2, str5, i, jLongValue, str6, str4);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.sol.sol11", "com_bytedance_android_live_soloktv_SoloKtvActivity__onCreate$___twin___", "java/lang/Exception", ProfileManager.VERSION);
        }
        MiddlewareLiveLogger.inst().addSendLogFilter("SoloParamLogInjectorId", C654920Pfj.a);
        PluginProperty<String> pluginProperty = C0C07.LJJIJL;
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, "0");
        ContextUtils.initialize(C442650HHg.LIZ());
        NewPluginType newPluginType = NewPluginType.IESVideoClipLibPlugin;
        if (newPluginType.isInstalled() && newPluginType.checkLoaded()) {
            ALogger.i("IESVideClipLibPluginManager", "installAndLoaded, installed and loaded");
            C656220Php.LIZ();
            C656220Php.LIZIZ();
            C656220Php.LIZJ();
        } else if (!newPluginType.isInstalled()) {
            ALogger.i("IESVideClipLibPluginManager", "not been installed, start install now");
            newPluginType.checkInstall(this, new InterfaceC2270621DnN() { // from class: X.0Pho
                @Override // X.InterfaceC2270621DnN
                public final void onCancel(String str10) {
                    ALogger.e("IESVideClipLibPluginManager", "install canceled");
                }

                @Override // X.InterfaceC2270621DnN
                public final void onSuccess(String str10) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("install success, thread=");
                    sb.append(ThreadMethodProxy.currentThread().getName());
                    ALogger.i("IESVideClipLibPluginManager", StringBuilderCache.release(sb));
                    if (NewPluginType.IESVideoClipLibPlugin.load()) {
                        ALogger.i("IESVideClipLibPluginManager", "load success");
                        C656220Php.LIZ();
                        C656220Php.LIZIZ();
                        C656220Php.LIZJ();
                        return;
                    }
                    ALogger.e("IESVideClipLibPluginManager", "load fail");
                }
            });
        } else {
            ALogger.i("IESVideClipLibPluginManager", "been installed, start load now");
            if (newPluginType.load()) {
                ALogger.i("IESVideClipLibPluginManager", "load success");
                C656220Php.LIZ();
                C656220Php.LIZIZ();
                C656220Php.LIZJ();
            } else {
                ALogger.e("IESVideClipLibPluginManager", "load fail");
            }
        }
        W3();
        SoloKtvOrderSongDataContext.e.getClass();
        if (SoloKtvOrderSongDataContext.Companion.LIZLLL() == null) {
            Pair pairLIZ = C183P.LIZ(SoloKtvActivity$initSoloKtvOrderSongDataContextIfNeed$1.INSTANCE);
            SoloKtvOrderSongDataContext soloKtvOrderSongDataContext = (SoloKtvOrderSongDataContext) pairLIZ.getFirst();
            Disposable disposable = (Disposable) pairLIZ.getSecond();
            C951570alE c951570alE = soloKtvOrderSongDataContext.b;
            KProperty<?>[] kPropertyArr = SoloKtvOrderSongDataContext.f;
            ((InterfaceC1702506eq) c951570alE.LIZ(soloKtvOrderSongDataContext, kPropertyArr[0])).LIZLLL(C291170BMq.LIZ(this, new AbstractC270850Aci() { // from class: X.0Acl
                @Override // X.InterfaceC271260AdN
                public final int LJII() {
                    return 6;
                }

                @Override // X.InterfaceC271260AdN
                public final String ej() {
                    return "";
                }

                @Override // X.InterfaceC271260AdN
                public final void LJJIJIL(MusicPanel musicPanel, InterfaceC270380Abx favoriteCallback) {
                    Intrinsics.checkNotNullParameter(musicPanel, "musicPanel");
                    Intrinsics.checkNotNullParameter(favoriteCallback, "favoriteCallback");
                    SoloKtvOrderSongDataContext.e.getClass();
                    InterfaceC270890Acm interfaceC270890AcmLIZ = SoloKtvOrderSongDataContext.Companion.LIZ();
                    if (interfaceC270890AcmLIZ != null) {
                        interfaceC270890AcmLIZ.LJJIJIL(musicPanel, favoriteCallback);
                    }
                }

                @Override // X.InterfaceC271260AdN
                public final void LJJJJIZL(MusicPanel musicPanel, InterfaceC270380Abx favoriteCallback) {
                    Intrinsics.checkNotNullParameter(musicPanel, "musicPanel");
                    Intrinsics.checkNotNullParameter(favoriteCallback, "favoriteCallback");
                    SoloKtvOrderSongDataContext.e.getClass();
                    InterfaceC270890Acm interfaceC270890AcmLIZ = SoloKtvOrderSongDataContext.Companion.LIZ();
                    if (interfaceC270890AcmLIZ != null) {
                        interfaceC270890AcmLIZ.LJJJJIZL(musicPanel, favoriteCallback);
                    }
                }

                @Override // X.InterfaceC271260AdN
                public final void Di(Context context, MusicPanel musicPanel, RecyclerView.ViewHolder viewHolder) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(musicPanel, "musicPanel");
                    Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                    SoloKtvOrderSongDataContext.e.getClass();
                    InterfaceC270890Acm interfaceC270890AcmLIZ = SoloKtvOrderSongDataContext.Companion.LIZ();
                    if (interfaceC270890AcmLIZ != null) {
                        interfaceC270890AcmLIZ.TQ(context, musicPanel, viewHolder, AddSongSourceType.KARAOKE_STATION);
                    }
                }
            }));
            ((InterfaceC1702506eq) soloKtvOrderSongDataContext.c.LIZ(soloKtvOrderSongDataContext, kPropertyArr[1])).LIZLLL(new ViewModelProvider(this).get(SoloKtvOrderSongViewModel.class));
            InterfaceC1702506eq interfaceC1702506eq = (InterfaceC1702506eq) soloKtvOrderSongDataContext.d.LIZ(soloKtvOrderSongDataContext, kPropertyArr[2]);
            InterfaceC655600Pgp interfaceC655600PgpLIZ = C291160BMp.LIZ(this, new AbstractC270850Aci() { // from class: X.0Acl
                @Override // X.InterfaceC271260AdN
                public final int LJII() {
                    return 6;
                }

                @Override // X.InterfaceC271260AdN
                public final String ej() {
                    return "";
                }

                @Override // X.InterfaceC271260AdN
                public final void LJJIJIL(MusicPanel musicPanel, InterfaceC270380Abx favoriteCallback) {
                    Intrinsics.checkNotNullParameter(musicPanel, "musicPanel");
                    Intrinsics.checkNotNullParameter(favoriteCallback, "favoriteCallback");
                    SoloKtvOrderSongDataContext.e.getClass();
                    InterfaceC270890Acm interfaceC270890AcmLIZ = SoloKtvOrderSongDataContext.Companion.LIZ();
                    if (interfaceC270890AcmLIZ != null) {
                        interfaceC270890AcmLIZ.LJJIJIL(musicPanel, favoriteCallback);
                    }
                }

                @Override // X.InterfaceC271260AdN
                public final void LJJJJIZL(MusicPanel musicPanel, InterfaceC270380Abx favoriteCallback) {
                    Intrinsics.checkNotNullParameter(musicPanel, "musicPanel");
                    Intrinsics.checkNotNullParameter(favoriteCallback, "favoriteCallback");
                    SoloKtvOrderSongDataContext.e.getClass();
                    InterfaceC270890Acm interfaceC270890AcmLIZ = SoloKtvOrderSongDataContext.Companion.LIZ();
                    if (interfaceC270890AcmLIZ != null) {
                        interfaceC270890AcmLIZ.LJJJJIZL(musicPanel, favoriteCallback);
                    }
                }

                @Override // X.InterfaceC271260AdN
                public final void Di(Context context, MusicPanel musicPanel, RecyclerView.ViewHolder viewHolder) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(musicPanel, "musicPanel");
                    Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                    SoloKtvOrderSongDataContext.e.getClass();
                    InterfaceC270890Acm interfaceC270890AcmLIZ = SoloKtvOrderSongDataContext.Companion.LIZ();
                    if (interfaceC270890AcmLIZ != null) {
                        interfaceC270890AcmLIZ.TQ(context, musicPanel, viewHolder, AddSongSourceType.KARAOKE_STATION);
                    }
                }
            });
            interfaceC655600PgpLIZ.RW();
            interfaceC1702506eq.LIZLLL(interfaceC655600PgpLIZ);
            C183Q.LIZ(SoloKtvActivity$initSoloKtvOrderSongDataContextIfNeed$3.INSTANCE, soloKtvOrderSongDataContext);
            this.a.add(disposable);
        }
        C653580PdZ.G.getClass();
        C655530Pgi c655530Pgi2 = C652510Pbq.LIZ().h;
        if (c655530Pgi2 != null && c655530Pgi2.LJFF == FirstLevelTab.RealTimeChorusTab.getValue()) {
            str = "";
        } else {
            C655530Pgi c655530Pgi3 = C652510Pbq.LIZ().h;
            if (c655530Pgi3 != null) {
                str = c655530Pgi3.LJI;
            } else {
                str = null;
            }
        }
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.add(R.id.jim, new SoloKtvHomeFragment(str, SoloKtvOrderSongDataContext.Companion.LIZIZ()));
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        C655530Pgi c655530Pgi4 = C652510Pbq.LIZ().h;
        if (c655530Pgi4 == null || (str2 = c655530Pgi4.LJI) == null) {
            str2 = "";
        }
        if (!TextUtils.isEmpty(str2) && ((c655530Pgi = C652510Pbq.LIZ().h) == null || c655530Pgi.LJFF != FirstLevelTab.RealTimeChorusTab.getValue())) {
            C655530Pgi c655530Pgi5 = C652510Pbq.LIZ().h;
            if (c655530Pgi5 != null) {
                c655530PgiLIZ = C655530Pgi.LIZ(c655530Pgi5, 0, "", 63);
            }
            C652510Pbq.LIZ().h = c655530PgiLIZ;
        }
        Disposable disposableSubscribe = RxBus.LIZJ().LIZIZ(C1446110ncs.class).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 320), 141));
        if (disposableSubscribe == null) {
            return;
        }
        RxUtilKt.LIZIZ(disposableSubscribe, this.a);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), SoloKtvActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
