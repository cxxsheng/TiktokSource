package X;

import com.bytedance.android.live.base.model.Extra;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Pp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public abstract class AbstractC21067417Pp {
    public String LJIIIZ(String path, String originPath) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(originPath, "originPath");
        return path;
    }

    public Boolean LJIIJ() {
        return null;
    }

    public C21067617Pr LJIILIIL(String path, C21067617Pr originalRequest) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(originalRequest, "originalRequest");
        return originalRequest;
    }

    public C21067817Pt LJIILJJIL(String path, C21067617Pr request, int i, C21067817Pt error, Extra extra) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(error, "error");
        Intrinsics.checkNotNullParameter(extra, "extra");
        return error;
    }

    public void LJIILL(String path, C21067617Pr request, C12M6 response) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(response, "response");
    }
}
