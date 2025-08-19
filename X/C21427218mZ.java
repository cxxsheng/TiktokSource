package X;

import com.ss.android.ugc.aweme.feed.model.BoxData;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18mZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21427218mZ {
    public final List<BoxData> LIZ;
    public final BoxData LIZIZ;

    public C21427218mZ(BoxData indicatorStartBox, List boxes) {
        Intrinsics.checkNotNullParameter(boxes, "boxes");
        Intrinsics.checkNotNullParameter(indicatorStartBox, "indicatorStartBox");
        this.LIZ = boxes;
        this.LIZIZ = indicatorStartBox;
    }
}
