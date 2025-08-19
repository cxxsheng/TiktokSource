package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.mvtheme.MvCreateVideoData;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditPreviewInfo;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditVideoSegment;
import com.ss.android.ugc.aweme.shortvideo.edit.model.VideoFileInfo;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RYm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C701930RYm {
    public final int LIZ;
    public final int LIZIZ;

    public final EditPreviewInfo LIZ(MvCreateVideoData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        C701970RYq c701970RYq = new C701970RYq(0, 0, 15);
        String contactVideoPath = data.contactVideoPath;
        Intrinsics.checkNotNullExpressionValue(contactVideoPath, "contactVideoPath");
        EditPreviewInfo editPreviewInfoLIZ = c701970RYq.LIZ(new EditVideoSegment(contactVideoPath, null, new VideoFileInfo(this.LIZ, this.LIZIZ, 0L, 30, 0, -1, -1, -1, 30, false, 0, 0)));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[MvThemeVideoEditPreviewInfoFactory] previewSize: ");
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

    public C701930RYm(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
