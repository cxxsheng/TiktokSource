package X;

import android.net.Uri;
import android.os.Bundle;
import com.bytedance.ies.bullet.service.schema.utils.SchemaUtilsKt;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Yyr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C896100Yyr {
    public static final List<String> LIZ = CollectionsKt__CollectionsKt.mutableListOf("prerender", "reuse");

    public static Bundle LIZ(Uri srcUri) {
        Intrinsics.checkNotNullParameter(srcUri, "srcUri");
        Bundle bundle = new Bundle();
        for (String str : LIZ) {
            String queryParameterSafely = SchemaUtilsKt.getQueryParameterSafely(srcUri, str);
            if (queryParameterSafely != null) {
                bundle.putString(str, queryParameterSafely);
            }
        }
        return bundle;
    }
}
