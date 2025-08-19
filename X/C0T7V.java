package X;

import android.os.Parcelable;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.UploadData;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0T7V, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0T7V {
    /* JADX WARN: Multi-variable type inference failed */
    public static final List<InfiniPackData> LIZ(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        ArrayList arrayList = new ArrayList();
        Pair pairLIZIZ = C0T84.LIZIZ(creationData.getEditorData().getPackData());
        List<C0T85> list = (List) pairLIZIZ.getFirst();
        List<C0T85> list2 = (List) pairLIZIZ.getSecond();
        for (C0T85 c0t85 : list) {
            if (InfiniPackDataReviewerExtKt.LJJJLZIJ((InfiniPackData) c0t85.LIZIZ)) {
                InfiniPackData infiniPackData = (InfiniPackData) C418600GMt.LIZ((Parcelable) c0t85.LIZIZ);
                infiniPackData.getSyntheticData().setImageUploadData(new UploadData.Image("", "", 0, 0, -1, null, null));
                arrayList.add(infiniPackData);
            } else {
                arrayList.add(c0t85.LIZIZ);
            }
        }
        for (C0T85 c0t852 : list2) {
            if (InfiniPackDataReviewerExtKt.LJJJLZIJ((InfiniPackData) c0t852.LIZIZ)) {
                InfiniPackData infiniPackData2 = (InfiniPackData) C418600GMt.LIZ((Parcelable) c0t852.LIZIZ);
                infiniPackData2.getSyntheticData().setVideoUploadData(new UploadData.Video("", "", 0, 0, -1, null, new UploadData.Image("", "", 0, 0, -1, null, null), 0, false, 0, 0, 0, 0));
                arrayList.add(infiniPackData2);
            } else {
                arrayList.add(c0t852.LIZIZ);
            }
        }
        return arrayList;
    }
}
