package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditVideoSegment;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

@ABKey("AWEStudioStreamVoiceConversionEnable")
/* renamed from: X.0S07, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0S07 {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(VideoPublishEditModel publishEditModel) {
        boolean z;
        Intrinsics.checkNotNullParameter(publishEditModel, "publishEditModel");
        loop0: while (true) {
            z = true;
            for (EditVideoSegment editVideoSegment : publishEditModel.getPreviewInfo().getVideoList()) {
                if (!z || editVideoSegment.getVideoFileInfo().getDuration() < PageSessionHandleDelay.DEFAULT || editVideoSegment.getVideoFileInfo().getDuration() > 3600000) {
                    z = false;
                }
            }
        }
        if (ABManager.getInstance().getBooleanValue(true, "AWEStudioStreamVoiceConversionEnable", 31744, false) && !C2268221DjV.LIZ().getAccountService().isChildrenMode() && z) {
            return true;
        }
        return false;
    }

    public static boolean LIZIZ(CreationData creationData) {
        boolean z;
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        loop0: while (true) {
            z = true;
            for (InfiniPackData infiniPackData : creationData.getEditorData().getPackData()) {
                if (!z || ((InfiniClipOriginalData) CollectionsKt___CollectionsKt.first((List) infiniPackData.getOriginDataList())).getDuration() < 3000 || ((InfiniClipOriginalData) CollectionsKt___CollectionsKt.first((List) infiniPackData.getOriginDataList())).getDuration() > 3600000) {
                    z = false;
                }
            }
        }
        if (ABManager.getInstance().getBooleanValue(true, "AWEStudioStreamVoiceConversionEnable", 31744, false) && !C2268221DjV.LIZ().getAccountService().isChildrenMode() && z) {
            return true;
        }
        return false;
    }
}
