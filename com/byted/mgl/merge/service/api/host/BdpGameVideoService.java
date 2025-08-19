package com.byted.mgl.merge.service.api.host;

import android.app.Activity;
import android.content.Context;
import com.bytedance.bdp.bdpbase.service.IBdpService;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.UploadDouyinVideoCallback;

/* loaded from: classes30.dex */
public interface BdpGameVideoService extends IBdpService {
    BdpGameVideoEditor getVideoEditor(Context context, String str);

    boolean queryVideoFeature(int i);

    void uploadDouyinVideo(Activity activity, Object obj, Object obj2, UploadDouyinVideoCallback uploadDouyinVideoCallback);
}
