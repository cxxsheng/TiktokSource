package X;

import Y.AConsumerS130S0100000_43;
import Y.AObjectS134S0000000_43;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.base.exception.ApiException;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.revlink.impl.model.BizType;
import com.bytedance.android.live.revlink.impl.multianchor.connect.AnchorRtcConnectManager;
import com.bytedance.android.live.revlink.impl.multianchor.connect.UnexpectedFrameMonitor;
import com.bytedance.android.live.revlink.impl.pk.utils.AutoMatchSource;
import com.bytedance.android.live.revlink.link.core.service.AnchorUILayoutManager;
import com.bytedance.android.live.revlink.link.streaminteract.RevLinkStreamInteractScope;
import com.bytedance.android.livesdk.link.model.IAnchorApplyData;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUser;
import com.bytedance.android.livesdk.link.model.IAnchorPermitData;
import com.bytedance.android.livesdk.link.model.IBattleAttachedInfo;
import com.bytedance.android.livesdk.link.model.IBattleLinkerInviteMessageExtra;
import com.bytedance.android.livesdk.link.model.IClientAttachedInfo;
import com.bytedance.android.livesdk.link.model.ILinkInviteResult;
import com.bytedance.android.livesdk.link.model.ILinkMicInfo;
import com.bytedance.android.livesdk.link.model.ILinkReplyResult;
import com.bytedance.android.livesdk.link.model.ILinkerCancelContent;
import com.bytedance.android.livesdk.link.model.ILinkerInviteContent;
import com.bytedance.android.livesdk.link.model.ILinkerMessage;
import com.bytedance.android.livesdk.link.model.IMultiChannelInfo;
import com.bytedance.android.livesdk.link.model.bridge.ILinkerInviteContentBridge;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.16qT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20941816qT implements InterfaceC20925216nn, InterfaceC20873516fS, InterfaceC20944316qs {
    public final InterfaceC20901816k1 a;
    public final InterfaceC20944316qs b;

    @Override // X.InterfaceC20944316qs
    public final InterfaceC20897816jN DN0() {
        return this.b.DN0();
    }

    @Override // X.InterfaceC20944316qs
    public final InterfaceC20961816th Ej() {
        return this.b.Ej();
    }

    @Override // X.InterfaceC20944316qs
    public final void Fg(int i, Function0<Unit> function0, boolean z, String reqSrc, boolean z2) {
        Intrinsics.checkNotNullParameter(reqSrc, "reqSrc");
        this.b.Fg(i, function0, z, reqSrc, z2);
    }

    @Override // X.InterfaceC20944316qs
    public final void Fo0(C20906116ki c20906116ki) {
        this.b.Fo0(c20906116ki);
    }

    @Override // X.InterfaceC20944316qs
    public final Function0<RevLinkStreamInteractScope> Hk1() {
        return this.b.Hk1();
    }

    @Override // X.InterfaceC20925216nn
    public final void LJI(C20962016tj params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // X.InterfaceC20944316qs
    public final InterfaceC20941316qO LJJLJLI() {
        return this.b.LJJLJLI();
    }

    @Override // X.InterfaceC20944316qs
    public final C20906116ki LJLLLL() {
        return this.b.LJLLLL();
    }

    @Override // X.InterfaceC20944316qs
    public final InterfaceC20888916hw LLJJIJIL() {
        return this.b.LLJJIJIL();
    }

    @Override // X.InterfaceC20944316qs
    public final C20941616qR Lp0() {
        return this.b.Lp0();
    }

    @Override // X.InterfaceC20944316qs
    public final C20937516pm PY() {
        return this.b.PY();
    }

    @Override // X.InterfaceC20944316qs
    public final UnexpectedFrameMonitor T00() {
        return this.b.T00();
    }

    @Override // X.InterfaceC20944316qs
    public final InterfaceC20948216rV TA0() {
        return this.b.TA0();
    }

    @Override // X.InterfaceC20944316qs
    public final InterfaceC20941316qO Xv() {
        return this.b.Xv();
    }

    @Override // X.InterfaceC20944316qs
    public final void YU0(InterfaceC20948216rV interfaceC20948216rV) {
        this.b.YU0(interfaceC20948216rV);
    }

    @Override // X.InterfaceC20944316qs
    public final C20876516fw aR() {
        return this.b.aR();
    }

    @Override // X.InterfaceC20944316qs
    public final boolean dx() {
        return this.b.dx();
    }

    @Override // X.InterfaceC20944316qs
    public final InterfaceC20896516jA getLinkInternalDataSet() {
        return this.b.getLinkInternalDataSet();
    }

    @Override // X.InterfaceC20944316qs
    public final IRoom getMRoom() {
        return this.b.getMRoom();
    }

    @Override // X.InterfaceC20944316qs
    public final InterfaceC20920216mz h71() {
        return this.b.h71();
    }

    @Override // X.InterfaceC20944316qs
    public final C20942616qb j81() {
        return this.b.j81();
    }

    @Override // X.InterfaceC20944316qs
    public final AnchorRtcConnectManager kp0() {
        return this.b.kp0();
    }

    @Override // X.InterfaceC20944316qs
    public final void nu0(C20941616qR c20941616qR) {
        this.b.nu0(c20941616qR);
    }

    @Override // X.InterfaceC20944316qs
    public final C20955016sb r50() {
        return this.b.r50();
    }

    @Override // X.InterfaceC20944316qs
    public final C20943216qh sn() {
        return this.b.sn();
    }

    @Override // X.InterfaceC20944316qs
    /* renamed from: zf */
    public final MutableLiveData<AbstractC20947716rQ> mo23zf() {
        return this.b.mo23zf();
    }

    @Override // X.InterfaceC20873516fS
    public final InterfaceC20901816k1 getLinkInstanceService() {
        return this.a;
    }

    public final boolean LJIJI() {
        InterfaceC20887716hk interfaceC20887716hkLJJIFFI = C20900316jm.LJJIFFI(this);
        if (interfaceC20887716hkLJJIFFI == null || !interfaceC20887716hkLJJIFFI.LJLJJLL(4)) {
            return false;
        }
        return true;
    }

    public final void LJIJ() {
        Observable observableLJ = C20900316jm.LJIL(this).LJ();
        Scheduler schedulerIo = Schedulers.io();
        Intrinsics.checkNotNullExpressionValue(schedulerIo, "io()");
        Observable observableSubscribeOn = observableLJ.subscribeOn(schedulerIo);
        Scheduler schedulerMainThread = AndroidSchedulers.mainThread();
        Intrinsics.checkNotNullExpressionValue(schedulerMainThread, "mainThread()");
        observableSubscribeOn.observeOn(schedulerMainThread).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS134S0000000_43(222), 806), new AConsumerS130S0100000_43((Object) new AObjectS134S0000000_43(223), 807));
    }

    @Override // X.InterfaceC20925216nn, X.InterfaceC20944316qs
    public final void reset(String src) {
        Intrinsics.checkNotNullParameter(src, "src");
        sn().LIZJ(src);
    }

    @Override // X.InterfaceC20925216nn
    public final void LJ(C20986916xk params) {
        String strLIZ;
        IBaseUser owner;
        Intrinsics.checkNotNullParameter(params, "params");
        sn().LIZJ = params.LJ;
        sn().LIZLLL(params.LIZLLL);
        C20943216qh c20943216qhSn = sn();
        IRoom iRoom = params.LJII;
        if (iRoom != null && (owner = iRoom.getOwner()) != null) {
            strLIZ = C1639270seQ.LIZ(owner);
        } else {
            strLIZ = null;
        }
        c20943216qhSn.LJFF = strLIZ;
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
    }

    @Override // X.InterfaceC20925216nn
    public final void LIZJ(ILinkerMessage _linkerMessage) {
        int inviteType;
        String strLIZ;
        ILinkerInviteContent invite;
        InterfaceC20964616u9 interfaceC20964616u9LJJJJL;
        long jLIZJ;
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
            if (C20900316jm.LJIJJ(this).LIZJ() != 0 && C20900316jm.LJIJJ(this).LIZJ() != iLinkerMessage.getLinkerId()) {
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
            if (((int) iLinkerMessage.getType()) == 4 && (interfaceC20964616u9LJJJJL = C20900316jm.LJJJJL(this)) != null && C20964716uA.LIZ(interfaceC20964616u9LJJJJL)) {
                C20900316jm.LJJJJI(this).LJIILJJIL(iLinkerMessage, "random_matching");
                InterfaceC20961816th interfaceC20961816thEj2 = Ej();
                C20903816kL c20903816kLLJIJJ = C20900316jm.LJIJJ(this);
                if (c20903816kLLJIJJ != null) {
                    jLIZJ = c20903816kLLJIJJ.LIZJ();
                } else {
                    jLIZJ = 0;
                }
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
                interfaceC20961816thEj2.LJII(new C20987816xt(7, str, jLIZJ, str2, id2, 10, interactIdStr), null);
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
    public final void LJIILIIL(ILinkerMessage _linkerMessage) {
        IBattleLinkerInviteMessageExtra iBattleLinkerInviteMessageExtraLIZ;
        int inviteType;
        String str;
        int inviteType2;
        String strLIZ;
        int matchType;
        InterfaceC20964616u9 interfaceC20964616u9LJJJJL;
        ILinkerInviteContent invite;
        C210137174y c210137174yNj;
        boolean z;
        int inviteSource;
        int i;
        String str2;
        String str3;
        String battleAttachedInfoStr;
        String battleAttachedInfoStr2;
        InterfaceC1162704Zy<InterfaceC20934016pD> interfaceC1162704ZyZk1;
        InterfaceC20934016pD value;
        String imprId;
        IClientAttachedInfo iClientAttachedInfoLIZIZ;
        int matchType2;
        int inviteSource2;
        String str4;
        String str5;
        String battleAttachedInfoStr3;
        String battleAttachedInfoStr4;
        Long lValueOf;
        Intrinsics.checkNotNullParameter(_linkerMessage, "_linkerMessage");
        ILinkerMessage linkerMessage = (ILinkerMessage) _linkerMessage.castTo(ILinkerMessage.class);
        C20900316jm.LJJJJI(this).LJJIJIIJI(linkerMessage);
        Intrinsics.checkNotNullParameter(linkerMessage, "linkerMessage");
        if (C20940516qG.LIZIZ(linkerMessage) && linkerMessage.getInvite() != null && C20887516hi.LIZ(linkerMessage) != null && (iBattleLinkerInviteMessageExtraLIZ = C20887516hi.LIZ(linkerMessage)) != null && iBattleLinkerInviteMessageExtraLIZ.getInviteRoom() != null) {
            IBattleLinkerInviteMessageExtra iBattleLinkerInviteMessageExtraLIZ2 = C20887516hi.LIZ(linkerMessage);
            if (iBattleLinkerInviteMessageExtraLIZ2 != null) {
                sn().LIZJ = (int) iBattleLinkerInviteMessageExtraLIZ2.getMatchType();
                sn().LIZLLL((int) iBattleLinkerInviteMessageExtraLIZ2.getInviteType());
                sn().LJIIJ = iBattleLinkerInviteMessageExtraLIZ2.getInviteRoom();
            }
            IBattleLinkerInviteMessageExtra iBattleLinkerInviteMessageExtraLIZ3 = C20887516hi.LIZ(linkerMessage);
            if (iBattleLinkerInviteMessageExtraLIZ3 != null) {
                inviteType = (int) iBattleLinkerInviteMessageExtraLIZ3.getInviteType();
            } else {
                inviteType = 0;
            }
            boolean zLIZ = C20933016p3.LIZ(linkerMessage);
            if (C20964716uA.LIZ(C20900316jm.LJJJJL(this))) {
                C20939416q5 c20939416q5LJJJJJ = C20900316jm.LJJJJJ(this);
                c20939416q5LJJJJJ.getClass();
                IBattleLinkerInviteMessageExtra iBattleLinkerInviteMessageExtraLIZ4 = C20887516hi.LIZ(linkerMessage);
                if (iBattleLinkerInviteMessageExtraLIZ4 != null) {
                    lValueOf = Long.valueOf(iBattleLinkerInviteMessageExtraLIZ4.getMatchType());
                    if (lValueOf == null || !C20964416u7.LJ((int) lValueOf.longValue())) {
                    }
                } else {
                    lValueOf = null;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("multiInvite=");
                sb.append(C20933016p3.LIZ(linkerMessage));
                sb.append(",matchType=");
                sb.append(lValueOf);
                linkedHashMap.put("error_msg", StringBuilderCache.release(sb));
                c20939416q5LJJJJJ.LIZ(linkedHashMap);
                c20939416q5LJJJJJ.LJFF(linkedHashMap);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("receive_invite_when_multi_matching: ");
                sb2.append(linkedHashMap);
                C20878916gK.LJIIIIZZ("ttlive_anchor_link_match", StringBuilderCache.release(sb2));
                c20939416q5LJJJJJ.LJIILIIL("receive_invite_when_multi_matching", linkedHashMap);
            }
            if (zLIZ) {
                IBattleLinkerInviteMessageExtra iBattleLinkerInviteMessageExtraLIZ5 = C20887516hi.LIZ(linkerMessage);
                if (iBattleLinkerInviteMessageExtraLIZ5 != null) {
                    matchType2 = (int) iBattleLinkerInviteMessageExtraLIZ5.getMatchType();
                } else {
                    matchType2 = 0;
                }
                ILinkerInviteContent invite2 = linkerMessage.getInvite();
                if (invite2 != null) {
                    inviteSource2 = invite2.getInviteSource();
                } else {
                    inviteSource2 = 0;
                }
                sn().LIZJ = matchType2;
                sn().LIZLLL(inviteType);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("receive MultiAnchorInvite matchType=");
                sb3.append(matchType2);
                sb3.append(" inviteType=");
                sb3.append(inviteType);
                C21223317um.LIZJ(4, "ttlive_anchor_link", StringBuilderCache.release(sb3), null);
                if (matchType2 != 4 && matchType2 != 6 && !C20964416u7.LIZLLL(matchType2)) {
                    InterfaceC20906416kl interfaceC20906416klLJJJ = C20900316jm.LJJJ(this);
                    if (interfaceC20906416klLJJJ != null) {
                        interfaceC20906416klLJJJ.rg();
                    }
                    C20955016sb c20955016sbR50 = r50();
                    if (c20955016sbR50 != null) {
                        c20955016sbR50.LIZIZ(linkerMessage);
                    }
                    InterfaceC20964616u9 interfaceC20964616u9LJJJJL2 = C20900316jm.LJJJJL(this);
                    if (interfaceC20964616u9LJJJJL2 != null) {
                        interfaceC20964616u9LJJJJL2.ld(0, "receiveInviteMsg");
                        return;
                    }
                    return;
                }
                C20900316jm.LJJJJJ(this).LJIILL(matchType2, linkerMessage);
                InterfaceC20964616u9 interfaceC20964616u9LJJJJL3 = C20900316jm.LJJJJL(this);
                if (interfaceC20964616u9LJJJJL3 != null) {
                    interfaceC20964616u9LJJJJL3.l5(matchType2, (ILinkerMessage) _linkerMessage.castTo(ILinkerMessage.class));
                }
                InterfaceC20961816th interfaceC20961816thEj = Ej();
                int iOrdinal = BizType.AnchorLink.ordinal();
                long linkerId = linkerMessage.getLinkerId();
                long id = getMRoom().getId();
                ILinkerInviteContent invite3 = linkerMessage.getInvite();
                if (invite3 != null) {
                    str4 = invite3.get_fromUid();
                } else {
                    str4 = null;
                }
                ILinkerInviteContent invite4 = linkerMessage.getInvite();
                if (invite4 != null) {
                    str5 = invite4.get_secFromUid();
                } else {
                    str5 = null;
                }
                Boolean bool = Boolean.FALSE;
                ILinkerInviteContent invite5 = linkerMessage.getInvite();
                ILinkerInviteContent invite6 = linkerMessage.getInvite();
                if (invite6 != null) {
                    battleAttachedInfoStr3 = invite6.getBattleAttachedInfoStr();
                } else {
                    battleAttachedInfoStr3 = null;
                }
                C20941516qQ c20941516qQ = new C20941516qQ(matchType2, inviteType, inviteSource2, null, false, true, true, "matchAutoAgree", 0, null, invite5, battleAttachedInfoStr3, 776);
                ILinkerInviteContent invite7 = linkerMessage.getInvite();
                if (invite7 != null) {
                    battleAttachedInfoStr4 = invite7.getBattleAttachedInfoStr();
                } else {
                    battleAttachedInfoStr4 = null;
                }
                interfaceC20961816thEj.LIZJ(new C20987116xm(7, iOrdinal, linkerId, id, 1, str4, str5, bool, 0, c20941516qQ, null, null, battleAttachedInfoStr4, null, 11264), null);
                return;
            }
            InterfaceC20919816mv interfaceC20919816mvLJIIIZ = C20900316jm.LJIIIZ(this);
            if (interfaceC20919816mvLJIIIZ != null) {
                ILinkerInviteContent invite8 = linkerMessage.getInvite();
                if (invite8 == null || (iClientAttachedInfoLIZIZ = C20939816q9.LIZIZ(invite8)) == null || (imprId = iClientAttachedInfoLIZIZ.getImprId()) == null) {
                    imprId = "";
                }
                interfaceC20919816mvLJIIIZ.setRequestId(imprId);
            }
            sn().LIZIZ = linkerMessage.getLinkerId();
            C20943216qh c20943216qhSn = sn();
            ILinkerInviteContent invite9 = linkerMessage.getInvite();
            if (invite9 != null) {
                str = invite9.get_fromUid();
            } else {
                str = null;
            }
            c20943216qhSn.LIZLLL = str;
            C20943216qh c20943216qhSn2 = sn();
            IBattleLinkerInviteMessageExtra iBattleLinkerInviteMessageExtraLIZ6 = C20887516hi.LIZ(linkerMessage);
            if (iBattleLinkerInviteMessageExtraLIZ6 != null) {
                inviteType2 = (int) iBattleLinkerInviteMessageExtraLIZ6.getInviteType();
            } else {
                inviteType2 = 0;
            }
            c20943216qhSn2.LIZLLL(inviteType2);
            C20943216qh c20943216qhSn3 = sn();
            IBaseUser owner = getMRoom().getOwner();
            if (owner != null) {
                strLIZ = C1639270seQ.LIZ(owner);
            } else {
                strLIZ = null;
            }
            c20943216qhSn3.LJFF = strLIZ;
            InterfaceC20946916rI interfaceC20946916rILJJJJZ = C20900316jm.LJJJJZ(this);
            if (interfaceC20946916rILJJJJZ != null) {
                interfaceC20946916rILJJJJZ.LJIIIIZZ(AutoMatchSource.ReceiveMultiInviteWhenMatching);
            }
            C0POI c0poiZ0 = getLinkInstanceService().z0();
            if (c0poiZ0 != null && (interfaceC1162704ZyZk1 = c0poiZ0.Zk1()) != null && (value = interfaceC1162704ZyZk1.getValue()) != null) {
                value.dismissDialog();
            }
            IBattleLinkerInviteMessageExtra iBattleLinkerInviteMessageExtraLIZ7 = C20887516hi.LIZ(linkerMessage);
            if (iBattleLinkerInviteMessageExtraLIZ7 != null) {
                matchType = (int) iBattleLinkerInviteMessageExtraLIZ7.getMatchType();
            } else {
                matchType = 0;
            }
            if (C20964416u7.LIZLLL(matchType)) {
                C0QIV interactAudienceService = ((InterfaceC20938116ps) C658270Pl8.LIZ(InterfaceC20938116ps.class)).getInteractAudienceService();
                if ((interactAudienceService != null && interactAudienceService.LIZ()) || ((c210137174yNj = ((InterfaceC20938116ps) C658270Pl8.LIZ(InterfaceC20938116ps.class)).nj()) != null && c210137174yNj.LJIILLIIL() > 0)) {
                    z = true;
                } else {
                    z = false;
                }
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("receive MultiAnchorInvite matchType=");
                sb4.append(matchType);
                sb4.append(" inviteType=");
                sb4.append(inviteType);
                sb4.append(" isLinkAudience=");
                sb4.append(z);
                C21223317um.LIZJ(4, "ttlive_anchor_link", StringBuilderCache.release(sb4), null);
                if (z) {
                    C21198317qk.LIZIZ(C1419670mwE.LIZIZ(R.string.__res_0x7f11a736, new Object[0]), 0);
                }
                ILinkerInviteContent invite10 = linkerMessage.getInvite();
                if (invite10 != null) {
                    inviteSource = invite10.getInviteSource();
                } else {
                    inviteSource = 0;
                }
                C20900316jm.LJJJJJ(this).LJIILL(matchType, linkerMessage);
                InterfaceC20964616u9 interfaceC20964616u9LJJJJL4 = C20900316jm.LJJJJL(this);
                if (interfaceC20964616u9LJJJJL4 != null) {
                    interfaceC20964616u9LJJJJL4.l5(matchType, (ILinkerMessage) _linkerMessage.castTo(ILinkerMessage.class));
                }
                InterfaceC20961816th interfaceC20961816thEj2 = Ej();
                int iOrdinal2 = BizType.AnchorLink.ordinal();
                long linkerId2 = linkerMessage.getLinkerId();
                long id2 = getMRoom().getId();
                if (z) {
                    i = 9;
                } else {
                    i = 1;
                }
                ILinkerInviteContent invite11 = linkerMessage.getInvite();
                if (invite11 != null) {
                    str2 = invite11.get_fromUid();
                } else {
                    str2 = null;
                }
                ILinkerInviteContent invite12 = linkerMessage.getInvite();
                if (invite12 != null) {
                    str3 = invite12.get_secFromUid();
                } else {
                    str3 = null;
                }
                Boolean bool2 = Boolean.FALSE;
                ILinkerInviteContent invite13 = linkerMessage.getInvite();
                ILinkerInviteContent invite14 = linkerMessage.getInvite();
                if (invite14 != null) {
                    battleAttachedInfoStr = invite14.getBattleAttachedInfoStr();
                } else {
                    battleAttachedInfoStr = null;
                }
                C20941516qQ c20941516qQ2 = new C20941516qQ(matchType, inviteType, inviteSource, null, false, false, true, "matchAutoAgree", 0, null, invite13, battleAttachedInfoStr, 808);
                ILinkerInviteContent invite15 = linkerMessage.getInvite();
                if (invite15 != null) {
                    battleAttachedInfoStr2 = invite15.getBattleAttachedInfoStr();
                } else {
                    battleAttachedInfoStr2 = null;
                }
                interfaceC20961816thEj2.LIZJ(new C20987116xm(7, iOrdinal2, linkerId2, id2, i, str2, str3, bool2, 0, c20941516qQ2, null, null, battleAttachedInfoStr2, null, 3072), null);
            } else {
                C20955016sb c20955016sbR502 = r50();
                if (c20955016sbR502 != null) {
                    c20955016sbR502.LIZIZ(linkerMessage);
                }
            }
            AnchorRtcConnectManager anchorRtcConnectManagerKp0 = kp0();
            if (anchorRtcConnectManagerKp0 != null) {
                anchorRtcConnectManagerKp0.LJIIL(linkerMessage.getInvite());
            }
            UnexpectedFrameMonitor unexpectedFrameMonitorT00 = T00();
            if (unexpectedFrameMonitorT00 != null && (invite = linkerMessage.getInvite()) != null && invite.getInviteSource() != 2 && !C20982016wx.LIZIZ()) {
                unexpectedFrameMonitorT00.LJIJI(invite.getPreRtcInfo());
            }
            InterfaceC20964616u9 interfaceC20964616u9LJJJJL5 = C20900316jm.LJJJJL(this);
            if (interfaceC20964616u9LJJJJL5 != null && C20964716uA.LIZ(interfaceC20964616u9LJJJJL5) && (interfaceC20964616u9LJJJJL = C20900316jm.LJJJJL(this)) != null) {
                interfaceC20964616u9LJJJJL.ld(0, "receiveInviteMsg");
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:204:0x0365  */
    @Override // X.InterfaceC20925216nn
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(com.bytedance.android.livesdk.link.model.ILinkerMessage r20) {
        /*
            Method dump skipped, instructions count: 1077
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20941816qT.LIZ(com.bytedance.android.livesdk.link.model.ILinkerMessage):void");
    }

    public C20941816qT(InterfaceC20901816k1 linkInstanceService, InterfaceC20944316qs layoutOutStrategyContext) {
        Intrinsics.checkNotNullParameter(linkInstanceService, "linkInstanceService");
        Intrinsics.checkNotNullParameter(layoutOutStrategyContext, "layoutOutStrategyContext");
        this.a = linkInstanceService;
        this.b = layoutOutStrategyContext;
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
        Intrinsics.checkNotNullParameter(_linkerMessage, "_linkerMessage");
        ILinkerMessage iLinkerMessage = (ILinkerMessage) _linkerMessage.castTo(ILinkerMessage.class);
        C20900316jm.LJJJJI(this).LJJIJ(iLinkerMessage);
        Intrinsics.checkNotNullParameter(iLinkerMessage, "<this>");
        if (((int) iLinkerMessage.getScene()) != 7) {
            return;
        }
        ILinkerCancelContent cancel = iLinkerMessage.getCancel();
        if (cancel != null && cancel.getInviteSource() == 2) {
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
        InterfaceC20894716is interfaceC20894716isLLLLLJLJLL = getLinkInstanceService().LLLLLJLJLL();
        if (interfaceC20894716isLLLLLJLJLL != null) {
            long jQ2 = interfaceC20894716isLLLLLJLJLL.q2();
            if (jQ2 != 0 && jQ2 != iLinkerMessage.getLinkerId()) {
                return;
            }
        }
        int type = (int) iLinkerMessage.getType();
        if (type != 9) {
            if (type == 14) {
                C21198317qk.LIZ(R.string.__res_0x7f118ecf, 1);
            }
        } else {
            InterfaceC20887716hk interfaceC20887716hkLJJIFFI = C20900316jm.LJJIFFI(this);
            if (interfaceC20887716hkLJJIFFI != null && !C20863616dr.LIZ(interfaceC20887716hkLJJIFFI.LIZJ(), 64)) {
                Fg(i, null, false, "receive_link_message_9", false);
            }
            C21198317qk.LIZ(R.string.__res_0x7f118efb, 1);
        }
    }

    @Override // X.InterfaceC20925216nn
    public final void LJIIIZ(C20962016tj params, long j) throws JSONException {
        List<IBaseUser> listEmptyList;
        List<IBaseUser> listEmptyList2;
        List<IBaseUser> listLLILII;
        C20925316no c20925316noDl1;
        Intrinsics.checkNotNullParameter(params, "params");
        C20900316jm.LJJJJI(this).LJIILL(params.LJFF, params.LIZIZ, params.LIZJ, System.currentTimeMillis() - j);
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
        if (params.LIZIZ == sn().LIZIZ && !C20900316jm.LJJJJIZL(this).LJ() && interfaceC20941316qOXv != null && (listLLILII = interfaceC20941316qOXv.LLILII()) != null && listLLILII.isEmpty() && !params.LIZ()) {
            C20900316jm.LJIIIIZZ(this).LIZ("linkCanceled");
            if (C20900316jm.LJII(this).LJ() && C20900316jm.LJJJJIZL(this).LIZJ()) {
                C21223317um.LIZJ(4, "ttlive_anchor_link", "intercept cancelSuccess reset", null);
            } else {
                interfaceC20941316qOXv.clear(false);
                sn().LIZJ("onCancelInviteSuccess");
            }
        }
        AnchorRtcConnectManager anchorRtcConnectManagerKp0 = kp0();
        if (anchorRtcConnectManagerKp0 != null) {
            anchorRtcConnectManagerKp0.LJIIIIZZ(params);
        }
        if (interfaceC20941316qOXv != null) {
            interfaceC20941316qOXv.LIZJ(4, "cancel_success_callback");
        }
    }

    @Override // X.InterfaceC20925216nn
    public final void LJIIZILJ(C20962016tj params, Throwable th, long j) {
        Intrinsics.checkNotNullParameter(params, "params");
        C20939316q4 c20939316q4LJJJJI = C20900316jm.LJJJJI(this);
        long jCurrentTimeMillis = System.currentTimeMillis() - j;
        c20939316q4LJJJJI.getClass();
        JSONObject jSONObject = new JSONObject();
        c20939316q4LJJJJI.LIZJ(jSONObject);
        c20939316q4LJJJJI.LJJJJI("anchor_cancel_invite_failed", th, jSONObject, Long.valueOf(jCurrentTimeMillis));
        C20900316jm.LJJLIL(this).LIZJ("linkmic/cancel/", C20941216qN.LIZ(params), th, C20867316eS.LIZ(j));
    }

    @Override // X.InterfaceC20925216nn
    public final void LIZLLL(C20986916xk params, Throwable th, long j) {
        Intrinsics.checkNotNullParameter(params, "params");
        C20900316jm.LJJJJI(this).LJIJJLI(params.LIZ, params, th, System.currentTimeMillis() - j);
        C20900316jm.LJJLIL(this).LIZJ("linkmic/invite/", C20941216qN.LIZIZ(params), th, C20867316eS.LIZ(j));
        if ((th instanceof ApiServerException) && th != null) {
            int errorCode = ((ApiException) th).getErrorCode();
            if (errorCode != 31012) {
                switch (errorCode) {
                    case 4004129:
                    case 4004130:
                        C20940516qG.LIZJ(errorCode, BizType.AnchorLink.ordinal());
                        break;
                }
                return;
            }
            LJIJ();
        }
    }

    @Override // X.InterfaceC20925216nn
    public final void LJII(C20987116xm params, Throwable th, long j) {
        Intrinsics.checkNotNullParameter(params, "params");
        C20900316jm.LJJJJI(this).LJJIL(params.LIZ, params.LJIIIZ, System.currentTimeMillis() - j, th);
        C20900316jm.LJJLIL(this).LIZJ("linkmic/reply/", C20941216qN.LIZJ(params), th, C20867316eS.LIZ(j));
        if (!params.LJIIIZ.LJFF && !LJIJI() && !C20900316jm.LJJJJIZL(this).LJ()) {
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

    @Override // X.InterfaceC20925216nn
    public final void LJIILLIIL(C20987116xm params, ILinkReplyResult _replyResult, long j) throws JSONException {
        C20955016sb c20955016sbR50;
        InterfaceC20941316qO interfaceC20941316qOXv;
        int iIntValue;
        AnchorUILayoutManager anchorUILayoutManagerLIZ;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(_replyResult, "_replyResult");
        ILinkReplyResult iLinkReplyResult = (ILinkReplyResult) _replyResult.castTo(ILinkReplyResult.class);
        C20900316jm.LJJJJI(this).LJJIZ(params.LJ, params.LJIIIZ, iLinkReplyResult, System.currentTimeMillis() - j);
        C20900316jm.LJJLIL(this).LJ("linkmic/reply/", C20941216qN.LIZJ(params), C20867316eS.LIZ(j));
        AnchorRtcConnectManager anchorRtcConnectManagerKp0 = kp0();
        if (anchorRtcConnectManagerKp0 != null) {
            anchorRtcConnectManagerKp0.LJIILJJIL(params, iLinkReplyResult);
        }
        UnexpectedFrameMonitor unexpectedFrameMonitorT00 = T00();
        if (unexpectedFrameMonitorT00 != null) {
            unexpectedFrameMonitorT00.LJIILLIIL(params, iLinkReplyResult);
        }
        int i = params.LJ;
        if (i == 4) {
            return;
        }
        C20941516qQ c20941516qQ = params.LJIIIZ;
        C20944116qq c20944116qqLIZJ = null;
        if (c20941516qQ.LJFF) {
            if (i == 1) {
                sn().LIZIZ(iLinkReplyResult, params.LJIIIZ);
                nu0(sn().LJ());
                RevLinkStreamInteractScope revLinkStreamInteractScopeInvoke = Hk1().invoke();
                if (revLinkStreamInteractScopeInvoke != null && (anchorUILayoutManagerLIZ = C20981016wn.LIZ(revLinkStreamInteractScopeInvoke)) != null) {
                    anchorUILayoutManagerLIZ.LIZ(new C0AKV(iLinkReplyResult.getLayoutInfo().getLayoutDetails()), "multi_reply_success");
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("replyMultiAnchor success ");
            sb.append(i);
            sb.append(' ');
            sb.append(c20941516qQ);
            C21223317um.LIZJ(4, "ttlive_anchor_link", StringBuilderCache.release(sb), null);
            return;
        }
        if (i == 1) {
            if (c20941516qQ.LJ) {
                C20920816n5 c20920816n5LJJLIIIJILLIZJL = C20900316jm.LJJLIIIJILLIZJL(this);
                Integer num = params.LJIIIIZZ;
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = 0;
                }
                c20920816n5LJJLIIIJILLIZJL.getClass();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                if (iIntValue != 1) {
                    if (iIntValue == 2) {
                        linkedHashMap.put("battle_mode", "team_pk");
                    }
                } else {
                    linkedHashMap.put("battle_mode", "individual_pk");
                }
                C1148580fsz c1148580fsz = new C1148580fsz();
                new C1148680ft9(c1148580fsz.LIZ).LIZIZ(linkedHashMap);
                C20936016pX c20936016pX = new C20936016pX();
                c20936016pX.LIZIZ(LogCommon.PAGE_SOURCE_LOG);
                c20936016pX.LIZIZ(LogCommon.ROOM);
                C20903816kL c20903816kLLJ = c20920816n5LJJLIIIJILLIZJL.LJ();
                if (c20903816kLLJ != null) {
                    c20903816kLLJ.LJIIL(c20936016pX);
                }
                ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
                RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
                ScopeManager.LIZ.getClass();
                Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
                if (objLJFF != null) {
                    ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_npk_invite_success", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
                    C21198317qk.LIZ(R.string.__res_0x7f11a741, 0);
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
                }
            }
            sn().LIZIZ(iLinkReplyResult, c20941516qQ);
            List<IAnchorLinkUser> linkUsers = iLinkReplyResult.getLinkUsers();
            if (linkUsers != null && (!linkUsers.isEmpty()) && C21000816zz.LIZ.LJI() && !C20900316jm.LJJJJIZL(this).LIZJ() && (interfaceC20941316qOXv = Xv()) != null) {
                interfaceC20941316qOXv.LJIJJ(Long.valueOf(C267520ATr.LIZIZ(iLinkReplyResult)), "replySuccess", CollectionsKt___CollectionsKt.toList(linkUsers));
            }
            C20942616qb c20942616qbJ81 = j81();
            if (c20942616qbJ81 != null) {
                j81().getClass();
                String strLJI = C20942616qb.LJI(j, iLinkReplyResult);
                if (strLJI == null) {
                    strLJI = "";
                }
                C20942416qZ c20942416qZLJFF = c20942616qbJ81.LJFF();
                if (c20942416qZLJFF != null) {
                    c20944116qqLIZJ = c20942416qZLJFF.LIZJ(strLJI);
                }
            }
            Fo0(C20900316jm.LJ(this).LIZLLL(params, iLinkReplyResult, params.LJIIIZ, c20944116qqLIZJ, PY()));
            nu0(sn().LJ());
            InterfaceC20887716hk interfaceC20887716hkLJJIFFI = C20900316jm.LJJIFFI(this);
            if (interfaceC20887716hkLJJIFFI != null) {
                C20941616qR c20941616qRLp0 = Lp0();
                C20906116ki c20906116kiLJLLLL = LJLLLL();
                C20939916qA c20939916qALJIILIIL = C20900316jm.LJIILIIL(this);
                String str = params.LJIIJ;
                c20939916qALJIILIIL.getClass();
                interfaceC20887716hkLJJIFFI.Od(64, C20894016il.LIZ(c20941616qRLp0, c20906116kiLJLLLL, C20939916qA.LIZJ(str), C20948816rb.LJ(IBattleAttachedInfo.Companion, params.LJIIL), iLinkReplyResult.getEventTrackingInfo()));
            }
        } else {
            C20900316jm.LJIIIIZZ(this).LIZ("linkRejected");
            if (C20900316jm.LJII(this).LJ() && C20900316jm.LJJJJIZL(this).LIZJ()) {
                C21223317um.LIZJ(4, "ttlive_anchor_link", "intercept reply rejected reset", null);
            } else {
                InterfaceC20941316qO interfaceC20941316qOXv2 = Xv();
                if (interfaceC20941316qOXv2 != null) {
                    interfaceC20941316qOXv2.clear(false);
                }
            }
        }
        if (params.LJ != 4 && (c20955016sbR50 = r50()) != null) {
            c20955016sbR50.LIZ();
        }
    }

    @Override // X.InterfaceC20925216nn
    public final void LJIILL(C20986916xk params, long j, ILinkInviteResult _inviteResult, AbstractC20957716t2 abstractC20957716t2) throws JSONException {
        C20925316no c20925316noDl1;
        IRoom iRoom;
        IBaseUser owner;
        InterfaceC20941316qO interfaceC20941316qOXv;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(_inviteResult, "_inviteResult");
        ILinkInviteResult iLinkInviteResult = (ILinkInviteResult) _inviteResult.castTo(ILinkInviteResult.class);
        C20900316jm.LJJLIL(this).LJ("linkmic/invite/", C20941216qN.LIZIZ(params), C20867316eS.LIZ(j));
        if (!params.LIZ()) {
            sn().LIZIZ = iLinkInviteResult.getChannelId();
        }
        C20900316jm.LJJJJI(this).LJIL(params.LIZ, params.LJII, iLinkInviteResult, params.LIZLLL, System.currentTimeMillis() - j, params, C20900316jm.LJIJJ(this).LIZJ());
        if (C20900316jm.LJIJJ(this).LIZJ() > 0 && (iRoom = params.LJII) != null && (owner = iRoom.getOwner()) != null && (interfaceC20941316qOXv = Xv()) != null) {
            interfaceC20941316qOXv.LJIIJ(new C20870816f1(owner, params.LJIJ));
        }
        sn().LJIIJ = params.LJII;
        AnchorRtcConnectManager anchorRtcConnectManagerKp0 = kp0();
        if (anchorRtcConnectManagerKp0 != null) {
            anchorRtcConnectManagerKp0.LJIIIZ(params, iLinkInviteResult);
        }
        UnexpectedFrameMonitor unexpectedFrameMonitorT00 = T00();
        if (unexpectedFrameMonitorT00 != null) {
            unexpectedFrameMonitorT00.LJIILJJIL(params, iLinkInviteResult);
        }
        C20876516fw c20876516fwAR = aR();
        if (c20876516fwAR != null && (c20925316noDl1 = c20876516fwAR.dl1()) != null) {
            c20925316noDl1.LIZ(params);
        }
    }
}
