package com.bytedance.android.live.livepullstream.api;

import X.C075Z;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.utility.ServiceLookup;
import org.json.JSONObject;

@ServiceLookup("com.bytedance.android.live.livepullstream.service.CastScreenStreamService")
/* loaded from: classes34.dex */
public interface ICastScreenStreamService extends IService {
    C075Z getLiveStreamWrapper(JSONObject jSONObject);
}
