package X;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.android.ec.host.api.router.IDialogListener;
import com.bytedance.android.ec.host.api.router.IECHostRouterManager;
import com.bytedance.android.ecom.service_annotation.ServiceDefaultImpl;
import java.util.Map;

@ServiceDefaultImpl
/* renamed from: X.0O6t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C618280O6t implements IECHostRouterManager {
    @Override // com.bytedance.android.ec.host.api.router.IECHostRouterManager
    public final void openDouyinSchema(Context context, String str) {
    }

    @Override // com.bytedance.android.ec.host.api.router.IECHostRouterManager
    public final void openMainPage(Activity activity) {
    }

    @Override // com.bytedance.android.ec.host.api.router.IECHostRouterManager
    public final void openSchema(Context context, String str) {
    }

    @Override // com.bytedance.android.ec.host.api.router.IECHostRouterManager
    public final void openSchemaWithAnimation(Context context, String str, Bundle bundle) {
    }

    @Override // com.bytedance.android.ec.host.api.router.IECHostRouterManager
    public final void openSchemaWithListener(Context context, String str, IDialogListener iDialogListener) {
    }

    @Override // com.bytedance.android.ec.host.api.router.IECHostRouterManager
    public final void openSchemeWithAnimation(Context context, String str, int i, int i2) {
    }

    @Override // com.bytedance.android.ec.host.api.router.IECHostRouterManager
    public final void openWebUrl(String str, Activity activity, String str2, boolean z, boolean z2) {
    }

    @Override // com.bytedance.android.ec.host.api.router.IECHostRouterManager
    public final void onFinish(Activity activity) {
        IECHostRouterManager.DefaultImpls.onFinish(this, activity);
    }

    @Override // com.bytedance.android.ec.host.api.router.IECHostRouterManager
    public final void openAllSchema(String str, Activity activity) {
        IECHostRouterManager.DefaultImpls.openAllSchema(this, str, activity);
    }

    @Override // com.bytedance.android.ec.host.api.router.IECHostRouterManager
    public final boolean openAdWebUrl(Context context, String str, String str2, boolean z, Map<String, String> map, boolean z2) {
        return IECHostRouterManager.DefaultImpls.openAdWebUrl(this, context, str, str2, z, map, z2);
    }
}
