package X;

import com.bytedance.android.live.base.model.ImageModel;
import java.util.List;

/* renamed from: X.0aeg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C947510aeg {
    public static String LIZ(ImageModel imageModel) {
        List<String> list;
        List<String> list2;
        String str;
        if (imageModel == null || (list = imageModel.mUrls) == null || list.size() <= 0 || imageModel == null || (list2 = imageModel.mUrls) == null || (str = list2.get(0)) == null) {
            return "";
        }
        return str;
    }
}
