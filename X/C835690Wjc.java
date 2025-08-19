package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.util.ArrayList;

/* renamed from: X.0Wjc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C835690Wjc {
    public static final /* synthetic */ int LIZ = 0;

    public static UrlModel LIZ(int i, int i2, String str, String str2) {
        if (str2 == null) {
            return null;
        }
        UrlModel urlModel = new UrlModel();
        urlModel.setHeight(Integer.valueOf(i2));
        urlModel.setWidth(Integer.valueOf(i));
        if (TextUtils.isEmpty(str)) {
            urlModel.setUri(str2);
        } else {
            urlModel.setUri(str);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(str2);
        urlModel.setUrlList(arrayList);
        return urlModel;
    }
}
