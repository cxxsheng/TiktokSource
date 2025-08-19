package com.bytedance.android.gamecp_business_api.aircompress;

import com.bytedance.android.gamecp.host_api.service.aircompress.AirCompressModel;
import com.bytedance.android.gamecp.host_api.service.aircompress.IAirCompressLogger;

/* loaded from: classes35.dex */
public interface IAirCompressService {
    boolean isCompressFile(String str);

    boolean isRestoringTask(String str);

    void setAirCompressLogger(IAirCompressLogger iAirCompressLogger);

    void setTmpSuffixConfig(String str, String str2);

    void startPatch(AirCompressModel airCompressModel);

    void test(AirCompressModel airCompressModel);
}
