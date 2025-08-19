package X;

import android.text.TextUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.util.List;

/* renamed from: X.07x8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2070707x8 {
    public static final boolean LIZ(UrlModel urlModel) {
        String str;
        if (urlModel == null || CollectionUtils.isEmpty(urlModel.getUrlList())) {
            return false;
        }
        List<String> urlList = urlModel.getUrlList();
        if (urlList != null) {
            str = urlList.get(0);
        } else {
            str = null;
        }
        return !TextUtils.isEmpty(str);
    }
}
