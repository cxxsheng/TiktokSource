package Y;

import X.C07M4;
import X.C1440650nU4;
import X.C1441520nVT;
import X.C1481430oXq;
import X.C1566205xx;
import X.C15976067f;
import X.C1804606vJ;
import X.C2359291HGy;
import X.C274780Aj3;
import X.C302860BnF;
import X.C304780BqL;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import android.os.Bundle;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.broadcast.api.model.IMiddlewareAnchorVideoResolutionManager;
import com.bytedance.android.live.broadcast.dialog.LiveBroadcastEducationDialog;
import com.bytedance.android.live.broadcast.widget.LiveAnchorTrialServiceWidget;
import com.bytedance.android.live.room.discovery.LiveSceneWidget;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.ui.AbsInteractionFragment;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.ToolbarLiteCommerceBehavior;
import com.bytedance.android.livesdk.gift.model.IBannerInRoom;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.log.MobLogger;
import com.bytedance.android.livesdk.log.model.RemoveStagingFlagLog;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdk.schema.interfaces.ILiveActionHandler;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes34.dex */
public class ACListenerS239S0200000_3 implements DialogInterface.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;

    public static final void onClick$4(ACListenerS239S0200000_3 aCListenerS239S0200000_3, DialogInterface dialogInterface, int i) {
        AbsInteractionFragment.lambda$prepareSwitchToLiveSquareInterceptor$54((Runnable) aCListenerS239S0200000_3.l0, (Map) aCListenerS239S0200000_3.l1, dialogInterface, i);
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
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
            case 5:
                onClick$5(this, dialogInterface, i);
                break;
            case 6:
                onClick$6(this, dialogInterface, i);
                break;
            case 7:
                onClick$7(this, dialogInterface, i);
                break;
            case 8:
                onClick$8(this, dialogInterface, i);
                break;
            case 9:
                onClick$9(this, dialogInterface, i);
                break;
            case 10:
                onClick$10(this, dialogInterface, i);
                break;
            case 11:
                onClick$11(this, dialogInterface, i);
                break;
            case 12:
                onClick$12(this, dialogInterface, i);
                break;
            case 13:
                onClick$13(this, dialogInterface, i);
                break;
        }
    }

    public ACListenerS239S0200000_3(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }

    public static final void onClick$10(ACListenerS239S0200000_3 aCListenerS239S0200000_3, DialogInterface dialogInterface, int i) {
        ((Function1) aCListenerS239S0200000_3.l0).invoke((Throwable) aCListenerS239S0200000_3.l1);
    }

    public static final void onClick$6(ACListenerS239S0200000_3 aCListenerS239S0200000_3, DialogInterface dialogInterface, int i) {
        ((ToolbarLiteCommerceBehavior) aCListenerS239S0200000_3.l0).LIZIZ((Context) aCListenerS239S0200000_3.l1);
        dialogInterface.cancel();
    }

    public static final void onClick$1(ACListenerS239S0200000_3 aCListenerS239S0200000_3, DialogInterface dialogInterface, int i) {
        ((C304780BqL) aCListenerS239S0200000_3.l0).Lg(1, (HashMap) aCListenerS239S0200000_3.l1);
        C1441520nVT.LJIIJ("finish");
        dialogInterface.dismiss();
    }

    public static final void onClick$5(ACListenerS239S0200000_3 aCListenerS239S0200000_3, DialogInterface dialogInterface, int i) {
        ((C15976067f) aCListenerS239S0200000_3.l0).getClass();
        C15976067f.Jg("livesdk_anchor_elderly_midnight1_popup_click", "close");
        C15976067f c15976067f = (C15976067f) aCListenerS239S0200000_3.l0;
        C1481430oXq c1481430oXq = (C1481430oXq) aCListenerS239S0200000_3.l1;
        c15976067f.getClass();
        C15976067f.Kg(c1481430oXq);
        dialogInterface.dismiss();
    }

    public static final void onClick$7(ACListenerS239S0200000_3 aCListenerS239S0200000_3, DialogInterface dialogInterface, int i) {
        ((Ref.BooleanRef) aCListenerS239S0200000_3.l0).element = true;
        dialogInterface.dismiss();
        ((Function0) aCListenerS239S0200000_3.l1).invoke();
    }

    public static final void onClick$8(ACListenerS239S0200000_3 aCListenerS239S0200000_3, DialogInterface dialogInterface, int i) {
        ((Ref.BooleanRef) aCListenerS239S0200000_3.l0).element = true;
        dialogInterface.dismiss();
        Function0 function0 = (Function0) aCListenerS239S0200000_3.l1;
        if (function0 != null) {
            function0.invoke();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onClick$9(ACListenerS239S0200000_3 aCListenerS239S0200000_3, DialogInterface dialogInterface, int i) {
        Dialog dialog = (Dialog) ((Ref.ObjectRef) aCListenerS239S0200000_3.l0).element;
        if (dialog != null) {
            dialog.dismiss();
        }
        ((Function0) aCListenerS239S0200000_3.l1).invoke();
    }

    public static final void onClick$12(ACListenerS239S0200000_3 aCListenerS239S0200000_3, DialogInterface dialogInterface, int i) {
        ((C07M4) aCListenerS239S0200000_3.l0).LIZIZ.LJJJJLL(2);
        if (dialogInterface instanceof LiveBroadcastEducationDialog) {
            ((LiveBroadcastEducationDialog) dialogInterface).dismiss("abandon", ((C07M4) aCListenerS239S0200000_3.l0).LIZLLL);
        }
        HashMap map = new HashMap();
        map.put("click_position", "abandon");
        map.putAll((Map) aCListenerS239S0200000_3.l1);
        C2359291HGy.LIZLLL().sendLog("livesdk_violate_learn_pop_click", map, new Object[0]);
    }

    public static final void onClick$2(ACListenerS239S0200000_3 aCListenerS239S0200000_3, DialogInterface dialog, int i) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        dialog.dismiss();
        ((HashMap) aCListenerS239S0200000_3.l0).put("action_type", "click");
        ((HashMap) aCListenerS239S0200000_3.l0).put("button_type", "cancel");
        LiveAnchorTrialServiceWidget liveAnchorTrialServiceWidget = (LiveAnchorTrialServiceWidget) aCListenerS239S0200000_3.l1;
        HashMap map = (HashMap) aCListenerS239S0200000_3.l0;
        liveAnchorTrialServiceWidget.getClass();
        LiveAnchorTrialServiceWidget.Jg(map);
    }

    public static final void onClick$11(ACListenerS239S0200000_3 aCListenerS239S0200000_3, DialogInterface dialogInterface, int i) {
        MobLogger.with(((C1804606vJ) aCListenerS239S0200000_3.l1).f).send("dismiss_admin_popup", "confirm");
        ((C1804606vJ) aCListenerS239S0200000_3.l1).c.setVisibility(0);
        ((C1804606vJ) aCListenerS239S0200000_3.l1).b.setVisibility(8);
        ((C1804606vJ) aCListenerS239S0200000_3.l1).h.LIZ(((C1804606vJ) aCListenerS239S0200000_3.l1).j, ((User) aCListenerS239S0200000_3.l0).getIdStr(), ((User) aCListenerS239S0200000_3.l0).getSecUid(), String.valueOf(((C1804606vJ) aCListenerS239S0200000_3.l1).i), "admin_list", false);
        Map<String, String> mapH2 = ((C1804606vJ) aCListenerS239S0200000_3.l1).h2();
        ((HashMap) mapH2).put("action_type", "yes");
        C2359291HGy.LIZLLL().sendLog("livesdk_anchor_admin_cancel_toast_click", mapH2, new Object[0]);
        dialogInterface.dismiss();
    }

    public static final void onClick$13(ACListenerS239S0200000_3 aCListenerS239S0200000_3, DialogInterface dialog, int i) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        C302860BnF c302860BnF = (C302860BnF) aCListenerS239S0200000_3.l0;
        if (c302860BnF.LIZ != null) {
            Bundle bundle = (Bundle) aCListenerS239S0200000_3.l1;
            DataCenter dataCenter = c302860BnF.LIZIZ;
            if (dataCenter != null) {
                dataCenter.lambda$put$1("cmd_exit_room", bundle);
            }
        }
        ((C302860BnF) aCListenerS239S0200000_3.l0).getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("resolution", ((IMiddlewareAnchorVideoResolutionManager) C1566205xx.LIZ.LIZIZ(IMiddlewareAnchorVideoResolutionManager.class)).getCurrentResolution());
        MiddlewareLiveLogger middlewareLiveLoggerInst = MiddlewareLiveLogger.inst();
        C274780Aj3 c274780Aj3 = new C274780Aj3();
        c274780Aj3.LIZIZ = "live_take_detail";
        c274780Aj3.LJFF = "click";
        c274780Aj3.LIZ = "live_take";
        middlewareLiveLoggerInst.sendLog("livesdk_anchor_close_live_confirm", linkedHashMap, IRoom.class, c274780Aj3, new RemoveStagingFlagLog());
        dialog.dismiss();
    }

    public static final void onClick$3(ACListenerS239S0200000_3 aCListenerS239S0200000_3, DialogInterface dialogInterface, int i) {
        ((LiveSceneWidget) aCListenerS239S0200000_3.l0).Ig("live");
        C1440650nU4 c1440650nU4 = new C1440650nU4(((IBannerInRoom) aCListenerS239S0200000_3.l1).getSchemaUrl());
        c1440650nU4.LIZLLL(MiPushMessage.KEY_TITLE, ((IBannerInRoom) aCListenerS239S0200000_3.l1).getTitle());
        Uri uri = Uri.parse(c1440650nU4.LJ());
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        ((IBaseLiveActionHandler) ServiceManager.LJIIJ(ILiveActionHandler.class)).handle(((LiveSceneWidget) aCListenerS239S0200000_3.l0).context, uri);
        dialogInterface.dismiss();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0090  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onClick$0(Y.ACListenerS239S0200000_3 r7, android.content.DialogInterface r8, int r9) {
        /*
            java.lang.Object r4 = r7.l0
            X.0BqL r4 = (X.C304780BqL) r4
            java.lang.Object r5 = r7.l1
            java.util.HashMap r5 = (java.util.HashMap) r5
            io.reactivex.disposables.Disposable r0 = r4.q
            if (r0 == 0) goto Lf
            r0.dispose()
        Lf:
            java.lang.Class<com.bytedance.android.live.user.IUserService> r0 = com.bytedance.android.live.user.IUserService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            if (r0 == 0) goto L90
            java.lang.Class<com.bytedance.android.live.user.IUserService> r0 = com.bytedance.android.live.user.IUserService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.live.user.IUserService r0 = (com.bytedance.android.live.user.IUserService) r0
            X.0oe3 r0 = r0.user()
            if (r0 == 0) goto L90
            java.lang.Class<com.bytedance.android.live.user.IUserService> r0 = com.bytedance.android.live.user.IUserService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.live.user.IUserService r0 = (com.bytedance.android.live.user.IUserService) r0
            X.0oe3 r0 = r0.user()
            com.bytedance.android.live.base.model.user.IUser r0 = r0.getCurrentUser()
            if (r0 == 0) goto L90
            java.lang.Class<com.bytedance.android.live.user.IUserService> r0 = com.bytedance.android.live.user.IUserService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.live.user.IUserService r0 = (com.bytedance.android.live.user.IUserService) r0
            X.0oe3 r0 = r0.user()
            com.bytedance.android.live.base.model.user.IUser r0 = r0.getCurrentUser()
            int r0 = r0.getSecret()
            r7 = 1
            if (r0 != r7) goto L90
        L4e:
            com.bytedance.android.live.network.LiveClient r1 = com.bytedance.android.live.network.LiveClient.get()
            java.lang.Class<com.bytedance.android.live.broadcast.api.VisibilityRangeApi> r0 = com.bytedance.android.live.broadcast.api.VisibilityRangeApi.class
            java.lang.Object r6 = r1.getService(r0)
            com.bytedance.android.live.broadcast.api.VisibilityRangeApi r6 = (com.bytedance.android.live.broadcast.api.VisibilityRangeApi) r6
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = r4.f1424t
            long r2 = r0.getRoomId()
            long r0 = (long) r7
            io.reactivex.Observable r1 = r6.updateVisibilityRange(r2, r0)
            io.reactivex.Scheduler r0 = io.reactivex.schedulers.Schedulers.io()
            io.reactivex.Observable r1 = r1.subscribeOn(r0)
            io.reactivex.Scheduler r0 = io.reactivex.android.schedulers.AndroidSchedulers.mainThread()
            io.reactivex.Observable r3 = r1.observeOn(r0)
            Y.AConsumerS70S0101000_3 r2 = new Y.AConsumerS70S0101000_3
            r0 = 1
            r2.<init>(r4, r7, r0)
            Y.AConsumerS269S0200000_3 r1 = new Y.AConsumerS269S0200000_3
            r0 = 0
            r1.<init>(r4, r5, r0)
            io.reactivex.disposables.Disposable r0 = r3.subscribe(r2, r1)
            r4.q = r0
            java.lang.String r0 = "live_take"
            X.C1441520nVT.LJIIJ(r0)
            r8.dismiss()
            return
        L90:
            r7 = 0
            goto L4e
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACListenerS239S0200000_3.onClick$0(Y.ACListenerS239S0200000_3, android.content.DialogInterface, int):void");
    }
}
