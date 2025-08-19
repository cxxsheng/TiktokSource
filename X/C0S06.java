package X;

import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditVideoSegment;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0S06, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0S06 {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(VideoPublishEditModel publishEditModel) {
        Intrinsics.checkNotNullParameter(publishEditModel, "publishEditModel");
        Iterator<T> it = publishEditModel.getPreviewInfo().getVideoList().iterator();
        long duration = 0;
        while (it.hasNext()) {
            duration += ((EditVideoSegment) it.next()).getVideoFileInfo().getDuration();
        }
        if (!C2268221DjV.LIZ().getAccountService().isChildrenMode() && duration <= 900000) {
            return true;
        }
        return false;
    }

    public static boolean LIZIZ(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        long duration = 0;
        while (creationData.getEditorData().getPackData().iterator().hasNext()) {
            duration += ((InfiniClipOriginalData) CollectionsKt___CollectionsKt.first((List) ((InfiniPackData) r2.next()).getOriginDataList())).getDuration();
        }
        if (!C2268221DjV.LIZ().getAccountService().isChildrenMode() && duration <= 900000) {
            return true;
        }
        return false;
    }
}
