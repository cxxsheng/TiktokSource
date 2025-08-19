package X;

import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.util.Collections;
import java.util.List;

/* renamed from: X.08hI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2227308hI {
    public static C2226908hE LIZ(UrlModel urlModel) {
        if (urlModel == null) {
            return new C2226908hE("", Collections.emptyList());
        }
        return new C2226908hE(urlModel.getUri(), urlModel.getUrlList());
    }

    public static UrlModel LIZJ(String str, List<String> list) {
        UrlModel urlModel = new UrlModel();
        urlModel.setUri(str);
        urlModel.setUrlList(list);
        return urlModel;
    }

    public static C2226908hE LIZIZ(UrlModel urlModel, boolean z) {
        if (urlModel == null) {
            return new C2226908hE("", Collections.emptyList());
        }
        return new C2226908hE(urlModel.getUri(), urlModel.getUrlList(), z);
    }
}
