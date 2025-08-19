package com.bytedance.android.ec.core.clientai.feature.cloud;

import X.C1880880yw7;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.POST;
import io.reactivex.Observable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;

/* loaded from: classes32.dex */
public interface CloudFeatureCenterAPI {
    public static final Companion LIZ = Companion.LIZ;

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<CloudFeatureCenterAPI> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(5));
    }

    @POST("/feature_center/api/v1/report")
    Observable<C1880880yw7> uploadFeature(@Body UploadFeatureRequest uploadFeatureRequest);
}
