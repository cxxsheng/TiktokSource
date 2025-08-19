package com.bytedance.android.livehostapi.platform;

import com.bytedance.android.live.base.IService;
import java.util.Map;

/* loaded from: classes34.dex */
public interface IHostLog extends IService {
    void flush();

    void logV3(String str, Map<String, String> map);
}
