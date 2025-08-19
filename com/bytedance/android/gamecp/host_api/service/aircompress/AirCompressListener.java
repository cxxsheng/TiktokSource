package com.bytedance.android.gamecp.host_api.service.aircompress;

import java.util.List;

/* loaded from: classes35.dex */
public interface AirCompressListener {
    void onApplyFinish(AirCompressResult airCompressResult);

    void onPluginFailed(int i, String str);

    void onProgressChange(int i, int i2, List<Range> list);
}
