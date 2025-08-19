package com.bytedance.android.live.broadcastgame.qrcode;

import X.C056J;
import X.C056L;
import X.C0WW3;
import X.C197309121o;
import X.C21244117y8;
import X.InterfaceC1774330wAG;
import X.InterfaceC819210Vy8;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcastgame.api.opengame.qrcode.IQRCodeService;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostApp;
import com.bytedance.bpea.cert.token.TokenCert;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public class QRCodeServiceImpl implements IQRCodeService {
    public C056L scanResultListener;

    public final C056L getScanResultListener() {
        return this.scanResultListener;
    }

    public QRCodeServiceImpl() {
        ServiceManager.registerService(IQRCodeService.class, this);
    }

    public final void setScanResultListener(C056L c056l) {
        this.scanResultListener = c056l;
    }

    public final void scanActivity(Context context) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, new Intent(context, (Class<?>) ((IHostApp) ServiceManager.LJIIJ(IHostApp.class)).getHostActivity(33)));
    }

    @Override // com.bytedance.android.live.broadcastgame.api.opengame.qrcode.IQRCodeService
    public InterfaceC819210Vy8 createQRCodeFragment(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        C056L c056l = this.scanResultListener;
        Bundle bundle2 = new Bundle();
        C056J c056j = new C056J();
        bundle2.putBundle(MiPushMessage.KEY_EXTRA, bundle);
        c056j.setArguments(bundle2);
        if (c056l != null) {
            c056j.c = c056l;
        }
        this.scanResultListener = null;
        return c056j;
    }

    @Override // com.bytedance.android.live.broadcastgame.api.opengame.qrcode.IQRCodeService
    public void startScanQRCode(final Context context, final C056L c056l) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (C197309121o.LJ(context, "android.permission.CAMERA")) {
            this.scanResultListener = c056l;
            scanActivity(context);
        } else {
            SettingKey<Boolean> settingKey = C0WW3.LIZ;
            new C21244117y8((Activity) context).LIZIZ(new InterfaceC1774330wAG() { // from class: X.0Bmi
                @Override // X.InterfaceC1774330wAG
                public final void LIZ(String... permissions) {
                    Intrinsics.checkNotNullParameter(permissions, "permissions");
                    C056L c056l2 = c056l;
                    if (c056l2 != null) {
                        c056l2.LIZ(-1000);
                    }
                }

                @Override // X.InterfaceC1774330wAG
                public final void LIZJ(String... permissions) {
                    Intrinsics.checkNotNullParameter(permissions, "permissions");
                    this.LIZ.scanActivity(context);
                }
            }, null, TokenCert.Companion.with("bpea-openplatform_lynx_debug_scan_qrcode"), "android.permission.CAMERA");
        }
    }
}
