package X;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import cn.everphoto.sdk.extension.BitmapInfo;
import cn.everphoto.sdk.extension.BitmapProcessor;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ilasdk.internal.ILASDKImpl;
import com.bytedance.ilasdk.jni.AEPixelFormat;
import com.bytedance.ilasdk.jni.AssetMediaType;
import com.bytedance.ilasdk.jni.DecodeAssetDelegate;
import com.bytedance.ilasdk.jni.DecodeImageBuffer;
import com.bytedance.ilasdk.jni.DecodeImageBufferVector;
import com.bytedance.ilasdk.jni.LogSeverity;
import com.bytedance.ilasdk.jni.LongVector;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.vesdk.VEUtils;
import java.io.File;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS333S0000000_35;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0wCp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1775920wCp extends DecodeAssetDelegate implements InterfaceC1775950wCs {
    public final InterfaceC1775950wCs LIZ = null;
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS333S0000000_35.get$arr$(66));

    public final DecodeImageBufferVector LIZ(String assetId, String path, AssetMediaType media_type, LongVector frameList, int i, int i2, boolean z) {
        BitmapInfo bitmapInfo;
        boolean zExists;
        C1775490wC8 c1775490wC8;
        int i3 = i;
        Intrinsics.checkNotNullParameter(assetId, "assetId");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(media_type, "media_type");
        Intrinsics.checkNotNullParameter(frameList, "frameList");
        final long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            zExists = new File(path).exists();
            ILASDKImpl.LIZIZ.getClass();
            c1775490wC8 = ILASDKImpl.LJIIJJI;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ila.in.dec3", "dec", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        if (c1775490wC8 != null) {
            int iSwigValue = LogSeverity.kLogInfo.swigValue();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("decode ");
            sb.append(path);
            sb.append(", file exist: ");
            sb.append(zExists);
            c1775490wC8.print(iSwigValue, "ILASDK_Decoder", StringBuilderCache.release(sb));
            Result.m1866constructorimpl(Unit.INSTANCE);
            final DecodeImageBufferVector decodeImageBufferVector = new DecodeImageBufferVector();
            int i4 = C1775960wCt.LIZ[media_type.ordinal()];
            if (i4 != 1) {
                if (i4 != 2 && i4 != 3 && i4 != 4) {
                    return decodeImageBufferVector;
                }
                int iMax = Math.max(i3, i2);
                if (((Boolean) this.LIZIZ.getValue()).booleanValue()) {
                    int i5 = 360;
                    if (i3 <= 0) {
                        i3 = 360;
                    }
                    if (i2 > 0) {
                        i5 = i2;
                    }
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inPreferredConfig = Bitmap.Config.ARGB_8888;
                    options.inJustDecodeBounds = true;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(path, options);
                    float fMin = Math.min(i3, i5);
                    int iMin = (int) (Math.min(options.outWidth, options.outHeight) / fMin);
                    options.inJustDecodeBounds = false;
                    options.inSampleSize = iMin;
                    Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(path, options);
                    if (iMin > 1) {
                        float fMin2 = fMin / Math.min(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile.getWidth(), bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile.getHeight());
                        Matrix matrix = new Matrix();
                        matrix.setScale(fMin2, fMin2);
                        bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile, 0, 0, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile.getWidth(), bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile.getHeight(), matrix, true);
                    }
                    bitmapInfo = new BitmapInfo();
                    if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile != null && !bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile.isRecycled()) {
                        bitmapInfo.setBuffer(BitmapProcessor.INSTANCE.getBytes(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile));
                        bitmapInfo.setWidth(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile.getWidth());
                        bitmapInfo.setHeight(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile.getHeight());
                        bitmapInfo.setStride(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile.getRowBytes());
                    }
                } else {
                    bitmapInfo = BitmapProcessor.INSTANCE.getBitmapInfo(path, i3, i2, iMax);
                }
                if (bitmapInfo.getHeight() > 0 && bitmapInfo.getWidth() > 0 && bitmapInfo.getBuffer() != null) {
                    DecodeImageBuffer decodeImageBuffer = new DecodeImageBuffer();
                    decodeImageBuffer.setWidth_(bitmapInfo.getWidth());
                    decodeImageBuffer.setHeight_(bitmapInfo.getHeight());
                    decodeImageBuffer.setFrame_(-1L);
                    decodeImageBuffer.setFormat_(AEPixelFormat.RGBA8UNORM);
                    decodeImageBuffer.setData(bitmapInfo.getBuffer());
                    decodeImageBufferVector.add(decodeImageBuffer);
                }
                ILASDKImpl.LIZIZ.getClass();
                C1775490wC8 c1775490wC82 = ILASDKImpl.LJIIJJI;
                if (c1775490wC82 != null) {
                    c1775490wC82.print(LogSeverity.kLogInfo.swigValue(), "ILASDK_Decoder", "image decode total cost = " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms\n bitmapInfo.width:" + bitmapInfo.getWidth() + ", bitmapInfo.height:" + bitmapInfo.getHeight());
                    return decodeImageBufferVector;
                }
                "Required value was null.".toString();
                throw new IllegalStateException("Required value was null.");
            }
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(frameList, 10));
            Iterator<Long> it = frameList.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf((int) it.next().longValue()));
            }
            final int[] intArray = CollectionsKt___CollectionsKt.toIntArray(arrayList);
            final Ref.IntRef intRef = new Ref.IntRef();
            VEUtils.getVideoFrames(path, intArray, i3, i2, z, new InterfaceC1760420vnp() { // from class: X.0wCq
                @Override // X.InterfaceC1760420vnp
                public final boolean processFrame(ByteBuffer byteBuffer, int i6, int i7, int i8) {
                    boolean z2;
                    DecodeImageBufferVector bufferVec = decodeImageBufferVector;
                    Ref.IntRef frameIndex = intRef;
                    int[] frameTimes = intArray;
                    long j = jCurrentTimeMillis;
                    Intrinsics.checkNotNullParameter(bufferVec, "$bufferVec");
                    Intrinsics.checkNotNullParameter(frameIndex, "$frameIndex");
                    Intrinsics.checkNotNullParameter(frameTimes, "$frameTimes");
                    DecodeImageBuffer decodeImageBuffer2 = new DecodeImageBuffer();
                    decodeImageBuffer2.setWidth_(i6);
                    decodeImageBuffer2.setHeight_(i7);
                    decodeImageBuffer2.setFrame_(frameTimes[frameIndex.element]);
                    decodeImageBuffer2.setFormat_(AEPixelFormat.RGBA8UNORM);
                    Intrinsics.checkNotNull(byteBuffer);
                    decodeImageBuffer2.setData(byteBuffer.array());
                    bufferVec.add(decodeImageBuffer2);
                    if (frameIndex.element == frameTimes.length - 1) {
                        z2 = false;
                        frameIndex.element = 0;
                        ILASDKImpl.LIZIZ.getClass();
                        C1775490wC8 c1775490wC83 = ILASDKImpl.LJIIJJI;
                        if (c1775490wC83 != null) {
                            int iSwigValue2 = LogSeverity.kLogInfo.swigValue();
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("video extract frame and decode total cost = ");
                            sb2.append(System.currentTimeMillis() - j);
                            sb2.append(" ms");
                            c1775490wC83.print(iSwigValue2, "ILASDK_Decoder", StringBuilderCache.release(sb2));
                        } else {
                            "Required value was null.".toString();
                            throw new IllegalStateException("Required value was null.");
                        }
                    } else {
                        z2 = true;
                    }
                    frameIndex.element++;
                    return z2;
                }
            });
            return decodeImageBufferVector;
        }
        "Required value was null.".toString();
        throw new IllegalStateException("Required value was null.");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003a  */
    @Override // com.bytedance.ilasdk.jni.DecodeAssetDelegate
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.bytedance.ilasdk.jni.DecodeImageBufferVector DecodeAsset(java.lang.String r24, java.lang.String r25, com.bytedance.ilasdk.jni.AssetMediaType r26, com.bytedance.ilasdk.jni.LongVector r27, com.bytedance.ilasdk.jni.LongVector r28, int r29, int r30, boolean r31) {
        /*
            r23 = this;
            java.lang.String r0 = "media_type"
            r10 = r26
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.String r0 = "frame_list"
            r11 = r27
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            java.lang.String r0 = "all_frame_list"
            r1 = r28
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            r15 = r23
            r6 = r24
            X.0wCs r7 = r15.LIZ     // Catch: java.lang.Throwable -> L58
            java.lang.String r17 = ""
            r14 = r31
            r13 = r30
            r12 = r29
            if (r7 == 0) goto L3a
            if (r6 != 0) goto L2e
            r8 = r17
        L29:
            if (r25 != 0) goto L30
            r9 = r17
            goto L32
        L2e:
            r8 = r6
            goto L29
        L30:
            r9 = r25
        L32:
            X.0wCp r7 = (X.C1775920wCp) r7     // Catch: java.lang.Throwable -> L58
            com.bytedance.ilasdk.jni.DecodeImageBufferVector r4 = r7.LIZ(r8, r9, r10, r11, r12, r13, r14)     // Catch: java.lang.Throwable -> L58
            if (r4 != 0) goto L54
        L3a:
            if (r6 != 0) goto L43
            r16 = r17
        L3e:
            if (r25 == 0) goto L46
            r17 = r25
            goto L46
        L43:
            r16 = r6
            goto L3e
        L46:
            r18 = r10
            r19 = r11
            r20 = r12
            r21 = r13
            r22 = r14
            com.bytedance.ilasdk.jni.DecodeImageBufferVector r4 = r15.LIZ(r16, r17, r18, r19, r20, r21, r22)     // Catch: java.lang.Throwable -> L58
        L54:
            kotlin.Result.m1866constructorimpl(r4)     // Catch: java.lang.Throwable -> L58
            goto L6b
        L58:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.ila.in.dec3"
            java.lang.String r0 = "DecodeAsset"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.Object r4 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r4)
        L6b:
            java.lang.Throwable r5 = kotlin.Result.m1869exceptionOrNullimpl(r4)
            if (r5 == 0) goto L9b
            com.bytedance.ilasdk.internal.ILASDKImpl r0 = com.bytedance.ilasdk.internal.ILASDKImpl.LIZIZ
            r0.getClass()
            X.0wC8 r3 = com.bytedance.ilasdk.internal.ILASDKImpl.LJIIJJI
            if (r3 == 0) goto Lae
            com.bytedance.ilasdk.jni.LogSeverity r0 = com.bytedance.ilasdk.jni.LogSeverity.kLogError
            int r2 = r0.swigValue()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r0 = "asset_id:"
            r1.<init>(r0)
            r1.append(r6)
            java.lang.String r0 = " error: "
            r1.append(r0)
            r1.append(r5)
            java.lang.String r1 = r1.toString()
            java.lang.String r0 = "ILASDK_Decoder"
            r3.Log(r2, r0, r1)
        L9b:
            boolean r0 = kotlin.Result.m1873isSuccessimpl(r4)
            com.bytedance.ilasdk.jni.DecodeImageBufferVector r1 = new com.bytedance.ilasdk.jni.DecodeImageBufferVector
            r1.<init>()
            boolean r0 = kotlin.Result.m1872isFailureimpl(r4)
            if (r0 == 0) goto Lab
            r4 = r1
        Lab:
            com.bytedance.ilasdk.jni.DecodeImageBufferVector r4 = (com.bytedance.ilasdk.jni.DecodeImageBufferVector) r4
            return r4
        Lae:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "Required value was null."
            r0.toString()
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1775920wCp.DecodeAsset(java.lang.String, java.lang.String, com.bytedance.ilasdk.jni.AssetMediaType, com.bytedance.ilasdk.jni.LongVector, com.bytedance.ilasdk.jni.LongVector, int, int, boolean):com.bytedance.ilasdk.jni.DecodeImageBufferVector");
    }
}
