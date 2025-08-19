package X;

import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* renamed from: X.0FpB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C405980FpB {
    public static final String LIZ(UrlModel urlModel) {
        List<String> urlList;
        if (urlModel != null && (urlList = urlModel.getUrlList()) != null) {
            return CollectionsKt___CollectionsKt.joinToString$default(urlList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
        }
        return null;
    }
}
