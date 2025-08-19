package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.revenue.fight.TeamFightContext;
import com.bytedance.android.live.liveinteract.revenue.linkroomfight.core.LinkRoomFightContext;
import com.bytedance.android.live.profit.dress.config.IPropConfig;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.collections.MapsKt___MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS369S0000000_15;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt___SequencesKt;

/* renamed from: X.0Q1B, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0Q1B {
    public static String LIZIZ() {
        TeamFightContext teamFightContextLIZJ;
        InterfaceC1162304Zu interfaceC1162304Zu;
        InterfaceC1162304Zu interfaceC1162304Zu2;
        LinkRoomFightContext.i.getClass();
        if (C308710Bwg.LIZLLL()) {
            LinkRoomFightContext linkRoomFightContextLIZ = C308710Bwg.LIZ();
            if (linkRoomFightContextLIZ != null && (interfaceC1162304Zu2 = (InterfaceC1162304Zu) linkRoomFightContextLIZ.h.LIZ(linkRoomFightContextLIZ, LinkRoomFightContext.j[7])) != null) {
                return (String) interfaceC1162304Zu2.getValue();
            }
            return null;
        }
        TeamFightContext.j.getClass();
        if (C306630BtK.LJIIIIZZ() && (teamFightContextLIZJ = C306630BtK.LIZJ()) != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) teamFightContextLIZJ.i.LIZ(teamFightContextLIZJ, TeamFightContext.k[8])) != null) {
            return (String) interfaceC1162304Zu.getValue();
        }
        return null;
    }

    public static String LIZJ() {
        boolean z;
        long roomId;
        String str;
        IRoom value;
        String strLIZIZ = LIZIZ();
        if (strLIZIZ != null && strLIZIZ.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return null;
        }
        InterfaceC670420QBh interfaceC670420QBhLIZ = C1635900sYz.LIZ();
        String strLIZIZ2 = LIZIZ();
        Intrinsics.checkNotNull(strLIZIZ2);
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null && (value = room.getValue()) != null) {
            roomId = value.getRoomId();
        } else {
            roomId = 0;
        }
        C0Q1C c0q1c = (C0Q1C) interfaceC670420QBhLIZ.getDressData(strLIZIZ2, 31, roomId, "RevenueDressResource asyncCrownBeautyEffectId", new InterfaceC21096517aK() { // from class: X.0Q1D
            @Override // X.InterfaceC21096517aK
            public final void LIZIZ(String str2) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("#DressResourceDebug# [getTimeFightPkInProgress] onSyncSuccess id ");
                sb.append(str2);
                ALogger.i("RevenueDressResource", StringBuilderCache.release(sb));
            }

            @Override // X.InterfaceC21096517aK
            public final void LIZ(int i, String str2, String version, String str3) {
                Intrinsics.checkNotNullParameter(version, "version");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("#DressResourceDebug# [getTimeFightPkInProgress] onSyncFailed id ");
                sb.append(str2);
                ALogger.i("RevenueDressResource", StringBuilderCache.release(sb));
            }
        });
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#DressResourceDebug# [getTimeFightPkInProgress] getDressModel config ");
        if (c0q1c != null) {
            str = c0q1c.LIZLLL;
        } else {
            str = null;
        }
        sb.append(str);
        ALogger.i("RevenueDressResource", StringBuilderCache.release(sb));
        if (c0q1c == null) {
            return null;
        }
        return c0q1c.LIZLLL;
    }

    public static String LIZ(int i) {
        boolean z;
        long roomId;
        String strJoinToString$default;
        Map<Long, IPropConfig> map;
        IPropConfig iPropConfig;
        IImageModel staticLinkmicImg;
        Map<Long, IPropConfig> map2;
        IRoom value;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#DressResourceDebug# [getCrownSettingIcon] dressId ");
        sb.append(LIZIZ());
        ALogger.i("RevenueDressResource", StringBuilderCache.release(sb));
        String strLIZIZ = LIZIZ();
        int i2 = 1;
        if (strLIZIZ != null && strLIZIZ.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return null;
        }
        InterfaceC670420QBh interfaceC670420QBhLIZ = C1635900sYz.LIZ();
        String strLIZIZ2 = LIZIZ();
        Intrinsics.checkNotNull(strLIZIZ2);
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null && (value = room.getValue()) != null) {
            roomId = value.getRoomId();
        } else {
            roomId = 0;
        }
        C0Q1C c0q1c = (C0Q1C) interfaceC670420QBhLIZ.getDressData(strLIZIZ2, 31, roomId, "RevenueDressResource asyncCrownBeautyEffectId", new InterfaceC21096517aK() { // from class: X.0Q1E
            @Override // X.InterfaceC21096517aK
            public final void LIZIZ(String str) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("#DressResourceDebug# [getCrownSettingIcon] onSyncSuccess id ");
                sb2.append(str);
                ALogger.i("RevenueDressResource", StringBuilderCache.release(sb2));
            }

            @Override // X.InterfaceC21096517aK
            public final void LIZ(int i3, String str, String version, String str2) {
                Intrinsics.checkNotNullParameter(version, "version");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("#DressResourceDebug# [getCrownSettingIcon] onSyncFailed id ");
                sb2.append(str);
                ALogger.i("RevenueDressResource", StringBuilderCache.release(sb2));
            }
        });
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("#DressResourceDebug# [getCrownSettingIcon] getDressModel config ");
        if (c0q1c != null && (map2 = c0q1c.LIZ) != null) {
            final AFLambdaS369S0000000_15 valueTransformer = AFLambdaS369S0000000_15.get$arr$(70);
            Intrinsics.checkNotNullParameter(valueTransformer, "valueTransformer");
            strJoinToString$default = SequencesKt___SequencesKt.joinToString$default(MapsKt___MapsKt.asSequence(map2), null, "{", "}", 0, null, new Function1() { // from class: X.01U2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Function1 function1 = valueTransformer;
                    Map.Entry it = (Map.Entry) obj;
                    Intrinsics.checkNotNullParameter(it, "it");
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(it.getKey());
                    sb3.append('=');
                    sb3.append((String) function1.invoke(it.getValue()));
                    return StringBuilderCache.release(sb3);
                }
            }, 25, null);
        } else {
            strJoinToString$default = null;
        }
        sb2.append(strJoinToString$default);
        ALogger.i("RevenueDressResource", StringBuilderCache.release(sb2));
        if (i != 2) {
            if (i != 3) {
                i2 = 0;
            }
        } else {
            i2 = 2;
        }
        long j = i2;
        if (c0q1c == null || (map = c0q1c.LIZ) == null || (iPropConfig = map.get(Long.valueOf(j))) == null || (staticLinkmicImg = iPropConfig.getStaticLinkmicImg()) == null || staticLinkmicImg.getUrls() == null || staticLinkmicImg.getUrls().size() <= 0) {
            return null;
        }
        return staticLinkmicImg.getUrls().get(0);
    }
}
