package X;

import com.byted.mgl.minigame.merge.interaction.service.BdpInteractionSdkServiceImpl;
import com.ss.android.ugc.aweme.app.SharePrefCache;

/* renamed from: X.13QE, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13QE extends BdpInteractionSdkServiceImpl {
    @Override // com.byted.mgl.minigame.merge.interaction.service.BdpInteractionSdkServiceImpl, com.bytedance.minigame.merge.appbase.service.protocol.interaction.BdpInteractionSdkService
    public final String getDebugInteractiveUrl() {
        return SharePrefCache.inst().getLynxGameDebug().getCache();
    }
}
