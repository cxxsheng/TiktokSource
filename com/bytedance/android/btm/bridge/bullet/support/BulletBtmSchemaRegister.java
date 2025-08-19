package com.bytedance.android.btm.bridge.bullet.support;

import android.net.Uri;
import android.view.View;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.IOnHybridContainerLoadSchemaCallback;
import com.bytedance.android.btm.bridge.HybridSchemaHelper;
import com.bytedance.android.btm.impl.setting.BtmSetting;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.BulletLifeCycleManager;
import com.bytedance.ies.bullet.core.OnGlobalLifeCycleListener;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class BulletBtmSchemaRegister implements OnGlobalLifeCycleListener {
    public static final BulletBtmSchemaRegister INSTANCE = new BulletBtmSchemaRegister();
    public static boolean isInitialized;

    private final void innerRegister() {
        BulletLifeCycleManager.INSTANCE.addOnGlobalLifeCycleListener(this);
    }

    public final void register() {
        try {
            if (!isInitialized) {
                innerRegister();
                isInitialized = true;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.bt.br.bul.sup.BulletBtmSchemaRegister", "reg", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.ies.bullet.core.OnGlobalLifeCycleListener
    public void onLoadUriFail(Uri uri, View view) {
        if (!BtmSetting.LIZLLL.LIZIZ().LIZJ().LJIJI()) {
            return;
        }
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(view, "view");
    }

    @Override // com.bytedance.ies.bullet.core.OnGlobalLifeCycleListener
    public void onLoadUriSuccess(Uri uri, View view) {
        BtmSetting btmSetting = BtmSetting.LIZLLL;
        if (btmSetting.LIZIZ().LIZJ().LJJIJ().LJI() == 1) {
            HybridSchemaHelper.INSTANCE.register(view, uri, false);
        }
        if (!btmSetting.LIZIZ().LIZJ().LJIJI()) {
            return;
        }
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(view, "view");
        IOnHybridContainerLoadSchemaCallback onHybridContainerLoadSchemaCallback = BtmSDK.INSTANCE.getOnHybridContainerLoadSchemaCallback();
        String string = uri.toString();
        Intrinsics.checkExpressionValueIsNotNull(string, "uri.toString()");
        IOnHybridContainerLoadSchemaCallback.DefaultImpls.registerHybridContainerSchemaPageAsync$default(onHybridContainerLoadSchemaCallback, string, view, null, HybridSchemaHelper.INSTANCE.tryGetSourceBtmToken(view), 4, null);
    }
}
