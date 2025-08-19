package com.bytedance.android.livesdk.chatroom.vs.cache;

import X.C04R7;
import X.C1756906nc;
import X.InterfaceC1753406n3;
import X.InterfaceC1753706n6;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdkapi.service.vs.IVSHistoryProgressService;
import com.bytedance.android.livesdkapi.service.vs.IVSVideoService;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class VSVideoServiceImp implements IVSVideoService {
    public VSVideoServiceImp() {
        ServiceManager.registerService(IVSVideoService.class, this);
        ServiceManager.registerService(IVSHistoryProgressService.class, new VSHistoryProgressServiceImp());
    }

    @Override // com.bytedance.android.livesdkapi.service.vs.IVSVideoService
    public Boolean enablePreviewPortraitFullScreen() {
        boolean z;
        if (PadConfigUtils.LIZJ() && C04R7.LIZ.getValue().booleanValue()) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override // com.bytedance.android.livesdkapi.service.vs.IVSVideoService
    public void deleteCache(String videoId) {
        InterfaceC1753406n3 interfaceC1753406n3LIZIZ;
        Intrinsics.checkNotNullParameter(videoId, "videoId");
        InterfaceC1753706n6 interfaceC1753706n6LIZJ = C1756906nc.LIZJ();
        if (interfaceC1753706n6LIZJ != null && (interfaceC1753406n3LIZIZ = interfaceC1753706n6LIZJ.LIZIZ()) != null) {
            interfaceC1753406n3LIZIZ.cancelDownload(videoId);
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.vs.IVSVideoService
    public String getCachedVideoId(long j) {
        InterfaceC1753406n3 interfaceC1753406n3LIZIZ;
        InterfaceC1753706n6 interfaceC1753706n6LIZJ = C1756906nc.LIZJ();
        if (interfaceC1753706n6LIZJ != null && (interfaceC1753406n3LIZIZ = interfaceC1753706n6LIZJ.LIZIZ()) != null) {
            return interfaceC1753406n3LIZIZ.getCachedVideoId(j);
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.vs.IVSVideoService
    public Map<String, Pair<String, String>> getLocalVideoPath(String videoId) {
        InterfaceC1753406n3 interfaceC1753406n3LIZIZ;
        Intrinsics.checkNotNullParameter(videoId, "videoId");
        InterfaceC1753706n6 interfaceC1753706n6LIZJ = C1756906nc.LIZJ();
        if (interfaceC1753706n6LIZJ != null && (interfaceC1753406n3LIZIZ = interfaceC1753706n6LIZJ.LIZIZ()) != null) {
            return interfaceC1753406n3LIZIZ.getLocalVideoPath(videoId);
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.service.vs.IVSVideoService
    public Boolean isLocalVideoVertical(String videoId) {
        InterfaceC1753406n3 interfaceC1753406n3LIZIZ;
        Intrinsics.checkNotNullParameter(videoId, "videoId");
        InterfaceC1753706n6 interfaceC1753706n6LIZJ = C1756906nc.LIZJ();
        if (interfaceC1753706n6LIZJ != null && (interfaceC1753406n3LIZIZ = interfaceC1753706n6LIZJ.LIZIZ()) != null) {
            return interfaceC1753406n3LIZIZ.LIZ(videoId);
        }
        return null;
    }
}
