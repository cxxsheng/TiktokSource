package com.bytedance.android.ec.host.api.location;

import android.content.Context;
import android.content.Intent;
import com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod;

/* loaded from: classes48.dex */
public interface IHostLocationService {
    void addLightLocationSubmitNotification(IECSubmitListener iECSubmitListener);

    void addSubmitNotification(String str, String str2, IECSubmitListener iECSubmitListener);

    ECLocation getLocationFromCache(String str, String str2);

    void getLocationWithDialog(Context context, ECBaseBridgeMethod.IReturn iReturn, boolean z);

    void getLocationWithoutDialog(Context context, ECBaseBridgeMethod.IReturn iReturn, boolean z);

    void initInvokeStatus();

    boolean isLocationEnabled();

    boolean onActivityResult(int i, int i2, Intent intent, boolean z);

    void release();

    void tryToLocate(String str, String str2, IECLocateCallback iECLocateCallback);
}
