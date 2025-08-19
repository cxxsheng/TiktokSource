package com.bytedance.android.livesdk.dynamic;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.utility.ServiceLookup;
import com.bytedance.android.livehostapi.business.depend.locallife.ShortTermState;
import com.bytedance.ies.sdk.widgets.Widget;

@ServiceLookup("om.bytedance.android.livesdk.dynamic.DynamicExternalService")
/* loaded from: classes34.dex */
public interface IDynamicExternalService extends IService {
    Class<? extends Widget> getGameGuessPredictorWidget();

    void liveLocalLifeSetShortTermState(FragmentActivity fragmentActivity, ShortTermState shortTermState);
}
