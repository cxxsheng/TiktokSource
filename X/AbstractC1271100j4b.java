package X;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0j4b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public abstract class AbstractC1271100j4b {
    public abstract Intent LIZ(Context context, Intent intent, Uri uri, String str, String str2, String str3, boolean z);

    public abstract String LIZIZ(Uri uri);

    public abstract String LIZJ();

    public void LIZLLL(Context context, Uri uri, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
    }

    public boolean LJ() {
        return this instanceof C938090aPU;
    }

    public abstract boolean LJFF(Intent intent, Uri uri, String str, String str2, String str3);

    public void LJI(String str) {
    }
}
