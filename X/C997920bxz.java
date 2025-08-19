package X;

import com.ss.android.ugc.aweme.share.command.UrlStruct;
import java.util.List;

/* renamed from: X.0bxz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C997920bxz {
    public static final C2226908hE LIZ(UrlStruct urlStruct) {
        List<String> urlListImpl;
        if (urlStruct != null && (urlListImpl = urlStruct.getUrlListImpl()) != null) {
            String uriImpl = urlStruct.getUriImpl();
            if (uriImpl == null) {
                uriImpl = "";
            }
            return new C2226908hE(uriImpl, urlListImpl);
        }
        return null;
    }
}
