package com.bytedance.android.btm.bridge.live.support;

import X.C1482680oZr;
import X.InterfaceC1483010oaO;
import android.net.Uri;
import android.view.View;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.IOnHybridContainerLoadSchemaCallback;
import com.bytedance.android.btm.bridge.HybridSchemaHelper;
import com.bytedance.android.btm.impl.setting.BtmSetting;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes47.dex */
public final class AnnieBtmSchemaRegister {
    public static final AnnieBtmSchemaRegister INSTANCE = new AnnieBtmSchemaRegister();
    public static boolean isInitialized;

    private final void innerRegister() {
        InterfaceC1483010oaO interfaceC1483010oaO = C1482680oZr.LIZ;
        C1482680oZr.LIZ = new InterfaceC1483010oaO() { // from class: com.bytedance.android.btm.bridge.live.support.AnnieBtmSchemaRegister.innerRegister.1
            @Override // X.InterfaceC1483010oaO
            public void onAttachView(View view, String str) {
                Uri uri;
                if (BtmSetting.LIZLLL.LIZIZ().LIZJ().LJJIJ().LJII() == 1) {
                    HybridSchemaHelper hybridSchemaHelper = HybridSchemaHelper.INSTANCE;
                    if (str != null) {
                        uri = Uri.parse(str);
                    } else {
                        uri = null;
                    }
                    hybridSchemaHelper.register(view, uri, false);
                }
            }

            @Override // X.InterfaceC1483010oaO
            public void onLoadSuccess(View view, String str) {
                Uri uri;
                String str2 = str;
                BtmSetting btmSetting = BtmSetting.LIZLLL;
                boolean z = true;
                if (btmSetting.LIZIZ().LIZJ().LJJIJ().LJI() == 1) {
                    if (btmSetting.LIZIZ().LIZIZ().LJI() != 1) {
                        z = false;
                    }
                    HybridSchemaHelper hybridSchemaHelper = HybridSchemaHelper.INSTANCE;
                    if (str2 != null) {
                        uri = Uri.parse(str2);
                    } else {
                        uri = null;
                    }
                    hybridSchemaHelper.register(view, uri, z);
                }
                if (btmSetting.LIZIZ().LIZJ().LJIJI() && view != null) {
                    IOnHybridContainerLoadSchemaCallback onHybridContainerLoadSchemaCallback = BtmSDK.INSTANCE.getOnHybridContainerLoadSchemaCallback();
                    if (str2 == null) {
                        str2 = "";
                    }
                    IOnHybridContainerLoadSchemaCallback.DefaultImpls.registerHybridContainerSchemaPageAsync$default(onHybridContainerLoadSchemaCallback, str2, view, null, HybridSchemaHelper.INSTANCE.tryGetSourceBtmToken(view), 4, null);
                }
            }

            @Override // X.InterfaceC1483010oaO
            public void onLoadFail(View view, String str, String str2) {
                String str3 = str;
                if (BtmSetting.LIZLLL.LIZIZ().LIZJ().LJIJI() && view != null) {
                    IOnHybridContainerLoadSchemaCallback onHybridContainerLoadSchemaCallback = BtmSDK.INSTANCE.getOnHybridContainerLoadSchemaCallback();
                    if (str3 == null) {
                        str3 = "";
                    }
                    IOnHybridContainerLoadSchemaCallback.DefaultImpls.registerHybridContainerSchemaPageAsync$default(onHybridContainerLoadSchemaCallback, str3, view, null, HybridSchemaHelper.INSTANCE.tryGetSourceBtmToken(view), 4, null);
                }
            }
        };
    }

    public final void register() {
        try {
            if (!isInitialized) {
                innerRegister();
                isInitialized = true;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.bt.br.l.sup.AnnieBtmSchemaRegister", "reg", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }
}
