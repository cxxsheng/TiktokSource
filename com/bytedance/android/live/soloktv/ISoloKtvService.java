package com.bytedance.android.live.soloktv;

import android.content.Context;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.utility.ServiceDummyLookup;
import com.bytedance.android.live.utility.ServiceLookup;
import java.util.Map;

@ServiceLookup("com.bytedance.android.live.soloktv.SoloKtvService")
@ServiceDummyLookup("com.bytedance.android.live.soloktv.SoloKtvServiceDummy")
/* loaded from: classes34.dex */
public interface ISoloKtvService extends IService, IPlatformSoloKtvService {
    void enterSoloKtvMainActivity(Context context, String str, Long l, Map<String, String> map);

    @Override // com.bytedance.android.live.soloktv.IPlatformSoloKtvService
    boolean isInSoloKtvPage();

    @Override // com.bytedance.android.live.soloktv.IPlatformSoloKtvService
    void onGuestLinkPermit();
}
