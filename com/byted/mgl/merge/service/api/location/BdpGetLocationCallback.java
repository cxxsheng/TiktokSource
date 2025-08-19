package com.byted.mgl.merge.service.api.location;

import com.byted.mgl.merge.service.model.BdpLocation;

/* loaded from: classes30.dex */
public interface BdpGetLocationCallback {
    void onFail(String str);

    void onSuccess(BdpLocation bdpLocation);
}
