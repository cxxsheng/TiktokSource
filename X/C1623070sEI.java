package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.event.ApmTraceEvent;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.ToolbarReasonTag;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0sEI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1623070sEI {
    public static final C1623070sEI LIZ = new C1623070sEI();
    public static final PluginProperty<Long> LIZIZ = new PluginProperty<>("live_toolbar_alog_upload_record", 0L);

    public static void LIZJ(int i, String str, boolean z) {
        String str2;
        C944720aaB c944720aaB = new C944720aaB("ttlive_common_slot_error_alog_upload", LiveTracingMonitor.EventModule.common);
        c944720aaB.LJIILIIL(0);
        c944720aaB.LJ("id", String.valueOf(i));
        if (z) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        c944720aaB.LJ("isAnchor", str2);
        c944720aaB.LJ("type", str);
        c944720aaB.LIZ().LIZ();
    }

    public final void LIZ(int i, String str, boolean z) {
        String strValueOf = String.valueOf(i);
        String strLIZJ = C1623170sES.LIZJ(i);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ToolbarCheck : ");
        sb.append(strValueOf);
        sb.append(' ');
        sb.append(str);
        sb.append(" reason: ");
        sb.append(strLIZJ);
        ALogger.i("NewToolbarLog", StringBuilderCache.release(sb));
        RxBus rxBusLIZJ = RxBus.LIZJ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("ToolbarCheck : ");
        sb2.append(strValueOf);
        sb2.append(' ');
        sb2.append(str);
        sb2.append(" reason: ");
        sb2.append(strLIZJ);
        rxBusLIZJ.LIZ(new ApmTraceEvent("ToolbarCheck", StringBuilderCache.release(sb2)));
        String str2 = "";
        if (!Intrinsics.areEqual(str, "Success") && !StringsKt__StringsKt.contains$default((CharSequence) strLIZJ, (CharSequence) ToolbarReasonTag.NORMAL.getTag(), false, 2, (Object) null)) {
            LIZIZ(i, str, strLIZJ, "", z);
            if (!Intrinsics.areEqual(str, "Success")) {
                C1623270sEc value = C1623400sEp.LIZ.getValue();
                if (value.LIZIZ()) {
                    if (value.LJ() != -1 && i != value.LJ()) {
                        return;
                    }
                    String strLIZLLL = value.LIZLLL();
                    if (strLIZLLL != null && strLIZLLL.length() > 0 && !Intrinsics.areEqual(str, value.LIZLLL())) {
                        return;
                    }
                    String strLIZJ2 = value.LIZJ();
                    if (strLIZJ2 != null && strLIZJ2.length() > 0 && !StringsKt__StringsKt.contains$default((CharSequence) strLIZJ, (CharSequence) value.LIZJ(), false, 2, (Object) null)) {
                        return;
                    }
                    try {
                        int iLIZ = value.LIZ();
                        int iLJFF = value.LJFF();
                        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                        PluginProperty<Long> pluginProperty = LIZIZ;
                        Long lLIZ = pluginProperty.LIZ();
                        Intrinsics.checkNotNullExpressionValue(lLIZ, "getValue(...)");
                        if (jCurrentTimeMillis - lLIZ.longValue() > iLJFF) {
                            long j = jCurrentTimeMillis - iLIZ;
                            InterfaceC936960aNf interfaceC936960aNf = (InterfaceC936960aNf) ServiceManager.getService(InterfaceC936960aNf.class);
                            if (interfaceC936960aNf != null) {
                                interfaceC936960aNf.LLILLJJLI(j, jCurrentTimeMillis, "ttlive_toolbar");
                            }
                            C289910BHu.LJ(pluginProperty, Long.valueOf(jCurrentTimeMillis));
                            LIZJ(i, str, z);
                            ALogger.i("NewToolbarLog", "upload alog success");
                            return;
                        }
                        ALogger.i("NewToolbarLog", "upload alog interval");
                        return;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vie2.to.dy.bot12", "upalo", "java/lang/Exception", ProfileManager.VERSION);
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("upload alog error! ");
                        String string = e.toString();
                        if (string != null) {
                            str2 = string;
                        }
                        sb3.append(str2);
                        ALogger.i("NewToolbarLog", StringBuilderCache.release(sb3));
                        return;
                    }
                }
                return;
            }
            return;
        }
        if (!Intrinsics.areEqual(str, "Success")) {
            return;
        }
        LIZIZ(i, str, strLIZJ, "", z);
    }

    public static void LIZIZ(int i, String str, String str2, String str3, boolean z) {
        boolean z2;
        String str4;
        RoomContext roomContextLIZLLL;
        InterfaceC1162204Zt<Room> room;
        Room value;
        C1888507Lc c1888507Lc = new C1888507Lc();
        c1888507Lc.LIZ = i;
        c1888507Lc.LJIIJJI.LIZIZ = false;
        if (str3.length() == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2 && ((roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3)) == null || (room = roomContextLIZLLL.getRoom()) == null || (value = room.getValue()) == null || (str3 = Long.valueOf(value.getId()).toString()) == null)) {
            str3 = "";
        }
        Pair[] pairArr = new Pair[7];
        pairArr[0] = TuplesKt.to("action", "ToolbarCheck");
        pairArr[1] = TuplesKt.to("result", str);
        pairArr[2] = TuplesKt.to("id", String.valueOf(c1888507Lc.LIZ));
        if (z) {
            str4 = ProfileManager.VERSION;
        } else {
            str4 = "0";
        }
        pairArr[3] = TuplesKt.to("isAnchor", str4);
        pairArr[4] = TuplesKt.to("roomId", str3);
        pairArr[5] = TuplesKt.to(MiPushCommandMessage.KEY_REASON, str2);
        pairArr[6] = TuplesKt.to("fromMsg", String.valueOf(c1888507Lc.LJIIJJI.LIZIZ));
        C2359291HGy.LIZLLL().sendLog("livesdk_toolbar_check_load_icon", MapsKt__MapsKt.mapOf(pairArr), Room.class, C274780Aj3.class);
    }
}
