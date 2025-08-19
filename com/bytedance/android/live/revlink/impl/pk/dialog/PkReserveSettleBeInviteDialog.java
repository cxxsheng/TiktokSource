package com.bytedance.android.live.revlink.impl.pk.dialog;

import X.AnonymousClass1783;
import X.C1148580fsz;
import X.C1148680ft9;
import X.C1486800ogV;
import X.C15979067i;
import X.C1621630sBy;
import X.C1631590sS2;
import X.C1637570sbg;
import X.C1878570ysO;
import X.C20900016jj;
import X.C20901916k2;
import X.C20936016pX;
import X.C20949416rh;
import X.C945080aal;
import X.InterfaceC15980067j;
import X.InterfaceC1642330sjM;
import X.InterfaceC20867216eR;
import X.InterfaceC20901816k1;
import X.InterfaceC20912116lg;
import X.InterfaceC20938316pu;
import X.InterfaceC20981816wv;
import Y.ACListenerS80S0100000_43;
import Y.AConsumerS130S0100000_43;
import Y.AFunctionS475S0100000_43;
import Y.AObjectS332S0100000_43;
import Y.AObjectS44S0110000_43;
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
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.revlink.impl.pk.ui.PkTagsContainerView;
import com.bytedance.android.live.revlink.impl.pk.vm.linkout.PkReserveBattleDataContext;
import com.bytedance.android.livesdk.link.model.IBattleReserveInviteMessage;
import com.bytedance.android.livesdk.link.model.IBattleReserveOption;
import com.bytedance.android.livesdk.link.model.IBattleRivalTag;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.livesdk.widget.CommonBottomDialog;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.scope.ScopeManager;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class PkReserveSettleBeInviteDialog extends CommonBottomDialog {
    public static final AnonymousClass1783 Companion = new Object() { // from class: X.1783
    };
    public final IBattleReserveInviteMessage beinviteMsg;
    public final CompositeDisposable cd;
    public boolean hasReply;
    public final PkReserveBattleDataContext pkReserveBattleDataContext;

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog
    public int getLayoutId() {
        return R.layout.__res_0x7f0d3bc3;
    }

    public final IBattleReserveInviteMessage getBeinviteMsg() {
        return this.beinviteMsg;
    }

    public final PkReserveBattleDataContext getPkReserveBattleDataContext() {
        return this.pkReserveBattleDataContext;
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (!this.hasReply) {
            onReplyReserveInvite(ReplyStatus.RefuseByTimeOut, true);
        }
        PkReserveBattleDataContext pkReserveBattleDataContext = this.pkReserveBattleDataContext;
        if (pkReserveBattleDataContext != null) {
            C20949416rh state = C20949416rh.LIZ;
            Intrinsics.checkNotNullParameter(state, "state");
            pkReserveBattleDataContext.j.setValue(state);
        }
        this.cd.dispose();
    }

    @Override // com.bytedance.android.livesdk.widget.CommonBottomDialog, com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        int userCount;
        String text;
        IBattleReserveOption option;
        String text2;
        IBattleReserveOption option2;
        List<IBattleRivalTag> tags;
        Object objValueOf;
        IRoom inviteRoom;
        IBaseUser owner;
        super.onCreate(bundle);
        TextView textView = (TextView) findViewById(R.id.tv_title);
        if (textView != null) {
            textView.setText(this.beinviteMsg.getTips());
        }
        TextView textView2 = (TextView) findViewById(R.id.tv_title);
        if (textView2 != null) {
            textView2.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f061ed0));
        }
        View viewFindViewById = findViewById(R.id._2_x_res_0x7f0abddd);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(8);
        }
        View viewFindViewById2 = findViewById(R.id._4oc_res_0x7f0ac6eb);
        if (viewFindViewById2 != null) {
            viewFindViewById2.setVisibility(8);
        }
        View viewFindViewById3 = findViewById(R.id.divider);
        if (viewFindViewById3 != null) {
            viewFindViewById3.setBackground(C1621630sBy.LJIIJJI(R.color.white));
        }
        IRoom inviteRoom2 = this.beinviteMsg.getInviteRoom();
        if (inviteRoom2 != null && (owner = inviteRoom2.getOwner()) != null) {
            ImageUtil.LJIIL((ImageView) findViewById(R.id.sne), owner.getAvatarThumb());
            TextView textView3 = (TextView) findViewById(R.id._2tt_res_0x7f0abb2a);
            if (textView3 != null) {
                textView3.setText(owner.getRealNickName());
            }
        }
        Object[] objArr = new Object[1];
        IBattleReserveInviteMessage iBattleReserveInviteMessage = this.beinviteMsg;
        if (iBattleReserveInviteMessage != null && (inviteRoom = iBattleReserveInviteMessage.getInviteRoom()) != null) {
            userCount = inviteRoom.getUserCount();
        } else {
            userCount = 0;
        }
        objArr[0] = Integer.valueOf(userCount);
        C1621630sBy.LJJIIJ(R.string.__res_0x7f119c44, objArr);
        View viewFindViewById4 = findViewById(R.id.mk8);
        if (viewFindViewById4 != null) {
            viewFindViewById4.setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086ffe));
            ViewGroup.LayoutParams layoutParams = viewFindViewById4.getLayoutParams();
            layoutParams.width = C1621630sBy.LIZJ(16.0f);
            layoutParams.height = C1621630sBy.LIZJ(16.0f);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewFindViewById4, layoutParams);
        }
        TextView textView4 = (TextView) findViewById(R.id._2tr_res_0x7f0abb28);
        if (textView4 != null) {
            Object[] objArr2 = new Object[1];
            IRoom inviteRoom3 = this.beinviteMsg.getInviteRoom();
            if (inviteRoom3 != null) {
                objValueOf = Integer.valueOf(inviteRoom3.getUserCount());
            } else {
                objValueOf = "0";
            }
            objArr2[0] = objValueOf;
            textView4.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f119c8d, objArr2));
        }
        PkTagsContainerView pkTagsContainerView = (PkTagsContainerView) findViewById(R.id.u6z);
        if (pkTagsContainerView != null) {
            IBattleReserveInviteMessage iBattleReserveInviteMessage2 = this.beinviteMsg;
            if (iBattleReserveInviteMessage2 != null) {
                tags = iBattleReserveInviteMessage2.getTags();
            } else {
                tags = null;
            }
            pkTagsContainerView.LJ(tags, null, 9, "", false);
        }
        TextView textView5 = (TextView) findViewById(R.id._2h9_res_0x7f0ab954);
        if (textView5 != null) {
            textView5.setText("接受邀约");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView5, new ACListenerS80S0100000_43(this, 44));
        }
        View viewFindViewById5 = findViewById(R.id.tv_cancel);
        if (viewFindViewById5 != null) {
            viewFindViewById5.setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f08642a));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById5, new ACListenerS80S0100000_43(this, 46));
        }
        long waitSec = this.beinviteMsg.getWaitSec();
        Disposable disposableSubscribe = C1631590sS2.LIZIZ(0L, 1L, TimeUnit.SECONDS).take(1 + waitSec).map(new AFunctionS475S0100000_43((Object) new AObjectS4S0000100_43(waitSec, 0), 60)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 141), 322));
        if (disposableSubscribe != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.cd);
        }
        TextView textView6 = (TextView) findViewById(R.id._2tu_res_0x7f0abb2b);
        if (textView6 != null) {
            IBattleReserveInviteMessage iBattleReserveInviteMessage3 = this.beinviteMsg;
            String str = "";
            if (iBattleReserveInviteMessage3 == null || (option2 = iBattleReserveInviteMessage3.getOption()) == null || (text = option2.getText()) == null) {
                text = "";
            }
            textView6.setText(text);
            textView6.setTextColor(C1621630sBy.LJ(R.color.__res_0x7f0621d8));
            textView6.setTextSize(15.0f);
            textView6.setBackground(null);
            textView6.setTypeface(null, 1);
            Object[] objArr3 = new Object[1];
            IBattleReserveInviteMessage iBattleReserveInviteMessage4 = this.beinviteMsg;
            if (iBattleReserveInviteMessage4 != null && (option = iBattleReserveInviteMessage4.getOption()) != null && (text2 = option.getText()) != null) {
                str = text2;
            }
            objArr3[0] = str;
            textView6.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f11aaf0, objArr3));
            textView6.setVisibility(0);
        }
        sendLogWithParams("livesdk_pk_invited_popup_show", new LinkedHashMap());
    }

    public static final Long onCreate$lambda$7(long j, long j2) {
        return Long.valueOf(j - j2);
    }

    public static final Long onCreate$lambda$8(Function1 function1, Object p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        return (Long) function1.invoke(p0);
    }

    public static final Unit onReplyReserveInvite$lambda$14(PkReserveSettleBeInviteDialog pkReserveSettleBeInviteDialog, Throwable th) {
        ToastUtil.centerToast("回复失败");
        pkReserveSettleBeInviteDialog.dismiss();
        return Unit.INSTANCE;
    }

    public static final void onCreate$lambda$4$lambda$3(PkReserveSettleBeInviteDialog pkReserveSettleBeInviteDialog, View view) {
        pkReserveSettleBeInviteDialog.onReplyReserveInvite(ReplyStatus.Accept, false);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("selection", "accept");
        pkReserveSettleBeInviteDialog.sendLogWithParams("livesdk_pk_invited_popup_click", linkedHashMap);
    }

    public static final void onCreate$lambda$6$lambda$5(PkReserveSettleBeInviteDialog pkReserveSettleBeInviteDialog, View view) {
        pkReserveSettleBeInviteDialog.onReplyReserveInvite(ReplyStatus.Reject, false);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("selection", "reject");
        pkReserveSettleBeInviteDialog.sendLogWithParams("livesdk_pk_invited_popup_click", linkedHashMap);
    }

    public static final Unit onCreate$lambda$9(PkReserveSettleBeInviteDialog pkReserveSettleBeInviteDialog, Long l) {
        TextView textView = (TextView) pkReserveSettleBeInviteDialog.findViewById(R.id.tv_cancel);
        if (textView != null) {
            textView.setText(C1878570ysO.LIZ(C1621630sBy.LJJIII(R.string.__res_0x7f118f01), Integer.valueOf((int) l.longValue())));
        }
        if (l.longValue() <= 0) {
            pkReserveSettleBeInviteDialog.onReplyReserveInvite(ReplyStatus.RefuseByTimeOut, false);
        }
        return Unit.INSTANCE;
    }

    private final void onReplyReserveInvite(ReplyStatus replyStatus, boolean z) {
        InterfaceC20981816wv interfaceC20981816wvLLZ;
        Disposable disposableSubscribe;
        if (this.hasReply) {
            return;
        }
        this.hasReply = true;
        InterfaceC20901816k1 interfaceC20901816k1LJIIJ = C20901916k2.LJIIJ();
        if (interfaceC20901816k1LJIIJ != null && (interfaceC20981816wvLLZ = interfaceC20901816k1LJIIJ.LLZ()) != null) {
            Observable observableLJJJJIZL = interfaceC20981816wvLLZ.LJJJJIZL(replyStatus.getValue(), String.valueOf(this.beinviteMsg.getFromUserId()), this.beinviteMsg.getClientAttachedInfo(), this.beinviteMsg.getReserveId(), this.beinviteMsg.getToRoomId(), this.beinviteMsg.getFromRoomId(), this.beinviteMsg.getFromOpenId());
            if (observableLJJJJIZL != null) {
                C1637570sbg c1637570sbg = RxUtil.LIZ;
                Observable observableCompose = observableLJJJJIZL.compose(new C945080aal());
                if (observableCompose != null && (disposableSubscribe = observableCompose.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS44S0110000_43(this, z, 0), 324), new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 143), 326))) != null) {
                    this.cd.add(disposableSubscribe);
                    if (!z) {
                        dismiss();
                    }
                }
            }
        }
    }

    private final void sendLogWithParams(String str, Map<String, String> map) {
        String anchorId;
        String string;
        String strLIZ;
        String string2;
        InterfaceC20912116lg interfaceC20912116lgU1;
        InterfaceC20938316pu interfaceC20938316puLLILIL;
        String string3;
        IRoom room;
        IRoom room2;
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
        String str2 = "";
        if (interfaceC1642330sjM == null || (room2 = interfaceC1642330sjM.k6()) == null || (anchorId = room2.getAnchorId()) == null) {
            anchorId = "";
        }
        map.put("anchor_id", anchorId);
        InterfaceC1642330sjM interfaceC1642330sjM2 = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
        if (interfaceC1642330sjM2 == null || (room = interfaceC1642330sjM2.k6()) == null || (string = Long.valueOf(room.getId()).toString()) == null) {
            string = "";
        }
        map.put("room_id", string);
        C20900016jj c20900016jjLJJJJZI = C20901916k2.LJJJJZI();
        if (c20900016jjLJJJJZI == null || (strLIZ = c20900016jjLJJJJZI.LIZ()) == null) {
            strLIZ = "";
        }
        map.put("anchor_connect_status", strLIZ);
        map.put("request_id", "");
        InterfaceC20901816k1 interfaceC20901816k1LJIIJ = C20901916k2.LJIIJ();
        if (interfaceC20901816k1LJIIJ != null && (interfaceC20938316puLLILIL = interfaceC20901816k1LJIIJ.LLILIL()) != null && (string3 = Long.valueOf(interfaceC20938316puLLILIL.getChannelId()).toString()) != null) {
            str2 = string3;
        }
        map.put("channel_id", str2);
        InterfaceC20901816k1 interfaceC20901816k1LJIIJ2 = C20901916k2.LJIIJ();
        if (interfaceC20901816k1LJIIJ2 == null || (interfaceC20912116lgU1 = interfaceC20901816k1LJIIJ2.U1()) == null || (string2 = Long.valueOf(interfaceC20912116lgU1.LJJJJLL()).toString()) == null) {
            string2 = "0";
        }
        map.put("pk_id", string2);
        map.put("source", "live_room");
        map.put("inviter_room_status", "2");
        map.put("inviter_id", String.valueOf(this.beinviteMsg.getFromUserId()));
        map.put("inviter_room_id", String.valueOf(this.beinviteMsg.getFromRoomId()));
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
    public PkReserveSettleBeInviteDialog(Context context, IBattleReserveInviteMessage beinviteMsg, PkReserveBattleDataContext pkReserveBattleDataContext) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(beinviteMsg, "beinviteMsg");
        this.beinviteMsg = beinviteMsg;
        this.pkReserveBattleDataContext = pkReserveBattleDataContext;
        this.cd = new CompositeDisposable();
    }

    public static final Unit onReplyReserveInvite$lambda$12(PkReserveSettleBeInviteDialog pkReserveSettleBeInviteDialog, boolean z, ExtraResponse extraResponse) {
        ToastUtil.centerToast("回复成功");
        PkReserveBattleDataContext pkReserveBattleDataContext = pkReserveSettleBeInviteDialog.pkReserveBattleDataContext;
        if (pkReserveBattleDataContext != null) {
            C20949416rh state = C20949416rh.LIZ;
            Intrinsics.checkNotNullParameter(state, "state");
            pkReserveBattleDataContext.j.setValue(state);
        }
        if (!z) {
            pkReserveSettleBeInviteDialog.dismiss();
        }
        return Unit.INSTANCE;
    }
}
