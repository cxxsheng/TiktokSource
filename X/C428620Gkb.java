package X;

import android.graphics.Bitmap;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.publish.PublishDataCoverPrefetchParamsSwitch;
import com.ss.android.ugc.aweme.publish.PublishDataVideoCoverLoadOpt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceMode;
import com.ss.android.ugc.aweme.utils.FileUtils;
import com.ss.android.ugc.aweme.utils.Md5Utils;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import com.ss.android.vesdk.VEUtils;
import java.io.FileOutputStream;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0Gkb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C428620Gkb {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZIZ(Bitmap bitmap, String str) {
        Object objCreateFailure;
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(str);
            Throwable th = null;
            try {
                boolean zCompress = bitmap.compress(Bitmap.CompressFormat.JPEG, PublishDataCoverPrefetchParamsSwitch.LIZ().getCoverQuality(), fileOutputStream);
                CloseableKt.closeFinally(fileOutputStream, null);
                objCreateFailure = Boolean.valueOf(zCompress);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th2) {
                try {
                    CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.pu.dat16.ut.sim14", "sabmp", "java/lang/Throwable", ProfileManager.VERSION);
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        th = th3;
                        th = th2;
                        CloseableKt.closeFinally(fileOutputStream, th);
                        throw th;
                    }
                } catch (Throwable th4) {
                    th = th4;
                }
            }
        } catch (Throwable th5) {
            CatcherTrace.reportThrowable(th5, "c.s.a.u.aw.pu.dat16.ut.sim14", "sabmp", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th5);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Boolean bool = Boolean.FALSE;
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = bool;
        }
        return ((Boolean) objCreateFailure).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Pair LIZ(InfiniPackData packData, String creationId) throws InterruptedException {
        boolean z;
        int maxCoverSize;
        Bitmap videoFrame;
        int maxCoverSize2;
        int maxCoverSize3;
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(packData, "packData");
        try {
            InfiniClipOriginalData infiniClipOriginalData = (InfiniClipOriginalData) CollectionsKt___CollectionsKt.firstOrNull((List) packData.getOriginDataList());
            if (infiniClipOriginalData == null) {
                return TuplesKt.to(Boolean.FALSE, "origin_data_not_exists");
            }
            String originResourcePath = infiniClipOriginalData.getOriginResourcePath();
            if (infiniClipOriginalData.getType() == InfiniResourceMode.IMAGE && FileAdapterUtils.LJIJJLI(originResourcePath) && FileUtils.LIZ(infiniClipOriginalData.getDraftDirFilePath())) {
                originResourcePath = infiniClipOriginalData.getDraftDirFilePath();
            }
            long jLJFF = FileAdapterUtils.LJFF(originResourcePath);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(C2268221DjV.LIZ().LJJIIJ().LJIIL(creationId));
            sb.append("prefetch_cover_");
            sb.append(Md5Utils.hexDigest(originResourcePath));
            sb.append('_');
            sb.append(jLJFF);
            sb.append('_');
            sb.append(infiniClipOriginalData.getType().ordinal());
            sb.append(".jpg");
            String strRelease = StringBuilderCache.release(sb);
            if (FileUtils.LIZ(strRelease)) {
                return TuplesKt.to(Boolean.TRUE, strRelease);
            }
            int i = C428570GkW.LIZ[infiniClipOriginalData.getType().ordinal()];
            if (i != 1) {
                if (i != 2) {
                    return TuplesKt.to(Boolean.FALSE, "un_support_resource_type");
                }
                videoFrame = C542850LAq.LIZJ(originResourcePath, PublishDataCoverPrefetchParamsSwitch.LIZ().getMaxCoverSize(), PublishDataCoverPrefetchParamsSwitch.LIZ().getMaxCoverSize(), 4, Bitmap.Config.RGB_565, false);
            } else {
                if (infiniClipOriginalData.getOriginWidth() > infiniClipOriginalData.getOriginHeight()) {
                    z = true;
                } else {
                    z = false;
                }
                int maxCoverSize4 = -1;
                if (((Boolean) PublishDataVideoCoverLoadOpt.LIZ.getValue()).booleanValue()) {
                    final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                    final CountDownLatch countDownLatch = new CountDownLatch(1);
                    int[] iArr = {0};
                    if (!z) {
                        maxCoverSize2 = -1;
                        maxCoverSize3 = PublishDataCoverPrefetchParamsSwitch.LIZ().getMaxCoverSize();
                    } else {
                        maxCoverSize2 = PublishDataCoverPrefetchParamsSwitch.LIZ().getMaxCoverSize();
                        maxCoverSize3 = -1;
                    }
                    VEUtils.getVideoFrames(originResourcePath, iArr, maxCoverSize2, maxCoverSize3, false, new InterfaceC1760420vnp() { // from class: X.0GjW
                        /* JADX WARN: Type inference failed for: r0v1, types: [T, android.graphics.Bitmap] */
                        @Override // X.InterfaceC1760420vnp
                        public final boolean processFrame(ByteBuffer byteBuffer, int i2, int i3, int i4) {
                            Buffer bufferPosition;
                            Bitmap bitmap;
                            objectRef.element = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i2, i3, Bitmap.Config.ARGB_8888);
                            if (byteBuffer != null && (bufferPosition = byteBuffer.position(0)) != null && (bitmap = objectRef.element) != null) {
                                bitmap.copyPixelsFromBuffer(bufferPosition);
                            }
                            countDownLatch.countDown();
                            return false;
                        }
                    });
                    countDownLatch.await();
                    videoFrame = (Bitmap) objectRef.element;
                } else {
                    if (z) {
                        maxCoverSize = PublishDataCoverPrefetchParamsSwitch.LIZ().getMaxCoverSize();
                    } else {
                        maxCoverSize = -1;
                        maxCoverSize4 = PublishDataCoverPrefetchParamsSwitch.LIZ().getMaxCoverSize();
                    }
                    videoFrame = VEUtils.getVideoFrame(originResourcePath, 0, maxCoverSize, maxCoverSize4, false);
                }
            }
            if (videoFrame != null) {
                if (LIZIZ(videoFrame, strRelease)) {
                    videoFrame.recycle();
                    return TuplesKt.to(Boolean.TRUE, strRelease);
                }
                return TuplesKt.to(Boolean.FALSE, "save_bmp_failed");
            }
            return TuplesKt.to(Boolean.FALSE, "load_bmp_failed");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pu.dat16.ut.sim14", "com4pac1cov", "java/lang/Exception", ProfileManager.VERSION);
            Boolean bool = Boolean.FALSE;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("unknown_exception_");
            sb2.append(e.getMessage());
            return TuplesKt.to(bool, StringBuilderCache.release(sb2));
        }
    }
}
