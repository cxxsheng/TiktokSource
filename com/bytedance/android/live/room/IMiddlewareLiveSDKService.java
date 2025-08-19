package com.bytedance.android.live.room;

import X.C0Q7I;
import X.C1417100ms5;
import X.InterfaceC1417500msj;
import X.InterfaceC1451840nm7;
import X.InterfaceC1480980oX7;
import android.app.Activity;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.utility.ServiceLookup;

@ServiceLookup("com.bytedance.android.livesdk.module.LiveSDKService")
/* loaded from: classes25.dex */
public interface IMiddlewareLiveSDKService extends IService {
    C0Q7I createImagePicker(Activity activity, Fragment fragment, String str, int i, int i2, int i3, int i4, InterfaceC1480980oX7 interfaceC1480980oX7, IEntranceContext iEntranceContext);

    C0Q7I createImagePicker(Activity activity, Fragment fragment, String str, int i, int i2, int i3, int i4, InterfaceC1480980oX7 interfaceC1480980oX7, IEntranceContext iEntranceContext, String str2);

    InterfaceC1451840nm7 getLottiePlayService();

    void handleRealNameConflict(Activity activity, int i, C1417100ms5 c1417100ms5, Bundle bundle, String str, InterfaceC1417500msj interfaceC1417500msj);
}
