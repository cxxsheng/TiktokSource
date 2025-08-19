package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.backends.pipeline.info.ImageOriginListener;
import java.util.LinkedHashMap;

/* renamed from: X.0d4j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1040540d4j implements ImageOriginListener {
    public final String LIZ;
    public final boolean LIZIZ = false;

    public C1040540d4j(String str) {
        this.LIZ = str;
    }

    @Override // com.facebook.drawee.backends.pipeline.info.ImageOriginListener
    public final void onImageLoaded(String str, int i, boolean z) {
        boolean z2;
        String strRelease = this.LIZ;
        boolean z3 = this.LIZIZ;
        if (z) {
            if (z3) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strRelease);
                sb.append("_comment_feed");
                strRelease = StringBuilderCache.release(sb);
            }
            if (i != 2) {
                z2 = true;
            } else {
                z2 = false;
            }
            C1040630d4s c1040630d4s = (C1040630d4s) ((LinkedHashMap) C1040620d4r.LIZ).get(strRelease);
            if (c1040630d4s != null) {
                c1040630d4s.LJIIJ = z2;
            }
        }
    }
}
