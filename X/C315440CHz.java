package X;

import android.util.Base64;
import com.bytedance.android.live.api.KtExtFunsKt;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.plantform.linksecurity.LinkSecurityManager;
import com.bytedance.android.live.liveinteract.plantform.linksecurity.rts.model.LinkMicRtsMessage;
import com.bytedance.android.live.liveinteract.plantform.linksecurity.rts.model.LinkmicRtsKickOutContent;
import com.bytedance.android.live.liveinteract.plantform.linksecurity.rts.model.LinkmicRtsUpdateLinkStatusContent;
import com.bytedance.android.live.network.api.IMiddlewareNetworkService;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.0CHz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C315440CHz implements InterfaceC316470CLy {
    public final CopyOnWriteArrayList<C0CI1> LIZ = new CopyOnWriteArrayList<>();

    @Override // X.InterfaceC316470CLy
    public final void LIZ(String from, String message) {
        String string;
        String idString;
        List<String> listEmptyList;
        String idString2;
        String ackMessage;
        IBaseUser currentUser;
        List<Long> mockFilterUidList;
        IBaseUser currentUser2;
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(message, "message");
        if (!C0Q6W.LJJJJIZL()) {
            ALogger.w("RTSHandler", "call handleRtsUserMessage can not handle rts: setting no support");
            return;
        }
        if (Intrinsics.areEqual(from, "LinkmicRtsServer")) {
            try {
                byte[] bArrDecode = Base64.decode(message, 0);
                IProtoDecoder protoDecoder = ((IMiddlewareNetworkService) ServiceManager.LJIIJ(IMiddlewareNetworkService.class)).getProtoDecoder(LinkMicRtsMessage.class);
                Intrinsics.checkNotNullExpressionValue(protoDecoder, "getProtoDecoder(...)");
                ProtoReader protoReader = new ProtoReader();
                protoReader.setup(new C12XH(bArrDecode));
                Object objDecode = protoDecoder.decode(protoReader);
                LinkMicRtsMessage linkMicRtsMessage = (LinkMicRtsMessage) objDecode;
                String str = "";
                if (linkMicRtsMessage == null || (string = linkMicRtsMessage.toString()) == null) {
                    string = "";
                }
                ALogger.i("RTSHandler", "handleRtsUserMessage message = ".concat(string));
                IMiddlewareUserCenter iMiddlewareUserCenterUser = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user();
                if (iMiddlewareUserCenterUser != null && (currentUser2 = iMiddlewareUserCenterUser.getCurrentUser()) != null) {
                    idString = currentUser2.getIdString();
                } else {
                    idString = null;
                }
                LinkMicRtsMessage linkMicRtsMessage2 = (LinkMicRtsMessage) objDecode;
                if (linkMicRtsMessage2 == null || (mockFilterUidList = linkMicRtsMessage2.getMockFilterUidList()) == null || (listEmptyList = KtExtFunsKt.transformToString(mockFilterUidList)) == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                if (CollectionsKt___CollectionsKt.contains(listEmptyList, idString)) {
                    ALogger.w("RTSHandler", "call handleRtsUserMessage can not handle rts: user in filter list");
                    return;
                }
                LinkMicRtsMessage linkMicRtsMessage3 = (LinkMicRtsMessage) objDecode;
                if (linkMicRtsMessage3 != null && linkMicRtsMessage3.getMessageType() == 2) {
                    LinkmicRtsKickOutContent kickOutContent = ((LinkMicRtsMessage) objDecode).getKickOutContent();
                    if (kickOutContent != null && kickOutContent.getNeedAck()) {
                        IMiddlewareUserCenter iMiddlewareUserCenterUser2 = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user();
                        if (iMiddlewareUserCenterUser2 == null || (currentUser = iMiddlewareUserCenterUser2.getCurrentUser()) == null || (idString2 = currentUser.getIdString()) == null) {
                            idString2 = "";
                        }
                        LinkmicRtsKickOutContent kickOutContent2 = ((LinkMicRtsMessage) objDecode).getKickOutContent();
                        if (kickOutContent2 != null && (ackMessage = kickOutContent2.getAckMessage()) != null) {
                            str = ackMessage;
                        }
                        LinkSecurityManager.LIZIZ(idString2, str, LinkSecurityManager.AckFromSource.LINK_MULTI_RTS);
                    }
                    Iterator<C0CI1> it = this.LIZ.iterator();
                    while (it.hasNext()) {
                        C0CI1 next = it.next();
                        LinkmicRtsKickOutContent kickOutContent3 = ((LinkMicRtsMessage) objDecode).getKickOutContent();
                        Intrinsics.checkNotNull(kickOutContent3);
                        next.pW(kickOutContent3);
                    }
                    return;
                }
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.pla4.lin24.rts.rts1", "hrtsusme", "java/lang/Exception", ProfileManager.VERSION);
                ALogger.e("RTSHandler", "call handleRtsUserMessage parse err.");
                return;
            }
        }
        Iterator<C0CI1> it2 = this.LIZ.iterator();
        while (it2.hasNext()) {
            it2.next().TA(message);
        }
    }

    @Override // X.InterfaceC316470CLy
    public final void LLLI(String from, String message) {
        String string;
        String idString;
        List<Long> arrayList;
        String ackMessage;
        IBaseUser currentUser;
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(message, "message");
        if (!C0Q6W.LJJJJIZL()) {
            ALogger.w("RTSHandler", "call handleRtsRoomMessage can not handle rts: setting no support");
            return;
        }
        if (Intrinsics.areEqual(from, "LinkmicRtsServer")) {
            try {
                byte[] bArrDecode = Base64.decode(message, 0);
                IProtoDecoder protoDecoder = ((IMiddlewareNetworkService) ServiceManager.LJIIJ(IMiddlewareNetworkService.class)).getProtoDecoder(LinkMicRtsMessage.class);
                Intrinsics.checkNotNullExpressionValue(protoDecoder, "getProtoDecoder(...)");
                ProtoReader protoReader = new ProtoReader();
                protoReader.setup(new C12XH(bArrDecode));
                Object objDecode = protoDecoder.decode(protoReader);
                LinkMicRtsMessage linkMicRtsMessage = (LinkMicRtsMessage) objDecode;
                String str = "";
                if (linkMicRtsMessage == null || (string = linkMicRtsMessage.toString()) == null) {
                    string = "";
                }
                ALogger.i("RTSHandler", "handleRtsRoomMessage message = ".concat(string));
                IMiddlewareUserCenter iMiddlewareUserCenterUser = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user();
                if (iMiddlewareUserCenterUser == null || (currentUser = iMiddlewareUserCenterUser.getCurrentUser()) == null || (idString = currentUser.getIdString()) == null) {
                    idString = "";
                }
                LinkMicRtsMessage linkMicRtsMessage2 = (LinkMicRtsMessage) objDecode;
                if (linkMicRtsMessage2 == null || (arrayList = linkMicRtsMessage2.getMockFilterUidList()) == null) {
                    arrayList = new ArrayList<>();
                }
                if (CollectionsKt___CollectionsKt.contains(arrayList, StringsKt__StringNumberConversionsKt.toLongOrNull(idString))) {
                    ALogger.w("RTSHandler", "call handleRtsRoomMessage can not handle rts: user in filter list");
                    return;
                }
                LinkMicRtsMessage linkMicRtsMessage3 = (LinkMicRtsMessage) objDecode;
                if (linkMicRtsMessage3 != null && linkMicRtsMessage3.getMessageType() == 1) {
                    LinkmicRtsUpdateLinkStatusContent updateLinkStatusContent = ((LinkMicRtsMessage) objDecode).getUpdateLinkStatusContent();
                    if (updateLinkStatusContent != null && updateLinkStatusContent.getNeedAck()) {
                        LinkmicRtsUpdateLinkStatusContent updateLinkStatusContent2 = ((LinkMicRtsMessage) objDecode).getUpdateLinkStatusContent();
                        if (updateLinkStatusContent2 != null && (ackMessage = updateLinkStatusContent2.getAckMessage()) != null) {
                            str = ackMessage;
                        }
                        LinkSecurityManager.LIZIZ(idString, str, LinkSecurityManager.AckFromSource.LINK_MULTI_RTS);
                    }
                    Iterator<C0CI1> it = this.LIZ.iterator();
                    while (it.hasNext()) {
                        C0CI1 next = it.next();
                        LinkmicRtsUpdateLinkStatusContent updateLinkStatusContent3 = ((LinkMicRtsMessage) objDecode).getUpdateLinkStatusContent();
                        Intrinsics.checkNotNull(updateLinkStatusContent3);
                        next.av0(updateLinkStatusContent3);
                    }
                    return;
                }
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.pla4.lin24.rts.rts1", "hrtsrome", "java/lang/Exception", ProfileManager.VERSION);
                ALogger.e("RTSHandler", "call handleRtsRoomMessage parse err.");
                return;
            }
        }
        Iterator<C0CI1> it2 = this.LIZ.iterator();
        while (it2.hasNext()) {
            it2.next().P61(message);
        }
    }
}
