package X;

import android.graphics.PointF;
import android.graphics.RectF;
import com.ss.android.ugc.aweme.services.external.ScanBox;
import com.ss.android.ugc.aweme.services.external.ScanCenter;
import com.ss.android.ugc.aweme.services.external.ScanResultCrop;
import com.ss.android.ugc.aweme.shortvideo.scan.result.CommonScanItem;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RLe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C698470RLe {
    public static final ScanResultCrop LIZ(CommonScanItem commonScanItem) {
        ScanCenter scanCenter;
        Intrinsics.checkNotNullParameter(commonScanItem, "<this>");
        String id = commonScanItem.getId();
        int track_id = commonScanItem.getTrack_id();
        RectF box = commonScanItem.getBox();
        Intrinsics.checkNotNullParameter(box, "<this>");
        ScanBox scanBox = new ScanBox(box.left, box.top, box.right, box.bottom);
        PointF center = commonScanItem.getCenter();
        if (center != null) {
            scanCenter = new ScanCenter(center.x, center.y);
        } else {
            scanCenter = null;
        }
        double prob = commonScanItem.getProb();
        String label = commonScanItem.getLabel();
        if (label == null) {
            label = "";
        }
        return new ScanResultCrop(id, track_id, scanBox, scanCenter, prob, label, commonScanItem.getSpecies(), 0, commonScanItem.getLabelId(), commonScanItem.getWikiId());
    }
}
