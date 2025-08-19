package X;

import android.graphics.Bitmap;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.asve.wrap.model.InfiniRecordSegmentData;
import com.ss.android.vesdk.VERecordData;
import com.ss.android.vesdk.VEUtils;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0vnn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1760400vnn {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(final Function1 onLoad) throws JSONException, IOException {
        String videoPath;
        InfiniRecordSegmentData infiniRecordSegmentData;
        Intrinsics.checkNotNullParameter(onLoad, "onLoad");
        List<InfiniRecordSegmentData> listLIZJ = C0RXV.LIZJ();
        if (listLIZJ != null && (infiniRecordSegmentData = (InfiniRecordSegmentData) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZJ)) != null) {
            videoPath = infiniRecordSegmentData.getVideoPath();
        } else {
            videoPath = null;
        }
        if (videoPath == null || videoPath.length() == 0) {
            VERecordData vERecordDataCreate = VERecordData.create(new AbstractC1757240vih() { // from class: X.0vno
                @Override // X.AbstractC1757240vih
                public final String LJ() {
                    return C1FEY.LIZIZ;
                }
            }, false);
            if (vERecordDataCreate == null) {
                C1G59.LJIILIIL(C1339120kqJ.LIZIZ, "RecordDraftOpti# recordData null");
                onLoad.invoke(null);
                return;
            }
            videoPath = vERecordDataCreate.getSegmentData().get(0).mVideo;
        }
        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecordDraftOpti# load cover from local ");
        sb.append(videoPath);
        C1G59.LJIILIIL(c1339120kqJ, StringBuilderCache.release(sb));
        if (videoPath == null) {
            onLoad.invoke(null);
        } else {
            VEUtils.getVideoFrames(videoPath, new int[]{0}, new InterfaceC1760420vnp() { // from class: X.0Gkr
                @Override // X.InterfaceC1760420vnp
                public final boolean processFrame(ByteBuffer byteBuffer, int i, int i2, int i3) {
                    Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i, i2, Bitmap.Config.ARGB_8888);
                    bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.copyPixelsFromBuffer(ByteBuffer.wrap(byteBuffer.array()));
                    onLoad.invoke(new C427880GjP(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, null));
                    return false;
                }
            });
        }
    }
}
