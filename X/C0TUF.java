package X;

import android.graphics.Bitmap;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoRecordData;
import com.ss.android.ugc.aweme.shortvideo.util.PublishExtractCoverManager;
import com.ss.android.vesdk.ROTATE_DEGREE;
import com.ss.android.vesdk.VERecordData;
import com.ss.android.vesdk.VEUtils;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import java.io.File;
import java.nio.ByteBuffer;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TUF, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TUF<T> implements SingleOnSubscribe {
    public final /* synthetic */ VideoPublishEditModel LIZ;
    public final /* synthetic */ String LIZIZ;

    public C0TUF(VideoPublishEditModel videoPublishEditModel, String str) {
        this.LIZ = videoPublishEditModel;
        this.LIZIZ = str;
    }

    @Override // io.reactivex.SingleOnSubscribe
    public final void subscribe(final SingleEmitter<String> it) {
        Intrinsics.checkNotNullParameter(it, "it");
        MultiEditVideoRecordData curMultiEditVideoRecordData = this.LIZ.getCurMultiEditVideoRecordData();
        Intrinsics.checkNotNullExpressionValue(curMultiEditVideoRecordData, "getCurMultiEditVideoRecordData(...)");
        VERecordData vERecordDataLIZJ = C0S71.LIZJ(curMultiEditVideoRecordData);
        Pair<Integer, Integer> playInOutTime = this.LIZ.getCurMultiEditVideoRecordData().getPlayInOutTime();
        vERecordDataLIZJ.setTimeRange(((Number) playInOutTime.first).intValue() * 1000, ((Number) playInOutTime.second).intValue() * 1000);
        int videoCoverStartTimeInternal = (int) (this.LIZ.getVideoCoverStartTimeInternal() * 1000);
        if (this.LIZ.isUseTimeReverseEffect()) {
            Pair<Integer, Integer> playInOutTime2 = this.LIZ.getCurMultiEditVideoRecordData().getPlayInOutTime();
            int iIntValue = ((Number) playInOutTime2.second).intValue();
            Object first = playInOutTime2.first;
            Intrinsics.checkNotNullExpressionValue(first, "first");
            videoCoverStartTimeInternal = (iIntValue - ((Number) first).intValue()) - videoCoverStartTimeInternal;
        }
        int iVideoWidth = this.LIZ.videoWidth();
        int iVideoHeight = this.LIZ.videoHeight();
        VideoPublishEditModel videoPublishEditModel = this.LIZ;
        if (videoPublishEditModel.aspectRatioContext == null && !videoPublishEditModel.isDuet() && !this.LIZ.getEditImportModel().getFromCut()) {
            Iterator<VERecordData.VERecordSegmentData> it2 = vERecordDataLIZJ.getSegmentData().iterator();
            int i = 0;
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                VERecordData.VERecordSegmentData next = it2.next();
                if (next.mEnable) {
                    int cutTrimOut = (int) ((next.getCutTrimOut() - next.getCutTrimIn()) / 1000);
                    if (i <= videoCoverStartTimeInternal && videoCoverStartTimeInternal < i + cutTrimOut) {
                        ROTATE_DEGREE rotate_degree = next.mRotate;
                        if (rotate_degree == ROTATE_DEGREE.ROTATE_90 || rotate_degree == ROTATE_DEGREE.ROTATE_270) {
                        }
                    } else {
                        i += cutTrimOut;
                    }
                }
            }
            iVideoWidth = -1;
            iVideoHeight = -1;
        } else {
            iVideoWidth = -1;
            iVideoHeight = -1;
        }
        final VideoPublishEditModel videoPublishEditModel2 = this.LIZ;
        final String str = this.LIZIZ;
        if (VEUtils.getVideoThumb(vERecordDataLIZJ, videoCoverStartTimeInternal, iVideoWidth, iVideoHeight, false, new InterfaceC1760420vnp() { // from class: X.0TUE
            @Override // X.InterfaceC1760420vnp
            public final boolean processFrame(ByteBuffer byteBuffer, int i2, int i3, int i4) {
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i2, i3, Bitmap.Config.ARGB_8888);
                Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.copyPixelsFromBuffer(byteBuffer.position(0));
                if (C540660L2f.LJII(80, Bitmap.CompressFormat.JPEG, videoPublishEditModel2.getCoverPublishModel().getEffectTextModel().mergeCoverText(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap), new File(str))) {
                    it.onSuccess(str);
                    return false;
                }
                it.onError(PublishExtractCoverManager.LoadCoverError.MultiVideoCoverSaveError.INSTANCE);
                return false;
            }
        }) != 0) {
            it.onError(PublishExtractCoverManager.LoadCoverError.MultiVideoCoverExtractError.INSTANCE);
        }
    }
}
