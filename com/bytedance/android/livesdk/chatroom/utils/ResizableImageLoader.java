package com.bytedance.android.livesdk.chatroom.utils;

import X.C1621630sBy;
import X.C1637570sbg;
import X.C1885700z3t;
import X.C945080aal;
import X.InterfaceC1606730rnw;
import Y.AConsumerS119S0100000_32;
import Y.AFunctionS464S0100000_32;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.drawable.NinePatchDrawable;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.util.Base64;
import android.util.DisplayMetrics;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.livesdk.chatroom.utils.pngloader.FlexData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.common.executors.UiThreadImmediateExecutorService;
import com.facebook.common.memory.PooledByteBuffer;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.BaseDataSubscriber;
import com.facebook.datasource.DataSource;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.imagepipeline.core.ImagePipeline;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import java.io.Closeable;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS1S0400001_32;
import kotlin.jvm.internal.ALambdaS505S0200000_32;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes27.dex */
public final class ResizableImageLoader {
    public static final Companion LIZLLL = new Companion();
    public FlexData LIZ;
    public Rect LIZIZ = new Rect(0, 0, 0, 0);
    public String LIZJ;

    public static int LIZ(int i, int i2) {
        if (i < 0) {
            return 0;
        }
        return i > i2 ? i2 : i;
    }

    public final FlexData getFlexData() {
        return this.LIZ;
    }

    public final Rect getPadding() {
        return this.LIZIZ;
    }

    public static final class Companion {
        public final ResizableImageLoader get() {
            return new ResizableImageLoader();
        }

        public final Pair<NinePatchDrawable, Bitmap> getLocalResizableDrawable(View view, String str, float f) {
            return new ResizableImageLoader().getLocalResizableDrawable(view, str, f, true);
        }

