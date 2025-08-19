package com.byted.mgl.merge.service.api.rtc;

import android.content.Context;
import com.bytedance.bdp.bdpbase.service.IBdpService;

/* loaded from: classes30.dex */
public interface IMglRtcService extends IBdpService {

    public static final class DefaultImpls {
    }

    IMglRtcEngine createRtcEngine(Context context, String str, IMglRtcEventHandler iMglRtcEventHandler, String str2);

    boolean isFeatureSupport();
}
