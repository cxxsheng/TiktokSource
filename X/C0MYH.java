package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MYH, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MYH {
    @JvmStatic
    public static final void LIZ(UrlModel urlModel) {
        Intrinsics.checkNotNullParameter(urlModel, "urlModel");
        List<String> urlList = urlModel.getUrlList();
        if (urlList != null && urlList.size() >= 3) {
            int size = urlList.size();
            int i = size / 2;
            for (int i2 = 0; i2 < i; i2++) {
                Collections.swap(urlList, i2, (size - 2) - i2);
            }
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("urlList=");
        sb.append(urlList);
        IMLog.LIZJ(StringBuilderCache.release(sb));
    }
}
