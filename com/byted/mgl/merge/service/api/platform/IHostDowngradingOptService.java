package com.byted.mgl.merge.service.api.platform;

import com.bytedance.bdp.bdpbase.service.IBdpService;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes4.dex */
public interface IHostDowngradingOptService extends IBdpService {
    void releaseVideo(Function1<? super Long, Unit> function1);

    void watchGC(Function1<? super Long, Unit> function1);
}
