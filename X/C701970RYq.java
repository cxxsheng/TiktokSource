package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditPageModelExtension;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditPreviewInfo;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditVideoSegment;
import java.util.Arrays;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RYq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C701970RYq {
    public final int LIZ;
    public final int LIZIZ;
    public final long LIZJ;
    public final long LIZLLL;

    public final EditPreviewInfo LIZ(EditVideoSegment data) {
        Intrinsics.checkNotNullParameter(data, "data");
        EditPreviewInfo editPreviewInfo = new EditPreviewInfo(CollectionsKt__CollectionsKt.mutableListOf(data), this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, EditPageModelExtension.LIZIZ());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[SingleVideoEditPreviewInfoFactory] previewSize: ");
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

    public C701970RYq(int i, int i2, int i3) {
        i = (i3 & 1) != 0 ? 0 : i;
        i2 = (i3 & 2) != 0 ? 0 : i2;
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = 0L;
        this.LIZLLL = 0L;
    }
}
