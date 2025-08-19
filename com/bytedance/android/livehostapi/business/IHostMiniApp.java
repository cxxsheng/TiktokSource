package com.bytedance.android.livehostapi.business;

import X.C399910FfO;
import X.C399960FfT;
import X.InterfaceC399970FfU;
import android.content.Context;
import com.bytedance.android.live.base.IService;
import java.util.Map;

/* loaded from: classes2.dex */
public interface IHostMiniApp extends IService {
    boolean openMiniApp(Context context, String str, boolean z, C399960FfT c399960FfT, C399910FfO c399910FfO);

    void preloadMiniApp(String str, Map<String, String> map, InterfaceC399970FfU interfaceC399970FfU);
}
