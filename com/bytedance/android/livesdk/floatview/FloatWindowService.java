package com.bytedance.android.livesdk.floatview;

import X.C04OJ;
import X.C04OK;
import X.C2388441IVb;
import X.C940140aSn;
import android.content.Context;
import com.bytedance.android.livesdk.floatview.IFloatWindowManager;
import com.bytedance.android.livesdkapi.service.IFloatWindowService;

/* loaded from: classes16.dex */
public final class FloatWindowService implements IFloatWindowService {
    @Override // com.bytedance.android.livesdkapi.service.IFloatWindowService
    public boolean isAppBackground() {
        C2388441IVb c2388441IVb = NewVideoInnerFloatManager.LJIILJJIL;
        return NewVideoInnerFloatManager.LJIILJJIL.a;
    }

    @Override // com.bytedance.android.livesdkapi.service.IFloatWindowService
    public boolean isPipModeOpen() {
        return C940140aSn.LJ();
    }

    @Override // com.bytedance.android.livesdkapi.service.IFloatWindowService
    public void hideFloatWindow() {
        C2388441IVb c2388441IVb = VideoFloatWindowManager.f;
        IFloatWindowManager.DefaultImpls.hideFloatWindow$default(C04OK.LIZ(), false, 1, null);
    }

    @Override // com.bytedance.android.livesdkapi.service.IFloatWindowService
    public boolean isInnerFloatPlay() {
        C2388441IVb c2388441IVb = NewVideoInnerFloatManager.LJIILJJIL;
        return C04OJ.LIZ().LJIIIIZZ();
    }

    @Override // com.bytedance.android.livesdkapi.service.IFloatWindowService
    public boolean useSharePlayer() {
        C2388441IVb c2388441IVb = NewVideoInnerFloatManager.LJIILJJIL;
        VideoFloatWindowView videoFloatWindowView = C04OJ.LIZ().LIZ;
        if (videoFloatWindowView != null && videoFloatWindowView.LJIILJJIL()) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.service.IFloatWindowService
    public boolean isFloatWindowOpen(Context context) {
        return C940140aSn.LIZJ(context);
    }
}
