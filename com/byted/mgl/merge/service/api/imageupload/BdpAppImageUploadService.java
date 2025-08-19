package com.byted.mgl.merge.service.api.imageupload;

import com.bytedance.bdp.bdpbase.service.IBdpService;
import java.io.File;
import java.util.Map;

/* loaded from: classes4.dex */
public interface BdpAppImageUploadService extends IBdpService {
    void uploadImageByImageX(Map<String, ? extends Object> map, File file, BdpHostImageXUploadListener bdpHostImageXUploadListener);
}
