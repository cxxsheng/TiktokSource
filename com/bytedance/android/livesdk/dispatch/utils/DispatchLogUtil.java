package com.bytedance.android.livesdk.dispatch.utils;

import X.C04YG;
import X.C1627510sLS;
import X.C18B2;
import X.C2359291HGy;
import X.C274780Aj3;
import X.C914880Zo3;
import X.C929660aBt;
import X.C929670aBu;
import X.InterfaceC1162204Zt;
import X.InterfaceC1702406ep;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class DispatchLogUtil {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(291));

    public enum InstanceType {
        FOLLOW("User", "follow"),
        UNFOLLOW("User", "unfollow"),
        DISLIKE("Dislike", "dislike");

        public final String action;
        public final String module;

        public final String getAction() {
            return this.action;
        }

        public final String getModule() {
            return this.module;
        }

        InstanceType(String str, String str2) {
            this.module = str;
            this.action = str2;
        }
    }

    public static void LIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (((Boolean) LIZ.getValue()).booleanValue()) {
            ALogger.e("DispatchLogUtil", msg);
        }
    }

    public static void LIZJ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (((Boolean) LIZ.getValue()).booleanValue()) {
            Boolean value = new SSettingKey<Boolean>() { // from class: X.07AV
                {
                    Boolean bool = Boolean.FALSE;
                }
            }.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            if (value.booleanValue()) {
                ToastUtil.centerToast(msg);
            }
        }
    }

    public static void LIZLLL(int i, InstanceType instanceType) {
        Intrinsics.checkNotNullParameter(instanceType, "instanceType");
        LJ(i, instanceType.getModule(), instanceType.getAction(), null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v51, types: [X.0sLS] */
    public static void LJFF(int i, String key, C18B2 c18b2) {
        long jCurrentTimeMillis;
        long j;
        Room value;
        String string;
        String anchorId;
        InterfaceC1162204Zt<Room> room;
        InterfaceC1702406ep<C1627510sLS> interfaceC1702406epAl1;
        C1627510sLS value2;
        Intrinsics.checkNotNullParameter(key, "key");
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        C04YG c04yg = RoomContext.R9;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(c04yg, null, 0L, 3);
        if (roomContextLIZLLL != null && (interfaceC1702406epAl1 = roomContextLIZLLL.Al1()) != null && (value2 = interfaceC1702406epAl1.getValue()) != 0) {
            c18b2 = value2;
        }
        if (c18b2 instanceof C18B2) {
            if (i == 1) {
                c18b2.d.put(key, Long.valueOf(jCurrentTimeMillis2));
            }
            Long l = (Long) ((LinkedHashMap) c18b2.d).get(key);
            if (l != null) {
                jCurrentTimeMillis = l.longValue();
            } else {
                jCurrentTimeMillis = System.currentTimeMillis();
            }
            if (i != 0 && i != 1) {
                j = jCurrentTimeMillis2 - jCurrentTimeMillis;
            } else {
                j = 0;
            }
            C2359291HGy.LIZLLL().sendLog("livesdk_schema_dispatcher_trace", MapsKt__MapsKt.mutableMapOf(TuplesKt.to(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, key), TuplesKt.to("type", String.valueOf(i)), TuplesKt.to("duration", String.valueOf(j))), Room.class, C274780Aj3.class);
            RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(c04yg, null, 0L, 3);
            if (roomContextLIZLLL2 != null && (room = roomContextLIZLLL2.getRoom()) != null) {
                value = room.getValue();
            } else {
                value = null;
            }
            String currentUserIdStr = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr();
            C929660aBt c929660aBtLIZ = C929670aBu.LIZ(key, "live_dispatch_handle");
            c929660aBtLIZ.LJ = "webcast_client_community";
            c929660aBtLIZ.LJIIIZ = Integer.valueOf(i);
            c929660aBtLIZ.LJIIJ = key;
            if (value != null) {
                string = Long.valueOf(value.getId()).toString();
            } else {
                string = null;
            }
            c929660aBtLIZ.LJI = string;
            c929660aBtLIZ.LJIIIIZZ = currentUserIdStr;
            if (value != null) {
                anchorId = value.getAnchorId();
            } else {
                anchorId = null;
            }
            c929660aBtLIZ.LJII = anchorId;
            C914880Zo3.LIZIZ(c929660aBtLIZ.LIZ(), null);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("path: ");
            sb.append(key);
            sb.append("  type:  ");
            sb.append(i);
            sb.append("  duration: ");
            sb.append(j);
            LIZ(StringBuilderCache.release(sb));
            if (i != 4) {
                if (i != 6) {
                    if (i == 8) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(key);
                        sb2.append(" 回调失败");
                        LIZJ(StringBuilderCache.release(sb2));
                        return;
                    }
                    return;
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(key);
                sb3.append(" 回调成功");
                LIZJ(StringBuilderCache.release(sb3));
                return;
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("执行 ");
            sb4.append(key);
            LIZJ(StringBuilderCache.release(sb4));
        }
    }

    public static void LJ(int i, String module, String action, C18B2 c18b2) {
        Intrinsics.checkNotNullParameter(module, "module");
        Intrinsics.checkNotNullParameter(action, "action");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(module);
        sb.append('/');
        sb.append(action);
        LJFF(i, StringBuilderCache.release(sb), c18b2);
    }

    public static void LIZIZ(long j, String module, String action, String fullSchema) {
        Intrinsics.checkNotNullParameter(module, "module");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(fullSchema, "fullSchema");
        long jCurrentTimeMillis = System.currentTimeMillis() - j;
        C2359291HGy.LIZLLL().sendLog("livesdk_schema_dispatcher", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("module", module), TuplesKt.to("action", action), TuplesKt.to("type", "dispatch"), TuplesKt.to("duration", String.valueOf(jCurrentTimeMillis)), TuplesKt.to("scheme", fullSchema)), Room.class, C274780Aj3.class);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("module 是 ");
        sb.append(module);
        sb.append("  action 是 ");
        sb.append(action);
        sb.append(" duration 是 ");
        sb.append(jCurrentTimeMillis);
        LIZ(StringBuilderCache.release(sb));
    }
}
