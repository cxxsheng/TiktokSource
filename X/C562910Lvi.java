package X;

import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.util.List;

/* renamed from: X.0Lvi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C562910Lvi {
    public static final boolean LIZ(UrlModel urlModel) {
        List<String> urlList;
        if (urlModel == null || (urlList = urlModel.getUrlList()) == null || urlList.isEmpty()) {
            return true;
        }
        return false;
    }
}
