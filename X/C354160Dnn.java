package X;

import com.bytedance.android.ec.model.order.IBuyNowQuery;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Dnn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C354160Dnn {
    public static final /* synthetic */ int LIZ = 0;

    public static Object LIZ(IBuyNowQuery iBuyNowQuery, String fieldName) {
        Intrinsics.checkNotNullParameter(fieldName, "fieldName");
        if (iBuyNowQuery != null) {
            return iBuyNowQuery.getQueryParam(fieldName);
        }
        return null;
    }
}
