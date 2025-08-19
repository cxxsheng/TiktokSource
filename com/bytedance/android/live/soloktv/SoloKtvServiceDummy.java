package com.bytedance.android.live.soloktv;

import android.content.Context;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class SoloKtvServiceDummy implements ISoloKtvService {
    @Override // com.bytedance.android.live.soloktv.ISoloKtvService
    public void enterSoloKtvMainActivity(Context context, String str, Long l, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.bytedance.android.live.soloktv.ISoloKtvService, com.bytedance.android.live.soloktv.IPlatformSoloKtvService
    public boolean isInSoloKtvPage() {
        return false;
    }

    @Override // com.bytedance.android.live.soloktv.ISoloKtvService, com.bytedance.android.live.soloktv.IPlatformSoloKtvService
    public void onGuestLinkPermit() {
    }
}
