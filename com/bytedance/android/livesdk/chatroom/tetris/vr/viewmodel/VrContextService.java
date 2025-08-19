package com.bytedance.android.livesdk.chatroom.tetris.vr.viewmodel;

import X.C06VI;
import X.C1560805x5;
import com.bytedance.android.livesdkapi.service.IVrContextService;

/* loaded from: classes34.dex */
public final class VrContextService implements IVrContextService {
    @Override // com.bytedance.android.livesdkapi.service.IVrContextService
    public void dismissLandscapeControlDialog() {
        LiveVrContext.z.getClass();
        C06VI c06viLIZ = C1560805x5.LIZ();
        if (c06viLIZ != null) {
            c06viLIZ.dismissLandscapeControlDialog();
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.IVrContextService
    public void exitVrMode() {
        LiveVrContext.z.getClass();
        C06VI c06viLIZ = C1560805x5.LIZ();
        if (c06viLIZ != null) {
            c06viLIZ.exitVrMode();
        }
    }

    @Override // com.bytedance.android.livesdkapi.service.IVrContextService
    public void openVrSensor(boolean z) {
        LiveVrContext.z.getClass();
        C06VI c06viLIZ = C1560805x5.LIZ();
        if (c06viLIZ != null) {
            c06viLIZ.openVrSensor(z);
        }
    }
}