        public static void LIZ(final View view, IImageModel iImageModel, final InterfaceC1606730rnw interfaceC1606730rnw, final float f) {
            String str;
            final ResizableImageLoader resizableImageLoader = new ResizableImageLoader();
            if (iImageModel != null && !iImageModel.getUrls().isEmpty()) {
                resizableImageLoader.LIZJ = iImageModel.getUrls().get(0);
                ImagePipeline imagePipeline = Fresco.getImagePipeline();
                List<String> urls = iImageModel.getUrls();
                if (urls != null && (!urls.isEmpty())) {
                    str = urls.get(0);
                } else {
                    str = null;
                }
                ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(Uri.parse(str));
                new C1885700z3t().LIZJ(imageRequestBuilderNewBuilderWithSource);
                imagePipeline.fetchEncodedImage(imageRequestBuilderNewBuilderWithSource.build(), null).subscribe(new BaseDataSubscriber<CloseableReference<PooledByteBuffer>>() { // from class: com.bytedance.android.livesdk.chatroom.utils.ResizableImageLoader$loadResizableImage$2
                    @Override // com.facebook.datasource.BaseDataSubscriber
                    public final void onFailureImpl(DataSource<CloseableReference<PooledByteBuffer>> dataSource) {
                        resizableImageLoader.LIZJ("dataSource  onFailureImpl");
                        InterfaceC1606730rnw interfaceC1606730rnw2 = interfaceC1606730rnw;
                        if (interfaceC1606730rnw2 != null) {
                            interfaceC1606730rnw2.onFail();
                        }
                    }

                    @Override // com.facebook.datasource.BaseDataSubscriber
                    public final void onNewResultImpl(DataSource<CloseableReference<PooledByteBuffer>> dataSource) {
                        CloseableReference<PooledByteBuffer> result;
                        if (dataSource != null && dataSource.isFinished() && dataSource.getResult() != null && (result = dataSource.getResult()) != null && result.get() != null) {
                            CloseableReference<PooledByteBuffer> result2 = dataSource.getResult();
                            Intrinsics.checkNotNull(result2);
                            Observable map = Observable.just(result2.get()).subscribeOn(Schedulers.io()).map(new AFunctionS464S0100000_32((Function1) new ALambdaS896S0100000_12(resizableImageLoader, 37), 12));
                            C1637570sbg c1637570sbg = RxUtil.LIZ;
                            map.compose(new C945080aal()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS1S0400001_32(resizableImageLoader, view, f, this, interfaceC1606730rnw, 0), 124), new AConsumerS119S0100000_32((Function1) new ALambdaS505S0200000_32(resizableImageLoader, interfaceC1606730rnw, 53), 124));
                        }
                    }
                }, UiThreadImmediateExecutorService.getInstance());
            }
        }
    }

    public final void LIZJ(String str) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("errorMsg", str);
        jSONObject.put("image_url", this.LIZJ);
        LiveTracingMonitor.LIZLLL("ttlive_resizable_load_fail", LiveTracingMonitor.EventModule.common, LiveTracingMonitor.EventType.BUSSINESS_API_CALL, null, null, jSONObject);
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [X.1Hqt] */
    public final void LIZIZ(final InputStream inputStream) {
        try {
            ?? r1 = new Closeable(inputStream) { // from class: X.1Hqt
                public final C2374731Hqu a;
                public InputStream b;
                public byte[] c = new byte[16384];
                public int d;
                public int e;
                public boolean f;

                @Override // java.io.Closeable, java.lang.AutoCloseable
                public final void close() throws IOException {
                    try {
                        C2374731Hqu c2374731Hqu = this.a;
                        if (c2374731Hqu != null) {
                            c2374731Hqu.f = true;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.li.ch.ut.pn.png", "clo", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                    this.f = true;
                    this.c = null;
                    this.d = 0;
                    this.e = 0;
                    InputStream inputStream2 = this.b;
                    if (inputStream2 != null) {
                        try {
                            inputStream2.close();
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.b.a.li.ch.ut.pn.png", "clo", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                        }
                    }
                    this.b = null;
                }

                public final FlexData LIZIZ() {
                    C2374771Hqy c2374771Hqy = this.a.l;
                    if (c2374771Hqy != null && !TextUtils.isEmpty(c2374771Hqy.LIZ)) {
                        try {
                            Matcher matcher = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("<xmp:FlexData>(.*)</xmp:FlexData>").matcher(this.a.l.LIZ);
                            if (matcher.find() && matcher.group(1) != null) {
                                return (FlexData) GsonHelper.get().fromJson(new String(Base64.decode(matcher.group(1), 0)), FlexData.class);
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.ut.pn.png", "gfled", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                    return null;
                }

                {
                    C2374731Hqu c2374731Hqu;
                    this.b = inputStream;
                    C2374731Hqu c2374731Hqu2 = new C2374731Hqu();
                    this.a = c2374731Hqu2;
                    int i = 36;
                    do {
                        try {
                            int iLIZ = LIZ(c2374731Hqu2, i);
                            if (iLIZ <= 0) {
                                throw new RuntimeException();
                            }
                            i -= iLIZ;
                        } catch (RuntimeException e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.ut.pn.png", "<i", "java/lang/RuntimeException", ProfileManager.VERSION);
                            close();
                            this.a.f = true;
                            throw e;
                        }
                    } while (i > 0);
                    do {
                        c2374731Hqu = this.a;
                        if (c2374731Hqu.i >= 4) {
                            return;
                        }
                    } while (LIZ(c2374731Hqu, UserPublishActiveness.INVALID_VALUE) > 0);
                    throw new RuntimeException();
                }

                /* JADX WARN: Removed duplicated region for block: B:39:0x007d  */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final int LIZ(X.C2374731Hqu r13, int r14) throws java.io.IOException {
                    /*
                        Method dump skipped, instructions count: 910
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C2374721Hqt.LIZ(X.1Hqu, int):int");
                }
            };
            this.LIZ = r1.LIZIZ();
            r1.close();
            inputStream.close();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.ut.res14", "gxmpchufled", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = new StringBuilder("getXmpChunkFlexData PngLoader exception ");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            sb.append(Unit.INSTANCE);
            LIZJ(sb.toString());
        }
    }

    public final void setFlexDataAndPadding(FlexData flexData, Rect padding) {
        Intrinsics.checkNotNullParameter(flexData, "flexData");
        Intrinsics.checkNotNullParameter(padding, "padding");
        this.LIZ = flexData;
        this.LIZIZ = padding;
    }

    /* JADX WARN: Not initialized variable reg: 8, insn: 0x00ae: IF  (r8 I:??[int, boolean, OBJECT, ARRAY, byte, short, char]) == (0 ??[int, boolean, OBJECT, ARRAY, byte, short, char])  -> B:58:? (LINE:67502254), block:B:41:0x00ae */
    public final Pair<NinePatchDrawable, Bitmap> getLocalResizableDrawable(View view, String str, float f, boolean z) throws IOException {
        boolean z2;
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2;
        if (str != null && str.length() != 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2) {
            LIZJ("loadLocalResizableImg path is empty");
            return null;
        }
        this.LIZJ = str;
        try {
            try {
                fileInputStream = new FileInputStream(str);
                try {
                    LIZIZ(fileInputStream);
                    Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(str);
                    if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile != null) {
                        NinePatchDrawable ninePatchDrawableBuildNinePatchDrawable = buildNinePatchDrawable(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile, view, f, z);
                        if (ninePatchDrawableBuildNinePatchDrawable != null) {
                            Pair<NinePatchDrawable, Bitmap> pair = new Pair<>(ninePatchDrawableBuildNinePatchDrawable, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile);
                            fileInputStream.close();
                            return pair;
                        }
                        fileInputStream.close();
                        return null;
                    }
                    LIZJ("loadLocalResizableImg srcBitmap is null");
                    try {
                        fileInputStream.close();
                        return null;
                    } catch (IOException e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.li.ch.ut.res14", "glocres13dra1", "java/io/IOException", ProfileManager.VERSION);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("loadLocalResizableImg ");
                        sb.append(e.getMessage());
                        sb.append('}');
                        LIZJ(StringBuilderCache.release(sb));
                        return null;
                    }
                } catch (Exception e2) {
                    e = e2;
                    CatcherTrace.reportThrowable(e, "c.b.a.li.ch.ut.res14", "glocres13dra1", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("loadLocalResizableImg getImageFilePath ");
                    sb2.append(e.getMessage());
                    LIZJ(StringBuilderCache.release(sb2));
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                            return null;
                        } catch (IOException e3) {
                            CatcherTrace.reportThrowable(e3, "c.b.a.li.ch.ut.res14", "glocres13dra1", "java/io/IOException", ProfileManager.VERSION);
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("loadLocalResizableImg ");
                            sb3.append(e3.getMessage());
                            sb3.append('}');
                            LIZJ(StringBuilderCache.release(sb3));
                            return null;
                        }
                    }
                    return null;
                }
            } catch (Throwable th) {
                if (fileInputStream2 != null) {
                    try {
                        fileInputStream2.close();
                        throw th;
                    } catch (IOException e4) {
                        CatcherTrace.reportThrowable(e4, "c.b.a.li.ch.ut.res14", "glocres13dra1", "java/io/IOException", ProfileManager.VERSION);
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("loadLocalResizableImg ");
                        sb4.append(e4.getMessage());
                        sb4.append('}');
                        LIZJ(StringBuilderCache.release(sb4));
                        throw th;
                    }
                }
                throw th;
            }
        } catch (Exception e5) {
            e = e5;
            fileInputStream = null;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final NinePatchDrawable buildNinePatchDrawable(Bitmap srcBitmap, View view, float f, boolean z) {
        byte[] bArrLJFF;
        ByteBuffer byteBufferOrder;
        DisplayMetrics displayMetrics;
        float f2 = f;
        Intrinsics.checkNotNullParameter(srcBitmap, "srcBitmap");
        if (f2 <= 0.0f) {
            Resources resourcesLJIJI = C1621630sBy.LJIJI();
            if (resourcesLJIJI != null && (displayMetrics = resourcesLJIJI.getDisplayMetrics()) != null) {
                f2 = displayMetrics.density / 3.0f;
            } else {
                f2 = 1.0f;
            }
        }
        FlexData flexData = this.LIZ;
        if (flexData != null && Build.VERSION.SDK_INT >= 28 && new SettingKey<Boolean>() { // from class: X.0rnt
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue()) {
            int width = (int) (srcBitmap.getWidth() * f2);
            int height = (int) (srcBitmap.getHeight() * f2);
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            float[] fArr = flexData.textSetting;
            float f3 = width;
            this.LIZIZ.left = LIZ((int) ((fArr[2] / 100.0f) * f3), width);
            this.LIZIZ.right = LIZ((int) ((fArr[3] / 100.0f) * f3), width);
            float f4 = height;
            this.LIZIZ.top = LIZ((int) ((fArr[0] / 100.0f) * f4), height);
            this.LIZIZ.bottom = LIZ((int) ((fArr[1] / 100.0f) * f4), height);
            float[] fArr2 = flexData.flexSetting;
            float f5 = (fArr2[2] / 100.0f) * f3;
            float f6 = f3 - ((fArr2[3] / 100.0f) * f3);
            arrayList.add(Integer.valueOf((int) f5));
            arrayList.add(Integer.valueOf((int) f6));
            float f7 = (fArr2[0] / 100.0f) * f4;
            float f8 = f4 - ((fArr2[1] / 100.0f) * f4);
            arrayList2.add(Integer.valueOf((int) f7));
            arrayList2.add(Integer.valueOf((int) f8));
            if (!arrayList2.isEmpty() && !arrayList.isEmpty()) {
                int size = arrayList.size();
                int size2 = arrayList2.size();
                Integer num = (Integer) arrayList.get(0);
                if (num != null && num.intValue() == 0) {
                    size--;
                }
                Integer num2 = (Integer) arrayList.get(arrayList.size() - 1);
                if (num2 != null && num2.intValue() == width) {
                    size--;
                }
                Integer num3 = (Integer) arrayList2.get(0);
                if (num3 != null && num3.intValue() == 0) {
                    size2--;
                }
                Integer num4 = (Integer) arrayList2.get(arrayList2.size() - 1);
                if (num4 != null && num4.intValue() == height) {
                    size2--;
                }
                int i = size * size2;
                ByteBuffer byteBufferOrder2 = ByteBuffer.allocate((arrayList.size() + 8 + arrayList2.size() + i) * 4).order(ByteOrder.nativeOrder());
                byteBufferOrder2.put((byte) 1);
                byteBufferOrder2.put((byte) arrayList.size());
                byteBufferOrder2.put((byte) arrayList2.size());
                byteBufferOrder2.put((byte) i);
                byteBufferOrder2.putInt(0);
                byteBufferOrder2.putInt(0);
                byteBufferOrder2.putInt(this.LIZIZ.left);
                byteBufferOrder2.putInt(this.LIZIZ.right);
                byteBufferOrder2.putInt(this.LIZIZ.top);
                byteBufferOrder2.putInt(this.LIZIZ.bottom);
                byteBufferOrder2.putInt(0);
                Iterator it = arrayList.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (it.hasNext()) {
                    Object next = it.next();
                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                    byteBufferOrder2.putInt(LIZ(((Number) next).intValue(), width));
                }
                Iterator it2 = arrayList2.iterator();
                Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                while (it2.hasNext()) {
                    Object next2 = it2.next();
                    Intrinsics.checkNotNullExpressionValue(next2, "next(...)");
                    byteBufferOrder2.putInt(LIZ(((Number) next2).intValue(), height));
                }
                for (int i2 = 0; i2 < i; i2++) {
                    byteBufferOrder2.putInt(1);
                }
                bArrLJFF = byteBufferOrder2.array();
            } else {
                "Regions must not be empty!".toString();
                throw new IllegalArgumentException("Regions must not be empty!");
            }
        } else {
            if (srcBitmap.getNinePatchChunk() != null && (byteBufferOrder = ByteBuffer.wrap(srcBitmap.getNinePatchChunk()).order(ByteOrder.nativeOrder())) != null && byteBufferOrder.get() != 0) {
                byteBufferOrder.get();
                byteBufferOrder.get();
                byteBufferOrder.get();
                byteBufferOrder.getInt();
                byteBufferOrder.getInt();
                this.LIZIZ.left = (int) (byteBufferOrder.getInt() * f2);
                this.LIZIZ.right = (int) (byteBufferOrder.getInt() * f2);
                this.LIZIZ.top = (int) (byteBufferOrder.getInt() * f2);
                this.LIZIZ.bottom = (int) (byteBufferOrder.getInt() * f2);
            }
            bArrLJFF = LiveImageUtils.LJFF(srcBitmap.getNinePatchChunk(), f2, false, false);
        }
        if (bArrLJFF != null && bArrLJFF != null) {
            int width2 = srcBitmap.getWidth();
            int height2 = srcBitmap.getHeight();
            Matrix matrix = new Matrix();
            matrix.postScale(f2, f2);
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(srcBitmap, 0, 0, width2, height2, matrix, true);
            Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
            if (!Intrinsics.areEqual(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, srcBitmap) && new SettingKey<Boolean>() { // from class: X.0rnu
                {
                    Boolean bool = Boolean.TRUE;
                }
            }.getValue().booleanValue() && z) {
                srcBitmap.recycle();
            }
            NinePatchDrawable ninePatchDrawable = new NinePatchDrawable(C1621630sBy.LJIJI(), bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, bArrLJFF, this.LIZIZ, null);
            ninePatchDrawable.setBounds(0, 0, ninePatchDrawable.getIntrinsicWidth(), ninePatchDrawable.getIntrinsicHeight());
            if (view != null) {
                view.setBackground(ninePatchDrawable);
                Rect rect = this.LIZIZ;
                view.setPadding(rect.left, rect.top, rect.right, rect.bottom);
            }
            return ninePatchDrawable;
        }
        return null;
    }
}
