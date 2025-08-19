package X;

import android.text.TextUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.ss.android.ugc.aweme.base.model.UrlModel;

/* renamed from: X.07h9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C1971607h9 {
    public static boolean LIZ(UrlModel urlModel) {
        if (urlModel == null || CollectionUtils.isEmpty(urlModel.getUrlList()) || TextUtils.isEmpty(urlModel.getUrlList().get(0))) {
            return false;
        }
        return true;
    }
}
