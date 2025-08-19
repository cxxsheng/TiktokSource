package X;

import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.OrientationType;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Wwz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C843980Wwz {
    public int LIZ;
    public int LIZIZ;

    public final String LIZ(OrientationType videoOrientation) {
        int i;
        Intrinsics.checkNotNullParameter(videoOrientation, "videoOrientation");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NoteContainerFragment_");
        sb.append(videoOrientation.name());
        if (videoOrientation.getInFullScreen()) {
            i = this.LIZIZ;
        } else {
            i = this.LIZ;
        }
        sb.append(i);
        return StringBuilderCache.release(sb);
    }
}
