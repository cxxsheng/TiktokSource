package X;

import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FWk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C395630FWk {
    public static final String LIZ(UrlModel urlModel) {
        String str;
        Intrinsics.checkNotNullParameter(urlModel, "<this>");
        List<String> urlList = urlModel.getUrlList();
        if (urlList == null || (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList)) == null) {
            return "";
        }
        return str;
    }
}
