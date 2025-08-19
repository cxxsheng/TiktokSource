package X;

import androidx.fragment.app.FragmentManager;
import com.bytedance.android.live.liveinteract.plantform.widgt.voicelink.MultiLinkVoiceGuestContainerWidget;
import com.bytedance.android.live.multilink.external.api.core.service.IMultiLinkExternalService;
import com.bytedance.android.live.multilink.internal.api.core.service.IMultiLinkInternalService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.interact.RadioStateCallback;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CBj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public class C313720CBj implements C07VH, IMultiLinkExternalService, IMultiLinkInternalService {
    public C0CDL inRoomService;

    @Override // X.C07VH
    public void onStart() {
    }

    @Override // X.C07VH
    public void onStop() {
    }

    @Override // com.bytedance.android.live.multilink.internal.api.core.service.IMultiLinkInternalService
    public void unregisterInRoomService() {
        this.inRoomService = null;
    }

    public C313720CBj() {
        ServiceManager.registerService(IMultiLinkInternalService.class, this);
    }

    @Override // com.bytedance.android.live.multilink.external.api.core.service.IMultiLinkExternalService
    public String getGlobalTestString() {
        String strLIZIZ;
        C0CDL c0cdl = this.inRoomService;
        if (c0cdl == null || (strLIZIZ = c0cdl.LIZIZ()) == null) {
            return "inRoomService not ready";
        }
        return strLIZIZ;
    }

    @Override // com.bytedance.android.live.multilink.internal.api.core.service.IMultiLinkInternalService
    public C0C8G getMultiLinkComponentService() {
        if (!C668970Q5s.LJJJ()) {
            return (C0C8G) C0C8B.LIZIZ(C0C8G.class);
        }
        C0CDL c0cdl = this.inRoomService;
        if (c0cdl != null) {
            return c0cdl.getMultiLinkComponentService();
        }
        return null;
    }

    @Override // com.bytedance.android.live.multilink.internal.api.core.service.IMultiLinkInternalService
    public void registerInRoomService(C0CDL inRoomService) {
        Intrinsics.checkNotNullParameter(inRoomService, "inRoomService");
        this.inRoomService = inRoomService;
    }

    @Override // com.bytedance.android.live.multilink.internal.api.core.service.IMultiLinkInternalService
    public C0C8F createVoiceGuestContainerWidget(RadioStateCallback radioStateCallback, InterfaceC314220CDh liveCycleCallback) {
        Intrinsics.checkNotNullParameter(liveCycleCallback, "liveCycleCallback");
        return new MultiLinkVoiceGuestContainerWidget(radioStateCallback, liveCycleCallback);
    }

    @Override // com.bytedance.android.live.multilink.internal.api.core.service.IMultiLinkInternalService
    public C0C8F createVoiceAnchorContainerWidget(FragmentManager fragmentManager, InterfaceC639450Ovs liveStream, RadioStateCallback radioStateCallback) {
        Intrinsics.checkNotNullParameter(liveStream, "liveStream");
        return new C0CB5(fragmentManager, liveStream, radioStateCallback);
    }
}
