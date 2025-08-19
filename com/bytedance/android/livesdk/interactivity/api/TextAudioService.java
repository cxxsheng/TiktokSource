package com.bytedance.android.livesdk.interactivity.api;

import X.AbstractC15876063j;
import X.C2350761GtL;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public class TextAudioService implements ITextAudioService {
    @Override // com.bytedance.android.livesdk.interactivity.api.ITextAudioService
    public AbstractC15876063j getTextAudioManager(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        return new C2350761GtL(DataCenterExtensionsKt.isAnchor(dataCenter, false), DataCenterExtensionsKt.isBroadcastThirdParty(dataCenter));
    }
}
