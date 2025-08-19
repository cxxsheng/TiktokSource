package X;

import android.net.Uri;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CVT, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1CVT {
    public final Uri LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public final String toString() {
        StringBuilder sb = new StringBuilder("NavDeepLinkRequest{");
        if (this.LIZ != null) {
            sb.append(" uri=");
            sb.append(String.valueOf(this.LIZ));
        }
        if (this.LIZIZ != null) {
            sb.append(" action=");
            sb.append(this.LIZIZ);
        }
        if (this.LIZJ != null) {
            sb.append(" mimetype=");
            sb.append(this.LIZJ);
        }
        sb.append(" }");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "sb.toString()");
        return string;
    }

    public C1CVT(Uri uri, String str, String str2) {
        this.LIZ = uri;
        this.LIZIZ = str;
        this.LIZJ = str2;
    }
}
