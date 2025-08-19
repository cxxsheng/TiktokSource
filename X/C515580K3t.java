package X;

import Y.AOSubscribeS50S1200000_12;
import android.graphics.Bitmap;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.xray.frame.face_detect.FaceDetection;
import com.ss.android.ugc.aweme.xray.frame.face_detect.FrameFaceResult;
import com.ss.android.ugc.aweme.xray.frame.face_detect.PointF;
import com.ss.android.vesdk.VEUtils;
import com.ss.android.vesdk.algorithm.VEBachFaceDetectParam;
import com.ss.android.vesdk.algorithm.VEBachFaceDetectResult;
import com.ss.android.vesdk.algorithm.VEScanResult;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.schedulers.Schedulers;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;

/* renamed from: X.0K3t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C515580K3t {
    public final Observable LIZ(String videoPath, C594202Dh extractionStrategy) {
        Intrinsics.checkNotNullParameter(videoPath, "videoPath");
        Intrinsics.checkNotNullParameter(extractionStrategy, "extractionStrategy");
        Observable observableSubscribeOn = Observable.create(new AOSubscribeS50S1200000_12(extractionStrategy, this, videoPath, 4)).subscribeOn(Schedulers.io());
        Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
        return observableSubscribeOn;
    }

    public static void LIZIZ(String str, VEUtils.VEVideoFileInfo vEVideoFileInfo, int[] iArr, final ObservableEmitter observableEmitter) throws JSONException {
        final Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = iArr.length;
        List listChunked = CollectionsKt___CollectionsKt.chunked(ArraysKt___ArraysKt.toList(iArr), ((iArr.length + 5) - 1) / 5);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listChunked, 10));
        Iterator it = listChunked.iterator();
        while (it.hasNext()) {
            arrayList.add(CollectionsKt___CollectionsKt.toIntArray((List) it.next()));
        }
        final ArrayList arrayList2 = new ArrayList();
        final Object obj = new Object();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            int[] iArr2 = (int[]) it2.next();
            final Ref.IntRef intRef2 = new Ref.IntRef();
            intRef2.element = iArr2.length;
            VEUtils.getVideoFrames(str, iArr2, vEVideoFileInfo.width / 4, vEVideoFileInfo.height / 4, true, false, new InterfaceC1760420vnp() { // from class: X.0w4s
                @Override // X.InterfaceC1760420vnp
                public final boolean processFrame(ByteBuffer byteBuffer, int i, int i2, int i3) {
                    Buffer bufferPosition;
                    boolean z = false;
                    if (observableEmitter.isDisposed()) {
                        return false;
                    }
                    Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i, i2, Bitmap.Config.ARGB_8888);
                    Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                    if (byteBuffer != null && (bufferPosition = byteBuffer.position(0)) != null) {
                        bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.copyPixelsFromBuffer(bufferPosition);
                    }
                    VEBachFaceDetectParam vEBachFaceDetectParam = new VEBachFaceDetectParam();
                    vEBachFaceDetectParam.bitmap = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
                    System.currentTimeMillis();
                    List<VEScanResult> listScanPicture = VEUtils.scanPicture(vEBachFaceDetectParam);
                    Intrinsics.checkNotNullExpressionValue(listScanPicture, "scanPicture(...)");
                    ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listScanPicture, 10));
                    for (VEScanResult vEScanResult : listScanPicture) {
                        Intrinsics.checkNotNull(vEScanResult, "null cannot be cast to non-null type com.ss.android.vesdk.algorithm.VEBachFaceDetectResult");
                        List<C699010RNg> points = ((VEBachFaceDetectResult) vEScanResult).getPoints();
                        Intrinsics.checkNotNullExpressionValue(points, "getPoints(...)");
                        ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(points, 10));
                        for (C699010RNg c699010RNg : points) {
                            arrayList4.add(new PointF((float) c699010RNg.LIZ, (float) c699010RNg.LIZIZ));
                        }
                        arrayList3.add(new FaceDetection(arrayList4));
                    }
                    Object obj2 = obj;
                    ArrayList<FrameFaceResult> arrayList5 = arrayList2;
                    Ref.IntRef intRef3 = intRef;
                    Ref.IntRef intRef4 = intRef2;
                    ObservableEmitter<List<FrameFaceResult>> observableEmitter2 = observableEmitter;
                    synchronized (obj2) {
                        arrayList5.add(new FrameFaceResult(i3, i, i2, arrayList3));
                        intRef3.element--;
                        intRef4.element--;
                        if (intRef3.element == 0) {
                            observableEmitter2.onNext(arrayList5);
                            observableEmitter2.onComplete();
                        }
                        if (intRef4.element != 0) {
                            z = true;
                        }
                    }
                    return z;
                }
            }, true);
        }
    }
}
