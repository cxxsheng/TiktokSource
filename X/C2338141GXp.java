package X;

import android.webkit.WebView;
import java.util.WeakHashMap;

/* renamed from: X.1GXp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2338141GXp implements InterfaceC2338471GYw {
    public final /* synthetic */ WebView LIZ;
    public final /* synthetic */ C1GXY LIZIZ;

    public final String LIZ() {
        C1GXZ c1gxzLJJIFFI = this.LIZIZ.LJJIFFI(this.LIZ);
        if (c1gxzLJJIFFI != null) {
            return c1gxzLJJIFFI.LIZ.LIZ;
        }
        C2338081GXj c2338081GXj = this.LIZIZ.LIZ;
        return (String) ((WeakHashMap) c2338081GXj.LIZ).get(this.LIZ);
    }

    public C2338141GXp(C1GXY c1gxy, WebView webView) {
        this.LIZIZ = c1gxy;
        this.LIZ = webView;
    }
}
