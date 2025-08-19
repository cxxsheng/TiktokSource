package X;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.android.ec.adapter.api.handler.IECExternalMessageListener;
import com.bytedance.android.ec.adapter.api.message.ILiveShoppingMessage;
import com.bytedance.android.ec.adapter.api.message.wrapper.IWrapperMessage;
import com.bytedance.android.ec.adapter.api.message.wrapper.LiveShoppingMessageWrapper;
import com.bytedance.android.ec.adapter.api.state.ECRoomState;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.helper.ECUserService;
import com.bytedance.android.livesdk.livecommerce.utils.ECCartMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ugc.live.sdk.message.data.IMessage;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Giq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2344251Giq extends C0OXR implements IECExternalMessageListener, C06KZ {
    public final InterfaceC625350OXy c;
    public InterfaceC2344301Giv d;
    public final List<InterfaceC2344221Gin> e;

    private final void LJJIJLIJ() {
        LJJIJL();
    }

    @Override // X.C0OXR, X.InterfaceC2346611Gme
    public void onExitRoom() {
        super.onExitRoom();
        LJJIJLIJ();
    }

    private final synchronized void LJJIJL() {
        ((ArrayList) this.e).clear();
    }

    @Override // X.C0OXR, X.InterfaceC2346611Gme
    public void onDestroy() {
        super.onDestroy();
        InterfaceC2344301Giv interfaceC2344301Giv = this.d;
        if (interfaceC2344301Giv != null) {
            interfaceC2344301Giv.removeListener(this);
        }
    }

    private final List<InterfaceC2344221Gin> LJJIZ() {
        if (((ArrayList) this.e).isEmpty()) {
            ((ArrayList) this.e).addAll(C0OVH.LIZ(false, LJJIIJ()));
        }
        return this.e;
    }

    @Override // X.C0OXR, X.InterfaceC2346611Gme
    public void LIZLLL(InterfaceC2344301Giv messageHandler) {
        Intrinsics.checkNotNullParameter(messageHandler, "messageHandler");
        super.LIZLLL(messageHandler);
        this.d = messageHandler;
        messageHandler.addListener(1002, this);
    }

    @Override // X.C06KZ
    public void onMessage(IMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (message instanceof ILiveShoppingMessage) {
            LJJIL(new LiveShoppingMessageWrapper((ILiveShoppingMessage) message));
        }
    }

    private final void LJJIJIL(LiveShoppingMessageWrapper liveShoppingMessageWrapper) {
        LiveShoppingMessageWrapper liveShoppingMessageWrapper2;
        String strValueOf = String.valueOf(liveShoppingMessageWrapper.getMsgType());
        String strValueOf2 = String.valueOf(liveShoppingMessageWrapper.getMessageId());
        C2344271Gis c2344271Gis = new C2344271Gis();
        c2344271Gis.LIZJ(strValueOf2);
        if (ECAppInfoService.INSTANCE.isLocalTest()) {
            liveShoppingMessageWrapper2 = liveShoppingMessageWrapper;
        } else {
            liveShoppingMessageWrapper2 = null;
        }
        c2344271Gis.LIZ(liveShoppingMessageWrapper2);
        int i = 4;
        if (!CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{10, 11, 13, 14}).contains(Integer.valueOf(liveShoppingMessageWrapper.getMsgType()))) {
            i = 2;
        }
        C2214481Bf1.LIZ.getClass();
        C2214481Bf1.LIZ("Live").LJII(null, strValueOf, c2344271Gis, i);
    }

    public final boolean LJJJ(LiveShoppingMessageWrapper message) {
        boolean zLIZ;
        AbstractC2344241Gip abstractC2344241Gip;
        Intrinsics.checkNotNullParameter(message, "message");
        try {
            synchronized (this) {
                List<InterfaceC2344221Gin> listLJJIZ = LJJIZ();
                for (InterfaceC2344221Gin interfaceC2344221Gin : listLJJIZ) {
                    if ((interfaceC2344221Gin instanceof AbstractC2344241Gip) && (abstractC2344241Gip = (AbstractC2344241Gip) interfaceC2344221Gin) != null) {
                        abstractC2344241Gip.LIZJ(this.c);
                    }
                }
                zLIZ = new C2344231Gio(listLJJIZ, 0, message).LIZ(message);
            }
            return zLIZ;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.liv.mes.mes50", "hmewint5", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
            return false;
        }
    }

    private final void LJJIL(LiveShoppingMessageWrapper liveShoppingMessageWrapper) {
        Boolean boolLJIILL;
        LJJIJIL(liveShoppingMessageWrapper);
        List<String> targetUid = liveShoppingMessageWrapper.getTargetUid();
        List<String> secTargetUid = liveShoppingMessageWrapper.getSecTargetUid();
        if ((targetUid != null && !targetUid.isEmpty()) || (secTargetUid != null && !secTargetUid.isEmpty())) {
            ECUserService eCUserService = ECUserService.INSTANCE;
            String currentUserId = eCUserService.getCurrentUserId();
            C625010OWq c625010OWq = C624970OWm.LIZ.LIZ;
            if (c625010OWq != null && (boolLJIILL = c625010OWq.LJIILL()) != null && boolLJIILL.booleanValue()) {
                C2346411GmK c2346411GmKLIZ = C2346551GmY.LIZ(null, false);
                if (targetUid != null && !targetUid.contains(currentUserId) && (c2346411GmKLIZ == null || !targetUid.contains(c2346411GmKLIZ.Zk1().getValue()))) {
                    return;
                }
            } else {
                String currentSecUserId = eCUserService.getCurrentSecUserId();
                if ((TextUtils.isEmpty(currentSecUserId) || secTargetUid == null || !secTargetUid.contains(currentSecUserId)) && (TextUtils.isEmpty(currentUserId) || targetUid == null || !targetUid.contains(currentUserId))) {
                    return;
                }
            }
        }
        boolean z = ECCartMonitor.LIZ;
        ECCartMonitor.LJI(liveShoppingMessageWrapper.getMsgType(), liveShoppingMessageWrapper.getMessageId());
        LJJJ(liveShoppingMessageWrapper);
    }

    @Override // X.C0OXR, X.InterfaceC2346611Gme
    public void onLiveFinished(Context context, ECRoomState eCRoomState) {
        super.onLiveFinished(context, eCRoomState);
        LJJIJLIJ();
    }

    @Override // com.bytedance.android.ec.adapter.api.handler.IECExternalMessageListener
    public void onMessage(IWrapperMessage iWrapperMessage, boolean z) {
        if (iWrapperMessage instanceof LiveShoppingMessageWrapper) {
            LJJIL((LiveShoppingMessageWrapper) iWrapperMessage);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2344251Giq(InterfaceC625260OXp roomResources, InterfaceC625350OXy roomStateProvider) {
        super(roomResources);
        Intrinsics.checkNotNullParameter(roomResources, "roomResources");
        Intrinsics.checkNotNullParameter(roomStateProvider, "roomStateProvider");
        this.c = roomStateProvider;
        this.e = new ArrayList();
    }
}
