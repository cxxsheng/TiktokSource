package X;

import android.util.Size;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lnb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1375880lnb {
    public static final String LIZ(C1375920lnf c1375920lnf) {
        if (c1375920lnf == null) {
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(c1375920lnf.LIZ);
        sb.append('_');
        sb.append(c1375920lnf.LIZLLL);
        return StringBuilderCache.release(sb);
    }

    public static final String LIZIZ(C1375920lnf c1375920lnf) {
        if (c1375920lnf == null) {
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(c1375920lnf.LIZ);
        sb.append('_');
        sb.append(c1375920lnf.LIZJ);
        return StringBuilderCache.release(sb);
    }

    public static final Size LIZJ(Size size, Size sourceResolution) {
        Intrinsics.checkNotNullParameter(size, "<this>");
        Intrinsics.checkNotNullParameter(sourceResolution, "sourceResolution");
        if (size.getWidth() > 0 && size.getHeight() > 0) {
            int width = sourceResolution.getWidth();
            int height = sourceResolution.getHeight();
            if (width > 0 && height > 0) {
                float fMin = Math.min(size.getWidth() / sourceResolution.getWidth(), size.getHeight() / sourceResolution.getHeight());
                if (fMin < 1.0f) {
                    return new Size((int) (sourceResolution.getWidth() * fMin), (int) (sourceResolution.getHeight() * fMin));
                }
                return sourceResolution;
            }
            return size;
        }
        return sourceResolution;
    }

    public static final Size LIZLLL(Size size, int i) {
        Intrinsics.checkNotNullParameter(size, "<this>");
        if (size.getWidth() > 0 && size.getHeight() > 0) {
            if (size.getWidth() > size.getHeight()) {
                if (size.getWidth() > i) {
                    return new Size(i, (size.getHeight() * i) / size.getWidth());
                }
            } else if (size.getHeight() > i) {
                return new Size((size.getWidth() * i) / size.getHeight(), i);
            }
        }
        return size;
    }
}
