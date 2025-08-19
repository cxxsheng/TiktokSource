package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditPageModelExtension;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditPreviewInfo;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditVideoSegment;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RYr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C701980RYr {
    public final int LIZ;
    public final int LIZIZ;
    public final long LIZJ;
    public final long LIZLLL;

    public final EditPreviewInfo LIZ(List<? extends EditVideoSegment> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        EditPreviewInfo editPreviewInfo = new EditPreviewInfo(new ArrayList(), this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, EditPageModelExtension.LIZIZ());
        if (!data.isEmpty()) {
            editPreviewInfo.getVideoList().addAll(data);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[MultiVideoEditPreviewInfoFactory] previewSize: ");
            sb.append(this.LIZ);
            sb.append('x');
            sb.append(this.LIZIZ);
            sb.append(", srcWidthArray: ");
            String string = Arrays.toString(editPreviewInfo.getTotalVideoWidth());
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            sb.append(string);
            sb.append(", srcHeightArray: ");
            String string2 = Arrays.toString(editPreviewInfo.getTotalVideoHeight());
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            sb.append(string2);
            C756600TfL.LIZLLL(StringBuilderCache.release(sb));
            return editPreviewInfo;
        }
        throw new IllegalArgumentException("segments must not be NullOrEmpty");
    }

    public /* synthetic */ C701980RYr(int i, int i2, int i3) {
        this((i3 & 1) != 0 ? 0 : i, (i3 & 2) != 0 ? 0 : i2, 0L, 0L);
    }

    public C701980RYr(int i, int i2, long j, long j2) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = j;
        this.LIZLLL = j2;
    }
}
