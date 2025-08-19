package Y;

import X.C08VT;
import X.C0RXG;
import X.C0RXH;
import X.C706320RgR;
import X.C706340RgT;
import X.C706350RgU;
import X.C706360RgV;
import X.C706380RgX;
import X.C706390RgY;
import android.app.Activity;
import android.content.ComponentName;
import android.content.Intent;
import android.os.Parcelable;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.ecommerce.edit.ECommerceVideoPreviewActivity;
import com.ss.android.ugc.aweme.ecommerce.edit.next.ECommerceEditPreviewInfo;
import com.ss.android.ugc.aweme.ecommerce.edit.next.ECommerceEditVideoSegment;
import com.ss.android.ugc.aweme.ecommerce.edit.next.ECommerceVideoCutInfo;
import com.ss.android.ugc.aweme.ecommerce.edit.next.ECommerceVideoFileInfo;
import com.ss.android.ugc.aweme.ecommerce.im.edit.ECommerceIMVideoPreviewActivity;
import com.ss.android.ugc.aweme.ecommerce.im.edit.next.ECommerceIMEditPreviewInfo;
import com.ss.android.ugc.aweme.ecommerce.im.edit.next.ECommerceIMEditVideoSegment;
import com.ss.android.ugc.aweme.ecommerce.im.edit.next.ECommerceIMVideoCutInfo;
import com.ss.android.ugc.aweme.ecommerce.im.edit.next.ECommerceIMVideoFileInfo;
import com.ss.android.ugc.aweme.shortvideo.CameraComponentModel;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoRecordData;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoSegmentRecordData;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoStatusRecordData;
import com.ss.android.vesdk.VEUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public class AObjectS296S0000000_16 implements C08VT {
    public final int $t;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
        }
    }

    public AObjectS296S0000000_16(int i) {
        this.$t = i;
    }

    public static final void onChanged$0(AObjectS296S0000000_16 aObjectS296S0000000_16, Object obj) {
        boolean booleanExtra;
        ECommerceVideoFileInfo eCommerceVideoFileInfo;
        ECommerceEditPreviewInfo eCommerceEditPreviewInfo;
        int i;
        Intent intent;
        C0RXH t2 = (C0RXH) obj;
        Intrinsics.checkNotNullParameter(t2, "t");
        C0RXH c0rxh = new C706320RgR(t2).LIZ;
        Activity activity = c0rxh.LIZ;
        CameraComponentModel cameraComponentModel = c0rxh.LIZLLL;
        MultiEditVideoStatusRecordData multiEditVideoStatusRecordData = c0rxh.LJI;
        String str = c0rxh.LJII;
        String str2 = c0rxh.LJIIIIZZ;
        Intent intent2 = new Intent(activity, (Class<?>) ECommerceVideoPreviewActivity.class);
        if (multiEditVideoStatusRecordData != null) {
            multiEditVideoStatusRecordData.originalSegments = cameraComponentModel.LIZ();
            multiEditVideoStatusRecordData.setMultiEditRetake(false);
            multiEditVideoStatusRecordData.originalMusicStart = cameraComponentModel.f12347t;
            intent2.putExtra("extra_template_multi_edit_video_data", (Parcelable) multiEditVideoStatusRecordData);
        }
        if (activity != null && (intent = activity.getIntent()) != null) {
            booleanExtra = intent.getBooleanExtra("is_from_comment_scene", false);
        } else {
            booleanExtra = false;
        }
        intent2.putExtra("is_from_comment_scene", booleanExtra);
        intent2.putExtra("ecommerce_track_data", c0rxh.LJIIJ);
        if (multiEditVideoStatusRecordData != null) {
            int i2 = cameraComponentModel.d;
            if (cameraComponentModel.LJII()) {
                i = cameraComponentModel.e / 2;
            } else {
                i = cameraComponentModel.e;
            }
            C706350RgU c706350RgU = new C706350RgU(i2, i);
            MultiEditVideoRecordData data = multiEditVideoStatusRecordData.curMultiEditVideoRecordData;
            Intrinsics.checkNotNullParameter(data, "data");
            C706340RgT c706340RgT = new C706340RgT(i2, i, 0L, 0L);
            List<MultiEditVideoSegmentRecordData> segmentDataList = data.segmentDataList;
            Intrinsics.checkNotNullExpressionValue(segmentDataList, "segmentDataList");
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(segmentDataList, 10));
            for (MultiEditVideoSegmentRecordData multiEditVideoSegmentRecordData : segmentDataList) {
                String videoPath = multiEditVideoSegmentRecordData.videoPath;
                Intrinsics.checkNotNullExpressionValue(videoPath, "videoPath");
                arrayList.add(new ECommerceEditVideoSegment(videoPath, multiEditVideoSegmentRecordData.audioPath, new ECommerceVideoFileInfo(c706350RgU.LIZ, c706350RgU.LIZIZ, multiEditVideoSegmentRecordData.videoLength / 1000, -100, 0)));
            }
            List data2 = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
            Intrinsics.checkNotNullParameter(data2, "data");
            eCommerceEditPreviewInfo = new ECommerceEditPreviewInfo(new ArrayList(), c706340RgT.LIZ, c706340RgT.LIZIZ, c706340RgT.LIZJ, c706340RgT.LIZLLL);
            if (!data2.isEmpty()) {
                eCommerceEditPreviewInfo.getVideoList().addAll(data2);
            } else {
                throw new IllegalArgumentException("segments must not be NullOrEmpty");
            }
        } else {
            int[] iArr = new int[10];
            if (str != null && VEUtils.getVideoFileInfo(str, iArr) == 0) {
                eCommerceVideoFileInfo = new ECommerceVideoFileInfo(iArr[0], iArr[1], iArr[3], iArr[7], iArr[6]);
            } else {
                eCommerceVideoFileInfo = new ECommerceVideoFileInfo(0, 0, 0L, 0, 0);
            }
            ECommerceEditVideoSegment eCommerceEditVideoSegment = new ECommerceEditVideoSegment(str, str2, eCommerceVideoFileInfo);
            eCommerceEditVideoSegment.setMVideoCutInfo(new ECommerceVideoCutInfo(0L, eCommerceEditVideoSegment.getVideoFileInfo().getDuration(), 1.0f, 0));
            eCommerceEditPreviewInfo = new ECommerceEditPreviewInfo(CollectionsKt__CollectionsKt.mutableListOf(eCommerceEditVideoSegment), 0, 0, 0L, 0L);
        }
        Intrinsics.checkNotNull(eCommerceEditPreviewInfo, "null cannot be cast to non-null type android.os.Parcelable");
        intent2.putExtra("extra_template_edit_preview_info", (Parcelable) eCommerceEditPreviewInfo);
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(activity, intent2, 2345);
    }

    public static final void onChanged$1(AObjectS296S0000000_16 aObjectS296S0000000_16, Object obj) {
        ECommerceIMVideoFileInfo eCommerceIMVideoFileInfo;
        ECommerceIMEditPreviewInfo eCommerceIMEditPreviewInfo;
        int i;
        C0RXG t2 = (C0RXG) obj;
        Intrinsics.checkNotNullParameter(t2, "t");
        C0RXG c0rxg = new C706360RgV(t2).LIZ;
        Activity activity = c0rxg.LIZ;
        CameraComponentModel cameraComponentModel = c0rxg.LIZLLL;
        MultiEditVideoStatusRecordData multiEditVideoStatusRecordData = c0rxg.LJI;
        String str = c0rxg.LJII;
        String str2 = c0rxg.LJIIIIZZ;
        Intent intent = activity.getIntent();
        intent.setComponent(new ComponentName(activity, (Class<?>) ECommerceIMVideoPreviewActivity.class));
        if (multiEditVideoStatusRecordData != null) {
            multiEditVideoStatusRecordData.originalSegments = cameraComponentModel.LIZ();
            multiEditVideoStatusRecordData.setMultiEditRetake(false);
            multiEditVideoStatusRecordData.originalMusicStart = cameraComponentModel.f12347t;
            intent.putExtra("extra_template_multi_edit_video_data", (Parcelable) multiEditVideoStatusRecordData);
        }
        if (multiEditVideoStatusRecordData != null) {
            int i2 = cameraComponentModel.d;
            if (cameraComponentModel.LJII()) {
                i = cameraComponentModel.e / 2;
            } else {
                i = cameraComponentModel.e;
            }
            C706390RgY c706390RgY = new C706390RgY(i2, i);
            MultiEditVideoRecordData data = multiEditVideoStatusRecordData.curMultiEditVideoRecordData;
            Intrinsics.checkNotNullParameter(data, "data");
            C706380RgX c706380RgX = new C706380RgX(i2, i, 0L, 0L);
            List<MultiEditVideoSegmentRecordData> segmentDataList = data.segmentDataList;
            Intrinsics.checkNotNullExpressionValue(segmentDataList, "segmentDataList");
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(segmentDataList, 10));
            for (MultiEditVideoSegmentRecordData multiEditVideoSegmentRecordData : segmentDataList) {
                String videoPath = multiEditVideoSegmentRecordData.videoPath;
                Intrinsics.checkNotNullExpressionValue(videoPath, "videoPath");
                arrayList.add(new ECommerceIMEditVideoSegment(videoPath, multiEditVideoSegmentRecordData.audioPath, new ECommerceIMVideoFileInfo(c706390RgY.LIZ, c706390RgY.LIZIZ, multiEditVideoSegmentRecordData.videoLength / 1000, -100, 0)));
            }
            List data2 = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
            Intrinsics.checkNotNullParameter(data2, "data");
            eCommerceIMEditPreviewInfo = new ECommerceIMEditPreviewInfo(new ArrayList(), c706380RgX.LIZ, c706380RgX.LIZIZ, c706380RgX.LIZJ, c706380RgX.LIZLLL);
            if (!data2.isEmpty()) {
                eCommerceIMEditPreviewInfo.getVideoList().addAll(data2);
            } else {
                throw new IllegalArgumentException("segments must not be NullOrEmpty");
            }
        } else {
            int[] iArr = new int[10];
            if (str != null && VEUtils.getVideoFileInfo(str, iArr) == 0) {
                eCommerceIMVideoFileInfo = new ECommerceIMVideoFileInfo(iArr[0], iArr[1], iArr[3], iArr[7], iArr[6]);
            } else {
                eCommerceIMVideoFileInfo = new ECommerceIMVideoFileInfo(0, 0, 0L, 0, 0);
            }
            ECommerceIMEditVideoSegment eCommerceIMEditVideoSegment = new ECommerceIMEditVideoSegment(str, str2, eCommerceIMVideoFileInfo);
            eCommerceIMEditVideoSegment.setMVideoCutInfo(new ECommerceIMVideoCutInfo(0L, eCommerceIMEditVideoSegment.getVideoFileInfo().getDuration(), 1.0f, 0));
            eCommerceIMEditPreviewInfo = new ECommerceIMEditPreviewInfo(CollectionsKt__CollectionsKt.mutableListOf(eCommerceIMEditVideoSegment), 0, 0, 0L, 0L);
        }
        Intrinsics.checkNotNull(eCommerceIMEditPreviewInfo, "null cannot be cast to non-null type android.os.Parcelable");
        intent.putExtra("extra_template_edit_preview_info", (Parcelable) eCommerceIMEditPreviewInfo);
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(activity, intent, 2345);
        activity.overridePendingTransition(0, 0);
    }
}
