package X;

import com.bytedance.android.live.core.tetris.widgets.LiveWidgetMonitorSwitch;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.config.LiveWidgetMonitorConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.06Ob, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1641406Ob {
    public static final /* synthetic */ int LIZLLL = 0;
    public final Long LIZ;
    public final Map<String, Map<String, Long>> LIZIZ;
    public final ArrayList<String> LIZJ;

    public final boolean LIZ(Widget widget) {
        if (this.LIZJ != null && widget != null && widget.getClass().getSimpleName() != null && this.LIZJ.contains(widget.getClass().getSimpleName())) {
            return true;
        }
        return false;
    }

    public C1641406Ob(DataCenter dataCenter) {
        Long l;
        ArrayList<String> support_widget_metrics_list;
        Long l2;
        if (dataCenter != null) {
            l = (Long) dataCenter.get("user_enter_room_start_time", (String) (-1L));
        } else {
            l = null;
        }
        this.LIZ = l;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.LIZIZ = linkedHashMap;
        LiveWidgetMonitorConfig config = LiveWidgetMonitorSwitch.getConfig();
        if (config != null) {
            support_widget_metrics_list = config.getSupport_widget_metrics_list();
        } else {
            support_widget_metrics_list = null;
        }
        this.LIZJ = support_widget_metrics_list;
        C04YF c04yf = MiddlewareRoomContext.y8;
        long jLongValue = 0;
        if (dataCenter != null && (l2 = (Long) dataCenter.get("data_room_id", (String) 0L)) != null) {
            jLongValue = l2.longValue();
        }
        c04yf.getClass();
        MiddlewareRoomContext middlewareRoomContextLIZ = C04YF.LIZ(jLongValue, null);
        if (middlewareRoomContextLIZ != null) {
            middlewareRoomContextLIZ.p6 = linkedHashMap;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZJ(Widget widget, Function1<? super Map<String, Long>, Unit> function1) {
        String simpleName;
        Object linkedHashMap;
        if (widget != null && (simpleName = widget.getClass().getSimpleName()) != null && !StringsKt__StringsKt.isBlank(simpleName)) {
            Map<String, Map<String, Long>> map = this.LIZIZ;
            if (map == null || (linkedHashMap = ((LinkedHashMap) map).get(simpleName)) == null) {
                linkedHashMap = new LinkedHashMap();
                Map<String, Map<String, Long>> map2 = this.LIZIZ;
                if (map2 != 0) {
                    map2.put(simpleName, linkedHashMap);
                }
            }
            function1.invoke(linkedHashMap);
        }
    }

    public static void LIZIZ(Long l, Long l2, Function1 function1) {
        if (l != null) {
            try {
                if (l.longValue() > 0 && l2 != null && l2.longValue() > 0 && l.longValue() <= l2.longValue()) {
                    function1.invoke(Long.valueOf(l2.longValue() - l.longValue()));
                    Result.m1866constructorimpl(Unit.INSTANCE);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.li.w.mon.liv480", "gdifdu", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }
}
