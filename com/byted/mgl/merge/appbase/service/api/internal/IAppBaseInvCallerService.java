package com.byted.mgl.merge.appbase.service.api.internal;

import X.C472780IZd;
import com.byted.mgl.merge.base.api.internal.IBaseInvCallerService;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public abstract class IAppBaseInvCallerService implements IBaseInvCallerService {
    @Override // com.bytedance.bdp.serviceapi.defaults.platform.internal.AMglInvCallerService
    public JSONObject getSettings(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return C472780IZd.LIZIZ(key);
    }
}
