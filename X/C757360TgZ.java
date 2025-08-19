package X;

import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.cut_ui.MediaItem;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TgZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C757360TgZ {
    public static final C757760ThD LIZ(MediaItem mediaItem) {
        int i;
        Intrinsics.checkNotNullParameter(mediaItem, "<this>");
        String str = mediaItem.p;
        if (Intrinsics.areEqual(str, UGCMonitor.TYPE_PHOTO)) {
            i = 0;
        } else {
            Intrinsics.areEqual(str, UGCMonitor.TYPE_VIDEO);
            i = 1;
        }
        return new C757760ThD(mediaItem.l, i, mediaItem.i * mediaItem.j);
    }
}
