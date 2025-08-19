package X;

import android.net.Uri;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.021k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5633021k {
    public static C02G4 LIZ(String str) {
        Uri uri = Uri.parse(str);
        Intrinsics.checkExpressionValueIsNotNull(uri, "Uri.parse(uriString)");
        return new C02G4(uri);
    }
}
