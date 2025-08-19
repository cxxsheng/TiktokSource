package com.bytedance.android.live.broadcastgame.api.dummy;

import X.C056L;
import X.InterfaceC819210Vy8;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.android.live.broadcastgame.api.opengame.qrcode.IQRCodeService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class QRCodeServiceDummy implements IQRCodeService {
    @Override // com.bytedance.android.live.broadcastgame.api.opengame.qrcode.IQRCodeService
    public InterfaceC819210Vy8 createQRCodeFragment(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        return null;
    }

    @Override // com.bytedance.android.live.broadcastgame.api.opengame.qrcode.IQRCodeService
    public void startScanQRCode(Context context, C056L c056l) {
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
