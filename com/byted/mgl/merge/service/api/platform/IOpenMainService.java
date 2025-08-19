package com.byted.mgl.merge.service.api.platform;

import com.bytedance.bdp.bdpbase.service.IBdpService;

/* loaded from: classes4.dex */
public interface IOpenMainService extends IBdpService {
    boolean bypassMain();

    void reportColdBootManually(String str);

    void tryOpenMainActivity();
}
