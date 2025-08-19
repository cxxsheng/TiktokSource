package com.bytedance.android.ec.common.api.image;

import android.graphics.drawable.Animatable;
import com.facebook.datasource.DataSubscriber;
import com.facebook.imagepipeline.request.ImageRequest;
import java.util.Map;
import java.util.concurrent.Executor;

/* loaded from: classes32.dex */
public interface IECImageOptService {
    void initMainHandlerOptConfig();

    boolean notifyDataSubscriber(DataSubscriber<?> dataSubscriber, Executor executor, boolean z, boolean z2, Object obj);

    void onFinalImageSet(String str, Object obj, Animatable animatable, ImageRequest imageRequest, Map<?, ?> map);
}
