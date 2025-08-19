package com.bytedance.android.live.profile.api;

import X.C0AI0;
import X.C12M5;
import X.InterfaceC1591810rPs;
import X.InterfaceC945740abp;
import X.InterfaceC957230auM;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor;
import com.bytedance.android.live.utility.ServiceLookup;
import com.bytedance.ies.sdk.widgets.Widget;
import io.reactivex.Single;

@ServiceLookup("com.bytedance.android.live.service.ProfileService")
/* loaded from: classes34.dex */
public interface IProfileService extends IService {
    InterfaceC957230auM createProfileOuterContext(InterfaceC1591810rPs interfaceC1591810rPs);

    InterfaceC945740abp getLiveProfileJsFactory();

    Widget getProfileServiceWidget();

    LayerDescriptor<? extends LayerContext> getProfileServiceWidgetDescriptor();

    void onWidgetLoaded(FragmentActivity fragmentActivity);

    Single<C12M5<C0AI0>> queryAnchorStickerStatus(String str, String str2, String str3);

    Single<C12M5<C0AI0>> uploadAnchorStickerStatus(boolean z, boolean z2);
}
