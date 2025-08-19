package com.bytedance.android.live.openplatform.impl.base;

import X.C09T3;
import X.C1469120oDz;
import X.C1469130oE0;
import X.C1469150oE2;
import X.C1469280oEF;
import X.C1469540oEf;
import X.C1477390oRK;
import X.C268930AZc;
import X.InterfaceC1162304Zu;
import X.InterfaceC1469140oE1;
import X.InterfaceC1469320oEJ;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor;
import com.bytedance.android.live.openplatform.api.constant.MountedMiniGameSource;
import com.bytedance.android.live.openplatform.api.minigame.IOpenPlatformMgAudienceService;
import com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext;
import com.bytedance.android.live.openplatform.impl.minigameaudience.explaincard.AudienceExplainCardContextService;
import com.bytedance.android.live.openplatform.impl.minigameaudience.toolbar.CandyToolbarContextService;
import com.bytedance.android.live.utility.ServiceManager;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class OpenPlatformMgAudienceServiceImpl implements IOpenPlatformMgAudienceService {
    public static final C1469150oE2 Companion = new Object() { // from class: X.0oE2
    };
    public static final InterfaceC1469320oEJ diComponent;
    public InterfaceC1469140oE1 miniGameAudienceService;

    public final InterfaceC1469140oE1 getMiniGameAudienceService() {
        return this.miniGameAudienceService;
    }

    @Override // com.bytedance.android.live.openplatform.api.minigame.IOpenPlatformMgAudienceService
    public void reportMpShow() {
        InterfaceC1469140oE1 interfaceC1469140oE1 = this.miniGameAudienceService;
        if (interfaceC1469140oE1 != null) {
            interfaceC1469140oE1.reportMpShow();
        }
    }

    @Override // com.bytedance.android.live.openplatform.api.minigame.IOpenPlatformMgAudienceService
    public LayerDescriptor<? extends LayerContext> getAudienceMiniGameWidgetDescriptor() {
        InterfaceC1469140oE1 interfaceC1469140oE1 = this.miniGameAudienceService;
        if (interfaceC1469140oE1 != null) {
            return interfaceC1469140oE1.getAudienceMiniGameWidgetDescriptor();
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0oE2] */
    static {
        C1469280oEF c1469280oEFLIZ = C1477390oRK.LIZ();
        Intrinsics.checkNotNullExpressionValue(c1469280oEFLIZ, "create(...)");
        diComponent = c1469280oEFLIZ;
    }

    public OpenPlatformMgAudienceServiceImpl() {
        setMiniGameAudienceService(((C1469280oEF) diComponent).LJFF.get());
        ServiceManager.registerService(IOpenPlatformMgAudienceService.class, this);
        C09T3.LIZ();
    }

    @Override // com.bytedance.android.live.openplatform.api.minigame.IOpenPlatformMgAudienceService
    public String getMicroGameInfo() {
        OpenPlatformContext openPlatformContextLIZ;
        C1469540oEf c1469540oEf;
        InterfaceC1469140oE1 interfaceC1469140oE1 = this.miniGameAudienceService;
        if (interfaceC1469140oE1 != null && (openPlatformContextLIZ = interfaceC1469140oE1.LIZ()) != null && (c1469540oEf = ((CandyToolbarContextService) openPlatformContextLIZ.LIZIZ(CandyToolbarContextService.class)).b) != null) {
            return c1469540oEf.LIZ();
        }
        return null;
    }

    public final void setMiniGameAudienceService(InterfaceC1469140oE1 interfaceC1469140oE1) {
        this.miniGameAudienceService = interfaceC1469140oE1;
    }

    @Override // com.bytedance.android.live.openplatform.api.minigame.IOpenPlatformMgAudienceService
    public void reportMpClick(MountedMiniGameSource source) {
        Intrinsics.checkNotNullParameter(source, "source");
        InterfaceC1469140oE1 interfaceC1469140oE1 = this.miniGameAudienceService;
        if (interfaceC1469140oE1 != null) {
            interfaceC1469140oE1.reportMpClick(source);
        }
    }

    @Override // com.bytedance.android.live.openplatform.api.minigame.IOpenPlatformMgAudienceService
    public void setMountStatus(boolean z) {
        InterfaceC1469140oE1 interfaceC1469140oE1;
        OpenPlatformContext openPlatformContextLIZ;
        if (!z && (interfaceC1469140oE1 = this.miniGameAudienceService) != null && (openPlatformContextLIZ = interfaceC1469140oE1.LIZ()) != null) {
            openPlatformContextLIZ.LIZIZ(AudienceExplainCardContextService.class).dispose();
            C268930AZc.LIZJ("AudienceExplainCardContextService", "releaseExplainCard");
        }
    }

    @Override // com.bytedance.android.live.openplatform.api.minigame.IOpenPlatformMgAudienceService
    public void notifyRoomOnBackground(boolean z) {
        InterfaceC1162304Zu interfaceC1162304Zu;
        C1469120oDz.e.getClass();
        C1469120oDz c1469120oDzLIZ = C1469130oE0.LIZ();
        if (c1469120oDzLIZ != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) c1469120oDzLIZ.d.LIZ(c1469120oDzLIZ, C1469120oDz.f[1])) != null) {
            interfaceC1162304Zu.setValue(Boolean.valueOf(z));
        }
    }

    @Override // com.bytedance.android.live.openplatform.api.minigame.IOpenPlatformMgAudienceService
    public void openMountedMiniGame(MountedMiniGameSource source, String str) {
        Intrinsics.checkNotNullParameter(source, "source");
        InterfaceC1469140oE1 interfaceC1469140oE1 = this.miniGameAudienceService;
        if (interfaceC1469140oE1 != null) {
            interfaceC1469140oE1.openMountedMiniGame(source, str);
        }
    }
}
