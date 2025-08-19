package X;

import com.bytedance.android.live.api.IImageModel;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QB3, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0QB3 {
    public static final String LIZ(IImageModel iImageModel) {
        Intrinsics.checkNotNullParameter(iImageModel, "<this>");
        List<String> urls = iImageModel.getUrls();
        if (urls != null) {
            return urls.get(0);
        }
        return null;
    }
}
