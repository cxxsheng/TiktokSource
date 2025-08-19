package X;

import android.webkit.WebView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.bullet.experiments.HostLancetType;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WN4, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WN4 {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final boolean LIZ() {
        return C0WNA.LIZIZ(HostLancetType.BulletLifeCycleLancet);
    }

    @JvmStatic
    public static final boolean LIZIZ(WebView webView, HostLancetType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (webView == null || !C0WNA.LIZIZ(type) || !Intrinsics.areEqual(webView.getTag(R.id.a30), Boolean.TRUE)) {
            return false;
        }
        return true;
    }
}
