package X;

import android.view.View;
import com.bytedance.android.live.base.model.loginguide.LoginGuideScene;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.livesdk.chatroom.utils.VrUtils;
import com.bytedance.android.livesdk.dislike.ActionsManager;
import com.bytedance.android.livesdk.dislike.action.OptionAction;
import com.bytedance.android.livesdk.dispatch.utils.DispatchLogUtil;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.log.model.LiveAdLog;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06Ty, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1656706Ty extends OptionAction {
    public final ActionsManager LJ;

    @Override // com.bytedance.android.livesdk.dislike.action.OptionAction
    public final LoginGuideScene LJFF() {
        return C1766206p7.LIZJ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1656706Ty(ActionsManager actionsManager) {
        super(actionsManager);
        Intrinsics.checkNotNullParameter(actionsManager, "actionsManager");
        this.LJ = actionsManager;
    }

    @Override // com.bytedance.android.livesdk.dislike.action.OptionAction
    public final void LIZ(View v) {
        String strLIZJ;
        String str;
        String ownerUserIdString;
        Intrinsics.checkNotNullParameter(v, "v");
        if (C635910OqA.LIZIZ()) {
            Lazy lazy = DispatchLogUtil.LIZ;
            DispatchLogUtil.LIZLLL(0, DispatchLogUtil.InstanceType.UNFOLLOW);
            RxBus.LIZJ().LIZ(new C1545505uc(1, this.LIZIZ, this.LJ.LIZJ, null, true, 8));
            return;
        }
        RxBus.LIZJ().LIZ(new C1545505uc(1, this.LIZIZ, this.LJ.LIZJ, null, false, 24));
        ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
        String str2 = "";
        if (!filter.getMap().containsKey("enter_from_merge")) {
            strLIZJ = "";
        } else {
            strLIZJ = filter.getMap().get("enter_from_merge");
        }
        if (!filter.getMap().containsKey("enter_method")) {
            str = "";
        } else {
            str = filter.getMap().get("enter_method");
        }
        if (filter.getMap().containsKey("action_type")) {
            str2 = filter.getMap().get("action_type");
        }
        if (LiveFlavorUtils.isDouyin) {
            strLIZJ = C18452074l.LIZJ();
        }
        HashMap map = new HashMap();
        map.put("enter_from_merge", strLIZJ);
        map.put("enter_method", str);
        map.put("action_type", str2);
        map.put("request_page", "long_press");
        Room room = this.LIZIZ;
        if (room != null) {
            ownerUserIdString = room.getOwnerUserIdString();
        } else {
            ownerUserIdString = null;
        }
        map.put("to_user_id", String.valueOf(ownerUserIdString));
        map.put("event_page", "live_detail");
        map.put("is_vr_machine", VrUtils.LJIIJJI(this.LJ.LIZLLL));
        C2359291HGy.LIZLLL().sendLog("livesdk_unfollow", map, C274780Aj3.class, Room.class, LiveAdLog.inst());
    }
}
