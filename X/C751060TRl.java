package X;

import com.ss.android.ugc.aweme.common.VideoImageExtractBean;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditVideoSegment;
import com.ss.android.ugc.aweme.shortvideo.edit.model.VideoCutInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TRl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C751060TRl {
    public static final VideoImageExtractBean LIZ(EditVideoSegment editVideoSegment) {
        Intrinsics.checkNotNullParameter(editVideoSegment, "<this>");
        VideoCutInfo videoCutInfo = editVideoSegment.getVideoCutInfo();
        if (videoCutInfo != null) {
            return new VideoImageExtractBean(editVideoSegment.getVideoPath(), videoCutInfo.getStart(), videoCutInfo.getEnd() - videoCutInfo.getStart());
        }
        return new VideoImageExtractBean(editVideoSegment.getVideoPath(), 0L, editVideoSegment.getVideoFileInfo().getDuration());
    }
}
