package X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.template.ITemplateContext;
import com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomRecyclableWidget;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomAvator;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rwT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1612020rwT implements InterfaceC1612240rwp {
    public LifecycleOwner a;
    public Fragment b;
    public DataCenter c;
    public C1627510sLS d;
    public InterfaceC1612480rxD e;
    public final boolean f;

    @Override // X.InterfaceC1612240rwp
    public final InterfaceC1612480rxD LIZ() {
        return this.e;
    }

    @Override // X.InterfaceC1612240rwp
    public final LifecycleOwner LIZLLL() {
        return this.a;
    }

    @Override // X.InterfaceC1612240rwp
    public final DataCenter getDataCenter() {
        return this.c;
    }

    @Override // X.InterfaceC1612240rwp
    public final Fragment getFragment() {
        return this.b;
    }

    @Override // X.InterfaceC1612240rwp
    public final C1627510sLS getRoomContext() {
        return this.d;
    }

    @Override // X.InterfaceC1612240rwp
    public final boolean isViewValid() {
        return this.f;
    }

    @Override // X.InterfaceC1612240rwp
    public final Context getContext() {
        return this.b.getContext();
    }

    @Override // X.InterfaceC1612240rwp
    public final boolean isAnchor() {
        Object obj = this.c.get("data_is_anchor", (String) Boolean.FALSE);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        return ((Boolean) obj).booleanValue();
    }

    @Override // X.InterfaceC1612240rwp
    public final boolean isPortrait() {
        Object obj = this.c.get("data_is_portrait", (String) Boolean.FALSE);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        return ((Boolean) obj).booleanValue();
    }

    @Override // X.InterfaceC1612240rwp
    public final IRoom getRoom() {
        InterfaceC1591810rPs interfaceC1591810rPsLJI;
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        String idStr = null;
        IRoom iRoom = (IRoom) this.c.get("data_room", (String) null);
        if (iRoom == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cur room is null.room id :");
            C1627510sLS c1627510sLS = this.d;
            if (c1627510sLS != null && (interfaceC1591810rPsLJI = C1689206ch.LJI(c1627510sLS)) != null && (room = interfaceC1591810rPsLJI.getRoom()) != null && (value = room.getValue()) != null) {
                idStr = value.getIdStr();
            }
            sb.append(idStr);
            ALogger.e("UserInfoWidgetAbility", StringBuilderCache.release(sb));
        }
        return iRoom;
    }

    @Override // X.InterfaceC1612240rwp
    public final boolean LIZIZ() {
        boolean zCanTemplateElementLoad;
        RoomAvator roomAvatorLIZJ;
        InterfaceC1162704Zy<ITemplateContext> templateContext;
        ITemplateContext value;
        InterfaceC1591810rPs interfaceC1591810rPsLJI;
        InterfaceC1162204Zt<IRoom> room;
        IRoom value2;
        String idStr = null;
        IRoom iRoom = (IRoom) this.c.get("data_room", (String) null);
        if (iRoom == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cur room is null.room id :");
            C1627510sLS c1627510sLS = this.d;
            if (c1627510sLS != null && (interfaceC1591810rPsLJI = C1689206ch.LJI(c1627510sLS)) != null && (room = interfaceC1591810rPsLJI.getRoom()) != null && (value2 = room.getValue()) != null) {
                idStr = value2.getIdStr();
            }
            sb.append(idStr);
            ALogger.e("UserInfoWidgetAbility", StringBuilderCache.release(sb));
        }
        InterfaceC1591810rPs interfaceC1591810rPsLJFF = C1689206ch.LJFF(0L, this.c);
        if (interfaceC1591810rPsLJFF != null && (templateContext = interfaceC1591810rPsLJFF.getTemplateContext()) != null && (value = templateContext.getValue()) != null) {
            zCanTemplateElementLoad = value.canTemplateElementLoad("anchor_avatar");
        } else {
            zCanTemplateElementLoad = false;
        }
        if (!zCanTemplateElementLoad) {
            return true;
        }
        if (iRoom == null || (roomAvatorLIZJ = C0AGY.LIZJ(iRoom)) == null || roomAvatorLIZJ.getFansClubType() != 0) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1612240rwp
    public final IImageModel getAvatarThumb() {
        InterfaceC1162704Zy<ITemplateContext> templateContext;
        ITemplateContext value;
        RoomAvator roomAvatorLIZJ;
        String idStr;
        InterfaceC1591810rPs interfaceC1591810rPsLJI;
        InterfaceC1162204Zt<IRoom> room;
        IRoom value2;
        Room room2 = (Room) this.c.get("data_room", (String) null);
        if (room2 == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cur room is null.room id :");
            C1627510sLS c1627510sLS = this.d;
            if (c1627510sLS != null && (interfaceC1591810rPsLJI = C1689206ch.LJI(c1627510sLS)) != null && (room = interfaceC1591810rPsLJI.getRoom()) != null && (value2 = room.getValue()) != null) {
                idStr = value2.getIdStr();
            } else {
                idStr = null;
            }
            sb.append(idStr);
            ALogger.e("UserInfoWidgetAbility", StringBuilderCache.release(sb));
        }
        InterfaceC1591810rPs interfaceC1591810rPsLJFF = C1689206ch.LJFF(0L, this.c);
        if (interfaceC1591810rPsLJFF != null && (templateContext = interfaceC1591810rPsLJFF.getTemplateContext()) != null && (value = templateContext.getValue()) != null && value.canTemplateElementLoad("anchor_avatar")) {
            if (room2 == null || (roomAvatorLIZJ = C0AGY.LIZJ(room2)) == null) {
                return null;
            }
            return roomAvatorLIZJ.getAvatar();
        }
        User owner = room2.getOwner();
        if (owner == null) {
            return null;
        }
        return owner.getAvatarThumbByRoomAuth(room2.mRoomAuthStatus);
    }

    @Override // X.InterfaceC1612240rwp
    public final String getName() {
        InterfaceC1162704Zy<ITemplateContext> templateContext;
        ITemplateContext value;
        RoomAvator roomAvatorLIZJ;
        String idStr;
        InterfaceC1591810rPs interfaceC1591810rPsLJI;
        InterfaceC1162204Zt<IRoom> room;
        IRoom value2;
        Room room2 = (Room) this.c.get("data_room", (String) null);
        if (room2 == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cur room is null.room id :");
            C1627510sLS c1627510sLS = this.d;
            if (c1627510sLS != null && (interfaceC1591810rPsLJI = C1689206ch.LJI(c1627510sLS)) != null && (room = interfaceC1591810rPsLJI.getRoom()) != null && (value2 = room.getValue()) != null) {
                idStr = value2.getIdStr();
            } else {
                idStr = null;
            }
            sb.append(idStr);
            ALogger.e("UserInfoWidgetAbility", StringBuilderCache.release(sb));
        }
        InterfaceC1591810rPs interfaceC1591810rPsLJFF = C1689206ch.LJFF(0L, this.c);
        if (interfaceC1591810rPsLJFF != null && (templateContext = interfaceC1591810rPsLJFF.getTemplateContext()) != null && (value = templateContext.getValue()) != null && value.canTemplateElementLoad("anchor_avatar")) {
            if (room2 == null || (roomAvatorLIZJ = C0AGY.LIZJ(room2)) == null) {
                return null;
            }
            return roomAvatorLIZJ.getNickName();
        }
        User owner = room2.getOwner();
        if (owner == null) {
            return null;
        }
        return owner.getRemarkNameOrNickname();
    }

    public C1612020rwT(MiddlewareRoomRecyclableWidget widgetLifeOwner, Fragment fragment, DataCenter dataCenter, C1627510sLS c1627510sLS, InterfaceC1612480rxD userInfoVM, boolean z) {
        Intrinsics.checkNotNullParameter(widgetLifeOwner, "widgetLifeOwner");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(userInfoVM, "userInfoVM");
        this.a = widgetLifeOwner;
        this.b = fragment;
        this.c = dataCenter;
        this.d = c1627510sLS;
        this.e = userInfoVM;
        this.f = z;
    }
}
