package X;

import Y.AObjectS159S0300000_43;
import com.bytedance.android.live.core.monitor.LiveTracingMonitorKt;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUser;
import com.bytedance.android.livesdk.link.model.IAnchorPermitData;
import com.bytedance.android.livesdk.link.model.ILinkInviteResult;
import com.bytedance.android.livesdk.link.model.ILinkMicInfo;
import com.bytedance.android.livesdk.link.model.ILinkReplyResult;
import com.bytedance.android.livesdk.link.model.ILinkerInviteContent;
import com.bytedance.android.livesdk.link.model.ILinkerMessage;
import com.bytedance.android.livesdk.link.model.bridge.ILinkerInviteContentBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.16qb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20942616qb implements InterfaceC20945616r5 {
    public final InterfaceC20901816k1 LIZ;

    @Override // X.InterfaceC20945616r5
    public final void LIZIZ(C20986916xk params, ILinkInviteResult result, JSONObject extra) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(extra, "extra");
    }

    @Override // X.InterfaceC20945616r5
    public final void LIZJ(JSONObject extra, LiveTracingMonitorKt.EventModule eventModule) {
        Intrinsics.checkNotNullParameter(extra, "extra");
        Intrinsics.checkNotNullParameter(eventModule, "eventModule");
    }

    public final C20942416qZ LJFF() {
        C20876516fw c20876516fwD1;
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZ;
        if (interfaceC20901816k1 == null || (c20876516fwD1 = interfaceC20901816k1.d1()) == null) {
            return null;
        }
        return c20876516fwD1.f4302m;
    }

    public C20942616qb(InterfaceC20901816k1 interfaceC20901816k1) {
        this.LIZ = interfaceC20901816k1;
    }

    /* JADX WARN: Removed duplicated region for block: B:83:0x0179  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C20944116qq LJII(com.bytedance.android.livesdk.link.model.ILinkerMessage r22) {
        /*
            Method dump skipped, instructions count: 482
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20942616qb.LJII(com.bytedance.android.livesdk.link.model.ILinkerMessage):X.16qq");
    }

    public static String LJI(long j, ILinkReplyResult replyResult) {
        Intrinsics.checkNotNullParameter(replyResult, "replyResult");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(j);
        sb.append('#');
        sb.append(replyResult.getLinkMicId());
        return StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC20945616r5
    public final void LIZLLL(ILinkerMessageBridge _message, JSONObject extra) {
        C20944116qq c20944116qqLIZJ;
        Intrinsics.checkNotNullParameter(_message, "_message");
        Intrinsics.checkNotNullParameter(extra, "extra");
        ILinkerMessageBridge iLinkerMessageBridge = (ILinkerMessageBridge) _message.castTo(ILinkerMessage.class);
        if (((int) C20872616fJ.LIZJ(iLinkerMessageBridge)) != 5) {
            Intrinsics.checkNotNullParameter(iLinkerMessageBridge, "<this>");
            if (((int) iLinkerMessageBridge.getType()) != 8) {
                return;
            }
        }
        C20942416qZ c20942416qZLJFF = LJFF();
        if (c20942416qZLJFF != null && (c20944116qqLIZJ = c20942416qZLJFF.LIZJ(String.valueOf(iLinkerMessageBridge.getMessageId()))) != null) {
            C20881316gi.LIZLLL(extra, "connection_id", c20944116qqLIZJ.LIZLLL);
            C20881316gi.LIZIZ(extra, "from_status", !c20944116qqLIZJ.LJ ? 1 : 0);
            C20881316gi.LIZIZ(extra, "opposite_status", !c20944116qqLIZJ.LJFF ? 1 : 0);
            C20881316gi.LIZIZ(extra, "is_pk_to_multi", c20944116qqLIZJ.LJII ? 1 : 0);
            C20881316gi.LIZIZ(extra, "connect_build_role", c20944116qqLIZJ.LIZIZ.LIZIZ);
            C20881316gi.LIZIZ(extra, "is_first_frame_optimize", C20940616qH.LIZ(this.LIZ) ? 1 : 0);
        }
    }

    @Override // X.InterfaceC20945616r5
    public final void LIZ(C20987116xm params, ILinkReplyResult replyResult, long j, JSONObject extra) {
        C20942416qZ c20942416qZLJFF;
        ILinkerInviteContent iLinkerInviteContent;
        boolean z;
        boolean z2;
        List<? extends IAnchorLinkUser> list;
        String interactIdStr;
        C20991416yT c20991416yTLJJIFFI;
        List<C20991716yW> listLJIIIZ;
        C20902216k5 c20902216k5A2;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(replyResult, "replyResult");
        Intrinsics.checkNotNullParameter(extra, "extra");
        C20881316gi.LIZIZ(extra, "is_first_frame_optimize", C20940616qH.LIZ(this.LIZ) ? 1 : 0);
        if (params.LJ == 1 && (c20942416qZLJFF = LJFF()) != null) {
            int i = params.LIZ;
            ILinkReplyResult replyResult2 = (ILinkReplyResult) replyResult.castTo(ILinkReplyResult.class);
            ILinkerInviteContentBridge iLinkerInviteContentBridge = params.LJIIIZ.LJIIJ;
            if (iLinkerInviteContentBridge != null) {
                iLinkerInviteContent = (ILinkerInviteContent) iLinkerInviteContentBridge.castTo(ILinkerInviteContent.class);
            } else {
                iLinkerInviteContent = null;
            }
            String bindID = LJI(j, (ILinkReplyResult) replyResult.castTo(ILinkReplyResult.class));
            Intrinsics.checkNotNullParameter(replyResult2, "replyResult");
            Intrinsics.checkNotNullParameter(bindID, "bindID");
            if (C20892416iV.LIZ.LIZ() && i == 7 && iLinkerInviteContent != null) {
                AbstractC20945716r6 abstractC20945716r6 = new AbstractC20945716r6() { // from class: X.16rO
                };
                if (iLinkerInviteContent.getInviteSource() == 2) {
                    abstractC20945716r6 = C20946716rG.LIZJ;
                }
                InterfaceC20901816k1 interfaceC20901816k1 = c20942416qZLJFF.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(c20942416qZLJFF.LJ());
                sb.append('_');
                sb.append(j);
                sb.append('_');
                sb.append(c20942416qZLJFF.LIZLLL());
                String strRelease = StringBuilderCache.release(sb);
                InterfaceC20901816k1 interfaceC20901816k12 = c20942416qZLJFF.LIZ;
                if (interfaceC20901816k12 != null && (c20902216k5A2 = interfaceC20901816k12.A2()) != null && c20902216k5A2.LIZJ()) {
                    z = true;
                } else {
                    z = false;
                }
                boolean z3 = !z;
                if (iLinkerInviteContent.getInviteSource() == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                C20944116qq c20944116qq = new C20944116qq(interfaceC20901816k1, abstractC20945716r6, j, strRelease, z3, z2, bindID);
                if (C20940616qH.LIZ(c20942416qZLJFF.LIZ)) {
                    List<IAnchorLinkUser> linkUsers = replyResult2.getLinkUsers();
                    if (linkUsers != null) {
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : linkUsers) {
                            if (((IAnchorLinkUser) obj).getStatus() == 2) {
                                arrayList.add(obj);
                            }
                        }
                        c20944116qq.LIZIZ(CollectionsKt___CollectionsKt.toList(arrayList));
                    }
                } else {
                    List<IAnchorLinkUser> listLIZIZ = C0AXF.LIZIZ(iLinkerInviteContent);
                    if (listLIZIZ != null) {
                        list = CollectionsKt___CollectionsKt.toList(listLIZIZ);
                    } else {
                        list = null;
                    }
                    c20944116qq.LIZIZ(list);
                    ILinkMicInfo fromLinkMicInfo = iLinkerInviteContent.getFromLinkMicInfo();
                    if (fromLinkMicInfo != null && (interactIdStr = fromLinkMicInfo.getInteractIdStr()) != null) {
                        c20944116qq.LIZ(interactIdStr);
                    }
                }
                if (!c20944116qq.LJIIIZ.isEmpty()) {
                    ((ArrayList) c20942416qZLJFF.LIZIZ).add(c20944116qq);
                }
                InterfaceC20923716nY interfaceC20923716nYLJFF = c20942416qZLJFF.LJFF();
                if (interfaceC20923716nYLJFF != null && (c20991416yTLJJIFFI = interfaceC20923716nYLJFF.LJJIFFI()) != null && (listLJIIIZ = c20991416yTLJJIFFI.LJIIIZ()) != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj2 : listLJIIIZ) {
                        if (((C20991716yW) obj2).LIZJ) {
                            arrayList2.add(obj2);
                        }
                    }
                    if (!arrayList2.isEmpty()) {
                        C21120817eF.LIZ(0L, true, true, new AObjectS159S0300000_43(c20942416qZLJFF, c20944116qq, arrayList2, 6), 1);
                    }
                }
                C20881316gi.LIZLLL(extra, "connection_id", c20944116qq.LIZLLL);
                C20881316gi.LIZIZ(extra, "from_status", !c20944116qq.LJ ? 1 : 0);
                C20881316gi.LIZIZ(extra, "opposite_status", !c20944116qq.LJFF ? 1 : 0);
                C20881316gi.LIZIZ(extra, "connect_build_role", c20944116qq.LIZIZ.LIZIZ);
            }
        }
    }

    @Override // X.InterfaceC20945616r5
    public final void LJ(C20987816xt params, IAnchorPermitData permitData, long j, JSONObject extra) {
        C20942416qZ c20942416qZLJFF;
        C20991416yT c20991416yTLJJIFFI;
        List<C20991716yW> listLJIIIZ;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(permitData, "permitData");
        Intrinsics.checkNotNullParameter(extra, "extra");
        C20881316gi.LIZIZ(extra, "is_first_frame_optimize", C20940616qH.LIZ(this.LIZ) ? 1 : 0);
        C20881316gi.LIZLLL(extra, "permit_type", String.valueOf(params.LIZJ));
        boolean z = true;
        if (params.LIZJ == 1 && (c20942416qZLJFF = LJFF()) != null) {
            int i = params.LIZ;
            String str = params.LJI;
            if (str == null) {
                str = "";
            }
            IAnchorPermitData iAnchorPermitData = (IAnchorPermitData) permitData.castTo(IAnchorPermitData.class);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(j);
            sb.append('#');
            sb.append(iAnchorPermitData.getChannelId());
            String bindID = StringBuilderCache.release(sb);
            Intrinsics.checkNotNullParameter(bindID, "bindID");
            if (C20892416iV.LIZ.LIZ() && i == 7) {
                InterfaceC20901816k1 interfaceC20901816k1 = c20942416qZLJFF.LIZ;
                C20947316rM c20947316rM = new AbstractC20945716r6() { // from class: X.16rM
                };
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(c20942416qZLJFF.LJ());
                sb2.append('_');
                sb2.append(j);
                sb2.append('_');
                sb2.append(c20942416qZLJFF.LIZLLL());
                C20944116qq c20944116qq = new C20944116qq(interfaceC20901816k1, c20947316rM, j, StringBuilderCache.release(sb2), false, z, bindID);
                c20944116qq.LIZ(str);
                ((ArrayList) c20942416qZLJFF.LIZIZ).add(c20944116qq);
                InterfaceC20923716nY interfaceC20923716nYLJFF = c20942416qZLJFF.LJFF();
                if (interfaceC20923716nYLJFF != null && (c20991416yTLJJIFFI = interfaceC20923716nYLJFF.LJJIFFI()) != null && (listLJIIIZ = c20991416yTLJJIFFI.LJIIIZ()) != null) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : listLJIIIZ) {
                        if (((C20991716yW) obj).LIZJ) {
                            arrayList.add(obj);
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        C21120817eF.LIZ(0L, true, true, new AObjectS159S0300000_43(c20942416qZLJFF, c20944116qq, arrayList, 7), 1);
                    }
                }
                C20881316gi.LIZLLL(extra, "connection_id", c20944116qq.LIZLLL);
                C20881316gi.LIZIZ(extra, "from_status", !c20944116qq.LJ ? 1 : 0);
                C20881316gi.LIZIZ(extra, "opposite_status", !c20944116qq.LJFF ? 1 : 0);
                C20881316gi.LIZIZ(extra, "connect_build_role", c20944116qq.LIZIZ.LIZIZ);
            }
        }
    }
}
