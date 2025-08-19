package X;

import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.imagex.ImageSettings;
import com.bytedance.android.ec.core.imagex.SimpleDiskCachedFileDataSubscriber$handleResultWithCoroutine$1;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.binaryresource.BinaryResource;
import com.facebook.binaryresource.FileBinaryResource;
import com.facebook.cache.common.CacheKey;
import com.facebook.datasource.BaseDataSubscriber;
import com.facebook.datasource.DataSource;
import com.facebook.imagepipeline.cache.DefaultCacheKeyFactory;
import com.facebook.imagepipeline.core.ImagePipelineFactory;
import com.facebook.imagepipeline.request.ImageRequest;
import java.io.File;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* renamed from: X.0L4q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC541290L4q extends BaseDataSubscriber<Void> {
    public final ImageRequest LIZ;
    public final C1886380z4z LIZIZ;

    public abstract void LIZ(File file);

    @Override // com.facebook.datasource.BaseDataSubscriber
    public final void onFailureImpl(DataSource<Void> dataSource) {
        try {
            Boolean boolValueOf = null;
            LIZ(null);
            if (dataSource != null) {
                boolValueOf = Boolean.valueOf(dataSource.close());
            }
            Result.m1866constructorimpl(boolValueOf);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ima2.sim11", "ofai1imp", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // com.facebook.datasource.BaseDataSubscriber
    public final void onNewResultImpl(DataSource<Void> dataSource) {
        File file;
        BinaryResource resource;
        File file2;
        Object objCreateFailure;
        if (dataSource != null && dataSource.isFinished()) {
            ImageSettings.INSTANCE.getClass();
            int iIntValue = ((Number) ImageSettings.LJIILLIIL.getValue()).intValue();
            if (iIntValue != 1) {
                if (iIntValue != 2) {
                    if (iIntValue != 3) {
                        try {
                            LIZ(null);
                            objCreateFailure = Boolean.valueOf(dataSource.close());
                            Result.m1866constructorimpl(objCreateFailure);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ima2.sim11", "oneresimp", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                        Result.m1865boximpl(objCreateFailure);
                        return;
                    }
                    BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new SimpleDiskCachedFileDataSubscriber$handleResultWithCoroutine$1(this, dataSource, null), 2, null);
                    return;
                }
                try {
                    CacheKey encodedCacheKey = DefaultCacheKeyFactory.getInstance().getEncodedCacheKey(this.LIZ, this.LIZIZ);
                    System.currentTimeMillis();
                    do {
                        resource = ImagePipelineFactory.getInstance().getMainFileCache().getResource(encodedCacheKey);
                        if (resource != null) {
                            break;
                        } else {
                            resource = ImagePipelineFactory.getInstance().getSmallImageFileCache().getResource(encodedCacheKey);
                        }
                    } while (resource == null);
                    if ((resource instanceof FileBinaryResource) && (file2 = ((FileBinaryResource) resource).getFile()) != null && file2.exists()) {
                        LIZ(file2);
                    } else {
                        LIZ(null);
                    }
                    Result.m1866constructorimpl(Boolean.valueOf(dataSource.close()));
                    return;
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ima2.sim11", "hreswwai", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th2));
                    return;
                }
            }
            try {
                System.currentTimeMillis();
                CacheKey encodedCacheKey2 = DefaultCacheKeyFactory.getInstance().getEncodedCacheKey(this.LIZ, this.LIZIZ);
                BinaryResource resource2 = ImagePipelineFactory.getInstance().getMainFileCache().getResource(encodedCacheKey2);
                if (resource2 == null) {
                    resource2 = ImagePipelineFactory.getInstance().getSmallImageFileCache().getResource(encodedCacheKey2);
                }
                if ((resource2 instanceof FileBinaryResource) && (file = ((FileBinaryResource) resource2).getFile()) != null && file.exists()) {
                    LIZ(file);
                } else {
                    LIZ(null);
                }
                Result.m1866constructorimpl(Boolean.valueOf(dataSource.close()));
            } catch (Throwable th3) {
                CatcherTrace.reportThrowable(th3, "c.b.a.e.co.ima2.sim11", "hresdef", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th3));
            }
        }
    }

    public AbstractC541290L4q(ImageRequest imageRequest, C1886380z4z c1886380z4z) {
        Intrinsics.checkNotNullParameter(imageRequest, "imageRequest");
        this.LIZ = imageRequest;
        this.LIZIZ = c1886380z4z;
    }
}
