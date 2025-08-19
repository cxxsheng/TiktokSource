package com.bytedance.android.ec.core.vmsdk;

import android.content.Context;

/* loaded from: classes53.dex */
public interface IVmSdkService {
    void LIZ(String str);

    void destroyWorker(Context context);

    JsWorkerWrapper getJsWorker(Context context, VmSdkConfig vmSdkConfig);
}
