package X;

import com.bytedance.android.sif.utils.SifLogger;
import com.bytedance.ies.bullet.service.base.ResourceInfo;
import com.bytedance.ies.bullet.service.base.resourceloader.config.IXResourceLoader;
import com.bytedance.ies.bullet.service.base.resourceloader.config.TaskConfig;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0poP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1530140poP extends IXResourceLoader {
    @Override // com.bytedance.ies.bullet.service.base.resourceloader.config.IXResourceLoader
    public final void cancelLoad() {
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0071 A[RETURN] */
    @Override // com.bytedance.ies.bullet.service.base.resourceloader.config.IXResourceLoader
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.ies.bullet.service.base.ResourceInfo loadSync(com.bytedance.ies.bullet.service.base.ResourceInfo r6, com.bytedance.ies.bullet.service.base.resourceloader.config.TaskConfig r7) {
        /*
            r5 = this;
            java.lang.String r0 = "input"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "config"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r1 = r7.getResTag()
            java.lang.String r0 = "web"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            r4 = 0
            if (r0 != 0) goto L18
            return r4
        L18:
            com.bytedance.ies.bullet.kit.resourceloader.config.TaskContext r1 = r7.getTaskContext()
            if (r1 == 0) goto L6e
            java.lang.Class<X.0poQ> r0 = X.InterfaceC1530150poQ.class
            java.lang.Object r3 = r1.LIZ(r0)
            X.0poQ r3 = (X.InterfaceC1530150poQ) r3
            if (r3 == 0) goto L6f
            android.net.Uri r0 = r6.getSrcUri()
            java.lang.String r1 = r0.toString()
            java.lang.String r0 = "input.srcUri.toString()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            android.webkit.WebResourceResponse r2 = r3.intercept(r1)
        L39:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "loadSync resource: "
            r1.append(r0)
            if (r2 == 0) goto L6c
            java.io.InputStream r0 = r2.getData()
        L48:
            r1.append(r0)
            java.lang.String r0 = ", interceptor = "
            r1.append(r0)
            r1.append(r3)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "WebOfflineResourceLoader"
            com.bytedance.android.sif.utils.SifLogger.d(r0, r1)
            if (r2 == 0) goto L71
            r6.setWebResourceResponse(r2)
            com.bytedance.ies.bullet.service.base.ResourceType r0 = com.bytedance.ies.bullet.service.base.ResourceType.DISK
            r6.setType(r0)
            java.lang.String r0 = "file://AdWebLoaderMockPath"
            r6.setFilePath(r0)
            return r6
        L6c:
            r0 = r4
            goto L48
        L6e:
            r3 = r4
        L6f:
            r2 = r4
            goto L39
        L71:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1530140poP.loadSync(com.bytedance.ies.bullet.service.base.ResourceInfo, com.bytedance.ies.bullet.service.base.resourceloader.config.TaskConfig):com.bytedance.ies.bullet.service.base.ResourceInfo");
    }

    @Override // com.bytedance.ies.bullet.service.base.resourceloader.config.IXResourceLoader
    public final void loadAsync(ResourceInfo input, TaskConfig config, Function1<? super ResourceInfo, Unit> resolve, Function1<? super Throwable, Unit> reject) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(resolve, "resolve");
        Intrinsics.checkNotNullParameter(reject, "reject");
        SifLogger.d("WebOfflineResourceLoader", "loadAsync reject");
        reject.invoke(new Exception("WebOfflineResourceLoader doesn't implement loadAsync"));
    }
}
