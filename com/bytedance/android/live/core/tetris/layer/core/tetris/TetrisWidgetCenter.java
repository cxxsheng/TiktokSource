package com.bytedance.android.live.core.tetris.layer.core.tetris;

import O.O;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.tetris.widgets.LiveWidget;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class TetrisWidgetCenter {
    public static final TetrisWidgetCenter INSTANCE = new TetrisWidgetCenter();
    public static final List<String> LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"experienceimpl", "livesdk", "livecomponentsmarketimpl", "interactivityimpl"});
    public static HashMap<String, Class<? extends LiveWidget>> LIZIZ;

    public final Class<? extends LiveWidget> findWidgetByName(String name) {
        Map<? extends String, ? extends Class<? extends LiveWidget>> map;
        Intrinsics.checkNotNullParameter(name, "name");
        if (LIZIZ == null) {
            HashMap<String, Class<? extends LiveWidget>> map2 = new HashMap<>();
            for (String str : LIZ) {
                try {
                    new StringBuilder();
                    Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(O.C("com.bytedance.android.livesdk.dsl.api.NativeWidgetMap_", str)).getMethod("collectWidgetClassMap", new Class[0]), null, new Object[0]);
                    if (objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke instanceof Map) {
                        map = (Map) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
                    } else {
                        map = null;
                    }
                    if (map != null) {
                        map2.putAll(map);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.co.tet.lay1.co.tet.tet3", "inwidma", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
            LIZIZ = map2;
        }
        HashMap<String, Class<? extends LiveWidget>> map3 = LIZIZ;
        if (map3 == null) {
            return null;
        }
        return map3.get(name);
    }
}
