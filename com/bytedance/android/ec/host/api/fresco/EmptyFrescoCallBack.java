package com.bytedance.android.ec.host.api.fresco;

import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.DataSource;
import com.facebook.imagepipeline.image.CloseableImage;

/* loaded from: classes22.dex */
public final class EmptyFrescoCallBack implements FrescoCallback {
    @Override // com.bytedance.android.ec.host.api.fresco.FrescoCallback
    public void onFailure(Exception exc) {
    }

    @Override // com.bytedance.android.ec.host.api.fresco.FrescoCallback
    public void onSuccess(DataSource<CloseableReference<CloseableImage>> dataSource) {
        if (dataSource != null) {
            dataSource.close();
        }
    }
}
