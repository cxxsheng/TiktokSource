package X;

import android.webkit.WebResourceResponse;
import com.bytedance.ies.android.rifle.initializer.depend.business.IRifleUrlInterceptor;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pqn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1531620pqn implements IRifleUrlInterceptor {
    public final /* synthetic */ C1555350qT4 LIZ;

    public C1531620pqn(C1555350qT4 c1555350qT4) {
        this.LIZ = c1555350qT4;
    }

    @Override // com.bytedance.ies.android.rifle.initializer.depend.business.IRifleUrlInterceptor
    public final WebResourceResponse intercept(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return this.LIZ.intercept(url);
    }
}
