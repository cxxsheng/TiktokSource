package com.bytedance.android.livesdk.chatroom.multitask;

import X.C2359291HGy;
import X.C274780Aj3;
import X.C281570Au0;
import X.C289910BHu;
import X.InterfaceC275220Ajl;
import X.InterfaceC283580AxF;
import android.content.Context;
import android.content.Intent;
import android.media.AudioManager;
import android.os.Bundle;
import android.text.format.DateFormat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livehostapi.business.multitask.IIndependentTaskManager;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS182S1100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class LiveInnerIndependentManager implements InterfaceC283580AxF {
    public static boolean LIZIZ;
    public static int LIZJ;
    public static final LiveInnerIndependentManager LIZ = new LiveInnerIndependentManager();
    public static final PluginProperty<C281570Au0> LIZLLL = new PluginProperty<>("live_multi_task_independent_guide_status", new C281570Au0(0));

    public static boolean LIZIZ() {
        IIndependentTaskManager independentTaskManager;
        IHostBusiness iHostBusiness = (IHostBusiness) ServiceManager.getService(IHostBusiness.class);
        if (iHostBusiness != null && (independentTaskManager = iHostBusiness.getIndependentTaskManager()) != null) {
            return independentTaskManager.isMultiTaskServerConfigOpen();
        }
        return false;
    }

    public final boolean LIZ() {
        IIndependentTaskManager independentTaskManager;
        IHostBusiness iHostBusiness = (IHostBusiness) ServiceManager.getService(IHostBusiness.class);
        if (iHostBusiness != null && (independentTaskManager = iHostBusiness.getIndependentTaskManager()) != null) {
            return independentTaskManager.isMultiTaskOpen();
        }
        return false;
    }

    @JvmStatic
    public static final boolean LIZJ(Context context) {
        IIndependentTaskManager independentTaskManager;
        IHostBusiness iHostBusiness = (IHostBusiness) ServiceManager.getService(IHostBusiness.class);
        if (iHostBusiness != null && (independentTaskManager = iHostBusiness.getIndependentTaskManager()) != null) {
            return independentTaskManager.isNewLiveActivity(context);
        }
        return false;
    }

    @JvmStatic
    public static final void LJFF(int i) {
        ILiveLogFilter filter;
        Map<String, String> map;
        if (LIZIZ() && (filter = C2359291HGy.LIZLLL().getFilter(Room.class)) != null && (map = filter.getMap()) != null && map.containsKey("is_live_session_first") && LIZJ != i) {
            filter.put("is_live_session_first", "0");
        }
    }

    @JvmStatic
    public static final void LJII(Context context) {
        if (LIZJ(context)) {
            PluginProperty<C281570Au0> pluginProperty = LIZLLL;
            String string = DateFormat.format("yyyy-MM-dd", System.currentTimeMillis()).toString();
            if (string.length() > 0 && Intrinsics.areEqual(string, pluginProperty.LIZ().LIZJ)) {
                Map<String, Integer> map = pluginProperty.LIZ().LIZLLL;
                if (map.containsKey(string) && map != null) {
                    Integer num = map.get(string);
                    Intrinsics.checkNotNull(num);
                    map.put(string, Integer.valueOf(num.intValue() + 1));
                    C289910BHu.LJ(pluginProperty, C281570Au0.LIZ(pluginProperty.LIZ(), false, false, null, map, false, 23));
                } else {
                    new ALambdaS182S1100000_6((PluginProperty) pluginProperty, (PluginProperty<C281570Au0>) string, (String) 9);
                }
            } else {
                C289910BHu.LJ(pluginProperty, C281570Au0.LIZ(pluginProperty.LIZ(), false, false, string, MapsKt__MapsKt.hashMapOf(TuplesKt.to(string, 1)), false, 19));
            }
            LIZ.LIZLLL("LiveInnerIndependentTaskManager", "updateStopRoomCount status:" + pluginProperty.LIZ());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x007b  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LJI(android.content.Context r12) {
        /*
            Method dump skipped, instructions count: 318
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.multitask.LiveInnerIndependentManager.LJI(android.content.Context):void");
    }

    public final void LIZLLL(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(tag);
        sb.append(", ");
        sb.append(msg);
        ALogger.i("LiveInnerIndependentTaskManager", StringBuilderCache.release(sb));
    }

    @JvmStatic
    public static final void LJ(Bundle bundle, InterfaceC275220Ajl interfaceC275220Ajl, FragmentActivity fragmentActivity, int i) {
        boolean z;
        String str;
        String str2;
        String str3;
        AudioManager audioManager;
        InterfaceC275220Ajl realAction;
        if (bundle != null && fragmentActivity != null && LIZIZ()) {
            Intent intent = fragmentActivity.getIntent();
            if (intent != null && intent.getBooleanExtra("live_independent_task_click_enter_flag", false)) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
                HashMap map = new HashMap();
                if (LIZJ(fragmentActivity)) {
                    str = "aweme_live";
                } else {
                    str = "aweme";
                }
                map.put("last_session", str);
                if (interfaceC275220Ajl != null && (realAction = interfaceC275220Ajl.getRealAction()) != null && realAction.isRoomEnd()) {
                    str2 = ProfileManager.VERSION;
                } else {
                    str2 = "0";
                }
                map.put("is_end", str2);
                Object systemService = fragmentActivity.getSystemService("audio");
                if ((systemService instanceof AudioManager) && (audioManager = (AudioManager) systemService) != null && GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume(audioManager, 3) > 0) {
                    str3 = "open";
                } else {
                    str3 = "close";
                }
                map.put("voice", str3);
                iLiveLoggerLIZLLL.sendLog("livesdk_live_session_click", map, C274780Aj3.class, Room.class);
                C2359291HGy.LIZLLL().getFilter(Room.class).put("is_live_session_first", ProfileManager.VERSION);
                LIZJ = i;
                Intent intent2 = fragmentActivity.getIntent();
                if (intent2 != null) {
                    intent2.putExtra("live_independent_task_click_enter_flag", false);
                }
            }
            Intent intent3 = fragmentActivity.getIntent();
            if (intent3 != null && intent3.getBooleanExtra("live_independent_task_return_first_flag", false)) {
                C2359291HGy.LIZLLL().getFilter(Room.class).put("is_live_session_first", ProfileManager.VERSION);
                LIZJ = i;
                Intent intent4 = fragmentActivity.getIntent();
                if (intent4 != null) {
                    intent4.putExtra("live_independent_task_return_first_flag", false);
                }
            }
        }
    }
}
