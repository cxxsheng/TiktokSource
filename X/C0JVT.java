package X;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* renamed from: X.0JVT, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0JVT {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        return new Regex("^(http|https|ftp)://.*$").matches(url);
    }
}
