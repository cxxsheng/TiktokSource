package com.bytedance.android.live.revlink.impl.pk.dialog;

import X.AnonymousClass1768;
import X.C1148580fsz;
import X.C1148680ft9;
import X.C1486800ogV;
import X.C15979067i;
import X.C1621630sBy;
import X.C1631590sS2;
import X.C1637570sbg;
import X.C20901916k2;
import X.C20903316kG;
import X.C20903816kL;
import X.C20905316ka;
import X.C20924616nh;
import X.C20926216nx;
import X.C20934316pG;
import X.C20936016pX;
import X.C20949416rh;
import X.C20986916xk;
import X.C21237017wz;
import X.C945080aal;
import X.InterfaceC15980067j;
import X.InterfaceC1642330sjM;
import X.InterfaceC20867216eR;
import X.InterfaceC20901816k1;
import X.InterfaceC20920216mz;
import X.InterfaceC20961816th;
import X.InterfaceC20981816wv;
import X.InterfaceC210069172i;
import Y.ACListenerS80S0100000_43;
import Y.AConsumerS130S0100000_43;
import Y.AFunctionS475S0100000_43;
import Y.AObjectS134S0000000_43;
import Y.AObjectS332S0100000_43;
import Y.AObjectS4S0000100_43;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.revlink.impl.model.BizType;
import com.bytedance.android.live.revlink.impl.pk.dialog.ReplyStatus;
import com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService;
import com.bytedance.android.live.revlink.impl.pk.vm.linkout.PkReserveBattleDataContext;
import com.bytedance.android.livesdk.link.model.IBattleReserveReserveSettleMessage;
import com.bytedance.android.livesdk.link.model.ILinkInviteResult;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.livesdk.widget.CommonBottomDialog;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class PkReserverSettleDialog extends CommonBottomDialog {
    public final C20934316pG baseLinkoutListener;
    public final CompositeDisposable cd;
    public final PkReserveBattleDataContext pkReserveContext;
    public final IBattleReserveReserveSettleMessage reserveSettleMessage;

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog
    public int getLayoutId() {
        return R.layout.__res_0x7f0d3bc3;
    }

    public final PkReserveBattleDataContext getPkReserveContext() {
        return this.pkReserveContext;
    }

    public final IBattleReserveReserveSettleMessage getReserveSettleMessage() {
        return this.reserveSettleMessage;
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        PkReserveBattleDataContext pkReserveBattleDataContext = this.pkReserveContext;
        if (pkReserveBattleDataContext != null) {
            C20949416rh state = C20949416rh.LIZ;
            Intrinsics.checkNotNullParameter(state, "state");
            pkReserveBattleDataContext.j.setValue(state);
        }
        super.dismiss();
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.cd.dispose();
        InterfaceC20920216mz interfaceC20920216mzLIZ = C20901916k2.LIZ();
        if (interfaceC20920216mzLIZ != null) {
            interfaceC20920216mzLIZ.tG0(1, this.baseLinkoutListener);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void inviteBattleReserveSettle() {
        InterfaceC20961816th interfaceC20961816thB9;
        long fromRoomId = this.reserveSettleMessage.getFromRoomId();
        long toRoomId = this.reserveSettleMessage.getToRoomId();
        String anchorId = this.reserveSettleMessage.getToRoom().getAnchorId();
        IBaseUser owner = this.reserveSettleMessage.getToRoom().getOwner();
        String secUid = null;
        if (owner != null) {
            secUid = owner.getSecUid();
        }
        C20986916xk c20986916xk = new C20986916xk(1, fromRoomId, toRoomId, 1, 0, anchorId, secUid, this.reserveSettleMessage.getToRoom(), BizType.PK.ordinal(), AnonymousClass1768.LJIIJ(), AnonymousClass1768.LJII(), null, 0L, 0, null, 0, null, null, null, this.reserveSettleMessage.getBattleAttachedInfo(), 0, 0, 0L, null, null, null, null, null, 536344576);
        InterfaceC210069172i interfaceC210069172iLJJIZ = C20901916k2.LJJIZ();
        if (interfaceC210069172iLJJIZ != null && (interfaceC20961816thB9 = interfaceC210069172iLJJIZ.B9()) != null) {
            interfaceC20961816thB9.LJIIIIZZ(c20986916xk, null);
        }
        logInvite();
    }

    private final void logInvite() {
        String anchorId;
        Long lValueOf;
        String str;
        C20903816kL c20903816kLN;
        C20903316kG c20903316kGLLLIIII;
        IPKLinkBizDataService iPKLinkBizDataServiceLJIIIZ;
        C20926216nx c20926216nxLLLIILIL;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("is_oncemore", "0");
        linkedHashMap.put("invitee_list", "mutual_follow");
        linkedHashMap.put("connection_type", "manaul_pk");
        linkedHashMap.put("is_recommend_list", "0");
        IRoom toRoom = this.reserveSettleMessage.getToRoom();
        if (toRoom == null || (anchorId = toRoom.getAnchorId()) == null) {
            anchorId = "";
        }
        linkedHashMap.put("invitee_id", anchorId);
        linkedHashMap.put("from_room_status", "live");
        linkedHashMap.put("invite_mode", "routine_pk");
        InterfaceC20901816k1 interfaceC20901816k1LJIIJ = C20901916k2.LJIIJ();
        if (interfaceC20901816k1LJIIJ != null && (c20926216nxLLLIILIL = interfaceC20901816k1LJIIJ.LLLIILIL()) != null) {
            c20926216nxLLLIILIL.LIZLLL = "pk_invite_remind";
        }
        linkedHashMap.put("anchor_connection_type", "invite");
        linkedHashMap.put("invite_type", "anchor");
        linkedHashMap.put("source", "pk_invite_remind");
        linkedHashMap.put("anchor_connect_status", "0");
        linkedHashMap.put("connection_sub_type", "");
        IRoom toRoom2 = this.reserveSettleMessage.getToRoom();
        if (toRoom2 != null) {
            lValueOf = Long.valueOf(toRoom2.getId());
        } else {
            lValueOf = null;
        }
        linkedHashMap.put("invitee_room_id", String.valueOf(lValueOf));
        InterfaceC20901816k1 interfaceC20901816k1LJIIJ2 = C20901916k2.LJIIJ();
        if (interfaceC20901816k1LJIIJ2 == null || (c20903316kGLLLIIII = interfaceC20901816k1LJIIJ2.LLLIIII()) == null || (iPKLinkBizDataServiceLJIIIZ = c20903316kGLLLIIII.LJIIIZ()) == null || !iPKLinkBizDataServiceLJIIIZ.m6()) {
            str = "live";
        } else {
            str = "audience_connection";
        }
        linkedHashMap.put("room_status", str);
        linkedHashMap.put("is_random_match", "0");
        linkedHashMap.put("invitee_room_status", "live");
        linkedHashMap.put("invitee_connect_cnt", "0");
        linkedHashMap.put("audience_connect_cnt", String.valueOf(C20905316ka.LIZIZ()));
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(linkedHashMap);
        C20936016pX c20936016pX = new C20936016pX();
        InterfaceC20901816k1 interfaceC20901816k1LJIIJ3 = C20901916k2.LJIIJ();
        if (interfaceC20901816k1LJIIJ3 != null && (c20903816kLN = interfaceC20901816k1LJIIJ3.N()) != null) {
            c20903816kLN.LJIIL(c20936016pX);
        }
        c20936016pX.LIZIZ(LogCommon.ROOM);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_connection_invite", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public static final Unit afterClickReserveSettingBtn$lambda$20(ExtraResponse extraResponse) {
        return Unit.INSTANCE;
    }

    public static final Unit afterClickReserveSettingBtn$lambda$22(Throwable th) {
        return Unit.INSTANCE;
    }

    public final void afterClickReserveSettingBtn(ReplyStatus replyStatus) {
        InterfaceC20981816wv interfaceC20981816wvLLZ;
        Disposable disposableSubscribe;
        InterfaceC20901816k1 interfaceC20901816k1LJIIJ = C20901916k2.LJIIJ();
        if (interfaceC20901816k1LJIIJ != null && (interfaceC20981816wvLLZ = interfaceC20901816k1LJIIJ.LLZ()) != null) {
            Observable observableLJFF = interfaceC20981816wvLLZ.LJFF(this.reserveSettleMessage.getFromRoomId(), this.reserveSettleMessage.getToUserId(), this.reserveSettleMessage.getBattleAttachedInfo(), replyStatus.getValue(), this.reserveSettleMessage.getToRoomId(), this.reserveSettleMessage.getReserveId(), this.reserveSettleMessage.getToOpenId());
            if (observableLJFF != null) {
                C1637570sbg c1637570sbg = RxUtil.LIZ;
                Observable observableCompose = observableLJFF.compose(new C945080aal());
                if (observableCompose != null && (disposableSubscribe = observableCompose.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS134S0000000_43(79), 308), new AConsumerS130S0100000_43((Object) new AObjectS134S0000000_43(74), 311))) != null) {
                    this.cd.add(disposableSubscribe);
                }
            }
        }
        dismiss();
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        int userCount;
        Object objValueOf;
        IRoom toRoom;
        IBaseUser owner;
        super.onCreate(bundle);
        TextView textView = (TextView) findViewById(R.id.tv_title);
        if (textView != null) {
            textView.setText(this.reserveSettleMessage.getTips());
            textView.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f061ecc));
        }
        View viewFindViewById = findViewById(R.id._2_x_res_0x7f0abddd);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(8);
        }
        View viewFindViewById2 = findViewById(R.id._4oc_res_0x7f0ac6eb);
        if (viewFindViewById2 != null) {
            viewFindViewById2.setVisibility(8);
        }
        IRoom toRoom2 = this.reserveSettleMessage.getToRoom();
        if (toRoom2 != null && (owner = toRoom2.getOwner()) != null) {
            ImageUtil.LJIIL((ImageView) findViewById(R.id.sne), owner.getAvatarThumb());
            TextView textView2 = (TextView) findViewById(R.id._2tt_res_0x7f0abb2a);
            if (textView2 != null) {
                textView2.setText(owner.getRealNickName());
            }
        }
        Object[] objArr = new Object[1];
        IBattleReserveReserveSettleMessage iBattleReserveReserveSettleMessage = this.reserveSettleMessage;
        if (iBattleReserveReserveSettleMessage != null && (toRoom = iBattleReserveReserveSettleMessage.getToRoom()) != null) {
            userCount = toRoom.getUserCount();
        } else {
            userCount = 0;
        }
        objArr[0] = Integer.valueOf(userCount);
        C1621630sBy.LJJIIJ(R.string.__res_0x7f119c44, objArr);
        View viewFindViewById3 = findViewById(R.id.mk8);
        if (viewFindViewById3 != null) {
            viewFindViewById3.setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086ffe));
            ViewGroup.LayoutParams layoutParams = viewFindViewById3.getLayoutParams();
            layoutParams.width = C1621630sBy.LIZJ(16.0f);
            layoutParams.height = C1621630sBy.LIZJ(16.0f);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewFindViewById3, layoutParams);
        }
        TextView textView3 = (TextView) findViewById(R.id._2tr_res_0x7f0abb28);
        if (textView3 != null) {
            Object[] objArr2 = new Object[1];
            IRoom toRoom3 = this.reserveSettleMessage.getToRoom();
            if (toRoom3 != null) {
                objValueOf = Integer.valueOf(toRoom3.getUserCount());
            } else {
                objValueOf = "0";
            }
            objArr2[0] = objValueOf;
            textView3.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f119c8d, objArr2));
        }
        View viewFindViewById4 = findViewById(R.id._0sd_res_0x7f0aae5c);
        if (viewFindViewById4 != null) {
            ViewGroup.LayoutParams layoutParams2 = viewFindViewById4.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
            marginLayoutParams.topMargin = C1621630sBy.LIZJ(37.0f);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewFindViewById4, marginLayoutParams);
        }
        View viewFindViewById5 = findViewById(R.id._2h9_res_0x7f0ab954);
        if (viewFindViewById5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById5, new ACListenerS80S0100000_43(this, 54));
        }
        View viewFindViewById6 = findViewById(R.id.tv_cancel);
        if (viewFindViewById6 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById6, new ACListenerS80S0100000_43(this, 55));
        }
        long waitSec = this.reserveSettleMessage.getWaitSec();
        Disposable disposableSubscribe = C1631590sS2.LIZIZ(0L, 1L, TimeUnit.SECONDS).take(1 + waitSec).map(new AFunctionS475S0100000_43((Object) new AObjectS4S0000100_43(waitSec, 1), 61)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 145), 329));
        if (disposableSubscribe != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.cd);
        }
        setCanceledOnTouchOutside(false);
        sendLogWithParams("livesdk_pk_invite_remind_popup_show", new LinkedHashMap());
        InterfaceC20920216mz interfaceC20920216mzLIZ = C20901916k2.LIZ();
        if (interfaceC20920216mzLIZ != null) {
            interfaceC20920216mzLIZ.gx0(1, this.baseLinkoutListener);
        }
    }

    public static final Long onCreate$lambda$9(long j, long j2) {
        return Long.valueOf(j - j2);
    }

    public static final Long onCreate$lambda$10(Function1 function1, Object p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return (Long) function1.invoke(p0);
    }

    public static final void onCreate$lambda$8$lambda$7(PkReserverSettleDialog pkReserverSettleDialog, View view) {
        pkReserverSettleDialog.afterClickReserveSettingBtn(ReplyStatus.Reject);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("btn_type", "cancel");
        pkReserverSettleDialog.sendLogWithParams("livesdk_pk_invite_remind_popup_click", linkedHashMap);
    }

    public static final Unit onCreate$lambda$11(PkReserverSettleDialog pkReserverSettleDialog, Long l) {
        TextView textView = (TextView) pkReserverSettleDialog.findViewById(R.id.tv_cancel);
        if (textView != null) {
            textView.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f11a364, l.toString()));
        }
        if (l.longValue() <= 0) {
            pkReserverSettleDialog.afterClickReserveSettingBtn(ReplyStatus.RefuseByTimeOut);
        }
        return Unit.INSTANCE;
    }

    public final void sendReserveSettleFailed(C20986916xk c20986916xk, Throwable th) {
        String string;
        C20924616nh c20924616nhA;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (th == null || (string = Integer.valueOf(C21237017wz.LIZ(th)).toString()) == null) {
            string = "";
        }
        linkedHashMap.put("error_code", string);
        linkedHashMap.put("time_stamp", String.valueOf(System.currentTimeMillis()));
        linkedHashMap.put("inviter_id", String.valueOf(c20986916xk.LJFF));
        InterfaceC20901816k1 interfaceC20901816k1LJIIJ = C20901916k2.LJIIJ();
        if (interfaceC20901816k1LJIIJ != null && (c20924616nhA = interfaceC20901816k1LJIIJ.A()) != null) {
            C20924616nh.LJIJI(c20924616nhA, "track_pk_invite_remind_popup_invite_fail", null, linkedHashMap, 2);
        }
    }

    public final void sendLogWithParams(String str, Map<String, String> map) {
        String anchorId;
        String string;
        IRoom room;
        IRoom room2;
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
        if (interfaceC1642330sjM == null || (room2 = interfaceC1642330sjM.k6()) == null || (anchorId = room2.getAnchorId()) == null) {
            anchorId = "";
        }
        map.put("anchor_id", anchorId);
        InterfaceC1642330sjM interfaceC1642330sjM2 = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
        if (interfaceC1642330sjM2 == null || (room = interfaceC1642330sjM2.k6()) == null || (string = Long.valueOf(room.getId()).toString()) == null) {
            string = "";
        }
        map.put("room_id", string);
        map.put("anchor_connect_status", "0");
        map.put("request_id", "");
        map.put("channel_id", "");
        map.put("pk_id", "0");
        map.put("right_user_status", "2");
        map.put("right_user_id", this.reserveSettleMessage.getToRoom().getAnchorId());
        map.put("right_room_id", String.valueOf(this.reserveSettleMessage.getToRoom().getRoomId()));
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(map);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.ROOM);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL(str, c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PkReserverSettleDialog(Context context, IBattleReserveReserveSettleMessage reserveSettleMessage, PkReserveBattleDataContext pkReserveBattleDataContext) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(reserveSettleMessage, "reserveSettleMessage");
        this.reserveSettleMessage = reserveSettleMessage;
        this.pkReserveContext = pkReserveBattleDataContext;
        this.cd = new CompositeDisposable();
        this.baseLinkoutListener = new C20934316pG() { // from class: X.176l
            @Override // X.C20934316pG, X.InterfaceC20957316sy
            public final void S4(C20986916xk params, long j, ILinkInviteResult inviteResult, AbstractC20957716t2 abstractC20957716t2) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(inviteResult, "inviteResult");
                super.S4(params, j, inviteResult, abstractC20957716t2);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("btn_type", "pk_invite");
                linkedHashMap.put("invite_success", ProfileManager.VERSION);
                this.a.sendLogWithParams("livesdk_pk_invite_remind_popup_click", linkedHashMap);
                this.a.afterClickReserveSettingBtn(ReplyStatus.Accept);
            }

            @Override // X.C20934316pG, X.InterfaceC20957316sy
            public final void Ub(C20986916xk params, Throwable th, long j, C20960016tP c20960016tP) {
                Intrinsics.checkNotNullParameter(params, "params");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("btn_type", "pk_invite");
                linkedHashMap.put("invite_success", "0");
                this.a.sendLogWithParams("livesdk_pk_invite_remind_popup_click", linkedHashMap);
                this.a.sendReserveSettleFailed(params, th);
                this.a.afterClickReserveSettingBtn(ReplyStatus.Accept);
            }
        };
    }
}
