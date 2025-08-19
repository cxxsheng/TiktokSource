package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.IBaseUserBase;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.config.LIVE_ENABLE_VISIBILITY_SCOPE_SHARE;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nns, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1452930nns {
    public static final void LIZ(InterfaceC1591810rPs interfaceC1591810rPs, C20675715oe builder) {
        Integer numValueOf;
        IRoom value;
        List<IBaseUser> value2;
        List<IBaseUser> value3;
        Intrinsics.checkNotNullParameter(builder, "builder");
        if (interfaceC1591810rPs == null) {
            ALogger.e("RoomContextExt", "skip gen param, null roomContext");
            return;
        }
        if (!LIVE_ENABLE_VISIBILITY_SCOPE_SHARE.INSTANCE.getValue().booleanValue()) {
            ALogger.d("RoomContextExt", "skip gen param, switch false");
            return;
        }
        if (!Intrinsics.areEqual(interfaceC1591810rPs.isAnchor(), Boolean.TRUE)) {
            ALogger.d("RoomContextExt", "skip gen param, not anchor");
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start gen param, roomContext:[");
        sb.append(interfaceC1591810rPs.hashCode());
        sb.append(']');
        ALogger.d("RoomContextExt", StringBuilderCache.release(sb));
        InterfaceC1162204Zt<IRoom> room = interfaceC1591810rPs.getRoom();
        ArrayList<String> arrayList = null;
        if (room != null && (value = room.getValue()) != null) {
            numValueOf = Integer.valueOf(value.getRoomVisibilityRange());
            if (numValueOf != null) {
                if (numValueOf.intValue() != 1 && numValueOf.intValue() != 2) {
                    if (numValueOf.intValue() == 3) {
                        builder.LJZI = true;
                        InterfaceC1162204Zt<List<IBaseUser>> interfaceC1162204ZtZa = interfaceC1591810rPs.Za();
                        if (interfaceC1162204ZtZa != null && (value3 = interfaceC1162204ZtZa.getValue()) != null) {
                            HashMap<String, String> map = new HashMap<>();
                            for (IBaseUserBase iBaseUserBase : value3) {
                                map.put(iBaseUserBase.getIdString(), iBaseUserBase.getSecUid());
                            }
                            builder.LL = map;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("set whiteUidList,size:");
                            sb2.append(map.size());
                            ALogger.d("RoomContextExt", StringBuilderCache.release(sb2));
                            return;
                        }
                        return;
                    }
                    if (numValueOf.intValue() == 4) {
                        builder.LJZI = true;
                        InterfaceC1162204Zt<List<IBaseUser>> interfaceC1162204ZtYb = interfaceC1591810rPs.yb();
                        if (interfaceC1162204ZtYb != null && (value2 = interfaceC1162204ZtYb.getValue()) != null) {
                            arrayList = new ArrayList<>(CollectionsKt__IterablesKt.collectionSizeOrDefault(value2, 10));
                            Iterator<T> it = value2.iterator();
                            while (it.hasNext()) {
                                arrayList.add(((IBaseUserBase) it.next()).getIdString());
                            }
                        }
                        Intrinsics.checkNotNull(arrayList, "null cannot be cast to non-null type java.util.ArrayList<kotlin.String>");
                        builder.LLD = arrayList;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("set setBlackUidList,size:");
                        sb3.append(arrayList.size());
                        ALogger.d("RoomContextExt", StringBuilderCache.release(sb3));
                        return;
                    }
                } else {
                    builder.LJZI = true;
                    builder.LJZL = true;
                    return;
                }
            }
        } else {
            numValueOf = null;
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("skip gen param,visibility:");
        sb4.append(numValueOf);
        ALogger.d("RoomContextExt", StringBuilderCache.release(sb4));
    }
}
