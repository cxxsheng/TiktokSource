package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar;

import X.C078T;
import X.C078U;
import X.C1617020s4X;
import X.C18545078a;
import X.C270180Abd;
import X.C917970Zt2;
import com.bytedance.android.live.core.setting.LiveInfraSettingKeys;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.room.IMicRoomService;
import com.bytedance.android.live.room.IMiddlewareMicRoomService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.config.link.VideoTalkIntegrationUtils;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public class ToolbarConstraints {
    public static final Map<String, WeakReference<ToolbarConstraints>> LJFF = new LinkedHashMap();
    public DataCenter LIZJ;

    @SerializedName("slots")
    public final List<ToolbarSlot> LIZ = CollectionsKt__CollectionsKt.emptyList();
    public final Map<String, ToolbarSlot> LIZIZ = new LinkedHashMap();
    public final Map<String, C078T> LIZLLL = new LinkedHashMap();
    public final List<ToolbarSlot> LJ = new ArrayList();

    public List<ToolbarSlot> LIZ() {
        return this.LIZ;
    }

    public static final class Companion {
        /* JADX WARN: Multi-variable type inference failed */
        public static void LIZ(ToolbarConstraints toolbarConstraints) {
            Map<String, C078T> map = toolbarConstraints.LIZLLL;
            Map<String, ToolbarSlot> map2 = toolbarConstraints.LIZIZ;
            for (ToolbarSlot toolbarSlot : toolbarConstraints.LIZ()) {
                if (toolbarSlot.LIZLLL()) {
                    ((ArrayList) toolbarConstraints.LJ).add(toolbarSlot);
                } else {
                    int i = 0;
                    for (Object obj : toolbarSlot.LJ()) {
                        int i2 = i + 1;
                        if (i < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        int size = toolbarSlot.LJ().size() - i;
                        int i3 = 0;
                        for (Object obj2 : (List) obj) {
                            int i4 = i3 + 1;
                            if (i3 < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                            }
                            final int priority = (toolbarSlot.getPriority() << 16) | (size << 8);
                            map.put(obj2, new C078T(priority) { // from class: X.078Y
                                public final int LIZ;

                                @Override // X.C078T
                                public final int LIZ() {
                                    return this.LIZ;
                                }

                                {
                                    this.LIZ = priority;
                                }
                            });
                            map2.put(obj2, toolbarSlot);
                            i3 = i4;
                        }
                        i = i2;
                    }
                }
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static void LIZIZ(final ToolbarConstraints toolbarConstraints) {
            Object next;
            List<List<String>> listLJ;
            List listFlatten;
            List<List<String>> listLJ2;
            List listFlatten2;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Constraint AB, sort: ");
            SettingKey<Integer> settingKey = C917970Zt2.LJ;
            sb.append(settingKey.getValue());
            C078U.LIZ(StringBuilderCache.release(sb));
            Integer value = settingKey.getValue();
            if (value != null && value.intValue() != 0 && value != null && value.intValue() != 1 && value.intValue() == 2) {
                int iLIZ = C18545078a.LIZ((C078T) ((LinkedHashMap) toolbarConstraints.LIZLLL).get("GIFT"));
                ToolbarSlot toolbarSlot = (ToolbarSlot) ((LinkedHashMap) toolbarConstraints.LIZIZ).get("FAST_GIFT");
                Boolean value2 = LiveInfraSettingKeys.LIVE_TOOLBAR_RAISE_PRIORITY_FAST_GIFT_SLOT.getValue();
                Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
                if (value2.booleanValue() && toolbarSlot != null && (listLJ2 = toolbarSlot.LJ()) != null && (listFlatten2 = CollectionsKt__IterablesKt.flatten(listLJ2)) != null) {
                    for (Object obj : listFlatten2) {
                        final int iLIZ2 = C18545078a.LIZ((C078T) ((LinkedHashMap) toolbarConstraints.LIZLLL).get(obj));
                        final int i = (2147418112 & iLIZ) + (iLIZ2 & 65280);
                        Map<String, C078T> map = toolbarConstraints.LIZLLL;
                        final Function0<Integer> function0 = new Function0<Integer>() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarConstraints$Companion$transformConstraintWithSortingAb$1$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Integer invoke() {
                                DataCenter dataCenter = toolbarConstraints.LIZJ;
                                if (dataCenter == null) {
                                    return Integer.valueOf(i);
                                }
                                boolean z = false;
                                Integer num = (Integer) dataCenter.get("data_link_state", (String) 0);
                                Intrinsics.checkNotNull(num);
                                boolean zLIZ = C270180Abd.LIZ(num.intValue(), 32);
                                boolean zLIZ2 = C270180Abd.LIZ(num.intValue(), 8);
                                Room room = (Room) dataCenter.get("data_room", (String) new Room());
                                if (((IMiddlewareMicRoomService) ServiceManager.LJIIJ(IMicRoomService.class)).isMicRoom(room) && ((Boolean) dataCenter.get("data_microom_host_stats", (String) Boolean.FALSE)).booleanValue()) {
                                    z = true;
                                }
                                if (!zLIZ2 && !zLIZ && !z) {
                                    if (C1617020s4X.LIZ.getValue().LIZJ() && room != null && room.isMergeVSRoom()) {
                                        return Integer.valueOf(iLIZ2);
                                    }
                                    return Integer.valueOf(i);
                                }
                                return Integer.valueOf(iLIZ2);
                            }
                        };
                        map.put(obj, new C078T(function0) { // from class: X.078R
                            public final Function0<Integer> LIZ;

                            @Override // X.C078T
                            public final int LIZ() {
                                return this.LIZ.invoke().intValue();
                            }

                            {
                                Intrinsics.checkNotNullParameter(function0, "eval");
                                this.LIZ = function0;
                            }
                        });
                    }
                }
                ToolbarSlot toolbarSlot2 = (ToolbarSlot) ((LinkedHashMap) toolbarConstraints.LIZIZ).get("INTERACTION");
                if (toolbarSlot2 != null && (listLJ = toolbarSlot2.LJ()) != null && (listFlatten = CollectionsKt__IterablesKt.flatten(listLJ)) != null) {
                    for (Object obj2 : listFlatten) {
                        final int iLIZ3 = C18545078a.LIZ((C078T) ((LinkedHashMap) toolbarConstraints.LIZLLL).get(obj2));
                        final int i2 = iLIZ3 & 65280;
                        Map<String, C078T> map2 = toolbarConstraints.LIZLLL;
                        final Function0<Integer> function02 = new Function0<Integer>() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarConstraints$Companion$transformConstraintWithSortingAb$2$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Integer invoke() {
                                DataCenter dataCenter = toolbarConstraints.LIZJ;
                                if (dataCenter == null) {
                                    return Integer.valueOf(iLIZ3);
                                }
                                Room room = (Room) dataCenter.get("data_room", (String) new Room());
                                Boolean bool = (Boolean) dataCenter.get("data_is_anchor", (String) Boolean.FALSE);
                                Object obj3 = dataCenter.get("data_live_mode", (String) LiveMode.AUDIO);
                                Integer num = (Integer) dataCenter.get("data_link_state", (String) 0);
                                if (new SSettingKey<Boolean>() { // from class: X.078S
                                    {
                                        Boolean bool2 = Boolean.TRUE;
                                    }
                                }.getValue().booleanValue() && !bool.booleanValue() && obj3 == LiveMode.VIDEO && num != null && num.intValue() == 0 && VideoTalkIntegrationUtils.INSTANCE.isAnchorIntegrationV2(room)) {
                                    return Integer.valueOf(i2);
                                }
                                return Integer.valueOf(iLIZ3);
                            }
                        };
                        map2.put(obj2, new C078T(function02) { // from class: X.078R
                            public final Function0<Integer> LIZ;

                            @Override // X.C078T
                            public final int LIZ() {
                                return this.LIZ.invoke().intValue();
                            }

                            {
                                Intrinsics.checkNotNullParameter(function02, "eval");
                                this.LIZ = function02;
                            }
                        });
                    }
                }
                Iterator<T> it = toolbarConstraints.LIZ().iterator();
                do {
                    next = null;
                    if (!it.hasNext()) {
                        break;
                    } else {
                        next = it.next();
                    }
                } while (!((ToolbarSlot) next).LIZLLL());
                ToolbarSlot toolbarSlot3 = (ToolbarSlot) next;
                if (toolbarSlot3 == null) {
                    return;
                }
                for (Object obj3 : toolbarSlot3.LJ()) {
                    List list = (List) obj3;
                    if (list.size() == 1 && Intrinsics.areEqual(CollectionsKt___CollectionsKt.first(list), "INTERACTION_ROOM")) {
                        if (obj3 != null) {
                            toolbarSlot3.LJ().remove(obj3);
                            return;
                        }
                        return;
                    }
                }
            }
        }
    }
}
