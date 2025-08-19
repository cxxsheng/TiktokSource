package X;

import com.bytedance.ies.cutsame.util.Size;
import com.ss.android.ugc.aweme.videoquality.model.CompileConfigResolution;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IA0, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1IA0 {
    public static CompileConfigResolution LIZ(Size srcSize, CompileConfigResolution maxSize) {
        Intrinsics.checkNotNullParameter(srcSize, "srcSize");
        Intrinsics.checkNotNullParameter(maxSize, "maxSize");
        int width = srcSize.height * maxSize.getWidth();
        int height = maxSize.getHeight();
        int i = srcSize.width;
        if (width > height * i) {
            if (srcSize.height <= maxSize.getHeight()) {
                return new CompileConfigResolution((srcSize.height * maxSize.getWidth()) / maxSize.getHeight(), srcSize.height);
            }
        } else if (i <= maxSize.getWidth()) {
            int i2 = srcSize.width;
            return new CompileConfigResolution(i2, (maxSize.getHeight() * i2) / maxSize.getWidth());
        }
        return maxSize;
    }
}
