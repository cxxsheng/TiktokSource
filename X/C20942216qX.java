package X;

import Y.AObjectS332S0100000_43;
import Y.AObjectS521S0100000_43;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.revlink.impl.model.BizType;
import com.bytedance.android.live.revlink.impl.multianchor.connect.AnchorRtcConnectManager;
import com.bytedance.android.live.revlink.impl.multianchor.connect.UnexpectedFrameMonitor;
import com.bytedance.android.live.revlink.link.streaminteract.RevLinkStreamInteractScope;
import com.bytedance.android.livesdk.link.model.ILinkMicInfo;
import com.bytedance.android.livesdk.link.model.ILinkerMessage;
import com.bytedance.android.livesdk.link.model.ILinkerReplyContent;
import com.bytedance.android.livesdk.link.model.IMultiChannelInfo;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.16qX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20942216qX implements InterfaceC20946516rE<C20945516r4>, InterfaceC20946416rD, InterfaceC20873516fS {
    public final /* synthetic */ InterfaceC20946416rD a;
    public final InterfaceC20901816k1 b;

    @Override // X.InterfaceC20946416rD
    public final C20943716qm BI() {
        return this.a.BI();
    }

    @Override // X.InterfaceC20944316qs
    public final InterfaceC20897816jN DN0() {
        return this.a.DN0();
    }

    @Override // X.InterfaceC20944316qs
    public final InterfaceC20961816th Ej() {
        return this.a.Ej();
    }

    @Override // X.InterfaceC20944316qs
    public final void Fg(int i, Function0<Unit> function0, boolean z, String reqSrc, boolean z2) {
        Intrinsics.checkNotNullParameter(reqSrc, "reqSrc");
        this.a.Fg(i, function0, z, reqSrc, z2);
    }

    @Override // X.InterfaceC20944316qs
    public final void Fo0(C20906116ki c20906116ki) {
        this.a.Fo0(c20906116ki);
    }

    @Override // X.InterfaceC20944316qs
    public final Function0<RevLinkStreamInteractScope> Hk1() {
        return this.a.Hk1();
    }

    @Override // X.InterfaceC20944316qs
    public final InterfaceC20941316qO LJJLJLI() {
        return this.a.LJJLJLI();
    }

    @Override // X.InterfaceC20944316qs
    public final C20906116ki LJLLLL() {
        return this.a.LJLLLL();
    }

    @Override // X.InterfaceC20944316qs
    public final InterfaceC20888916hw LLJJIJIL() {
        return this.a.LLJJIJIL();
    }

    @Override // X.InterfaceC20944316qs
    public final C20941616qR Lp0() {
        return this.a.Lp0();
    }

    @Override // X.InterfaceC20944316qs
    public final C20937516pm PY() {
        return this.a.PY();
    }

    @Override // X.InterfaceC20944316qs
    public final UnexpectedFrameMonitor T00() {
        return this.a.T00();
    }

    @Override // X.InterfaceC20944316qs
    public final InterfaceC20948216rV TA0() {
        return this.a.TA0();
    }

    @Override // X.InterfaceC20944316qs
    public final InterfaceC20941316qO Xv() {
        return this.a.Xv();
    }

    @Override // X.InterfaceC20944316qs
    public final void YU0(InterfaceC20948216rV interfaceC20948216rV) {
        this.a.YU0(interfaceC20948216rV);
    }

    @Override // X.InterfaceC20944316qs
    public final C20876516fw aR() {
        return this.a.aR();
    }

    @Override // X.InterfaceC20944316qs
    public final boolean dx() {
        return this.a.dx();
    }

    @Override // X.InterfaceC20944316qs
    public final InterfaceC20896516jA getLinkInternalDataSet() {
        return this.a.getLinkInternalDataSet();
    }

    @Override // X.InterfaceC20944316qs
    public final IRoom getMRoom() {
        return this.a.getMRoom();
    }

    @Override // X.InterfaceC20944316qs
    public final InterfaceC20920216mz h71() {
        return this.a.h71();
    }

    @Override // X.InterfaceC20946416rD
    public final C20944016qp hh0() {
        return this.a.hh0();
    }

    @Override // X.InterfaceC20944316qs
    public final C20942616qb j81() {
        return this.a.j81();
    }

    @Override // X.InterfaceC20944316qs
    public final AnchorRtcConnectManager kp0() {
        return this.a.kp0();
    }

    @Override // X.InterfaceC20944316qs
    public final void nu0(C20941616qR c20941616qR) {
        this.a.nu0(c20941616qR);
    }

    @Override // X.InterfaceC20944316qs
    public final C20955016sb r50() {
        return this.a.r50();
    }

    @Override // X.InterfaceC20944316qs
    public final void reset(String src) {
        Intrinsics.checkNotNullParameter(src, "src");
        this.a.reset(src);
    }

    @Override // X.InterfaceC20944316qs
    public final C20943216qh sn() {
        return this.a.sn();
    }

    @Override // X.InterfaceC20944316qs
    /* renamed from: zf */
    public final MutableLiveData<AbstractC20947716rQ> mo23zf() {
        return this.a.mo23zf();
    }

    @Override // X.InterfaceC20873516fS
    public final InterfaceC20901816k1 getLinkInstanceService() {
        return this.b;
    }

    public C20942216qX(InterfaceC20946416rD strategyContext, InterfaceC20901816k1 linkInstanceService) {
        Intrinsics.checkNotNullParameter(strategyContext, "strategyContext");
        Intrinsics.checkNotNullParameter(linkInstanceService, "linkInstanceService");
        this.a = strategyContext;
        this.b = linkInstanceService;
    }

    @Override // X.InterfaceC20946516rE
    public final void LIZ(Object obj, AObjectS521S0100000_43 reject, AObjectS332S0100000_43 resolve) throws JSONException {
        List<IBaseUser> listEmptyList;
        String toUid;
        IBaseUser next;
        List<IBaseUser> listEmptyList2;
        IBaseUser next2;
        C20925316no c20925316noDl1;
        boolean bizJoinChannel;
        int iOrdinal;
        String strLIZ;
        String rtcInfo;
        ILinkerReplyContent reply;
        ILinkMicInfo toLinkmicInfo;
        String string;
        long replyStatus;
        ILinkMicInfo fromLinkmicInfo;
        String interactIdStr;
        ILinkerReplyContent reply2;
        ILinkMicInfo toLinkmicInfo2;
        ILinkMicInfo fromLinkmicInfo2;
        ILinkMicInfo fromLinkmicInfo3;
        IMultiChannelInfo multiChannelInfo;
        Map<Long, String> channelMap;
        String toUid2;
        String toUid3;
        ILinkerReplyContent reply3;
        String toast;
        C20945516r4 event = (C20945516r4) obj;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(resolve, "resolve");
        Intrinsics.checkNotNullParameter(reject, "reject");
        ILinkerMessage iLinkerMessage = event.LIZ;
        int iLIZJ = (int) C20872616fJ.LIZJ(iLinkerMessage);
        AnchorRtcConnectManager anchorRtcConnectManagerKp0 = kp0();
        if (anchorRtcConnectManagerKp0 != null) {
            anchorRtcConnectManagerKp0.LJIILIIL(iLinkerMessage);
        }
        UnexpectedFrameMonitor unexpectedFrameMonitorT00 = T00();
        if (unexpectedFrameMonitorT00 != null) {
            unexpectedFrameMonitorT00.LJIILL(iLinkerMessage);
        }
        if (sn().LIZJ != 7 && !C20964416u7.LIZLLL(sn().LIZJ) && (reply3 = iLinkerMessage.getReply()) != null && (toast = reply3.getToast()) != null && toast.length() > 0) {
            C21198317qk.LIZIZ(toast, 0);
        }
        InterfaceC20941316qO interfaceC20941316qOXv = Xv();
        if (interfaceC20941316qOXv == null || (listEmptyList = interfaceC20941316qOXv.LLILII()) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        Iterator<IBaseUser> it = listEmptyList.iterator();
        while (true) {
            toUid = null;
            if (it.hasNext()) {
                next = it.next();
                String strLIZ2 = C1639270seQ.LIZ(next);
                ILinkerReplyContent reply4 = iLinkerMessage.getReply();
                if (reply4 != null) {
                    toUid3 = reply4.getToUid();
                } else {
                    toUid3 = null;
                }
                if (Intrinsics.areEqual(strLIZ2, toUid3)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (interfaceC20941316qOXv == null || (listEmptyList2 = interfaceC20941316qOXv.LJFF()) == null) {
            listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
        }
        Iterator<IBaseUser> it2 = listEmptyList2.iterator();
        while (true) {
            if (it2.hasNext()) {
                next2 = it2.next();
                String strLIZ3 = C1639270seQ.LIZ(next2);
                ILinkerReplyContent reply5 = iLinkerMessage.getReply();
                if (reply5 != null) {
                    toUid2 = reply5.getToUid();
                } else {
                    toUid2 = null;
                }
                if (Intrinsics.areEqual(strLIZ3, toUid2)) {
                    break;
                }
            } else {
                next2 = null;
                break;
            }
        }
        if (iLIZJ != 5) {
            if (iLIZJ == 8 && next2 != null && interfaceC20941316qOXv != null) {
                interfaceC20941316qOXv.LJIJI(next2);
            }
        } else if (next != null) {
            if (interfaceC20941316qOXv != null) {
                interfaceC20941316qOXv.LJIILLIIL(next);
            }
            C20876516fw c20876516fwLJJJJ = C20900316jm.LJJJJ(this);
            if (c20876516fwLJJJJ != null && (c20925316noDl1 = c20876516fwLJJJJ.dl1()) != null) {
                c20925316noDl1.LIZIZ(C1639270seQ.LIZ(next));
            }
        }
        ILinkerReplyContent reply6 = iLinkerMessage.getReply();
        if (reply6 != null) {
            bizJoinChannel = reply6.getBizJoinChannel();
        } else {
            bizJoinChannel = false;
        }
        C20900316jm.LJJIIJZLJL(this).j = bizJoinChannel;
        C20900316jm.LJJIIJZLJL(this).LJIILIIL("onReceiveReply", dx(), sn().LJJ, sn().LJJ, bizJoinChannel);
        C20943716qm c20943716qmBI = BI();
        c20943716qmBI.getClass();
        ILinkerReplyContent reply7 = iLinkerMessage.getReply();
        if (reply7 != null) {
            iOrdinal = reply7.getToBizType();
        } else {
            iOrdinal = BizType.None.ordinal();
        }
        c20943716qmBI.sn().LJJJ = iOrdinal;
        ILinkerReplyContent reply8 = iLinkerMessage.getReply();
        if (reply8 != null && (multiChannelInfo = reply8.getMultiChannelInfo()) != null && multiChannelInfo.getUseMultiChannel() && (channelMap = multiChannelInfo.getChannelMap()) != null && (!channelMap.isEmpty())) {
            c20943716qmBI.sn().LJ = multiChannelInfo;
        }
        C20943216qh c20943216qhSn = c20943716qmBI.sn();
        ILinkerReplyContent reply9 = iLinkerMessage.getReply();
        String str = "";
        if (reply9 == null || (fromLinkmicInfo3 = reply9.getFromLinkmicInfo()) == null || (strLIZ = C20964416u7.LIZ(fromLinkmicInfo3)) == null) {
            strLIZ = "";
        }
        c20943216qhSn.getClass();
        c20943216qhSn.LJIIIIZZ = strLIZ;
        C20943216qh c20943216qhSn2 = c20943716qmBI.sn();
        ILinkerReplyContent reply10 = iLinkerMessage.getReply();
        if (reply10 != null && (fromLinkmicInfo2 = reply10.getFromLinkmicInfo()) != null) {
            rtcInfo = fromLinkmicInfo2.getRtcInfo();
        } else {
            rtcInfo = null;
        }
        c20943216qhSn2.LJIIIZ = rtcInfo;
        C20943216qh c20943216qhSn3 = c20943716qmBI.sn();
        ILinkerReplyContent reply11 = iLinkerMessage.getReply();
        if (reply11 == null || (fromLinkmicInfo = reply11.getFromLinkmicInfo()) == null || (interactIdStr = fromLinkmicInfo.getInteractIdStr()) == null || interactIdStr.length() == 0 ? !((reply = iLinkerMessage.getReply()) == null || (toLinkmicInfo = reply.getToLinkmicInfo()) == null || (string = Long.valueOf(toLinkmicInfo.getInteractId()).toString()) == null) : !((reply2 = iLinkerMessage.getReply()) == null || (toLinkmicInfo2 = reply2.getToLinkmicInfo()) == null || (string = toLinkmicInfo2.getInteractIdStr()) == null)) {
            str = string;
        }
        c20943216qhSn3.LIZ = str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handle receiveReply set guestUserLinkerID: ");
        sb.append(c20943716qmBI.sn().LIZ);
        C21223317um.LIZJ(4, "rev_double_guest_linker_id", StringBuilderCache.release(sb), null);
        ILinkerReplyContent reply12 = iLinkerMessage.getReply();
        if (reply12 != null && C20891516iM.LIZIZ(reply12.getBizType())) {
            C20924116nc c20924116ncL2 = getLinkInstanceService().L2();
            ILinkerReplyContent reply13 = iLinkerMessage.getReply();
            if (reply13 != null) {
                toUid = reply13.getToUid();
            }
            ILinkerReplyContent reply14 = iLinkerMessage.getReply();
            if (reply14 != null) {
                replyStatus = reply14.getReplyStatus();
            } else {
                replyStatus = 0;
            }
            c20924116ncL2.LJ(replyStatus, toUid);
        } else {
            C20921316nA c20921316nALJJIL = C20900316jm.LJJIL(this);
            ILinkerReplyContent reply15 = iLinkerMessage.getReply();
            if (reply15 != null) {
                toUid = reply15.getToUid();
            }
            c20921316nALJJIL.LJJIFFI(toUid);
        }
        ILinkerReplyContent reply16 = iLinkerMessage.getReply();
        if (reply16 != null && C20891516iM.LIZIZ(reply16.getBizType())) {
            C20924616nh c20924616nhLJJIIJZLJL = C20900316jm.LJJIIJZLJL(this);
            c20924616nhLJJIIJZLJL.getClass();
            c20924616nhLJJIIJZLJL.g = System.currentTimeMillis();
        }
        resolve.invoke(event);
    }
}
