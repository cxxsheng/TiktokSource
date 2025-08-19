package X;

import android.webkit.WebResourceResponse;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WAS, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WAS {
    public static final WebResourceResponse LIZ(C0WAR c0war) {
        Intrinsics.checkNotNullParameter(c0war, "<this>");
        return new WebResourceResponse(c0war.getMimeType(), c0war.LIZIZ(), c0war.getStatusCode(), c0war.getReasonPhrase(), c0war.getHeaders(), c0war.getData());
    }
}
