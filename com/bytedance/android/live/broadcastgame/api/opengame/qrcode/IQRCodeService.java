package com.bytedance.android.live.broadcastgame.api.opengame.qrcode;

import X.C056L;
import X.C1465270o7m;
import X.InterfaceC819210Vy8;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.utility.ServiceDummyLookup;
import com.bytedance.android.live.utility.ServiceLookup;

@ServiceLookup("com.bytedance.android.live.broadcastgame.qrcode.QRCodeServiceImpl")
@ServiceDummyLookup("com.bytedance.android.live.broadcastgame.api.dummy.QRCodeServiceDummy")
/* loaded from: classes25.dex */
public interface IQRCodeService extends IService {
    public static final C1465270o7m Companion = new Object() { // from class: X.0o7m
    };

    InterfaceC819210Vy8 createQRCodeFragment(Bundle bundle);

    void startScanQRCode(Context context, C056L c056l);
}
