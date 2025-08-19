package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.util.ArrayList;

/* renamed from: X.0Jhd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C503220Jhd {
    public static UrlModel LIZ(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        UrlModel urlModel = new UrlModel();
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        urlModel.setUrlList(arrayList);
        return urlModel;
    }
}
