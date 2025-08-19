package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lnY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1375850lnY {
    public static String LIZ(String creationId, String maskUUID) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(maskUUID, "maskUUID");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C760700Tlx.LIZ(creationId));
        sb.append(File.separator);
        sb.append("mask_");
        sb.append(maskUUID);
        sb.append(".jpg");
        return StringBuilderCache.release(sb);
    }

    public static String LIZIZ(String creationId, String mosaicUUID) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(mosaicUUID, "mosaicUUID");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C760700Tlx.LIZ(creationId));
        sb.append(File.separator);
        sb.append("mosaic_");
        sb.append(mosaicUUID);
        sb.append(".jpg");
        return StringBuilderCache.release(sb);
    }
}
