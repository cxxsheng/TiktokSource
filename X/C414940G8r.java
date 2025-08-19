package X;

import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0G8r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C414940G8r {
    public static final String LIZ(UrlModel urlModel) {
        Intrinsics.checkNotNullParameter(urlModel, "<this>");
        List<String> urlList = urlModel.getUrlList();
        if (urlList != null) {
            return (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList);
        }
        return null;
    }
}
