package com.bytedance.android.gamecp.host_api.service.aircompress;

import com.bytedance.android.gamecp.host_api.service.IBaseHostService;

/* loaded from: classes35.dex */
public interface IHostAirCompressService extends IBaseHostService {
    void airCompress(AirCompressModel airCompressModel);

    void initPlugin(IACPluginListener iACPluginListener);

    boolean isCompressFile(String str);

    boolean isReady();

    boolean isRestoringTask(String str);

    void setAirCompressLogger(IAirCompressLogger iAirCompressLogger);

    void setTmpSuffixConfig(String str, String str2);

    void startPatch(AirCompressModel airCompressModel);
}
