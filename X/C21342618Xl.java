package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18Xl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21342618Xl implements InterfaceC21342018Xf {
    public static final /* synthetic */ int LIZJ = 0;
    public final String LIZ;
    public final String LIZIZ;

    @Override // X.InterfaceC21342018Xf
    public final String getDownloadUrl() {
        return this.LIZ;
    }

    @Override // X.InterfaceC21342018Xf
    public final String getKey() {
        return this.LIZIZ;
    }

    public final String LIZ() {
        String strLJIILJJIL = C21342318Xi.LJIILJJIL(this.LIZIZ);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strLJIILJJIL);
        sb.append("unzip");
        String strRelease = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullExpressionValue(strRelease, "getUnzipFolder(SplashAdU…etResourceLocalPath(uri))");
        return strRelease;
    }

    public final boolean LIZIZ() {
        if (this.LIZ.length() > 0 && this.LIZIZ.length() > 0) {
            return true;
        }
        return false;
    }

    public C21342618Xl(String url, String uri) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(uri, "uri");
        this.LIZ = url;
        this.LIZIZ = uri;
    }
}
