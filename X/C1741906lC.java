package X;

import android.net.Uri;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06lC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1741906lC {
    public final Uri LIZ;
    public final Uri LIZIZ;
    public boolean LIZJ;

    public final String toString() {
        String string = this.LIZIZ.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public C1741906lC(Uri originUri, Uri finalUri) {
        Intrinsics.checkNotNullParameter(originUri, "originUri");
        Intrinsics.checkNotNullParameter(finalUri, "finalUri");
        this.LIZ = originUri;
        this.LIZIZ = finalUri;
    }
}
