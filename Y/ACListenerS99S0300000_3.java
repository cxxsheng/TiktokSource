package Y;

import X.C07RQ;
import X.C1441520nVT;
import X.C1450730nkK;
import X.C1519805qT;
import X.C1819606xj;
import X.C20675715oe;
import X.C2359291HGy;
import X.C274780Aj3;
import android.content.DialogInterface;
import com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment;
import com.bytedance.android.livesdk.chatroom.ui.LiveSwitchButton;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public class ACListenerS99S0300000_3 implements DialogInterface.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    public static final void onClick$2(ACListenerS99S0300000_3 aCListenerS99S0300000_3, DialogInterface dialogInterface, int i) {
        AbsInteractionFragment.lambda$prepareSwitchToLiveSquareInterceptor$53((C1519805qT) aCListenerS99S0300000_3.l0, (Runnable) aCListenerS99S0300000_3.l1, (Map) aCListenerS99S0300000_3.l2, dialogInterface, i);
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) throws SecurityException {
        switch (this.$t) {
            case 0:
                onClick$0(this, dialogInterface, i);
                break;
            case 1:
                onClick$1(this, dialogInterface, i);
                break;
            case 2:
                onClick$2(this, dialogInterface, i);
                break;
            case 3:
                onClick$3(this, dialogInterface, i);
                break;
            case 4:
                onClick$4(this, dialogInterface, i);
                break;
        }
    }

    public static final void onClick$1(ACListenerS99S0300000_3 aCListenerS99S0300000_3, DialogInterface dialogInterface, int i) throws SecurityException {
        C1450730nkK c1450730nkK = (C1450730nkK) aCListenerS99S0300000_3.l0;
        HashMap<String, String> map = (HashMap) aCListenerS99S0300000_3.l1;
        Boolean bool = (Boolean) aCListenerS99S0300000_3.l2;
        int i2 = C1450730nkK.x1;
        c1450730nkK.HV(map, bool, Boolean.FALSE, 0);
        C1441520nVT.LJIIJ("finish");
        dialogInterface.dismiss();
    }

    public static final void onClick$4(ACListenerS99S0300000_3 aCListenerS99S0300000_3, DialogInterface dialogInterface, int i) {
        C1819606xj c1819606xj = (C1819606xj) aCListenerS99S0300000_3.l0;
        HashMap map = (HashMap) aCListenerS99S0300000_3.l1;
        C20675715oe c20675715oe = (C20675715oe) aCListenerS99S0300000_3.l2;
        c1819606xj.getClass();
        dialogInterface.dismiss();
        map.put("action_type", "click");
        map.put("button_type", "submit");
        C2359291HGy.LIZLLL().sendLog("livesdk_mock_live_share_popup", map, C274780Aj3.class, Room.class);
        c1819606xj.LJII(c20675715oe);
    }

    public static final void onClick$3(ACListenerS99S0300000_3 aCListenerS99S0300000_3, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        ((LiveSwitchButton) aCListenerS99S0300000_3.l0).setChecked(false);
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        C07RQ c07rq = (C07RQ) aCListenerS99S0300000_3.l1;
        Room room = (Room) aCListenerS99S0300000_3.l2;
        c07rq.getClass();
        HashMap map = new HashMap();
        map.put("anchor_id", room.getOwnerUserIdString());
        map.put("room_id", room.getIdStr());
        iLiveLoggerLIZLLL.sendLog("livesdk_profile_hide_confirm", map, new Object[0]);
        C07RQ c07rq2 = (C07RQ) aCListenerS99S0300000_3.l1;
        String ownerUserIdString = ((Room) aCListenerS99S0300000_3.l2).getOwnerUserIdString();
        Intrinsics.checkNotNullExpressionValue(ownerUserIdString, "getOwnerUserIdString(...)");
        c07rq2.LJIIIIZZ(((Room) aCListenerS99S0300000_3.l2).getId(), ownerUserIdString, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0093  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onClick$0(Y.ACListenerS99S0300000_3 r8, android.content.DialogInterface r9, int r10) {
        /*
            java.lang.Object r4 = r8.l0
            X.0nkK r4 = (X.C1450730nkK) r4
            java.lang.Object r5 = r8.l1
            java.util.HashMap r5 = (java.util.HashMap) r5
            java.lang.Object r6 = r8.l2
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            io.reactivex.disposables.Disposable r0 = r4.q
            if (r0 == 0) goto L13
            r0.dispose()
        L13:
            java.lang.Class<com.bytedance.android.live.user.IUserService> r0 = com.bytedance.android.live.user.IUserService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            if (r0 == 0) goto L93
            java.lang.Class<com.bytedance.android.live.user.IUserService> r0 = com.bytedance.android.live.user.IUserService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.live.user.IUserService r0 = (com.bytedance.android.live.user.IUserService) r0
            X.0oe3 r0 = r0.user()
            if (r0 == 0) goto L93
            java.lang.Class<com.bytedance.android.live.user.IUserService> r0 = com.bytedance.android.live.user.IUserService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.live.user.IUserService r0 = (com.bytedance.android.live.user.IUserService) r0
            X.0oe3 r0 = r0.user()
            com.bytedance.android.live.base.model.user.IUser r0 = r0.getCurrentUser()
            if (r0 == 0) goto L93
            java.lang.Class<com.bytedance.android.live.user.IUserService> r0 = com.bytedance.android.live.user.IUserService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.live.user.IUserService r0 = (com.bytedance.android.live.user.IUserService) r0
            X.0oe3 r0 = r0.user()
            com.bytedance.android.live.base.model.user.IUser r0 = r0.getCurrentUser()
            int r0 = r0.getSecret()
            r7 = 1
            if (r0 != r7) goto L93
        L52:
            com.bytedance.android.live.network.LiveClient r1 = com.bytedance.android.live.network.LiveClient.get()
            java.lang.Class<com.bytedance.android.live.broadcast.api.VisibilityRangeApi> r0 = com.bytedance.android.live.broadcast.api.VisibilityRangeApi.class
            java.lang.Object r8 = r1.getService(r0)
            com.bytedance.android.live.broadcast.api.VisibilityRangeApi r8 = (com.bytedance.android.live.broadcast.api.VisibilityRangeApi) r8
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = r4.N
            long r2 = r0.getRoomId()
            long r0 = (long) r7
            io.reactivex.Observable r1 = r8.updateVisibilityRange(r2, r0)
            io.reactivex.Scheduler r0 = io.reactivex.schedulers.Schedulers.io()
            io.reactivex.Observable r1 = r1.subscribeOn(r0)
            io.reactivex.Scheduler r0 = io.reactivex.android.schedulers.AndroidSchedulers.mainThread()
            io.reactivex.Observable r2 = r1.observeOn(r0)
            Y.AConsumerS70S0101000_3 r1 = new Y.AConsumerS70S0101000_3
            r0 = 0
            r1.<init>(r4, r7, r0)
            X.06B3 r0 = new X.06B3
            r0.<init>()
            io.reactivex.disposables.Disposable r0 = r2.subscribe(r1, r0)
            r4.q = r0
            java.lang.String r0 = "live_take"
            X.C1441520nVT.LJIIJ(r0)
            r9.dismiss()
            return
        L93:
            r7 = 0
            goto L52
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS99S0300000_3.onClick$0(Y.ACListenerS99S0300000_3, android.content.DialogInterface, int):void");
    }

    public ACListenerS99S0300000_3(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
    }
}
