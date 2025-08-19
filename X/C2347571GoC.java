package X;

import android.content.Context;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.livereplay.IECLiveReplayParams;
import com.bytedance.android.livesdkapi.livereplay.IECLiveReplayService;
import com.bytedance.android.livesdkapi.livereplay.ILiveRoomInfo;
import com.bytedance.android.livesdkapi.service.IHostCommerceServiceLive;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GoC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2347571GoC implements InterfaceC1721406ht, C07VH {
    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC1721406ht
    public final InterfaceC1721506hu LIZ(Context context, final String roomId, final String authorId, final String secAuthorId, String replayId, long j, IECLiveReplayParams params) {
        IECLiveReplayService eCLiveReplayService;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(authorId, "authorId");
        Intrinsics.checkNotNullParameter(secAuthorId, "secAuthorId");
        Intrinsics.checkNotNullParameter(replayId, "replayId");
        Intrinsics.checkNotNullParameter(params, "params");
        IHostCommerceServiceLive iHostCommerceServiceLive = (IHostCommerceServiceLive) ServiceManager.getService(IHostCommerceServiceLive.class);
        if (iHostCommerceServiceLive != null && (eCLiveReplayService = iHostCommerceServiceLive.getECLiveReplayService()) != null) {
            return eCLiveReplayService.getECProductWidget(context, new ILiveRoomInfo() { // from class: X.1GoE
                @Override // com.bytedance.android.livesdkapi.livereplay.ILiveRoomInfo
                public final String authorId() {
                    return authorId;
                }

                @Override // com.bytedance.android.livesdkapi.livereplay.ILiveRoomInfo
                public final String roomId() {
                    return roomId;
                }

                @Override // com.bytedance.android.livesdkapi.livereplay.ILiveRoomInfo
                public final String secAuthorId() {
                    return secAuthorId;
                }
            }, replayId, j, params);
        }
        return null;
    }
}
