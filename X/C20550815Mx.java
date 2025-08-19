package X;

import android.content.Context;
import android.content.Intent;
import com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod;
import com.bytedance.android.ec.host.api.location.ECLocation;
import com.bytedance.android.ec.host.api.location.IECLocateCallback;
import com.bytedance.android.ec.host.api.location.IECSubmitListener;
import com.bytedance.android.ec.host.api.location.IHostLocationService;
import com.bytedance.android.ecom.service_annotation.ServiceDefaultImpl;

@ServiceDefaultImpl
/* renamed from: X.15Mx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20550815Mx implements IHostLocationService {
    @Override // com.bytedance.android.ec.host.api.location.IHostLocationService
    public final void addLightLocationSubmitNotification(IECSubmitListener iECSubmitListener) {
    }

    @Override // com.bytedance.android.ec.host.api.location.IHostLocationService
    public final void addSubmitNotification(String str, String str2, IECSubmitListener iECSubmitListener) {
    }

    @Override // com.bytedance.android.ec.host.api.location.IHostLocationService
    public final ECLocation getLocationFromCache(String str, String str2) {
        return null;
    }

    @Override // com.bytedance.android.ec.host.api.location.IHostLocationService
    public final void getLocationWithDialog(Context context, ECBaseBridgeMethod.IReturn iReturn, boolean z) {
    }

    @Override // com.bytedance.android.ec.host.api.location.IHostLocationService
    public final void getLocationWithoutDialog(Context context, ECBaseBridgeMethod.IReturn iReturn, boolean z) {
    }

    @Override // com.bytedance.android.ec.host.api.location.IHostLocationService
    public final void initInvokeStatus() {
    }

    @Override // com.bytedance.android.ec.host.api.location.IHostLocationService
    public final boolean isLocationEnabled() {
        return false;
    }

    @Override // com.bytedance.android.ec.host.api.location.IHostLocationService
    public final boolean onActivityResult(int i, int i2, Intent intent, boolean z) {
        return false;
    }

    @Override // com.bytedance.android.ec.host.api.location.IHostLocationService
    public final void release() {
    }

    @Override // com.bytedance.android.ec.host.api.location.IHostLocationService
    public final void tryToLocate(String str, String str2, IECLocateCallback iECLocateCallback) {
    }
}
