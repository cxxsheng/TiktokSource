package X;

import android.net.Uri;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;

/* renamed from: X.022G, reason: invalid class name */
/* loaded from: classes.dex */
public final class C022G {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final List<String> LIZ(String str) {
        if (str != null && str.length() > 0) {
            return Uri.parse(str).getPathSegments();
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }
}
