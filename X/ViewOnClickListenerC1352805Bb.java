package X;

import android.content.Context;
import android.view.View;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05Bb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class ViewOnClickListenerC1352805Bb extends C18495076c implements View.OnClickListener {
    public final Room o;
    public final Context p;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZJ(this, view);
        } else {
            OperateMonitor.onClick(view, ViewOnClickListenerC1352805Bb.class.getName());
            LIZJ(this, view);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ViewOnClickListenerC1352805Bb(Room room, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String strLIZ = C1353005Bd.LIZ.getValue().LIZ();
        strLIZ = strLIZ == null ? C1621630sBy.LJJIII(R.string.__res_0x7f11af1c) : strLIZ;
        Intrinsics.checkNotNull(strLIZ);
        super(strLIZ, null, false, 14);
        this.o = room;
        this.p = context;
        this.n = this;
    }

    public static void LIZJ(ViewOnClickListenerC1352805Bb viewOnClickListenerC1352805Bb, View view) {
        String simpleName;
        if (viewOnClickListenerC1352805Bb.o != null) {
            HashMap map = new HashMap();
            map.put("anchor_id", viewOnClickListenerC1352805Bb.o.getOwnerUserIdString());
            map.put("room_id", String.valueOf(viewOnClickListenerC1352805Bb.o.getRoomId()));
            C2359291HGy.LIZLLL().sendLog("audience_receive_manage_click", map, new C274780Aj3(), Room.class);
        }
        String strLIZ = new SSettingKey<C1353205Bf>() { // from class: X.05Bc
            {
                new C1353205Bf();
                new C1353205Bf();
            }
        }.getValue().LIZ();
        if (strLIZ != null) {
            ((IRoomService) ServiceManager.LJIIJ(IRoomService.class)).actionHandler().handle(viewOnClickListenerC1352805Bb.p, strLIZ);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ2 = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(viewOnClickListenerC1352805Bb.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ2);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.ui.set.AudienceGiftReceiverEntranceItem", "com_bytedance_android_livesdk_chatroom_ui_setting_AudienceGiftReceiverEntranceItem_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
