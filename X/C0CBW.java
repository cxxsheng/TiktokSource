package X;

import com.bytedance.android.live.core.setting.LiveInfraPluginProperties;
import com.bytedance.android.live.liveinteract.floatwindow.onlinewindow.LinkmicOnlineFloatWindowManager;
import com.bytedance.android.live.liveinteract.linkpanel.util.LinkPanelUtilKt;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.0CBW, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0CBW {
    public static final int LIZ = C668970Q5s.LJIIIIZZ().getMaxRefuseTimes();
    public static final int LIZIZ = C668970Q5s.LJIIIIZZ().getMaxShowableInterval() * 60000;

    public static boolean LIZJ() {
        return ((Boolean) C0Q6W.c3.getValue(null, C0Q6W.LIZ[441])).booleanValue();
    }

    public static boolean LIZ() {
        ReadOnlyProperty readOnlyProperty = C0Q6W.b3;
        KProperty<?>[] kPropertyArr = C0Q6W.LIZ;
        if (!((Boolean) readOnlyProperty.getValue(null, kPropertyArr[440])).booleanValue() && !((Boolean) C0Q6W.g3.getValue(null, kPropertyArr[445])).booleanValue()) {
            return false;
        }
        return true;
    }

    public static boolean LIZLLL() {
        String str = LinkmicOnlineFloatWindowManager.W;
        if (C04OI.LIZ().LLJJIII() != null || C04OI.LIZ().LLJILJILJ() != null) {
            return true;
        }
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLJIJJLI = C309360Bxj.LJFF().LJIJJLI();
        if (interfaceC1162204ZtLJIJJLI != null && interfaceC1162204ZtLJIJJLI.getValue().booleanValue()) {
            return true;
        }
        return false;
    }

    public static boolean LIZIZ() {
        Integer numLIZ;
        if (!LinkPanelUtilKt.LJIILIIL(null) && (numLIZ = LiveInfraPluginProperties.LIVE_PART_SCENE_FLOAT_WINDOW_OPEN_STATE.LIZ()) != null && numLIZ.intValue() == 0 && LiveInfraPluginProperties.LIVE_PART_SCENE_FLOAT_WINDOW_RETAIN_DIALOG_REFUSE_COUNT.LIZ().intValue() < LIZ) {
            PluginProperty<Long> pluginProperty = LiveInfraPluginProperties.LIVE_PART_SCENE_FLOAT_WINDOW_RETAIN_DIALOG_SHOW_TIME;
            if (pluginProperty.LIZ().longValue() > 0) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                Long lLIZ = pluginProperty.LIZ();
                Intrinsics.checkNotNullExpressionValue(lLIZ, "getValue(...)");
                if (jCurrentTimeMillis - lLIZ.longValue() > LIZIZ) {
                    return true;
                }
            } else {
                return true;
            }
        }
        return false;
    }
}
