package com.bytedance.android.ec.host.api.hybrid;

import X.C603460Nev;
import com.bytedance.android.ec.host.api.hybrid.IECAnnieXLynxLifecycle;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public interface IECAnnieXComponent extends IECLiveHybridComponent {

    public static final class DefaultImpls {
        @Deprecated(message = "NotImplemented")
        public static void loadUrl(IECAnnieXComponent iECAnnieXComponent, String url) {
            Intrinsics.checkNotNullParameter(url, "url");
        }

        @Deprecated(message = "NotImplemented")
        public static void registerCrashMonitor(IECAnnieXComponent iECAnnieXComponent) {
        }

        @Deprecated(message = "NotImplemented")
        public static void unRegisterCrashMonitor(IECAnnieXComponent iECAnnieXComponent) {
        }
    }

    void LIZ(String str, IECAnnieXLynxLifecycle.Base base);

    void LIZIZ(byte[] bArr, C603460Nev c603460Nev);

    void LIZJ(String str, String str2, byte[] bArr);

    long getCacheModelCreatedTime();

    long getCacheWebCreatedTime();

    boolean isHitModelCache();

    boolean isHitWebCache();

    @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent
    @Deprecated(message = "NotImplemented")
    void loadUrl(String str);

    @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent
    @Deprecated(message = "NotImplemented")
    void registerCrashMonitor();

    @Override // com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent
    @Deprecated(message = "NotImplemented")
    void unRegisterCrashMonitor();
}
