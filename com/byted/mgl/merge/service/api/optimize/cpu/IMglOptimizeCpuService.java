package com.byted.mgl.merge.service.api.optimize.cpu;

import android.content.Context;
import com.bytedance.bdp.bdpbase.service.IBdpService;
import java.util.concurrent.ExecutorService;

/* loaded from: classes4.dex */
public interface IMglOptimizeCpuService extends IBdpService {
    void bindBigCore();

    void initCpuSetter(Context context, boolean z, ExecutorService executorService);

    void resetCoreBind();
}
