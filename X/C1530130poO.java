package X;

import android.webkit.WebResourceResponse;
import com.bytedance.ies.android.rifle.initializer.depend.business.IRifleUrlInterceptor;
import com.bytedance.ies.bullet.kit.resourceloader.config.TaskContext;
import com.bytedance.ies.bullet.service.base.ResourceInfo;
import com.bytedance.ies.bullet.service.base.ResourceType;
import com.bytedance.ies.bullet.service.base.resourceloader.config.IXResourceLoader;
import com.bytedance.ies.bullet.service.base.resourceloader.config.TaskConfig;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0poO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1530130poO extends IXResourceLoader {
    @Override // com.bytedance.ies.bullet.service.base.resourceloader.config.IXResourceLoader
    public final void cancelLoad() {
    }

    @Override // com.bytedance.ies.bullet.service.base.resourceloader.config.IXResourceLoader
    public final ResourceInfo loadSync(ResourceInfo resourceInfo, TaskConfig taskConfig) {
        TaskContext taskContext;
        IRifleUrlInterceptor iRifleUrlInterceptor;
        if (!(!Intrinsics.areEqual(taskConfig.getResTag(), "web")) && (taskContext = taskConfig.getTaskContext()) != null && (iRifleUrlInterceptor = (IRifleUrlInterceptor) taskContext.LIZ(IRifleUrlInterceptor.class)) != null) {
            String string = resourceInfo.getSrcUri().toString();
            Intrinsics.checkExpressionValueIsNotNull(string, "input.srcUri.toString()");
            WebResourceResponse webResourceResponseIntercept = iRifleUrlInterceptor.intercept(string);
            if (webResourceResponseIntercept != null) {
                resourceInfo.setWebResourceResponse(webResourceResponseIntercept);
                resourceInfo.setType(ResourceType.DISK);
                resourceInfo.setFilePath("file://AdWebLoaderMockPath");
                return resourceInfo;
            }
        }
        return null;
    }

    @Override // com.bytedance.ies.bullet.service.base.resourceloader.config.IXResourceLoader
    public final void loadAsync(ResourceInfo resourceInfo, TaskConfig taskConfig, Function1<? super ResourceInfo, Unit> function1, Function1<? super Throwable, Unit> function12) {
        function12.invoke(new Exception("WebOfflineResourceLoader doesn't implement loadAsync"));
    }
}
