package X;

import com.ss.android.ugc.aweme.experiment.AIGCSyncEffectShootWayBlockList;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import kotlin.collections.ArraysKt___ArraysKt;

/* renamed from: X.0R3c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C693770R3c {
    public static final boolean LIZ(ShortVideoContext shortVideoContext) {
        EditReportModel editReportModel;
        String shootWay;
        if (shortVideoContext == null || (editReportModel = shortVideoContext.getEditReportModel()) == null || (shootWay = editReportModel.getShootWay()) == null) {
            return false;
        }
        return ArraysKt___ArraysKt.contains((String[]) AIGCSyncEffectShootWayBlockList.LIZIZ.getValue(), shootWay);
    }
}
