package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditPreviewInfo;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditVideoSegment;
import com.ss.android.ugc.aweme.shortvideo.edit.model.PhotoSegment;
import com.ss.android.ugc.aweme.shortvideo.edit.model.VideoFileInfo;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SaC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C727930SaC {
    public final int LIZ;

    public C727930SaC(int i) {
        this.LIZ = i;
    }

    public final EditPreviewInfo LIZ(PhotoSegment data) {
        Intrinsics.checkNotNullParameter(data, "data");
        EditPreviewInfo editPreviewInfoLIZ = new C701970RYq(0, 0, 15).LIZ(new EditVideoSegment(data.getPath(), null, new VideoFileInfo(data.getWidth(), data.getHeight(), this.LIZ, 30, 0, -1, -1, -1, 30, false, 0, 0)));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[PhotoVideoEditPreviewInfoFactory] previewSize: ");
        sb.append(editPreviewInfoLIZ.getPreviewWidth());
        sb.append('x');
        sb.append(editPreviewInfoLIZ.getPreviewHeight());
        sb.append(", srcWidthArray: ");
        String string = Arrays.toString(editPreviewInfoLIZ.getTotalVideoWidth());
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        sb.append(string);
        sb.append(", srcHeightArray: ");
        String string2 = Arrays.toString(editPreviewInfoLIZ.getTotalVideoHeight());
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        sb.append(string2);
        C756600TfL.LIZLLL(StringBuilderCache.release(sb));
        return editPreviewInfoLIZ;
    }
}
