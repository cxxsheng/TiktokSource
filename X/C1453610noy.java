package X;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.broadcast.startlive.StartLivePageListener;
import com.bytedance.android.livesdk.chatroom.broadcast.v2.service.StreamFragmentManagerService;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0noy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1453610noy implements C07VH, InterfaceC638270Oty {
    public final InterfaceC1453780npF a;
    public final C1453840npL b;
    public final C1453630np0 c;
    public final StreamFragmentManagerService d;
    public final String e;
    public final String f;
    public InterfaceC1453760npD g;

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.C07VH
    public final void onStart() {
        InterfaceC1453780npF interfaceC1453780npF = this.a;
        interfaceC1453780npF.LIZJ(interfaceC1453780npF.getScope(), C1453610noy.class);
        ALogger.i(this.e, "start");
    }

    public final void LIZ() {
        FragmentManager supportFragmentManager;
        Fragment fragmentFindFragmentByTag;
        FragmentTransaction fragmentTransactionBeginTransaction;
        this.g = null;
        FragmentActivity fragmentActivityLIZ = this.b.LIZ();
        ((IRoomService) ServiceManager.LJIIJ(IRoomService.class)).setLiveCurType(0);
        if (fragmentActivityLIZ != null && (supportFragmentManager = fragmentActivityLIZ.getSupportFragmentManager()) != null && (fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag(this.f)) != null && (fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction()) != null) {
            fragmentTransactionBeginTransaction.remove(fragmentFindFragmentByTag);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
    }

    public final void LIZIZ(boolean z) {
        FragmentManager supportFragmentManager;
        InterfaceC1453760npD interfaceC1453760npDCreateStartLiveFragment;
        String string;
        String string2;
        String string3;
        boolean z2;
        long j;
        long jCurrentTimeMillis;
        String string4;
        String string5;
        String string6;
        String string7;
        String string8;
        int[] intArray;
        String string9;
        String str = this.e;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showStartLiveFragment - ");
        sb.append(z);
        ALogger.i(str, StringBuilderCache.release(sb));
        FragmentActivity fragmentActivityLIZ = this.b.LIZ();
        if (fragmentActivityLIZ == null || (supportFragmentManager = fragmentActivityLIZ.getSupportFragmentManager()) == null || (interfaceC1453760npDCreateStartLiveFragment = ((IBroadcastService) ServiceManager.LJIIJ(IBroadcastService.class)).createStartLiveFragment()) == null) {
            return;
        }
        final C1453750npC c1453750npC = new C1453750npC(this);
        interfaceC1453760npDCreateStartLiveFragment.LLLLLZIL(new InterfaceC1302800jtj() { // from class: X.0np4
            @Override // X.InterfaceC1302800jtj
            public final void fl() {
                C1453750npC c1453750npC2 = c1453750npC;
                if (c1453750npC2 != null) {
                    c1453750npC2.Q1();
                }
            }

            @Override // X.InterfaceC1302800jtj
            public final void P1(LiveMode liveMode) {
                Intrinsics.checkNotNullParameter(liveMode, "liveMode");
                C1453630np0 c1453630np0 = this.a.c;
                c1453630np0.getClass();
                c1453630np0.g.LIZJ(liveMode);
            }

            @Override // X.InterfaceC1302800jtj
            public final void DI(String sdkParams) {
                Intrinsics.checkNotNullParameter(sdkParams, "sdkParams");
                StreamFragmentManagerService streamFragmentManagerService = this.a.d;
                streamFragmentManagerService.getClass();
                PluginProperty<String> pluginProperty = streamFragmentManagerService.k;
                pluginProperty.getClass();
                C289910BHu.LJ(pluginProperty, sdkParams);
                ALogger.i("StreamFragmentManagerService", "updateSdkParams by create info.");
                streamFragmentManagerService.LIZLLL(sdkParams, "create_info_success");
            }

            @Override // X.InterfaceC1302800jtj
            public final void LLLLIL(String sourceParams) {
                Intrinsics.checkNotNullParameter(sourceParams, "sourceParams");
                try {
                    if (StringsKt__StringsKt.contains$default((CharSequence) sourceParams, (CharSequence) "connect_status", false, 2, (Object) null)) {
                        Bundle bundle = new Bundle();
                        bundle.putString("sourceParams", sourceParams);
                        InterfaceC1453760npD interfaceC1453760npD = this.a.g;
                        if (interfaceC1453760npD != null) {
                            interfaceC1453760npD.LJJJLZIJ(bundle);
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.ch.bro.v2.se.PreviewStartLiveFragmentService$initStartLiveFragmentListener$1", "updateSourceParams", "java/lang/Exception", ProfileManager.VERSION);
                    String str2 = this.a.e;
                    String message = e.getMessage();
                    if (message == null) {
                        message = "";
                    }
                    ALogger.e(str2, message);
                }
            }
        });
        interfaceC1453760npDCreateStartLiveFragment.L2(new StartLivePageListener(c1453750npC));
        interfaceC1453760npDCreateStartLiveFragment.U1(new C637680Ot1(c1453750npC));
        Fragment fragment = interfaceC1453760npDCreateStartLiveFragment.getFragment();
        if (fragment != null) {
            FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
            fragmentTransactionBeginTransaction.add(R.id.yyr, fragment, this.f);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.b.LIZIZ().LJIIJ;
        boolean z3 = this.b.LIZIZ().LIZ;
        if (bundle2 == null || (string = bundle2.getString("shoot_way")) == null) {
            string = "direct_shoot";
        }
        bundle.putString("shoot_way", string);
        String str2 = "";
        if (C1559805wv.LIZ.getValue().booleanValue()) {
            if (bundle2 == null || (string5 = bundle2.getString("record_page_enter_from")) == null) {
                string5 = "";
            }
            bundle.putString("record_page_enter_from", string5);
            if (bundle2 == null || (string6 = bundle2.getString("video_id")) == null) {
                string6 = "";
            }
            bundle.putString("video_id", string6);
            if (bundle2 == null || (string7 = bundle2.getString("request_id")) == null) {
                string7 = "";
            }
            bundle.putString("request_id", string7);
            if (bundle2 == null || (string8 = bundle2.getString("challenge")) == null) {
                string8 = "";
            }
            bundle.putString("challenge", string8);
            if (bundle2 == null || (intArray = bundle2.getIntArray("surface_location")) == null) {
                intArray = new int[0];
            }
            bundle.putIntArray("surface_location", intArray);
            bundle.putBoolean("direct_enter_activity", this.b.LIZIZ().LIZIZ);
            if (bundle2 == null || (string9 = bundle2.getString("camera_shoot_mode_info")) == null) {
                string9 = "";
            }
            bundle.putString("camera_shoot_mode_info", string9);
        }
        if (bundle2 == null || (string2 = bundle2.getString("extra_live_source_params")) == null) {
            string2 = "";
        }
        bundle.putString("sourceParams", string2);
        if (C1440660nU5.LIZ.getValue().booleanValue()) {
            if (bundle2 != null && (string4 = bundle2.getString("is_daily_mode")) != null) {
                str2 = string4;
            }
            bundle.putString("is_daily_mode", str2);
        }
        bundle.putInt("preview_strategy", 0);
        bundle.putBoolean("extra_start_live_all_in_one", z3);
        if (bundle2 == null || (string3 = bundle2.getString("extra_live_from_type")) == null) {
            string3 = "default";
        }
        bundle.putString("extra_live_from_type", string3);
        if (bundle2 != null) {
            z2 = bundle2.getBoolean("extra_only_live_type");
        } else {
            z2 = true;
        }
        bundle.putBoolean("extra_only_live_type", z2);
        bundle.putBoolean("extra_restart_full_page", z);
        bundle.putBoolean("use_back_icon", false);
        long j2 = 0;
        if (bundle2 != null) {
            j = bundle2.getLong("extra_live_start_session_code");
        } else {
            j = 0;
        }
        bundle.putLong("extra_live_start_session_code", j);
        if (bundle2 != null) {
            j2 = bundle2.getLong("start_record_time");
        }
        bundle.putLong("start_record_time", j2);
        if (bundle2 != null) {
            jCurrentTimeMillis = bundle2.getLong("duration");
        } else {
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        bundle.putLong("duration", jCurrentTimeMillis);
        interfaceC1453760npDCreateStartLiveFragment.setBundle(bundle);
        interfaceC1453760npDCreateStartLiveFragment.LLJ();
        this.g = interfaceC1453760npDCreateStartLiveFragment;
    }

    public C1453610noy(InterfaceC1453780npF instance, C1453840npL envInitService, C1453630np0 roomStatusService, StreamFragmentManagerService streamFragmentManagerService) {
        Intrinsics.checkNotNullParameter(instance, "instance");
        Intrinsics.checkNotNullParameter(envInitService, "envInitService");
        Intrinsics.checkNotNullParameter(roomStatusService, "roomStatusService");
        Intrinsics.checkNotNullParameter(streamFragmentManagerService, "streamFragmentManagerService");
        this.a = instance;
        this.b = envInitService;
        this.c = roomStatusService;
        this.d = streamFragmentManagerService;
        this.e = "PreviewStartLiveFragmentService";
        this.f = "NewStartLiveFragment";
    }
}
