package X;

import android.content.Context;
import android.view.View;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.model.ILinkmicInteractEntrance;
import com.bytedance.android.livesdk.chatroom.model.interact.IButtonInfo;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0C0b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C310780C0b extends C0C1L {
    public final Context LJFF;
    public final ILinkmicInteractEntrance LJI;
    public final String LJII;
    public final IButtonInfo LJIIIIZZ;
    public final String LJIIIZ;
    public final boolean LJIIJ;

    @Override // X.C0C1L
    public final int LIZLLL() {
        return 0;
    }

    @Override // X.C0C1L
    public final String LJFF() {
        return this.LJIIIZ;
    }

    @Override // X.C0C1L
    public final boolean LJIIIIZZ() {
        return this.LJIIJ;
    }

    @Override // X.C0C1L
    public final String LJIIIZ() {
        String name;
        ILinkmicInteractEntrance iLinkmicInteractEntrance = this.LJI;
        if (iLinkmicInteractEntrance == null || (name = iLinkmicInteractEntrance.getName()) == null) {
            return "";
        }
        return name;
    }

    public static boolean LJIIL(String str) {
        String ownerUserIdString;
        IRoom value;
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null && (value = room.getValue()) != null) {
            ownerUserIdString = value.getOwnerUserIdString();
        } else {
            ownerUserIdString = null;
        }
        return Intrinsics.areEqual(ownerUserIdString, str);
    }

    @Override // X.C0C1L
    public final void LIZ(HSImageView icon) {
        IImageModel icon2;
        Intrinsics.checkNotNullParameter(icon, "icon");
        IButtonInfo iButtonInfo = this.LJIIIIZZ;
        if (iButtonInfo != null) {
            icon2 = iButtonInfo.getIcon();
        } else {
            icon2 = null;
        }
        ImageUtil.LJIIL(icon, icon2);
    }

    @Override // X.C0C1L
    public final void LJIIJ(View v) {
        String schema;
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(v, "v");
        IButtonInfo iButtonInfo = this.LJIIIIZZ;
        if (iButtonInfo == null || (schema = iButtonInfo.getSchema()) == null) {
            schema = "";
        }
        if (schema.length() > 0) {
            ((IBaseLiveActionHandler) ServiceManager.LJIIJ(IBaseLiveActionHandler.class)).handle(this.LJFF, new C07Y1(schema).LIZJ());
        }
        this.LIZ.dismissDialog();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("entranceId: ");
        sb.append(this.LJI.getEntranceId());
        sb.append(", schema: ");
        sb.append(schema);
        ALogger.i("AdventureEntranceItem", StringBuilderCache.release(sb));
        long entranceId = this.LJI.getEntranceId();
        if (entranceId == ILinkmicInteractEntrance.LinkmicInteractEntranceID.LINKMIC_INTERACT_ENTRANCE_ID_ADVENTURE_INVITE.getValue()) {
            String str3 = this.LJII;
            str3.toString();
            boolean zLJIIL = LJIIL(this.LJII);
            HashMap map = new HashMap();
            C06XT.LIZ(map);
            map.put("to_user_id", str3);
            if (zLJIIL) {
                str2 = "anchor";
            } else {
                str2 = "guest";
            }
            map.put("to_user_type", str2);
            map.put("request_page", "link_interact_panel");
            MiddlewareLiveLogger.inst().sendLog("livesdk_room_meetgame_invite_icon_click", map, IRoom.class, C274780Aj3.class);
            return;
        }
        if (entranceId != ILinkmicInteractEntrance.LinkmicInteractEntranceID.LINKMIC_INTERACT_ENTRANCE_ID_ADVENTURE_INVITE_LIST.getValue()) {
            return;
        }
        if (Intrinsics.areEqual(C309430Bxq.LJJJJZI(), this.LJII)) {
            str = "my_link_interact_panel";
        } else {
            str = "other_link_interact_panel";
        }
        HashMap map2 = new HashMap();
        C06XT.LIZ(map2);
        map2.put("request_page", str);
        MiddlewareLiveLogger.inst().sendLog("livesdk_room_meetgame_invite_message_icon_click", map2, IRoom.class, C274780Aj3.class);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C310780C0b(Context context, ILinkmicInteractEntrance entrance, InterfaceC310990C0w action, String toUserId) {
        IButtonInfo iButtonInfo;
        String toast;
        super(action);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(entrance, "entrance");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        this.LJFF = context;
        this.LJI = entrance;
        this.LJII = toUserId;
        List<IButtonInfo> buttons = entrance.getButtons();
        if (buttons != null) {
            iButtonInfo = buttons.get(0);
        } else {
            iButtonInfo = null;
        }
        this.LJIIIIZZ = iButtonInfo;
        this.LJIIIZ = (iButtonInfo == null || (toast = iButtonInfo.getToast()) == null) ? "" : toast;
        this.LJIIJ = iButtonInfo != null ? iButtonInfo.getDisable() : false;
    }
}
