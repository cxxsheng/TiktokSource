package X;

import com.bytedance.android.annie.api.resource.AnnieResType;
import com.bytedance.android.annie.service.resource.RequestConfig;
import com.bytedance.forest.model.RequestOperation;
import com.bytedance.forest.model.RequestParams;
import com.bytedance.forest.model.Response;
import com.bytedance.forest.model.Scene;
import com.bytedance.forest.pollyfill.NetWorker;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0pvD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1534360pvD extends AbstractC1534390pvG {
    public final Function1<C1531470pqY, Unit> LIZ;
    public final RequestOperation LIZIZ;

    @Override // X.AbstractC1534390pvG
    public final void LIZ() {
        RequestOperation requestOperation = this.LIZIZ;
        if (requestOperation != null) {
            requestOperation.LIZ();
        }
    }

    @Override // X.AbstractC1534390pvG
    public final C1531460pqX LIZIZ() {
        Response responseExecute;
        RequestOperation requestOperation = this.LIZIZ;
        if (requestOperation != null && (responseExecute = requestOperation.execute()) != null) {
            return new C1531460pqX(responseExecute);
        }
        return null;
    }

    public static RequestParams LIZJ(RequestConfig requestConfig) {
        Scene scene;
        boolean z;
        switch (C1534410pvI.LIZ[requestConfig.LIZ.ordinal()]) {
            case 1:
                scene = Scene.WEB_MAIN_DOCUMENT;
                break;
            case 2:
                scene = Scene.WEB_CHILD_RESOURCE;
                break;
            case 3:
                scene = Scene.LYNX_TEMPLATE;
                break;
            case 4:
                scene = Scene.LYNX_CHILD_RESOURCE;
                break;
            case 5:
                scene = Scene.LYNX_IMAGE;
                break;
            case 6:
                scene = Scene.PRELOAD_CONFIG;
                break;
            case 7:
                scene = Scene.LYNX_FONT;
                break;
            default:
                scene = Scene.OTHER;
                break;
        }
        RequestParams requestParams = new RequestParams(scene);
        requestParams.setDisableOffline(requestConfig.LIZIZ);
        requestParams.setEnableMemoryCache(Boolean.valueOf(requestConfig.LIZJ));
        if (requestConfig.LIZJ && requestConfig.LIZ != AnnieResType.LYNX_IMAGE) {
            z = true;
        } else {
            z = false;
        }
        requestParams.LIZLLL = z;
        requestParams.setDisableCdn(requestConfig.LIZLLL);
        requestParams.setCheckGeckoFileAvailable(requestConfig.LJ);
        requestParams.LJFF = requestConfig.LJFF;
        requestParams.LJIILIIL = requestConfig.LJI;
        requestParams.LJIIJ = requestConfig.LJII;
        requestParams.setDisableBuiltin(requestConfig.LJIIIIZZ);
        requestParams.LIZIZ().putAll(requestConfig.LIZ());
        requestParams.LJIILL = requestConfig.LJIIJ;
        if (requestConfig.LJIIJJI) {
            requestParams.LJIILLIIL = NetWorker.TTNet;
        }
        return requestParams;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C1534360pvD(java.lang.String r6, com.bytedance.android.annie.service.resource.RequestConfig r7, kotlin.jvm.functions.Function1<? super X.C1531470pqY, kotlin.Unit> r8) {
        /*
            r5 = this;
            java.lang.String r0 = "url"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "requestConfig"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            r5.<init>()
            r5.LIZ = r8
            if (r8 != 0) goto L26
            com.bytedance.forest.Forest r2 = com.bytedance.android.annie.resource.ForestLoader.LIZ()
            if (r2 == 0) goto L40
            java.lang.String r1 = com.bytedance.android.annie.resource.ResourceLoaderHelper.LIZ(r6)
            com.bytedance.forest.model.RequestParams r0 = LIZJ(r7)
            com.bytedance.forest.model.RequestOperation r0 = r2.createSyncRequest(r1, r0)
        L23:
            r5.LIZIZ = r0
            return
        L26:
            com.bytedance.forest.Forest r4 = com.bytedance.android.annie.resource.ForestLoader.LIZ()
            if (r4 == 0) goto L40
            java.lang.String r3 = com.bytedance.android.annie.resource.ResourceLoaderHelper.LIZ(r6)
            com.bytedance.forest.model.RequestParams r2 = LIZJ(r7)
            kotlin.jvm.internal.ALambdaS915S0100000_31 r1 = new kotlin.jvm.internal.ALambdaS915S0100000_31
            r0 = 30
            r1.<init>(r5, r0)
            com.bytedance.forest.model.RequestOperation r0 = r4.fetchResourceAsync(r3, r2, r1)
            goto L23
        L40:
            r0 = 0
            goto L23
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1534360pvD.<init>(java.lang.String, com.bytedance.android.annie.service.resource.RequestConfig, kotlin.jvm.functions.Function1):void");
    }
}
