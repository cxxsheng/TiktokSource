package com.bytedance.android.livesdk.admin.prompt;

import X.C04YG;
import X.C066Z;
import X.C1134504Pc;
import X.C1606420rnR;
import X.C1627510sLS;
import X.C1639706Nk;
import X.C1870907Ei;
import X.C2359291HGy;
import X.C274780Aj3;
import X.C951570alE;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import android.os.SystemClock;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.room.IMicRoomService;
import com.bytedance.android.live.room.IMiddlewareMicRoomService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS298S0000000_2;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes34.dex */
public final class PrompterDataContext extends C1627510sLS {
    public static final C066Z f;
    public static final /* synthetic */ KProperty<Object>[] g;
    public final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS298S0000000_2.get$arr$(50));
    public final C951570alE c = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
    public final Set<C1639706Nk> d = new LinkedHashSet();
    public long e;

    public final InterfaceC1162704Zy<C1870907Ei> Zk1() {
        return (InterfaceC1162704Zy) this.c.LIZ(this, g[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(PrompterDataContext.class, "showingPrompt", "getShowingPrompt()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl);
        g = new KProperty[]{propertyReference1Impl};
        f = new C066Z();
    }

    public final void bl1(C1870907Ei c1870907Ei) {
        InterfaceC1162204Zt<User> user;
        if (Zk1().getValue() != null) {
            long jUptimeMillis = SystemClock.uptimeMillis() - this.e;
            User value = null;
            RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
            if (roomContextLIZLLL != null && (user = roomContextLIZLLL.getUser()) != null) {
                value = user.getValue();
            }
            ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
            f.getClass();
            Map<String, String> mapLIZIZ = C066Z.LIZIZ(value);
            mapLIZIZ.put("duration", String.valueOf(jUptimeMillis));
            iLiveLoggerLIZLLL.sendLogAsync("livesdk_prompter_message_duration", mapLIZIZ, Room.class, C274780Aj3.class);
        }
        Zk1().setValue(c1870907Ei);
        this.e = SystemClock.uptimeMillis();
    }

    public final void al1(String event) {
        Boolean boolValueOf;
        String str;
        User user;
        String idString;
        Intrinsics.checkNotNullParameter(event, "event");
        IMiddlewareMicRoomService iMiddlewareMicRoomService = (IMiddlewareMicRoomService) ServiceManager.getService(IMicRoomService.class);
        if (iMiddlewareMicRoomService != null) {
            boolValueOf = Boolean.valueOf(iMiddlewareMicRoomService.isMicRoom((Room) this.b.getValue()));
        } else {
            boolValueOf = null;
        }
        String str2 = "";
        if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
            str = "carousel";
        } else {
            int i = C1134504Pc.LIZ[((Room) this.b.getValue()).getStreamType().ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            str = "";
                        } else {
                            str = "third_party";
                        }
                    } else {
                        str = "game";
                    }
                } else {
                    str = "voice";
                }
            } else {
                str = UGCMonitor.TYPE_VIDEO;
            }
        }
        Pair[] pairArr = new Pair[4];
        pairArr[0] = TuplesKt.to("anchor_id", ((Room) this.b.getValue()).getOwnerUserIdString());
        pairArr[1] = TuplesKt.to("room_id", ((Room) this.b.getValue()).getIdStr());
        pairArr[2] = TuplesKt.to("room_type", str);
        C1870907Ei value = Zk1().getValue();
        if (value != null && (user = value.b) != null && (idString = user.getIdString()) != null) {
            str2 = idString;
        }
        pairArr[3] = TuplesKt.to("aweme_id", str2);
        C2359291HGy.LIZLLL().sendLogAsync(event, MapsKt__MapsKt.mutableMapOf(pairArr), new Object[0]);
    }
}
