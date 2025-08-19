package X;

import com.bytedance.android.live.api.IImageModel;
import java.util.List;

/* renamed from: X.0UdG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C780790UdG {
    public static final String LIZ(IImageModel iImageModel) {
        int size;
        List<String> urls;
        List<String> urls2;
        if (iImageModel != null && (urls2 = iImageModel.getUrls()) != null) {
            size = urls2.size();
        } else {
            size = 0;
        }
        if (size <= 0 || iImageModel == null || (urls = iImageModel.getUrls()) == null) {
            return null;
        }
        return urls.get(0);
    }
}
