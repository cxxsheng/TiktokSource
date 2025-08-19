package X;

import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11Aa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19498111Aa {
    public static boolean LIZ(UrlModel urlModel, UrlModel urlModel2) {
        if (Intrinsics.areEqual(urlModel, urlModel2)) {
            return true;
        }
        List<String> urlList = null;
        if (urlModel != null) {
            if (urlModel.getUri() != null && urlModel2.getUri() != null) {
                return Intrinsics.areEqual(urlModel.getUri(), urlModel2.getUri());
            }
            if (urlModel != null) {
                urlList = urlModel.getUrlList();
            }
        }
        if (urlList == null || urlModel2.getUrlList() == null) {
            return false;
        }
        List<String> urlList2 = urlModel.getUrlList();
        Intrinsics.checkNotNull(urlList2);
        List<String> another = urlModel2.getUrlList();
        Intrinsics.checkNotNull(another);
        TransmitHandler transmitHandler = C395360FVj.LIZ;
        Intrinsics.checkNotNullParameter(urlList2, "<this>");
        Intrinsics.checkNotNullParameter(another, "another");
        if (urlList2.size() == another.size()) {
            int size = urlList2.size();
            for (int i = 0; i < size; i++) {
                if (Intrinsics.areEqual(urlList2.get(i), another.get(i))) {
                }
            }
            return true;
        }
        return false;
    }
}
