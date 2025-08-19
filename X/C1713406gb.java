package X;

import android.content.DialogInterface;
import android.net.Uri;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06gb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1713406gb {
    public final Uri LIZ;
    public final int LIZIZ;
    public final DialogInterface.OnDismissListener LIZJ;

    public C1713406gb(Uri uri, int i, DialogInterface.OnDismissListener onDismissListener) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        this.LIZ = uri;
        this.LIZIZ = i;
        this.LIZJ = onDismissListener;
    }
}
