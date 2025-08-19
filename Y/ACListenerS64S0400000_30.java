package Y;

import X.C07RS;
import X.C07RT;
import X.C1418520muN;
import X.C1418530muO;
import X.C1418540muP;
import X.C1418560muR;
import X.C1420630mxm;
import X.C1420660mxp;
import X.C1443440nYZ;
import X.C21063217Nz;
import X.InterfaceC1417500msj;
import android.content.DialogInterface;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.broadcast.api.PermissionSwitchUpdateUtil;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.chatroom.event.ChangeStickerEvent;
import com.bytedance.android.livesdk.chatroom.event.ChangeStickerListener;
import com.bytedance.android.livesdk.chatroom.ui.setting.RecordReplayHighlightsSetting;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonSyntaxException;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.model.LiveVerifyChecklist;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import io.reactivex.subjects.PublishSubject;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.ALambdaS31S0310000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes25.dex */
public class ACListenerS64S0400000_30 implements DialogInterface.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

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
        }
    }

    public static final void onClick$2(ACListenerS64S0400000_30 aCListenerS64S0400000_30, DialogInterface dialogInterface, int i) {
        Ref.ObjectRef objectRef = (Ref.ObjectRef) aCListenerS64S0400000_30.l3;
        ChangeStickerEvent changeStickerEvent = (ChangeStickerEvent) aCListenerS64S0400000_30.l2;
        Sticker sticker = (Sticker) aCListenerS64S0400000_30.l0;
        Sticker sticker2 = (Sticker) aCListenerS64S0400000_30.l1;
        Intrinsics.checkNotNull(sticker2);
        ALambdaS914S0100000_30.invoke$onConfirmChangeSticker$0(objectRef, changeStickerEvent, sticker, sticker2);
        ChangeStickerListener listener = ((ChangeStickerEvent) aCListenerS64S0400000_30.l2).getListener();
        if (listener != null) {
            listener.onResult(true, "");
        }
        dialogInterface.dismiss();
    }

    public static final void onClick$1(ACListenerS64S0400000_30 aCListenerS64S0400000_30, DialogInterface dialog, int i) {
        long id;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        if (C1443440nYZ.LIZ.getValue().booleanValue()) {
            RecordReplayHighlightsSetting recordReplayHighlightsSetting = (RecordReplayHighlightsSetting) aCListenerS64S0400000_30.l0;
            FragmentActivity fragmentActivity = (FragmentActivity) aCListenerS64S0400000_30.l1;
            Room room = (Room) aCListenerS64S0400000_30.l2;
            C07RT c07rt = (C07RT) aCListenerS64S0400000_30.l3;
            recordReplayHighlightsSetting.getClass();
            boolean z = recordReplayHighlightsSetting.n;
            if (room != null) {
                id = room.getId();
            } else {
                id = 0;
            }
            PermissionSwitchUpdateUtil.LIZLLL(fragmentActivity, 0, z, id, new ALambdaS31S0310000_30(recordReplayHighlightsSetting, c07rt, false, room, 1), AFLambdaS388S0000000_30.get$arr$(279));
            dialog.dismiss();
            return;
        }
        ((RecordReplayHighlightsSetting) aCListenerS64S0400000_30.l0).LJIIIIZZ((FragmentActivity) aCListenerS64S0400000_30.l1, (Room) aCListenerS64S0400000_30.l2, false);
        C07RS.LIZ((RecordReplayHighlightsSetting) aCListenerS64S0400000_30.l0, (C07RT) aCListenerS64S0400000_30.l3, false);
        dialog.dismiss();
    }

    public static final void onClick$3(ACListenerS64S0400000_30 aCListenerS64S0400000_30, DialogInterface dialogInterface, int i) {
        C1420660mxp c1420660mxp = (C1420660mxp) aCListenerS64S0400000_30.l0;
        LiveVerifyChecklist liveVerifyChecklist = (LiveVerifyChecklist) aCListenerS64S0400000_30.l1;
        Map map = (Map) aCListenerS64S0400000_30.l2;
        InterfaceC1417500msj interfaceC1417500msj = (InterfaceC1417500msj) aCListenerS64S0400000_30.l3;
        c1420660mxp.getClass();
        dialogInterface.dismiss();
        liveVerifyChecklist.live_agreement = true;
        EventBusWrapper.post(new C1420630mxm());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_live_take_agreement_confirm", (Map<String, String>) map, "com.ss.android.ugc.aweme.live.livehostimpl.LiveHostVerify", "com.ss.android.ugc.aweme.live.livehostimpl.LiveHostVerify", "lambda$verifyForStartLiveWithCallBack$2", "(Lcom/ss/android/ugc/aweme/live/model/LiveVerifyChecklist;Ljava/util/Map;Lcom/bytedance/android/livehostapi/business/depend/IStartLiveVerifyCallback;Landroid/content/DialogInterface;I)V", "0");
        C1420660mxp.LIZJ("click", "agree");
        if (interfaceC1417500msj != null) {
            interfaceC1417500msj.LIZJ(LiveOuterService.LLLLLLIL().LJJJJZ().LIZ());
        }
    }

    public static final void onClick$4(ACListenerS64S0400000_30 aCListenerS64S0400000_30, DialogInterface dialogInterface, int i) {
        C1420660mxp c1420660mxp = (C1420660mxp) aCListenerS64S0400000_30.l0;
        LiveVerifyChecklist liveVerifyChecklist = (LiveVerifyChecklist) aCListenerS64S0400000_30.l1;
        Map map = (Map) aCListenerS64S0400000_30.l2;
        InterfaceC1417500msj interfaceC1417500msj = (InterfaceC1417500msj) aCListenerS64S0400000_30.l3;
        c1420660mxp.getClass();
        dialogInterface.dismiss();
        liveVerifyChecklist.live_agreement = true;
        EventBusWrapper.post(new C1420630mxm());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_live_take_agreement_confirm", (Map<String, String>) map, "com.ss.android.ugc.aweme.live.livehostimpl.LiveHostVerify", "com.ss.android.ugc.aweme.live.livehostimpl.LiveHostVerify", "lambda$verifyForStartLive$5", "(Lcom/ss/android/ugc/aweme/live/model/LiveVerifyChecklist;Ljava/util/Map;Lcom/bytedance/android/livehostapi/business/depend/IStartLiveVerifyCallback;Landroid/content/DialogInterface;I)V", "0");
        C1420660mxp.LIZJ("click", "agree");
        if (interfaceC1417500msj != null) {
            interfaceC1417500msj.LIZJ(new HashMap<>());
        }
    }

    public static final void onClick$0(ACListenerS64S0400000_30 aCListenerS64S0400000_30, DialogInterface dialogInterface, int i) {
        C1418560muR c1418560muR = (C1418560muR) aCListenerS64S0400000_30.l0;
        C1418520muN c1418520muN = (C1418520muN) aCListenerS64S0400000_30.l1;
        PublishSubject<Integer> publishSubject = (PublishSubject) aCListenerS64S0400000_30.l2;
        Throwable th = (Throwable) aCListenerS64S0400000_30.l3;
        c1418560muR.getClass();
        HashMap map = new HashMap();
        map.put("user_id", c1418560muR.e);
        map.put("click_position", "to_verify");
        C21063217Nz.LIZ("livesdk_recharge_security_verification_popup_click", map);
        if (c1418520muN != null) {
            try {
                if (c1418520muN.LJ() && !TextUtils.isEmpty(c1418520muN.LIZIZ())) {
                    c1418560muR.LIZ((C1418530muO) GsonProtectorUtils.fromJson(GsonHelper.get(), ((C1418540muP) GsonProtectorUtils.fromJson(GsonHelper.get(), c1418520muN.LIZIZ(), C1418540muP.class)).LIZ(), C1418530muO.class), c1418520muN.LIZ(), publishSubject, (ApiServerException) th);
                }
            } catch (JsonSyntaxException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.wal.pla.bu.ver.dia29", "lam103", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
                ALogger.e("wallet_pay_alog_tag", "parse twoFactorAuthInfo error", e);
            }
        }
        ALogger.i("DiamondBuyVerifyTransformer", "diamond buy verify, click verify");
        dialogInterface.dismiss();
    }

    public ACListenerS64S0400000_30(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
        this.l3 = obj4;
    }
}
