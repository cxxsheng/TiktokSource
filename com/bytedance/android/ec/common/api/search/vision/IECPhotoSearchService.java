package com.bytedance.android.ec.common.api.search.vision;

import java.util.Map;

/* loaded from: classes53.dex */
public interface IECPhotoSearchService {
    void LIZ(IPhotoSearchPanel iPhotoSearchPanel);

    IPhotoSearchPanel createPhotoSearchPanel(IPhotoSearchPanelListener iPhotoSearchPanelListener, Map<String, String> map);
}
