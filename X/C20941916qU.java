package X;

import Y.AConsumerS130S0100000_43;
import Y.AObjectS332S0100000_43;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.base.exception.ApiException;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.revlink.impl.model.BizType;
import com.bytedance.android.live.revlink.impl.multianchor.connect.AnchorRtcConnectManager;
import com.bytedance.android.live.revlink.impl.multianchor.connect.UnexpectedFrameMonitor;
import com.bytedance.android.live.revlink.impl.multianchor.widget.linkoutstrategy.RevLinkOutStrategy$handleReceiveReply$dispatch$1;
import com.bytedance.android.live.revlink.impl.multianchor.widget.linkoutstrategy.RevLinkOutStrategy$handleReceiveReply$dispatch$2;
import com.bytedance.android.live.revlink.impl.multianchor.widget.linkoutstrategy.RevLinkOutStrategy$handleReplySuccess$dispatch$1;
import com.bytedance.android.live.revlink.impl.multianchor.widget.linkoutstrategy.RevLinkOutStrategy$handleReplySuccess$dispatch$2;
import com.bytedance.android.live.revlink.link.core.service.AnchorUILayoutManager;
import com.bytedance.android.live.revlink.link.streaminteract.RevLinkStreamInteractScope;
import com.bytedance.android.livesdk.link.model.IAnchorApplyData;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUser;
import com.bytedance.android.livesdk.link.model.IAnchorPermitData;
import com.bytedance.android.livesdk.link.model.IBattleLinkerInviteMessageExtra;
import com.bytedance.android.livesdk.link.model.IClientAttachedInfo;
import com.bytedance.android.livesdk.link.model.ILinkInviteResult;
import com.bytedance.android.livesdk.link.model.ILinkMicInfo;
import com.bytedance.android.livesdk.link.model.ILinkReplyResult;
import com.bytedance.android.livesdk.link.model.ILinkerCancelContent;
import com.bytedance.android.livesdk.link.model.ILinkerInviteContent;
import com.bytedance.android.livesdk.link.model.ILinkerMessage;
import com.bytedance.android.livesdk.link.model.ILinkerReplyContent;
import com.bytedance.android.livesdk.link.model.IMultiChannelInfo;
import com.bytedance.android.livesdk.link.model.bridge.ILinkerInviteContentBridge;
import com.bytedance.android.livesdk.link.model.bridge.IPreRtcInfo;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.16qU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20941916qU implements InterfaceC20925216nn, InterfaceC20873516fS, InterfaceC20944316qs, InterfaceC20946416rD {
    public final InterfaceC20896516jA a;
    public final InterfaceC20901816k1 b;
    public final InterfaceC20944316qs c;
    public final C20943716qm d;
    public final C20944416qt e;
    public final C20944016qp f;
    public final Map<String, ILinkerMessage> g;
    public final Set<String> h;

    @Override // X.InterfaceC20944316qs
    public final InterfaceC20897816jN DN0() {
        return this.c.DN0();
    }

    @Override // X.InterfaceC20944316qs
    public final InterfaceC20961816th Ej() {
        return this.c.Ej();
    }

    @Override // X.InterfaceC20944316qs
    public final void Fg(int i, Function0<Unit> function0, boolean z, String reqSrc, boolean z2) {
        Intrinsics.checkNotNullParameter(reqSrc, "reqSrc");
        this.c.Fg(i, function0, z, reqSrc, z2);
    }

    @Override // X.InterfaceC20944316qs
    public final void Fo0(C20906116ki c20906116ki) {
        this.c.Fo0(c20906116ki);
    }

    @Override // X.InterfaceC20944316qs
    public final Function0<RevLinkStreamInteractScope> Hk1() {
        return this.c.Hk1();
    }

    @Override // X.InterfaceC20925216nn
    public final void LJI(C20962016tj params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // X.InterfaceC20944316qs
    public final InterfaceC20941316qO LJJLJLI() {
        return this.c.LJJLJLI();
    }

    @Override // X.InterfaceC20944316qs
    public final C20906116ki LJLLLL() {
        return this.c.LJLLLL();
    }

    @Override // X.InterfaceC20944316qs
    public final InterfaceC20888916hw LLJJIJIL() {
        return this.c.LLJJIJIL();
    }

    @Override // X.InterfaceC20944316qs
    public final C20941616qR Lp0() {
        return this.c.Lp0();
    }

    @Override // X.InterfaceC20944316qs
    public final C20937516pm PY() {
        return this.c.PY();
    }

    @Override // X.InterfaceC20944316qs
    public final UnexpectedFrameMonitor T00() {
        return this.c.T00();
    }

    @Override // X.InterfaceC20944316qs
    public final InterfaceC20948216rV TA0() {
        return this.c.TA0();
    }

    @Override // X.InterfaceC20944316qs
    public final InterfaceC20941316qO Xv() {
        return this.c.Xv();
    }

    @Override // X.InterfaceC20944316qs
    public final void YU0(InterfaceC20948216rV interfaceC20948216rV) {
        this.c.YU0(interfaceC20948216rV);
    }

    @Override // X.InterfaceC20944316qs
    public final C20876516fw aR() {
        return this.c.aR();
    }

    @Override // X.InterfaceC20944316qs
    public final boolean dx() {
        return this.c.dx();
    }

    @Override // X.InterfaceC20944316qs
    public final InterfaceC20896516jA getLinkInternalDataSet() {
        return this.c.getLinkInternalDataSet();
    }

    @Override // X.InterfaceC20944316qs
    public final IRoom getMRoom() {
        return this.c.getMRoom();
    }

    @Override // X.InterfaceC20944316qs
    public final InterfaceC20920216mz h71() {
        return this.c.h71();
    }

    @Override // X.InterfaceC20944316qs
    public final C20942616qb j81() {
        return this.c.j81();
    }

    @Override // X.InterfaceC20944316qs
    public final AnchorRtcConnectManager kp0() {
        return this.c.kp0();
    }

    @Override // X.InterfaceC20944316qs
    public final void nu0(C20941616qR c20941616qR) {
        this.c.nu0(c20941616qR);
    }

    @Override // X.InterfaceC20944316qs
    public final C20955016sb r50() {
        return this.c.r50();
    }

    @Override // X.InterfaceC20944316qs
    public final C20943216qh sn() {
        return this.c.sn();
    }

    @Override // X.InterfaceC20944316qs
    /* renamed from: zf */
    public final MutableLiveData<AbstractC20947716rQ> mo23zf() {
        return this.c.mo23zf();
    }

    @Override // X.InterfaceC20946416rD
    public final C20943716qm BI() {
        return this.d;
    }

    @Override // X.InterfaceC20873516fS
    public final InterfaceC20901816k1 getLinkInstanceService() {
        return this.b;
    }

    @Override // X.InterfaceC20946416rD
    public final C20944016qp hh0() {
        return this.f;
    }

    public final void LJIJ() {
        Observable observableLJ = C20900316jm.LJIL(this).LJ();
        Scheduler schedulerIo = Schedulers.io();
        Intrinsics.checkNotNullExpressionValue(schedulerIo, "io()");
        Observable observableSubscribeOn = observableLJ.subscribeOn(schedulerIo);
        Scheduler schedulerMainThread = AndroidSchedulers.mainThread();
        Intrinsics.checkNotNullExpressionValue(schedulerMainThread, "mainThread()");
        observableSubscribeOn.observeOn(schedulerMainThread).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 471), 808), new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 472), 809));
    }

    @Override // X.InterfaceC20925216nn, X.InterfaceC20944316qs
    public final void reset(String src) {
        Intrinsics.checkNotNullParameter(src, "src");
        this.d.reset(src);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC20925216nn
    public final void LJIILIIL(ILinkerMessage _linkerMessage) {
        Intrinsics.checkNotNullParameter(_linkerMessage, "_linkerMessage");
        this.e.LIZIZ.LIZ(_linkerMessage.castTo(ILinkerMessage.class));
    }

    @Override // X.InterfaceC20925216nn
    public final void LIZ(ILinkerMessage _linkerMessage) {
        C20944116qq c20944116qqLJII;
        Function1 revLinkOutStrategy$handleReceiveReply$dispatch$2;
        ILinkerReplyContent reply;
        String toUid;
        Intrinsics.checkNotNullParameter(_linkerMessage, "_linkerMessage");
        ILinkerMessage iLinkerMessage = (ILinkerMessage) _linkerMessage.castTo(ILinkerMessage.class);
        C20956516sq c20956516sq = C20956516sq.LIZ;
        c20956516sq.getClass();
        if (((Boolean) C20956516sq.LJIILIIL.getValue(c20956516sq, C20956516sq.LIZIZ[11])).booleanValue() && (reply = iLinkerMessage.getReply()) != null && (toUid = reply.getToUid()) != null && this.h.contains(toUid)) {
            this.g.put(toUid, iLinkerMessage);
            return;
        }
        C20942616qb c20942616qbJ81 = j81();
        if (c20942616qbJ81 != null) {
            c20944116qqLJII = c20942616qbJ81.LJII(iLinkerMessage);
        } else {
            c20944116qqLJII = null;
        }
        C20945516r4 c20945516r4 = new C20945516r4(iLinkerMessage, c20944116qqLJII);
        ILinkerReplyContent reply2 = iLinkerMessage.getReply();
        if (reply2 != null && ((int) reply2.getReplyStatus()) == 1) {
            revLinkOutStrategy$handleReceiveReply$dispatch$2 = new RevLinkOutStrategy$handleReceiveReply$dispatch$1(this.e.LIZJ);
        } else {
            revLinkOutStrategy$handleReceiveReply$dispatch$2 = new RevLinkOutStrategy$handleReceiveReply$dispatch$2(this.e.LIZLLL);
        }
        revLinkOutStrategy$handleReceiveReply$dispatch$2.invoke(c20945516r4);
    }

    @Override // X.InterfaceC20925216nn
    public final void LJ(C20986916xk params) {
        String strLIZ;
        IBaseUser owner;
        IBaseUser owner2;
        IBaseUser owner3;
        Intrinsics.checkNotNullParameter(params, "params");
        C20943716qm c20943716qm = this.d;
        c20943716qm.getClass();
        C20943216qh c20943216qhSn = c20943716qm.sn();
        c20943216qhSn.LIZJ = params.LJ;
        c20943216qhSn.LIZLLL(params.LIZLLL);
        IRoom iRoom = params.LJII;
        String idString = null;
        if (iRoom != null && (owner3 = iRoom.getOwner()) != null) {
            strLIZ = C1639270seQ.LIZ(owner3);
        } else {
            strLIZ = null;
        }
        c20943216qhSn.LJFF = strLIZ;
        IRoom iRoom2 = params.LJII;
        c20943216qhSn.LJIILL = iRoom2;
        if (iRoom2 != null) {
            owner = iRoom2.getOwner();
        } else {
            owner = null;
        }
        c20943216qhSn.LJIILJJIL = owner;
        IRoom iRoom3 = params.LJII;
        if (iRoom3 != null && (owner2 = iRoom3.getOwner()) != null) {
            idString = owner2.getIdString();
        }
        c20943216qhSn.LJIILLIIL = idString;
        boolean z = true;
        if (c20943216qhSn.LJIJI.length() <= 0 || Intrinsics.areEqual(c20943216qhSn.LJIJI, "common_pk")) {
            z = false;
        }
        c20943216qhSn.LJIJ = z;
        Set<String> set = this.h;
        String str = params.LJFF;
        if (str == null) {
            str = "";
        }
        set.add(str);
    }

    @Override // X.InterfaceC20925216nn
    public final void LJIIJJI(C20987116xm params) {
        ILinkerInviteContentBridge iLinkerInviteContentBridge;
        ILinkerInviteContent iLinkerInviteContent;
        String imprId;
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.LJ == 1 && (iLinkerInviteContentBridge = params.LJIIIZ.LJIIJ) != null && (iLinkerInviteContent = (ILinkerInviteContent) iLinkerInviteContentBridge.castTo(ILinkerInviteContent.class)) != null) {
            IClientAttachedInfo iClientAttachedInfoLIZIZ = C20939816q9.LIZIZ(iLinkerInviteContent);
            if (iClientAttachedInfoLIZIZ == null || (imprId = iClientAttachedInfoLIZIZ.getImprId()) == null) {
                imprId = "";
            }
            InterfaceC20919816mv interfaceC20919816mvLJIIIZ = C20900316jm.LJIIIZ(this);
            if (interfaceC20919816mvLJIIIZ != null) {
                interfaceC20919816mvLJIIIZ.setRequestId(imprId);
            }
        }
        if (C20891516iM.LIZIZ(params.LIZIZ)) {
            C20924616nh c20924616nhLJJIIJZLJL = C20900316jm.LJJIIJZLJL(this);
            c20924616nhLJJIIJZLJL.getClass();
            c20924616nhLJJIIJZLJL.f = System.currentTimeMillis();
        }
    }

    @Override // X.InterfaceC20925216nn
    public final void LIZJ(ILinkerMessage _linkerMessage) {
        int inviteType;
        String strLIZ;
        ILinkerInviteContent invite;
        InterfaceC20964616u9 interfaceC20964616u9LJJJJL;
        String str;
        String str2;
        String interactIdStr;
        ILinkMicInfo fromLinkMicInfo;
        String str3;
        List<IAnchorLinkUser> listEmptyList;
        String str4;
        String interactIdStr2;
        ILinkMicInfo fromLinkMicInfo2;
        String idString;
        String str5;
        Intrinsics.checkNotNullParameter(_linkerMessage, "_linkerMessage");
        ILinkerMessage iLinkerMessage = (ILinkerMessage) _linkerMessage.castTo(ILinkerMessage.class);
        C20900316jm.LJJJJI(this).LJJIIZI(iLinkerMessage);
        if (C20940516qG.LIZIZ(iLinkerMessage) && iLinkerMessage.getInvite() != null) {
            if (C20900316jm.LIZLLL(this).getChannelId() != 0 && C20900316jm.LIZLLL(this).getChannelId() != iLinkerMessage.getLinkerId()) {
                InterfaceC20941316qO interfaceC20941316qOXv = Xv();
                if (interfaceC20941316qOXv == null || (listEmptyList = interfaceC20941316qOXv.LLILZIL()) == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                String secUid = null;
                for (IAnchorLinkUser iAnchorLinkUser : listEmptyList) {
                    IBaseUser user = iAnchorLinkUser.getUser();
                    if (user != null) {
                        idString = user.getIdString();
                    } else {
                        idString = null;
                    }
                    ILinkerInviteContent invite2 = iLinkerMessage.getInvite();
                    if (invite2 != null) {
                        str5 = invite2.get_fromUid();
                    } else {
                        str5 = null;
                    }
                    if (Intrinsics.areEqual(idString, str5)) {
                        IBaseUser user2 = iAnchorLinkUser.getUser();
                        Intrinsics.checkNotNull(user2);
                        secUid = user2.getSecUid();
                    }
                }
                C20900316jm.LJJJJI(this).LJIILJJIL(iLinkerMessage, "channel_id_mismatch");
                InterfaceC20961816th interfaceC20961816thEj = Ej();
                long linkerId = iLinkerMessage.getLinkerId();
                long id = getMRoom().getId();
                ILinkerInviteContent invite3 = iLinkerMessage.getInvite();
                if (invite3 != null) {
                    str4 = invite3.get_fromUid();
                } else {
                    str4 = null;
                }
                ILinkerInviteContent invite4 = iLinkerMessage.getInvite();
                if (invite4 != null && (fromLinkMicInfo2 = invite4.getFromLinkMicInfo()) != null) {
                    interactIdStr2 = fromLinkMicInfo2.getInteractIdStr();
                } else {
                    interactIdStr2 = null;
                }
                interfaceC20961816thEj.LJII(new C20987816xt(7, str4, linkerId, secUid, id, 2, interactIdStr2), null);
            }
            InterfaceC20941316qO interfaceC20941316qOXv2 = Xv();
            if (interfaceC20941316qOXv2 != null) {
                ILinkerInviteContent invite5 = iLinkerMessage.getInvite();
                if (invite5 != null) {
                    str3 = invite5.get_fromUid();
                } else {
                    str3 = null;
                }
                interfaceC20941316qOXv2.LJIIIZ(str3);
            }
            sn().LIZIZ = iLinkerMessage.getLinkerId();
            C20943216qh c20943216qhSn = sn();
            IBattleLinkerInviteMessageExtra iBattleLinkerInviteMessageExtraLIZ = C20887516hi.LIZ(iLinkerMessage);
            if (iBattleLinkerInviteMessageExtraLIZ != null) {
                inviteType = (int) iBattleLinkerInviteMessageExtraLIZ.getInviteType();
            } else {
                inviteType = 0;
            }
            c20943216qhSn.LIZLLL(inviteType);
            C20943216qh c20943216qhSn2 = sn();
            IBaseUser owner = getMRoom().getOwner();
            if (owner != null) {
                strLIZ = C1639270seQ.LIZ(owner);
            } else {
                strLIZ = null;
            }
            c20943216qhSn2.LJFF = strLIZ;
            C20955016sb c20955016sbR50 = r50();
            if (c20955016sbR50 != null) {
                c20955016sbR50.LIZ();
            }
            if (C20954616sX.LIZ) {
                return;
            }
            if (((int) iLinkerMessage.getType()) == 4 && (interfaceC20964616u9LJJJJL = C20900316jm.LJJJJL(this)) != null && C20964716uA.LIZ(interfaceC20964616u9LJJJJL)) {
                C20900316jm.LJJJJI(this).LJIILJJIL(iLinkerMessage, "random_matching");
                InterfaceC20961816th interfaceC20961816thEj2 = Ej();
                long channelId = C20900316jm.LIZLLL(this).getChannelId();
                long id2 = getMRoom().getId();
                ILinkerInviteContent invite6 = iLinkerMessage.getInvite();
                if (invite6 != null) {
                    str = invite6.get_fromUid();
                } else {
                    str = null;
                }
                ILinkerInviteContent invite7 = iLinkerMessage.getInvite();
                if (invite7 != null) {
                    str2 = invite7.get_secFromUid();
                } else {
                    str2 = null;
                }
                ILinkerInviteContent invite8 = iLinkerMessage.getInvite();
                if (invite8 != null && (fromLinkMicInfo = invite8.getFromLinkMicInfo()) != null) {
                    interactIdStr = fromLinkMicInfo.getInteractIdStr();
                } else {
                    interactIdStr = null;
                }
                interfaceC20961816thEj2.LJII(new C20987816xt(7, str, channelId, str2, id2, 10, interactIdStr), null);
                return;
            }
            C20955016sb c20955016sbR502 = r50();
            if (c20955016sbR502 != null) {
                c20955016sbR502.LIZIZ(iLinkerMessage);
            }
            AnchorRtcConnectManager anchorRtcConnectManagerKp0 = kp0();
            if (anchorRtcConnectManagerKp0 != null) {
                anchorRtcConnectManagerKp0.LJIIJ(iLinkerMessage.getInvite());
            }
            UnexpectedFrameMonitor unexpectedFrameMonitorT00 = T00();
            if (unexpectedFrameMonitorT00 != null && (invite = iLinkerMessage.getInvite()) != null && C20982016wx.LIZIZ()) {
                unexpectedFrameMonitorT00.LJIJI(invite.getPreRtcInfo());
            }
        }
    }

    @Override // X.InterfaceC20925216nn
    public final void LJFF(C20987816xt params, Throwable th) {
        Intrinsics.checkNotNullParameter(params, "params");
        C20939316q4 c20939316q4LJJJJI = C20900316jm.LJJJJI(this);
        int i = params.LIZ;
        c20939316q4LJJJJI.getClass();
        JSONObject jSONObject = new JSONObject();
        C20881316gi.LIZIZ(jSONObject, "req_scene", i);
        c20939316q4LJJJJI.LJJJJI("anchor_permit_failed", th, jSONObject, null);
        C20900316jm.LJJLIL(this).LIZJ("linkmic/permit/", new C20899416jd(0, 0, 0, params.LIZ, null, params.LIZJ, 0, null, null, null, null, 4055), th, 0L);
        InterfaceC20941316qO interfaceC20941316qOXv = Xv();
        if (interfaceC20941316qOXv != null) {
            interfaceC20941316qOXv.LJIIIZ(null);
        }
        InterfaceC20941316qO interfaceC20941316qOXv2 = Xv();
        if (interfaceC20941316qOXv2 != null) {
            interfaceC20941316qOXv2.LIZJ(4, "permit_failed");
        }
    }

    @Override // X.InterfaceC20925216nn
    public final void LJIIL(C20987616xr params, Throwable th) {
        ApiServerException apiServerException;
        Intrinsics.checkNotNullParameter(params, "params");
        C20939316q4 c20939316q4LJJJJI = C20900316jm.LJJJJI(this);
        int i = params.LIZ;
        c20939316q4LJJJJI.getClass();
        JSONObject jSONObject = new JSONObject();
        C20881316gi.LIZIZ(jSONObject, "req_scene", i);
        c20939316q4LJJJJI.LJJJJI("anchor_apply_failed", th, jSONObject, null);
        C20900316jm.LJJLIL(this).LIZJ("linkmic/apply/", new C20899416jd(0, 0, 0, params.LIZ, null, params.LIZLLL, 0, null, null, null, null, 4055), th, 0L);
        if ((th instanceof ApiServerException) && (apiServerException = (ApiServerException) th) != null) {
            int errorCode = ((ApiException) th).getErrorCode();
            if (errorCode == 31012) {
                LJIJ();
                return;
            }
            switch (errorCode) {
                case 4004129:
                case 4004130:
                    C20940516qG.LIZJ(errorCode, BizType.AnchorLink.ordinal());
                    break;
            }
            C21198317qk.LIZIZ(apiServerException.getPrompt(), 0);
        }
    }

    @Override // X.InterfaceC20925216nn
    public final void LJIIIIZZ(int i, ILinkerMessage _linkerMessage) {
        boolean z;
        NextLiveData<Integer> nextLiveDataES;
        Intrinsics.checkNotNullParameter(_linkerMessage, "_linkerMessage");
        ILinkerMessage iLinkerMessage = (ILinkerMessage) _linkerMessage.castTo(ILinkerMessage.class);
        C20900316jm.LJJJJI(this).LJJIJ(iLinkerMessage);
        Intrinsics.checkNotNullParameter(iLinkerMessage, "<this>");
        if (((int) iLinkerMessage.getScene()) != 7 && ((int) iLinkerMessage.getScene()) != 1) {
            return;
        }
        ILinkerCancelContent cancel = iLinkerMessage.getCancel();
        if (cancel != null && cancel.getInviteSource() == 2) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            C21223317um.LIZJ(4, "ttlive_anchor_link", "receive MultiAnchorReply, dismissLinkDialog", null);
            C20955016sb c20955016sbR50 = r50();
            if (c20955016sbR50 != null) {
                c20955016sbR50.LIZ();
                return;
            }
            return;
        }
        AnchorRtcConnectManager anchorRtcConnectManagerKp0 = kp0();
        if (anchorRtcConnectManagerKp0 != null) {
            anchorRtcConnectManagerKp0.LJIIJJI(iLinkerMessage);
        }
        if (sn().LIZIZ != 0 && sn().LIZIZ != iLinkerMessage.getLinkerId()) {
            return;
        }
        InterfaceC20896516jA interfaceC20896516jA = this.a;
        if (interfaceC20896516jA != null && (nextLiveDataES = interfaceC20896516jA.ES()) != null) {
            nextLiveDataES.setValue(0);
        }
        int type = (int) iLinkerMessage.getType();
        if (type != 9) {
            if (type == 14) {
                C21198317qk.LIZ(R.string.__res_0x7f118ecf, 1);
                C20955016sb c20955016sbR502 = r50();
                if (c20955016sbR502 != null) {
                    c20955016sbR502.LIZ();
                    return;
                }
                return;
            }
            return;
        }
        InterfaceC20887716hk interfaceC20887716hkLJJIFFI = C20900316jm.LJJIFFI(this);
        if (interfaceC20887716hkLJJIFFI != null) {
            int iLIZJ = interfaceC20887716hkLJJIFFI.LIZJ();
            if (!C20863616dr.LIZ(iLIZJ, 64) && !C20863616dr.LIZ(iLIZJ, 4)) {
                Fg(i, null, false, "receive_link_message_9", false);
            }
        }
        C21198317qk.LIZ(R.string.__res_0x7f118efb, 1);
    }

    @Override // X.InterfaceC20925216nn
    public final void LJIIIZ(C20962016tj params, long j) throws JSONException {
        List<IBaseUser> listEmptyList;
        List<IBaseUser> listEmptyList2;
        List<IBaseUser> listLLILII;
        InterfaceC20946916rI interfaceC20946916rILJJJJZ;
        InterfaceC20896516jA interfaceC20896516jA;
        NextLiveData<Integer> nextLiveDataES;
        NextLiveData<C210148175j> nextLiveDataLJI;
        C20925316no c20925316noDl1;
        Intrinsics.checkNotNullParameter(params, "params");
        C20900316jm.LJJJJI(this).LJIILL(params.LJFF, params.LIZIZ, params.LIZJ, System.currentTimeMillis() - j);
        C20943716qm c20943716qm = this.d;
        c20943716qm.getClass();
        c20943716qm.c.LIZJ(params.LIZLLL);
        C20900316jm.LJJLIL(this).LJ("linkmic/cancel/", C20941216qN.LIZ(params), C20867316eS.LIZ(j));
        InterfaceC20941316qO interfaceC20941316qOXv = Xv();
        if (interfaceC20941316qOXv == null || (listEmptyList = interfaceC20941316qOXv.LLILII()) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        Iterator<IBaseUser> it = listEmptyList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            IBaseUser next = it.next();
            if (Intrinsics.areEqual(next.getSecUid(), params.LJ)) {
                if (interfaceC20941316qOXv != null) {
                    interfaceC20941316qOXv.LJIILLIIL(next);
                }
                C20876516fw c20876516fwLJJJJ = C20900316jm.LJJJJ(this);
                if (c20876516fwLJJJJ != null && (c20925316noDl1 = c20876516fwLJJJJ.dl1()) != null) {
                    c20925316noDl1.LIZIZ(C1639270seQ.LIZ(next));
                }
            }
        }
        if (interfaceC20941316qOXv == null || (listEmptyList2 = interfaceC20941316qOXv.LJFF()) == null) {
            listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
        }
        Iterator<IBaseUser> it2 = listEmptyList2.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            IBaseUser next2 = it2.next();
            if (Intrinsics.areEqual(next2.getSecUid(), params.LJ)) {
                if (interfaceC20941316qOXv != null) {
                    interfaceC20941316qOXv.LJIJI(next2);
                }
            }
        }
        if (params.LIZIZ == sn().LIZIZ && (((interfaceC20946916rILJJJJZ = C20900316jm.LJJJJZ(this)) == null || (nextLiveDataLJI = interfaceC20946916rILJJJJZ.LJI()) == null || nextLiveDataLJI.getValue() == null) && (interfaceC20896516jA = this.a) != null && (nextLiveDataES = interfaceC20896516jA.ES()) != null)) {
            nextLiveDataES.setValue(0);
        }
        if (params.LIZIZ == sn().LIZIZ && !C20900316jm.LJJJJIZL(this).LIZJ() && interfaceC20941316qOXv != null && (listLLILII = interfaceC20941316qOXv.LLILII()) != null && listLLILII.isEmpty() && !params.LIZ()) {
            C20900316jm.LJIIIIZZ(this).LIZ("linkCanceled");
            interfaceC20941316qOXv.clear(false);
            sn().LIZJ("onCancelInviteSuccess");
        }
        AnchorRtcConnectManager anchorRtcConnectManagerKp0 = kp0();
        if (anchorRtcConnectManagerKp0 != null) {
            anchorRtcConnectManagerKp0.LJIIIIZZ(params);
        }
        if (interfaceC20941316qOXv != null) {
            interfaceC20941316qOXv.LIZJ(4, "cancel_success_callback");
        }
    }

    public C20941916qU(InterfaceC20896516jA interfaceC20896516jA, InterfaceC20901816k1 linkInstanceService, InterfaceC20944316qs layoutOutStrategyContext) {
        Intrinsics.checkNotNullParameter(linkInstanceService, "linkInstanceService");
        Intrinsics.checkNotNullParameter(layoutOutStrategyContext, "layoutOutStrategyContext");
        this.a = interfaceC20896516jA;
        this.b = linkInstanceService;
        this.c = layoutOutStrategyContext;
        this.d = new C20943716qm(linkInstanceService, layoutOutStrategyContext);
        this.e = new C20944416qt(this, linkInstanceService);
        this.f = new C20944016qp(this, linkInstanceService);
        this.g = new LinkedHashMap();
        this.h = new LinkedHashSet();
    }

    @Override // X.InterfaceC20925216nn
    public final void LJIILLIIL(C20987116xm params, ILinkReplyResult _replyResult, long j) {
        Function1 revLinkOutStrategy$handleReplySuccess$dispatch$2;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(_replyResult, "_replyResult");
        C20945116r0 c20945116r0 = new C20945116r0(params, (ILinkReplyResult) _replyResult.castTo(ILinkReplyResult.class), j);
        if (params.LJ == 1) {
            revLinkOutStrategy$handleReplySuccess$dispatch$2 = new RevLinkOutStrategy$handleReplySuccess$dispatch$1(this.e.LJ);
        } else {
            revLinkOutStrategy$handleReplySuccess$dispatch$2 = new RevLinkOutStrategy$handleReplySuccess$dispatch$2(this.e.LJFF);
        }
        revLinkOutStrategy$handleReplySuccess$dispatch$2.invoke(c20945116r0);
    }

    @Override // X.InterfaceC20925216nn
    public final void LJII(C20987116xm params, Throwable th, long j) {
        Intrinsics.checkNotNullParameter(params, "params");
        C20900316jm.LJJJJI(this).LJJIL(params.LIZ, params.LJIIIZ, System.currentTimeMillis() - j, th);
        C20900316jm.LJJLIL(this).LIZJ("linkmic/reply/", C20941216qN.LIZJ(params), th, C20867316eS.LIZ(j));
        if (!params.LJIIIZ.LJFF && !C20900316jm.LJJJJIZL(this).LIZJ()) {
            InterfaceC20941316qO interfaceC20941316qOXv = Xv();
            if (interfaceC20941316qOXv != null) {
                interfaceC20941316qOXv.LIZIZ(false);
            }
            sn().LIZJ("onReplyFailed");
            InterfaceC20887716hk interfaceC20887716hkLJJIFFI = C20900316jm.LJJIFFI(this);
            if (interfaceC20887716hkLJJIFFI != null) {
                interfaceC20887716hkLJJIFFI.onMultiAnchorStateChange(0);
            }
            AnchorRtcConnectManager anchorRtcConnectManagerKp0 = kp0();
            if (anchorRtcConnectManagerKp0 != null) {
                InterfaceC20938316pu interfaceC20938316puLIZIZ = C20901916k2.LIZIZ();
                if (interfaceC20938316puLIZIZ != null && interfaceC20938316puLIZIZ.U1()) {
                    return;
                }
                anchorRtcConnectManagerKp0.LJIILLIIL("replyFailed", true);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC20925216nn
    public final void LJIIZILJ(C20962016tj params, Throwable th, long j) {
        MutableLiveData mutableLiveDataCg;
        AbstractC20956016sl abstractC20956016sl;
        Intrinsics.checkNotNullParameter(params, "params");
        C20939316q4 c20939316q4LJJJJI = C20900316jm.LJJJJI(this);
        long jCurrentTimeMillis = System.currentTimeMillis() - j;
        c20939316q4LJJJJI.getClass();
        JSONObject jSONObject = new JSONObject();
        c20939316q4LJJJJI.LIZJ(jSONObject);
        c20939316q4LJJJJI.LJJJJI("anchor_cancel_invite_failed", th, jSONObject, Long.valueOf(jCurrentTimeMillis));
        C20900316jm.LJJLIL(this).LIZJ("linkmic/cancel/", C20941216qN.LIZ(params), th, C20867316eS.LIZ(j));
        InterfaceC20920216mz interfaceC20920216mzH71 = h71();
        if (interfaceC20920216mzH71 != null && (mutableLiveDataCg = interfaceC20920216mzH71.Cg()) != null && (abstractC20956016sl = (AbstractC20956016sl) mutableLiveDataCg.getValue()) != null && abstractC20956016sl.LIZLLL == 4) {
            return;
        }
        reset("onCancelInviteFailed");
    }

    @Override // X.InterfaceC20925216nn
    public final void LJIIJ(C20987616xr params, IAnchorApplyData applyResult, long j) {
        String strLIZ;
        InterfaceC20941316qO interfaceC20941316qOXv;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(applyResult, "applyResult");
        C20900316jm.LJJLIL(this).LJ("linkmic/apply/", new C20899416jd(0, 0, 0, params.LIZ, null, params.LIZLLL, 0, null, null, null, null, 4055), C20867316eS.LIZ(j));
        IBaseUser owner = params.LJII.getOwner();
        if (owner != null && (interfaceC20941316qOXv = Xv()) != null) {
            interfaceC20941316qOXv.LJIILJJIL(owner);
        }
        sn().LIZIZ = params.LJI;
        sn().LIZLLL(params.LIZLLL);
        C20943216qh c20943216qhSn = sn();
        IBaseUser owner2 = params.LJII.getOwner();
        if (owner2 != null) {
            strLIZ = C1639270seQ.LIZ(owner2);
        } else {
            strLIZ = null;
        }
        c20943216qhSn.LJFF = strLIZ;
        C20900316jm.LJJJJI(this).LJIILIIL(params.LIZ, params.LJII);
        AnchorRtcConnectManager anchorRtcConnectManagerKp0 = kp0();
        if (anchorRtcConnectManagerKp0 != null) {
            anchorRtcConnectManagerKp0.LJII(applyResult);
        }
        UnexpectedFrameMonitor unexpectedFrameMonitorT00 = T00();
        if (unexpectedFrameMonitorT00 != null) {
            IAnchorApplyData iAnchorApplyData = (IAnchorApplyData) applyResult.castTo(IAnchorApplyData.class);
            if (!C20982016wx.LIZIZ()) {
                unexpectedFrameMonitorT00.LJIJI(iAnchorApplyData.getPreRtcInfo());
            }
        }
    }

    @Override // X.InterfaceC20925216nn
    public final void LJIILJJIL(C20987816xt params, IAnchorPermitData _permitData, long j) {
        String strLJIJJLI;
        String linkMicIdStr;
        AnchorUILayoutManager anchorUILayoutManagerLIZ;
        Map<Long, String> channelMap;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(_permitData, "_permitData");
        IAnchorPermitData data = (IAnchorPermitData) _permitData.castTo(IAnchorPermitData.class);
        C20939316q4 c20939316q4LJJJJI = C20900316jm.LJJJJI(this);
        c20939316q4LJJJJI.getClass();
        Intrinsics.checkNotNullParameter(data, "data");
        JSONObject jSONObject = new JSONObject();
        C20881316gi.LIZLLL(jSONObject, "resp_link_id", data.getLinkMicIdStr());
        c20939316q4LJJJJI.LJJJJJ("anchor_permit_success", jSONObject, false);
        C20900316jm.LJJLIL(this).LJ("linkmic/permit/", new C20899416jd(0, 0, 0, params.LIZ, null, params.LIZJ, 0, null, null, null, null, 4055), C20867316eS.LIZ(j));
        String fromUid = data.getFromUid();
        InterfaceC20941316qO interfaceC20941316qOXv = Xv();
        if (interfaceC20941316qOXv != null) {
            strLJIJJLI = interfaceC20941316qOXv.LJIJJLI();
        } else {
            strLJIJJLI = null;
        }
        if (Intrinsics.areEqual(fromUid, strLJIJJLI)) {
            Xv().LJIIIZ(null);
        }
        if (params.LIZJ == 1) {
            C20943216qh c20943216qhSn = sn();
            if (data.getLinkMicIdStr().length() == 0) {
                linkMicIdStr = String.valueOf(data.getLinkMicId());
            } else {
                linkMicIdStr = data.getLinkMicIdStr();
            }
            c20943216qhSn.getClass();
            Intrinsics.checkNotNullParameter(linkMicIdStr, "<set-?>");
            c20943216qhSn.LJIIIIZZ = linkMicIdStr;
            sn().LJIIIZ = data.getRtcExtInfo();
            IMultiChannelInfo multiChannelInfo = data.getMultiChannelInfo();
            if (multiChannelInfo != null && multiChannelInfo.getUseMultiChannel() && (channelMap = multiChannelInfo.getChannelMap()) != null && (!channelMap.isEmpty())) {
                sn().LJ = multiChannelInfo;
            }
            RevLinkStreamInteractScope revLinkStreamInteractScopeInvoke = Hk1().invoke();
            if (revLinkStreamInteractScopeInvoke != null && (anchorUILayoutManagerLIZ = C20981016wn.LIZ(revLinkStreamInteractScopeInvoke)) != null) {
                anchorUILayoutManagerLIZ.LIZ(new C0AKV(data.getLayoutInfo().getLayoutDetails()), "multi_permit_success");
            }
        }
        InterfaceC20941316qO interfaceC20941316qOXv2 = Xv();
        if (interfaceC20941316qOXv2 != null) {
            interfaceC20941316qOXv2.LIZJ(4, "permit_success");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC20925216nn
    public final void LIZLLL(C20986916xk params, Throwable th, long j) {
        String string;
        Integer numValueOf;
        MutableLiveData mutableLiveDataCg;
        AbstractC20956016sl abstractC20956016sl;
        Intrinsics.checkNotNullParameter(params, "params");
        C20900316jm.LJJJJI(this).LJIJJLI(params.LIZ, params, th, System.currentTimeMillis() - j);
        InterfaceC20948216rV interfaceC20948216rVTA0 = TA0();
        if (interfaceC20948216rVTA0 != null) {
            interfaceC20948216rVTA0.LIZIZ();
            YU0(null);
        }
        C20900316jm.LJJLIL(this).LIZJ("linkmic/invite/", C20941216qN.LIZIZ(params), th, C20867316eS.LIZ(j));
        if ((!C20954616sX.LIZ || params.LJ == 0) && (th instanceof ApiServerException) && th != null) {
            int errorCode = ((ApiException) th).getErrorCode();
            if (errorCode != 31012) {
                switch (errorCode) {
                    case 4004129:
                    case 4004130:
                        C20940516qG.LIZJ(errorCode, params.LJIIIIZZ);
                        break;
                }
            } else {
                LJIJ();
                return;
            }
        }
        if (C20891516iM.LIZIZ(params.LJIIIIZZ)) {
            HashMap map = new HashMap();
            map.put("event_name", "INVITE_BATTLE_FAILED");
            IRoom iRoomLJIILJJIL = C20900316jm.LJJLIIIIJ(this).LJIILJJIL();
            if (iRoomLJIILJJIL == null || (string = Long.valueOf(iRoomLJIILJJIL.getId()).toString()) == null) {
                string = "";
            }
            map.put("target_room_id", string);
            C20878916gK.LJFF("ttlive_pk", map);
            InterfaceC20887716hk interfaceC20887716hkLJJIFFI = C20900316jm.LJJIFFI(this);
            if (interfaceC20887716hkLJJIFFI != null) {
                interfaceC20887716hkLJJIFFI.LIZJ();
                InterfaceC20920216mz interfaceC20920216mzH71 = h71();
                if (interfaceC20920216mzH71 != null && (mutableLiveDataCg = interfaceC20920216mzH71.Cg()) != null && (abstractC20956016sl = (AbstractC20956016sl) mutableLiveDataCg.getValue()) != null) {
                    numValueOf = Integer.valueOf(abstractC20956016sl.LIZLLL);
                    if (numValueOf != null && numValueOf.intValue() == 4) {
                        return;
                    }
                } else {
                    numValueOf = null;
                }
                if (numValueOf == null || numValueOf.intValue() != 1) {
                    C20900316jm.LJIIIIZZ(this).LIZ("pkInviteFailed");
                    C20902916kC c20902916kCLJII = C20900316jm.LJII(this);
                    if (c20902916kCLJII.LIZJ() && c20902916kCLJII.LIZIZ().getPkInviteFailedOpt() && C20900316jm.LJJJJIZL(this).LJ()) {
                        C21223317um.LJ("ttlive_anchor_link", "pkInviteFailed intercept reset dataHolder", null);
                    }
                    reset("onInviteFailed");
                }
            }
        }
    }

    @Override // X.InterfaceC20925216nn
    public final void LJIILL(C20986916xk params, long j, ILinkInviteResult _inviteResult, AbstractC20957716t2 abstractC20957716t2) throws JSONException {
        AbstractC20956016sl abstractC20956016sl;
        List<String> list;
        String idString;
        IBaseUser owner;
        IBaseUser owner2;
        boolean rtcJoinChannel;
        boolean rtcJoinChannel2;
        InterfaceC20946916rI interfaceC20946916rILJJJJZ;
        InterfaceC20896516jA linkInternalDataSet;
        NextLiveData<Integer> nextLiveDataES;
        IBaseUser owner3;
        C20925316no c20925316noDl1;
        IRoom iRoom;
        IBaseUser owner4;
        InterfaceC20941316qO interfaceC20941316qOXv;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(_inviteResult, "_inviteResult");
        ILinkInviteResult inviteResult = (ILinkInviteResult) _inviteResult.castTo(ILinkInviteResult.class);
        C20943716qm c20943716qm = this.d;
        c20943716qm.getClass();
        Intrinsics.checkNotNullParameter(inviteResult, "inviteResult");
        if (!params.LIZ()) {
            c20943716qm.sn().LIZIZ = inviteResult.getChannelId();
        }
        c20943716qm.sn().LJIIJ = params.LJII;
        c20943716qm.sn().LJIIJJI = inviteResult.getSupportMultiInvite();
        c20943716qm.c.LIZIZ = inviteResult.getSupportMultiInvite();
        if (C20900316jm.LIZLLL(c20943716qm).Q1() == 1 && C20891516iM.LIZIZ(params.LJIIIIZZ)) {
            c20943716qm.sn().LJIILIIL++;
            c20943716qm.c.LIZIZ(params);
        }
        C20924616nh c20924616nhLJJIIJZLJL = C20900316jm.LJJIIJZLJL(this);
        c20924616nhLJJIIJZLJL.getClass();
        c20924616nhLJJIIJZLJL.d = 0L;
        c20924616nhLJJIIJZLJL.e = 0L;
        c20924616nhLJJIIJZLJL.f = 0L;
        c20924616nhLJJIIJZLJL.g = 0L;
        c20924616nhLJJIIJZLJL.l = 0L;
        c20924616nhLJJIIJZLJL.f4321m = 0L;
        c20924616nhLJJIIJZLJL.n = 0;
        c20924616nhLJJIIJZLJL.o = false;
        c20924616nhLJJIIJZLJL.p = false;
        c20924616nhLJJIIJZLJL.j = false;
        c20924616nhLJJIIJZLJL.d = System.currentTimeMillis();
        c20924616nhLJJIIJZLJL.o = inviteResult.getSupportMultiInvite();
        C20900316jm.LJJLIL(this).LJ("linkmic/invite/", C20941216qN.LIZIZ(params), C20867316eS.LIZ(j));
        C20900316jm.LJJJJI(this).LJIL(params.LIZ, params.LJII, inviteResult, params.LIZLLL, System.currentTimeMillis() - j, params, C20900316jm.LIZLLL(this).getChannelId());
        if (C20900316jm.LIZLLL(this).getChannelId() > 0 && (iRoom = params.LJII) != null && (owner4 = iRoom.getOwner()) != null && (interfaceC20941316qOXv = Xv()) != null) {
            interfaceC20941316qOXv.LJIIJ(new C20870816f1(owner4, params.LJIJ));
        }
        InterfaceC20948216rV interfaceC20948216rVTA0 = TA0();
        if (interfaceC20948216rVTA0 != null) {
            interfaceC20948216rVTA0.LIZ();
            YU0(null);
        }
        AnchorRtcConnectManager anchorRtcConnectManagerKp0 = kp0();
        if (anchorRtcConnectManagerKp0 != null) {
            anchorRtcConnectManagerKp0.LJIIIZ(params, inviteResult);
        }
        UnexpectedFrameMonitor unexpectedFrameMonitorT00 = T00();
        if (unexpectedFrameMonitorT00 != null) {
            unexpectedFrameMonitorT00.LJIILJJIL(params, inviteResult);
        }
        C20876516fw c20876516fwAR = aR();
        if (c20876516fwAR != null && (c20925316noDl1 = c20876516fwAR.dl1()) != null) {
            c20925316noDl1.LIZ(params);
        }
        String str = params.LJFF;
        if (str == null) {
            str = "";
        }
        this.h.remove(str);
        ILinkerMessage iLinkerMessage = (ILinkerMessage) ((LinkedHashMap) this.g).get(str);
        if (iLinkerMessage != null) {
            Ej().LJI(iLinkerMessage);
        }
        if (abstractC20957716t2 != null && (abstractC20956016sl = abstractC20957716t2.LIZ) != null && abstractC20956016sl.LIZLLL == 0 && abstractC20957716t2.LIZIZ.LIZLLL == 1) {
            C20943716qm c20943716qm2 = this.d;
            c20943716qm2.getClass();
            C20943216qh c20943216qhSn = c20943716qm2.sn();
            c20943216qhSn.LJIJJ = true;
            c20943216qhSn.LJIJJLI = c20943716qm2.dx();
            c20943216qhSn.LJJI = inviteResult.getInviteeWithAudience();
            c20943216qhSn.LJJIFFI = AnonymousClass1768.LJII();
            String strLJIIJ = AnonymousClass1768.LJIIJ();
            Intrinsics.checkNotNullParameter(strLJIIJ, "<set-?>");
            c20943216qhSn.LJJII = strLJIIJ;
            List<String> list2 = inviteResult.get_cannotPkAnchorIds();
            if (list2 != null) {
                list = CollectionsKt___CollectionsKt.toList(list2);
            } else {
                list = null;
            }
            c20943216qhSn.LJJIII = list;
            c20943216qhSn.LJJIIJ = inviteResult.getSwitchPlayMode();
            c20943216qhSn.LJJIIJZLJL = inviteResult.getVoteSetting();
            IRoom iRoom2 = params.LJII;
            if (iRoom2 == null || (owner3 = iRoom2.getOwner()) == null || (idString = owner3.getIdString()) == null) {
                IRoom iRoom3 = params.LJII;
                if (iRoom3 != null && (owner = iRoom3.getOwner()) != null) {
                    idString = owner.getIdString();
                } else {
                    idString = null;
                }
            }
            c20943216qhSn.LJIILLIIL = idString;
            IRoom iRoom4 = params.LJII;
            if (iRoom4 != null) {
                owner2 = iRoom4.getOwner();
            } else {
                owner2 = null;
            }
            c20943216qhSn.LJIILJJIL = owner2;
            IRoom iRoom5 = params.LJII;
            if (iRoom5 != null) {
                iRoom5.getId();
            }
            if (c20943216qhSn.LIZJ == 12) {
                c20943216qhSn.LJJIIZ = C20900316jm.LJIIL(c20943716qm2).LJII;
            }
            c20943216qhSn.LIZ = C20940516qG.LIZ(inviteResult, c20943716qm2.getMRoom().getId());
            StringBuilder sb = StringBuilderCache.get();
            sb.append("handle invite success set guestUserLinkerID: ");
            sb.append(c20943216qhSn.LIZ);
            C21223317um.LIZJ(4, "rev_double_guest_linker_id", StringBuilderCache.release(sb), null);
            C20924616nh c20924616nhLJJIIJZLJL2 = C20900316jm.LJJIIJZLJL(c20943716qm2);
            IPreRtcInfo preRtcInfo = inviteResult.getPreRtcInfo();
            if (preRtcInfo != null) {
                rtcJoinChannel = preRtcInfo.getRtcJoinChannel();
            } else {
                rtcJoinChannel = false;
            }
            c20924616nhLJJIIJZLJL2.h = rtcJoinChannel;
            C20924616nh c20924616nhLJJIIJZLJL3 = C20900316jm.LJJIIJZLJL(c20943716qm2);
            IPreRtcInfo preRtcInfo2 = inviteResult.getPreRtcInfo();
            if (preRtcInfo2 != null) {
                rtcJoinChannel2 = preRtcInfo2.getRtcJoinChannel();
            } else {
                rtcJoinChannel2 = false;
            }
            c20924616nhLJJIIJZLJL3.i = rtcJoinChannel2;
            if (C20891516iM.LIZIZ(params.LJIIIIZZ) && (interfaceC20946916rILJJJJZ = C20900316jm.LJJJJZ(c20943716qm2)) != null && !interfaceC20946916rILJJJJZ.isInviting() && (linkInternalDataSet = c20943716qm2.getLinkInternalDataSet()) != null && (nextLiveDataES = linkInternalDataSet.ES()) != null) {
                nextLiveDataES.setValue(1);
            }
        }
    }
}
