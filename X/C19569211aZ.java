package X;

import com.ss.android.download.api.DownloadConfigure;
import com.ss.android.download.api.config.DownloadConfigureInterceptor;
import com.ss.android.download.api.config.DownloadEventLogger;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11aZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19569211aZ extends C19569111aY implements DownloadConfigureInterceptor {
    public static final C19569211aZ LIZ = new C19569211aZ();
    public static DownloadEventLogger LIZIZ;

    @Override // com.ss.android.download.api.DownloadConfigure
    public final DownloadConfigure setEventLogger(DownloadEventLogger eventListener) {
        Intrinsics.checkNotNullParameter(eventListener, "eventListener");
        LIZIZ = eventListener;
        return this;
    }

    @Override // com.ss.android.download.api.config.DownloadConfigureInterceptor
    public final boolean shouldIntercept(String str) {
        return Intrinsics.areEqual(str, "pangolin");
    }

    @Override // com.ss.android.download.api.config.DownloadConfigureInterceptor
    public final DownloadConfigure getDownloadConfigure(String str) {
        if (shouldIntercept(str)) {
            return this;
        }
        return null;
    }
}
