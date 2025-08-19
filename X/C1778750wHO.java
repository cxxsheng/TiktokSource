package X;

import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.ugc.aweme.pixelplastic.MediaItem;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wHO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1778750wHO {
    public static final boolean LIZ(MediaItem mediaItem) {
        Intrinsics.checkNotNullParameter(mediaItem, "<this>");
        return Intrinsics.areEqual(mediaItem.getType(), UGCMonitor.TYPE_PHOTO);
    }
}
