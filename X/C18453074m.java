package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.chatroom.resolution.AudienceVideoResolutionManager;
import com.bytedance.android.livesdk.chatroom.vs_host.impl.VSPlayerService$createGestureViewManager$manager$1;
import com.bytedance.android.livesdk.chatroom.vsplayer.api.IVSPlayerService;
import com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrl;
import com.bytedance.android.livesdkapi.depend.model.live.LiveCoreSDKData;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrl;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.074m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C18453074m implements InterfaceC1832006zj, C07VH {
    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC1832006zj
    public final ILivePlayerClient currentClient() {
        return LivePlatformPlayerManager.getCurrentClient();
    }

    @Override // X.InterfaceC1832006zj
    public final String LIZ() {
        String str;
        AudienceVideoResolutionManager.LIZ.getClass();
        LiveCoreSDKData.Quality quality = AudienceVideoResolutionManager.LIZLLL;
        if (quality == null || (str = quality.name) == null) {
            return "";
        }
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:28:0x006c  */
    @Override // X.InterfaceC1832006zj
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final kotlin.Pair<java.lang.ref.WeakReference<android.view.View>, java.lang.ref.WeakReference<android.view.View>> getLivePlayerView() {
        /*
            r6 = this;
            X.04YG r3 = com.bytedance.android.livesdk.chatroom.RoomContext.R9
            r1 = 0
            r0 = 3
            r4 = 0
            com.bytedance.android.livesdk.chatroom.RoomContext r0 = X.C04YG.LIZLLL(r3, r4, r1, r0)
            if (r0 == 0) goto L7d
            X.04Zt r0 = r0.getRoom()
            if (r0 == 0) goto L7d
            java.lang.Object r0 = r0.getValue()
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = (com.bytedance.android.livesdkapi.depend.model.live.Room) r0
        L18:
            r2 = 0
            if (r0 == 0) goto L7b
            long r0 = r0.getId()
            com.bytedance.android.live.platformplayer.api.ILivePlatformPlayer r0 = com.bytedance.android.live.platformplayer.LivePlatformPlayerManager.findRoomPlayer(r0, r2)
        L23:
            kotlin.jvm.internal.Ref$ObjectRef r5 = new kotlin.jvm.internal.Ref$ObjectRef
            r5.<init>()
            if (r0 == 0) goto L62
            com.bytedance.android.livesdkapi.roomplayer.LivePlayerView r3 = r0.getLivePlayerView()
            if (r3 == 0) goto L62
            java.lang.ref.WeakReference r4 = new java.lang.ref.WeakReference
            r4.<init>(r3)
            com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient r2 = r0.player()
            if (r2 == 0) goto L6c
            X.0ZOY r0 = r2.gameExtraRenderController()
            boolean r0 = r0.isEnable()
            r1 = 1
            if (r0 != 0) goto L6a
            com.bytedance.android.livesdkapi.roomplayer.ILivePlayerExtraRenderController r0 = r2.extraRenderController()
            boolean r0 = r0.isGameRoom()
            if (r0 != 0) goto L6a
            r0 = 0
        L51:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            boolean r0 = r0.booleanValue()
            if (r0 != r1) goto L6c
            java.lang.ref.WeakReference r2 = new java.lang.ref.WeakReference
            r2.<init>(r3)
        L60:
            r5.element = r2
        L62:
            kotlin.Pair r1 = new kotlin.Pair
            T r0 = r5.element
            r1.<init>(r4, r0)
            return r1
        L6a:
            r0 = 1
            goto L51
        L6c:
            java.lang.ref.WeakReference r2 = new java.lang.ref.WeakReference
            com.bytedance.android.livesdkapi.view.IRenderView r1 = r3.getRenderView()
            java.lang.String r0 = "null cannot be cast to non-null type android.view.View"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            r2.<init>(r1)
            goto L60
        L7b:
            r0 = r4
            goto L23
        L7d:
            r0 = r4
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C18453074m.getLivePlayerView():kotlin.Pair");
    }

    @Override // X.InterfaceC1832006zj
    public final void LIZIZ(IBaseStreamUrl iBaseStreamUrl) {
        StreamUrl streamUrl;
        List<LiveCoreSDKData.Quality> qualityList;
        AudienceVideoResolutionManager audienceVideoResolutionManager = AudienceVideoResolutionManager.LIZ;
        if (iBaseStreamUrl instanceof StreamUrl) {
            streamUrl = (StreamUrl) iBaseStreamUrl;
        } else {
            streamUrl = null;
        }
        audienceVideoResolutionManager.getClass();
        if (streamUrl != null && (qualityList = streamUrl.getQualityList()) != null) {
            audienceVideoResolutionManager.getClass();
            AudienceVideoResolutionManager.LJJIIZ(qualityList);
        }
    }

    @Override // X.InterfaceC1832006zj
    public final void LIZJ(DataCenter dataCenter) {
        C06XK c06xkProvideVSPlayerViewControlService = ((IVSPlayerService) ServiceManager.LJIIJ(IVSPlayerService.class)).provideVSPlayerViewControlService(dataCenter);
        if (c06xkProvideVSPlayerViewControlService != null) {
            c06xkProvideVSPlayerViewControlService.setVisibilityStatus(false);
        }
    }

    @Override // X.InterfaceC1832006zj
    public final void LIZLLL(long j, long j2, boolean z) {
        ILiveService liveService = TTLiveSDKContext.getLiveService();
        if (liveService != null) {
            liveService.saveFirstShowProgressToLocal(j, j2, z);
        }
    }

    @Override // X.InterfaceC1832006zj
    public final VSPlayerService$createGestureViewManager$manager$1 LJFF(Context context, View targetView, ViewGroup viewGroup, C18483075q vsGestureViewManager) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(targetView, "targetView");
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        Intrinsics.checkNotNullParameter(vsGestureViewManager, "vsGestureViewManager");
        return new VSPlayerService$createGestureViewManager$manager$1(context, targetView, viewGroup, vsGestureViewManager);
    }
}
