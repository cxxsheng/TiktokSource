package com.bytedance.android.ec.hybrid.opt;

import X.C592010N3s;
import X.InterfaceC589760Mxv;
import com.bytedance.android.ec.hybrid.ECHybrid;
import com.bytedance.android.ec.hybrid.data.gecko.HybridForestLoader;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostService;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.forest.Forest;
import com.bytedance.forest.model.RequestParams;
import com.bytedance.ies.xelement.api.IXResourceLoader;
import com.bytedance.ies.xelement.api.XResourceLoadInfo;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS59S1300000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class MallElementResourceLoader implements IXResourceLoader<XResourceLoadInfo> {
    public final boolean LIZ;

    public static final class Companion {

        public static final class MallElementResourceLoadException extends Exception {
            public final String msg;

            public final String getMsg() {
                return this.msg;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public MallElementResourceLoadException(String msg) {
                super(msg);
                Intrinsics.checkNotNullParameter(msg, "msg");
                this.msg = msg;
            }
        }
    }

    public MallElementResourceLoader() {
        InterfaceC589760Mxv iHybridHostAppInfo;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        boolean z = false;
        if (iHybridHostServiceObtainECHostService != null && (iHybridHostAppInfo = iHybridHostServiceObtainECHostService.getIHybridHostAppInfo()) != null && iHybridHostAppInfo.isDebug()) {
            z = true;
        }
        this.LIZ = z;
    }

    @Override // com.bytedance.ies.xelement.api.IXResourceLoader
    public final void loadResource(String resUrl, Function1<? super XResourceLoadInfo, Unit> resolve, Function2<? super Throwable, ? super Boolean, Unit> reject) {
        Intrinsics.checkNotNullParameter(resUrl, "resUrl");
        Intrinsics.checkNotNullParameter(resolve, "resolve");
        Intrinsics.checkNotNullParameter(reject, "reject");
        Lazy lazy = ECMallLogUtil.LIZ;
        C592010N3s c592010N3s = C592010N3s.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("audio tt load resource url is : ");
        sb.append(resUrl);
        ECMallLogUtil.LIZLLL(c592010N3s, StringBuilderCache.release(sb));
        if (resUrl.length() == 0) {
            reject.invoke(new Companion.MallElementResourceLoadException("resUrl is null or empty"), Boolean.valueOf(this.LIZ));
            return;
        }
        Forest liveForest = HybridForestLoader.INSTANCE.getLiveForest();
        if (liveForest != null) {
            liveForest.fetchResourceAsync(resUrl, new RequestParams(null, 1, null), new ALambdaS59S1300000_31(this, (MallElementResourceLoader) resUrl, (String) reject, (Function2<? super Throwable, ? super Boolean, Unit>) resolve, (Function1<? super XResourceLoadInfo, Unit>) 0));
        }
    }
}
