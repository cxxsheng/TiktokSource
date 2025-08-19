package X;

import X.C1641406Ob;
import Y.AObserverS237S0100000_3;
import android.text.TextUtils;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.widgets.LiveWidgetMonitorSwitch;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.config.LiveWidgetMonitorConfig;
import com.bytedance.android.livesdk.widget.monitor.LiveWidgetMetrics$recordLoadStart$1;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.ies.sdk.widgets.WidgetManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06UM, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06UM implements InterfaceC1617500s5J, InterfaceC2272471DqM {
    public final DataCenter LIZ;
    public final C06UW LIZIZ;
    public final C1641406Ob LIZJ;

    @Override // X.InterfaceC1617500s5J
    public final void LIZ(Widget widget) {
        String widgetTag;
        C06UW c06uw = this.LIZIZ;
        if (c06uw != null) {
            StringBuilder sb = StringBuilderCache.get();
            if (widget == null || (widgetTag = widget.getWidgetTag()) == null) {
                widgetTag = "";
            }
            sb.append(widgetTag);
            sb.append("-onResume");
            c06uw.LIZIZ(widget, StringBuilderCache.release(sb));
        }
    }

    @Override // X.InterfaceC2272471DqM
    public final void LIZIZ(Widget widget) {
        String widgetTag;
        C06UW c06uw = this.LIZIZ;
        if (c06uw != null) {
            StringBuilder sb = StringBuilderCache.get();
            if (widget == null || (widgetTag = widget.getWidgetTag()) == null) {
                widgetTag = "";
            }
            sb.append(widgetTag);
            sb.append("-loadStart");
            c06uw.LIZJ(widget, StringBuilderCache.release(sb));
        }
        C1641406Ob c1641406Ob = this.LIZJ;
        if (c1641406Ob != null && c1641406Ob.LIZ(widget)) {
            c1641406Ob.LIZJ(widget, (LiveWidgetMetrics$recordLoadStart$1) new Function1<Map<String, Long>, Unit>() { // from class: com.bytedance.android.livesdk.widget.monitor.LiveWidgetMetrics$recordLoadStart$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Map<String, Long> map) {
                    Map<String, Long> it = map;
                    Intrinsics.checkNotNullParameter(it, "it");
                    it.put("load_start_time", Long.valueOf(System.currentTimeMillis()));
                    return Unit.INSTANCE;
                }
            });
        }
    }

    @Override // X.InterfaceC1617500s5J
    public final void LIZJ(Widget widget) {
        String widgetTag;
        C06UW c06uw = this.LIZIZ;
        if (c06uw != null) {
            StringBuilder sb = StringBuilderCache.get();
            if (widget == null || (widgetTag = widget.getWidgetTag()) == null) {
                widgetTag = "";
            }
            sb.append(widgetTag);
            sb.append("-onStart");
            c06uw.LIZIZ(widget, StringBuilderCache.release(sb));
        }
    }

    @Override // X.InterfaceC1617500s5J
    public final void LIZLLL(Widget widget) {
        String widgetTag;
        C06UW c06uw = this.LIZIZ;
        if (c06uw != null) {
            StringBuilder sb = StringBuilderCache.get();
            if (widget == null || (widgetTag = widget.getWidgetTag()) == null) {
                widgetTag = "";
            }
            sb.append(widgetTag);
            sb.append("-onExitClear");
            String msg = StringBuilderCache.release(sb);
            Intrinsics.checkNotNullParameter(msg, "msg");
            C06UW.LIZLLL(c06uw, c06uw.LIZLLL, msg, widget);
        }
    }

    @Override // X.InterfaceC1617500s5J
    public final void LJFF(Widget widget) {
        String widgetTag;
        C06UW c06uw = this.LIZIZ;
        if (c06uw != null) {
            StringBuilder sb = StringBuilderCache.get();
            if (widget == null || (widgetTag = widget.getWidgetTag()) == null) {
                widgetTag = "";
            }
            sb.append(widgetTag);
            sb.append("-onUnLoad");
            c06uw.LIZIZ(widget, StringBuilderCache.release(sb));
        }
    }

    @Override // X.InterfaceC1617500s5J
    public final void LJI(Widget widget) {
        String widgetTag;
        C06UW c06uw = this.LIZIZ;
        if (c06uw != null) {
            StringBuilder sb = StringBuilderCache.get();
            if (widget == null || (widgetTag = widget.getWidgetTag()) == null) {
                widgetTag = "";
            }
            sb.append(widgetTag);
            sb.append("-onEnterClear");
            String msg = StringBuilderCache.release(sb);
            Intrinsics.checkNotNullParameter(msg, "msg");
            C06UW.LIZLLL(c06uw, c06uw.LIZLLL, msg, widget);
        }
    }

    @Override // X.InterfaceC1617500s5J
    public final void LJII(Widget widget) {
        String widgetTag;
        C06UW c06uw = this.LIZIZ;
        if (c06uw != null) {
            StringBuilder sb = StringBuilderCache.get();
            if (widget == null || (widgetTag = widget.getWidgetTag()) == null) {
                widgetTag = "";
            }
            sb.append(widgetTag);
            sb.append("-onCreate");
            c06uw.LIZIZ(widget, StringBuilderCache.release(sb));
        }
    }

    @Override // X.InterfaceC1617500s5J
    public final void LJIIIIZZ(Widget widget) {
        String widgetTag;
        C06UW c06uw = this.LIZIZ;
        if (c06uw != null) {
            StringBuilder sb = StringBuilderCache.get();
            if (widget == null || (widgetTag = widget.getWidgetTag()) == null) {
                widgetTag = "";
            }
            sb.append(widgetTag);
            sb.append("-onClear");
            c06uw.LIZIZ(widget, StringBuilderCache.release(sb));
        }
    }

    @Override // X.InterfaceC1617500s5J
    public final void LJIIIZ(Widget widget) {
        String widgetTag;
        C06UW c06uw = this.LIZIZ;
        if (c06uw != null) {
            StringBuilder sb = StringBuilderCache.get();
            if (widget == null || (widgetTag = widget.getWidgetTag()) == null) {
                widgetTag = "";
            }
            sb.append(widgetTag);
            sb.append("-onStop");
            c06uw.LIZIZ(widget, StringBuilderCache.release(sb));
        }
    }

    @Override // X.InterfaceC1617500s5J
    public final void LJIIJ(Widget widget) {
        String widgetTag;
        C06UW c06uw = this.LIZIZ;
        if (c06uw != null) {
            StringBuilder sb = StringBuilderCache.get();
            if (widget == null || (widgetTag = widget.getWidgetTag()) == null) {
                widgetTag = "";
            }
            sb.append(widgetTag);
            sb.append("-onInit");
            c06uw.LIZIZ(widget, StringBuilderCache.release(sb));
        }
    }

    @Override // X.InterfaceC1617500s5J
    public final void LJIIJJI(Widget widget) {
        String widgetTag;
        C06UW c06uw = this.LIZIZ;
        if (c06uw != null) {
            StringBuilder sb = StringBuilderCache.get();
            if (widget == null || (widgetTag = widget.getWidgetTag()) == null) {
                widgetTag = "";
            }
            sb.append(widgetTag);
            sb.append("-onPause");
            c06uw.LIZIZ(widget, StringBuilderCache.release(sb));
        }
    }

    @Override // X.InterfaceC1617500s5J
    public final void onDestroy(Widget widget) {
        String widgetTag;
        C06UW c06uw = this.LIZIZ;
        if (c06uw != null) {
            StringBuilder sb = StringBuilderCache.get();
            if (widget == null || (widgetTag = widget.getWidgetTag()) == null) {
                widgetTag = "";
            }
            sb.append(widgetTag);
            sb.append("-onDestroy");
            c06uw.LIZIZ(widget, StringBuilderCache.release(sb));
        }
    }

    @Override // X.InterfaceC1617500s5J
    public final void onLoad(Widget widget) {
        String widgetTag;
        C06UW c06uw = this.LIZIZ;
        if (c06uw != null) {
            StringBuilder sb = StringBuilderCache.get();
            if (widget == null || (widgetTag = widget.getWidgetTag()) == null) {
                widgetTag = "";
            }
            sb.append(widgetTag);
            sb.append("-onLoad");
            c06uw.LIZIZ(widget, StringBuilderCache.release(sb));
        }
    }

    public C06UM(DataCenter dataCenter) {
        boolean z;
        C06UW c06uw;
        LiveWidgetMonitorConfig config;
        LiveWidgetMonitorConfig config2;
        this.LIZ = dataCenter;
        DataCenter dataCenter2 = this.LIZ;
        if (LiveWidgetMonitorSwitch.LIZ() && (config2 = LiveWidgetMonitorSwitch.getConfig()) != null && config2.getEnableLog()) {
            z = true;
        } else {
            z = false;
        }
        C1641406Ob c1641406Ob = null;
        if (z) {
            c06uw = new C06UW(dataCenter2);
        } else {
            c06uw = null;
        }
        this.LIZIZ = c06uw;
        if (LiveWidgetMonitorSwitch.LIZ() && (config = LiveWidgetMonitorSwitch.getConfig()) != null && config.getEnableMetrics()) {
            c1641406Ob = new C1641406Ob(dataCenter);
        }
        this.LIZJ = c1641406Ob;
        if (dataCenter != null) {
            dataCenter.observe("cmd_p0_widget_loaded", new AObserverS237S0100000_3(this, 19));
            dataCenter.observe("cmd_p1_widget_loaded", new AObserverS237S0100000_3(this, 20));
            dataCenter.observe("cmd_p2_widget_loaded", new AObserverS237S0100000_3(this, 21));
            dataCenter.observe("cmd_widget_loaded", new AObserverS237S0100000_3(this, 22));
            dataCenter.observe("cmd_p0_widget_loaded_v2", new AObserverS237S0100000_3(this, 23));
            dataCenter.observe("cmd_p1_widget_loaded_v2", new AObserverS237S0100000_3(this, 24));
            dataCenter.observe("cmd_p2_widget_loaded_v2", new AObserverS237S0100000_3(this, 25));
            dataCenter.observe("cmd_widget_loaded_v2", new AObserverS237S0100000_3(this, 26));
        }
    }

    @Override // X.InterfaceC2272471DqM
    public final void LJ(Widget widget) throws NumberFormatException {
        String widgetTag;
        Set<String> set;
        InterfaceC1162204Zt<Room> room;
        Room value;
        Long lValueOf;
        int iIntValue;
        Integer numValueOf;
        WidgetManager widgetManager;
        List<Widget> list;
        Set<String> set2 = C06UN.LIZ;
        DataCenter dataCenter = this.LIZ;
        if (widget != null) {
            String simpleName = widget.getClass().getSimpleName();
            RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, dataCenter, 0L, 2);
            if (roomContextLIZLLL != null && roomContextLIZLLL.isMediaRoom()) {
                set = C06UN.LIZIZ;
            } else {
                set = C06UN.LIZ;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("the FSWidget ");
            sb.append(simpleName);
            sb.append(" load finish");
            ALogger.w("FSWidget", StringBuilderCache.release(sb));
            if (set.contains(simpleName)) {
                if (dataCenter != null) {
                    Boolean bool = Boolean.FALSE;
                    if (Intrinsics.areEqual(dataCenter.get("cmd_widget_is_show", (String) bool), bool) && C1126404Lz.LIZ.getValue().booleanValue() && dataCenter != null) {
                        dataCenter.lambda$put$1("cmd_widget_is_show", Boolean.TRUE);
                    }
                }
                if (C06UT.LIZJ() && roomContextLIZLLL != null && (room = roomContextLIZLLL.getRoom()) != null && (value = room.getValue()) != null && (lValueOf = Long.valueOf(value.getRoomId())) != null) {
                    long jLongValue = lValueOf.longValue();
                    HashMap<Long, Integer> map = C06UN.LIZJ;
                    Integer num = map.get(lValueOf);
                    if (num != null) {
                        iIntValue = num.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    map.put(lValueOf, Integer.valueOf(iIntValue + 1));
                    Integer num2 = map.get(lValueOf);
                    int size = set.size();
                    if (num2 != null && num2.intValue() == size) {
                        long jCurrentTimeMillis = System.currentTimeMillis() - roomContextLIZLLL.G2().getValue().longValue();
                        boolean z = C06UP.LIZ;
                        long jLongValue2 = lValueOf.longValue();
                        String duration = String.valueOf(jCurrentTimeMillis);
                        Intrinsics.checkNotNullParameter(duration, "duration");
                        if (C06UP.LIZ && !TextUtils.isEmpty(duration)) {
                            Map<Long, HashMap<String, String>> map2 = C06UP.LIZJ;
                            HashMap<String, String> map3 = (HashMap) ((LinkedHashMap) map2).get(Long.valueOf(jLongValue2));
                            if (map3 == null) {
                                map3 = new HashMap<>();
                                map2.put(Long.valueOf(jLongValue2), map3);
                            }
                            map3.put("fs_comp_duration", duration);
                            C06UP.LIZ(jLongValue2, map3);
                        }
                        if (dataCenter != null) {
                            dataCenter.lambda$put$1("cmd_fs_widget_loaded", Boolean.TRUE);
                        }
                        map.put(Long.valueOf(jLongValue), 0);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("the FSWidget load duration::: ");
                        sb2.append(jCurrentTimeMillis);
                        sb2.append(", current widget size is ");
                        Widget.WidgetCallback widgetCallback = widget.widgetCallback;
                        if (widgetCallback != null && (widgetManager = widgetCallback.getWidgetManager()) != null && (list = widgetManager.widgets) != null) {
                            numValueOf = Integer.valueOf(list.size());
                        } else {
                            numValueOf = null;
                        }
                        sb2.append(numValueOf);
                        ALogger.w("FSWidget", StringBuilderCache.release(sb2));
                    }
                }
            }
        }
        C06UW c06uw = this.LIZIZ;
        if (c06uw != null) {
            StringBuilder sb3 = StringBuilderCache.get();
            if (widget == null || (widgetTag = widget.getWidgetTag()) == null) {
                widgetTag = "";
            }
            sb3.append(widgetTag);
            sb3.append("-loadFinish");
            c06uw.LIZJ(widget, StringBuilderCache.release(sb3));
        }
        final C1641406Ob c1641406Ob = this.LIZJ;
        if (c1641406Ob != null && c1641406Ob.LIZ(widget)) {
            c1641406Ob.LIZJ(widget, new Function1<Map<String, Long>, Unit>() { // from class: com.bytedance.android.livesdk.widget.monitor.LiveWidgetMetrics$recordLoadFinsih$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Map<String, Long> map4) {
                    final Map<String, Long> it = map4;
                    Intrinsics.checkNotNullParameter(it, "it");
                    it.put("load_finish_time", Long.valueOf(System.currentTimeMillis()));
                    C1641406Ob.LIZIZ(c1641406Ob.LIZ, it.get("load_start_time"), new Function1<Long, Unit>() { // from class: com.bytedance.android.livesdk.widget.monitor.LiveWidgetMetrics$recordLoadFinsih$1.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(Long l) {
                            it.put("load_start_from_user_enter", Long.valueOf(l.longValue()));
                            return Unit.INSTANCE;
                        }
                    });
                    C1641406Ob.LIZIZ(c1641406Ob.LIZ, it.get("load_finish_time"), new Function1<Long, Unit>() { // from class: com.bytedance.android.livesdk.widget.monitor.LiveWidgetMetrics$recordLoadFinsih$1.2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(Long l) {
                            it.put("load_finish_from_user_enter", Long.valueOf(l.longValue()));
                            return Unit.INSTANCE;
                        }
                    });
                    C1641406Ob c1641406Ob2 = c1641406Ob;
                    Long l = it.get("load_start_time");
                    Long l2 = it.get("load_finish_time");
                    Function1<Long, Unit> function1 = new Function1<Long, Unit>() { // from class: com.bytedance.android.livesdk.widget.monitor.LiveWidgetMetrics$recordLoadFinsih$1.3
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(Long l3) {
                            it.put("load_cost_time", Long.valueOf(l3.longValue()));
                            return Unit.INSTANCE;
                        }
                    };
                    c1641406Ob2.getClass();
                    C1641406Ob.LIZIZ(l, l2, function1);
                    return Unit.INSTANCE;
                }
            });
        }
    }
}
