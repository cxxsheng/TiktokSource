package X;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Build;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.common.internal.ImmutableMap;
import com.facebook.common.references.CloseableReference;
import com.facebook.common.util.ExceptionWithNoStacktrace;
import com.facebook.common.util.UriUtil;
import com.facebook.imagepipeline.common.ImageDecodeOptions;
import com.facebook.imagepipeline.common.Priority;
import com.facebook.imagepipeline.common.ResizeOptions;
import com.facebook.imagepipeline.core.ImagePipelineConfig;
import com.facebook.imagepipeline.image.CloseableBitmap;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.image.CloseableStaticBitmap;
import com.facebook.imagepipeline.image.EncodedImage;
import com.facebook.imagepipeline.image.QualityInfo;
import com.facebook.imagepipeline.producers.Consumer;
import com.facebook.imagepipeline.producers.JobScheduler;
import com.facebook.imagepipeline.producers.ProducerContext;
import com.facebook.imagepipeline.producers.ProducerListener;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imageutils.BitmapUtil;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.0z6y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public abstract class AbstractC1887610z6y extends AbstractC1887910z7S<EncodedImage, CloseableReference<CloseableImage>> {
    public final ProducerListener LIZJ;
    public final ImageDecodeOptions LIZLLL;
    public boolean LJ;
    public final AtomicBoolean LJFF;
    public final /* synthetic */ C1887780z7F LJI;
    public final JobScheduler mJobScheduler;
    public final ProducerContext mProducerContext;

    public abstract int LIZJ(EncodedImage encodedImage);

    public abstract QualityInfo LIZLLL();

    public abstract boolean LJFF(EncodedImage encodedImage, int i);

    @Override // X.AbstractC1887910z7S, X.AbstractC1887410z6e
    public void onCancellationImpl() {
        handleCancellation();
    }

    public void handleCancellation() {
        LJ(true);
        getConsumer().onCancellation();
    }

    @Override // X.AbstractC1887910z7S, X.AbstractC1887410z6e
    public final void LIZ(float f) {
        super.LIZ(f * 0.99f);
    }

    @Override // X.AbstractC1887910z7S, X.AbstractC1887410z6e
    public void onFailureImpl(Throwable th) {
        LJ(true);
        getConsumer().onFailure(th);
    }

    public final void LJ(boolean z) {
        synchronized (this) {
            if (z) {
                if (!this.LJ) {
                    getConsumer().onProgressUpdate(1.0f);
                    this.LJ = true;
                    this.mJobScheduler.clearJob();
                }
            }
        }
    }

    public void setDecodeStatus(EncodedImage encodedImage, int i) {
        boolean zCompareAndSet = this.LJFF.compareAndSet(true, false);
        boolean zIsLast = AbstractC1887410z6e.isLast(i);
        if (zCompareAndSet) {
            if (zIsLast) {
                encodedImage.setDecodeStatus(0);
                return;
            } else {
                encodedImage.setDecodeStatus(1);
                return;
            }
        }
        if (!zIsLast) {
            encodedImage.setDecodeStatus(2);
        } else {
            encodedImage.setDecodeStatus(3);
        }
    }

    @Override // X.AbstractC1887410z6e
    public void onNewResultImpl(EncodedImage encodedImage, int i) {
        boolean zIsTracing;
        try {
            if (C2399681Iq3.isTracing()) {
                C2399681Iq3.beginSection("DecodeProducer#onNewResultImpl");
            }
            boolean zIsLast = AbstractC1887410z6e.isLast(i);
            if (zIsLast && !EncodedImage.isValid(encodedImage)) {
                ExceptionWithNoStacktrace exceptionWithNoStacktrace = new ExceptionWithNoStacktrace("Encoded image is not valid.");
                LJ(true);
                getConsumer().onFailure(exceptionWithNoStacktrace);
                if (zIsTracing) {
                    return;
                } else {
                    return;
                }
            }
            if (!LJFF(encodedImage, i)) {
                if (C2399681Iq3.isTracing()) {
                    C2399681Iq3.endSection();
                    return;
                }
                return;
            }
            boolean zStatusHasFlag = AbstractC1887410z6e.statusHasFlag(i, 4);
            if (zIsLast || zStatusHasFlag || this.mProducerContext.isIntermediateResultExpected()) {
                this.mJobScheduler.scheduleJob();
            }
            if (C2399681Iq3.isTracing()) {
                C2399681Iq3.endSection();
            }
        } finally {
            if (C2399681Iq3.isTracing()) {
                C2399681Iq3.endSection();
            }
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(16:44|(1:46)(1:71)|47|(1:70)(1:51)|52|(15:56|(1:58)|59|(1:63)|64|(1:66)(1:72)|229|73|(1:77)(1:76)|(1:81)(2:80|82)|83|226|(3:246|85|(2:90|91)(6:89|232|92|(2:102|(1:120))(1:100)|101|(16:240|122|(1:124)|125|(1:127)|128|234|129|230|130|131|227|132|133|134|135)(3:249|145|146)))(3:232|92|(3:94|102|(6:110|112|114|120|101|(0)(0))(6:104|106|108|120|101|(0)(0)))(0))|218|219)|68|59|(2:61|63)(1:67)|64|(0)(0)|229|73|(2:77|(4:81|83|226|(0)(0))(0))(0)|218|219) */
    /* JADX WARN: Code restructure failed: missing block: B:215:0x048a, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0267 A[Catch: OutOfMemoryError -> 0x0378, Exception -> 0x037c, DecodeException -> 0x0381, all -> 0x048a, TryCatch #3 {all -> 0x048a, blocks: (B:73:0x01cb, B:76:0x01e3, B:82:0x01f4, B:83:0x01f8, B:85:0x020c, B:87:0x0210, B:90:0x0219, B:91:0x0223, B:92:0x0224, B:94:0x022a, B:96:0x0236, B:98:0x024c, B:100:0x0252, B:101:0x025b, B:122:0x02e8, B:124:0x02ef, B:125:0x02f1, B:127:0x0303, B:128:0x0308, B:131:0x0327, B:133:0x0343, B:137:0x034b, B:138:0x034e, B:145:0x0357, B:146:0x0370, B:173:0x03bc, B:176:0x03d2, B:188:0x0420, B:178:0x03d8, B:180:0x03ea, B:181:0x03ef, B:183:0x03ff, B:185:0x0419, B:190:0x0422, B:192:0x0426, B:194:0x042c, B:195:0x0438, B:197:0x044a, B:198:0x044f, B:159:0x0384, B:160:0x0397, B:166:0x03a1, B:167:0x03b6, B:102:0x0267, B:104:0x026d, B:106:0x0273, B:108:0x027f, B:120:0x02db, B:110:0x0287, B:112:0x028d, B:114:0x0299, B:116:0x02af, B:118:0x02c5, B:81:0x01f1, B:77:0x01e8, B:132:0x0335), top: B:229:0x01cb, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:175:0x03d0 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:180:0x03ea A[Catch: all -> 0x048a, TryCatch #3 {all -> 0x048a, blocks: (B:73:0x01cb, B:76:0x01e3, B:82:0x01f4, B:83:0x01f8, B:85:0x020c, B:87:0x0210, B:90:0x0219, B:91:0x0223, B:92:0x0224, B:94:0x022a, B:96:0x0236, B:98:0x024c, B:100:0x0252, B:101:0x025b, B:122:0x02e8, B:124:0x02ef, B:125:0x02f1, B:127:0x0303, B:128:0x0308, B:131:0x0327, B:133:0x0343, B:137:0x034b, B:138:0x034e, B:145:0x0357, B:146:0x0370, B:173:0x03bc, B:176:0x03d2, B:188:0x0420, B:178:0x03d8, B:180:0x03ea, B:181:0x03ef, B:183:0x03ff, B:185:0x0419, B:190:0x0422, B:192:0x0426, B:194:0x042c, B:195:0x0438, B:197:0x044a, B:198:0x044f, B:159:0x0384, B:160:0x0397, B:166:0x03a1, B:167:0x03b6, B:102:0x0267, B:104:0x026d, B:106:0x0273, B:108:0x027f, B:120:0x02db, B:110:0x0287, B:112:0x028d, B:114:0x0299, B:116:0x02af, B:118:0x02c5, B:81:0x01f1, B:77:0x01e8, B:132:0x0335), top: B:229:0x01cb, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0419 A[Catch: all -> 0x048a, TRY_LEAVE, TryCatch #3 {all -> 0x048a, blocks: (B:73:0x01cb, B:76:0x01e3, B:82:0x01f4, B:83:0x01f8, B:85:0x020c, B:87:0x0210, B:90:0x0219, B:91:0x0223, B:92:0x0224, B:94:0x022a, B:96:0x0236, B:98:0x024c, B:100:0x0252, B:101:0x025b, B:122:0x02e8, B:124:0x02ef, B:125:0x02f1, B:127:0x0303, B:128:0x0308, B:131:0x0327, B:133:0x0343, B:137:0x034b, B:138:0x034e, B:145:0x0357, B:146:0x0370, B:173:0x03bc, B:176:0x03d2, B:188:0x0420, B:178:0x03d8, B:180:0x03ea, B:181:0x03ef, B:183:0x03ff, B:185:0x0419, B:190:0x0422, B:192:0x0426, B:194:0x042c, B:195:0x0438, B:197:0x044a, B:198:0x044f, B:159:0x0384, B:160:0x0397, B:166:0x03a1, B:167:0x03b6, B:102:0x0267, B:104:0x026d, B:106:0x0273, B:108:0x027f, B:120:0x02db, B:110:0x0287, B:112:0x028d, B:114:0x0299, B:116:0x02af, B:118:0x02c5, B:81:0x01f1, B:77:0x01e8, B:132:0x0335), top: B:229:0x01cb, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0426 A[Catch: all -> 0x048a, TryCatch #3 {all -> 0x048a, blocks: (B:73:0x01cb, B:76:0x01e3, B:82:0x01f4, B:83:0x01f8, B:85:0x020c, B:87:0x0210, B:90:0x0219, B:91:0x0223, B:92:0x0224, B:94:0x022a, B:96:0x0236, B:98:0x024c, B:100:0x0252, B:101:0x025b, B:122:0x02e8, B:124:0x02ef, B:125:0x02f1, B:127:0x0303, B:128:0x0308, B:131:0x0327, B:133:0x0343, B:137:0x034b, B:138:0x034e, B:145:0x0357, B:146:0x0370, B:173:0x03bc, B:176:0x03d2, B:188:0x0420, B:178:0x03d8, B:180:0x03ea, B:181:0x03ef, B:183:0x03ff, B:185:0x0419, B:190:0x0422, B:192:0x0426, B:194:0x042c, B:195:0x0438, B:197:0x044a, B:198:0x044f, B:159:0x0384, B:160:0x0397, B:166:0x03a1, B:167:0x03b6, B:102:0x0267, B:104:0x026d, B:106:0x0273, B:108:0x027f, B:120:0x02db, B:110:0x0287, B:112:0x028d, B:114:0x0299, B:116:0x02af, B:118:0x02c5, B:81:0x01f1, B:77:0x01e8, B:132:0x0335), top: B:229:0x01cb, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:197:0x044a A[Catch: all -> 0x048a, TryCatch #3 {all -> 0x048a, blocks: (B:73:0x01cb, B:76:0x01e3, B:82:0x01f4, B:83:0x01f8, B:85:0x020c, B:87:0x0210, B:90:0x0219, B:91:0x0223, B:92:0x0224, B:94:0x022a, B:96:0x0236, B:98:0x024c, B:100:0x0252, B:101:0x025b, B:122:0x02e8, B:124:0x02ef, B:125:0x02f1, B:127:0x0303, B:128:0x0308, B:131:0x0327, B:133:0x0343, B:137:0x034b, B:138:0x034e, B:145:0x0357, B:146:0x0370, B:173:0x03bc, B:176:0x03d2, B:188:0x0420, B:178:0x03d8, B:180:0x03ea, B:181:0x03ef, B:183:0x03ff, B:185:0x0419, B:190:0x0422, B:192:0x0426, B:194:0x042c, B:195:0x0438, B:197:0x044a, B:198:0x044f, B:159:0x0384, B:160:0x0397, B:166:0x03a1, B:167:0x03b6, B:102:0x0267, B:104:0x026d, B:106:0x0273, B:108:0x027f, B:120:0x02db, B:110:0x0287, B:112:0x028d, B:114:0x0299, B:116:0x02af, B:118:0x02c5, B:81:0x01f1, B:77:0x01e8, B:132:0x0335), top: B:229:0x01cb, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0454  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x046e  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0470  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0476  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0224 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:240:0x02e8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:246:0x020c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0357 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01e8 A[Catch: all -> 0x048a, TryCatch #3 {all -> 0x048a, blocks: (B:73:0x01cb, B:76:0x01e3, B:82:0x01f4, B:83:0x01f8, B:85:0x020c, B:87:0x0210, B:90:0x0219, B:91:0x0223, B:92:0x0224, B:94:0x022a, B:96:0x0236, B:98:0x024c, B:100:0x0252, B:101:0x025b, B:122:0x02e8, B:124:0x02ef, B:125:0x02f1, B:127:0x0303, B:128:0x0308, B:131:0x0327, B:133:0x0343, B:137:0x034b, B:138:0x034e, B:145:0x0357, B:146:0x0370, B:173:0x03bc, B:176:0x03d2, B:188:0x0420, B:178:0x03d8, B:180:0x03ea, B:181:0x03ef, B:183:0x03ff, B:185:0x0419, B:190:0x0422, B:192:0x0426, B:194:0x042c, B:195:0x0438, B:197:0x044a, B:198:0x044f, B:159:0x0384, B:160:0x0397, B:166:0x03a1, B:167:0x03b6, B:102:0x0267, B:104:0x026d, B:106:0x0273, B:108:0x027f, B:120:0x02db, B:110:0x0287, B:112:0x028d, B:114:0x0299, B:116:0x02af, B:118:0x02c5, B:81:0x01f1, B:77:0x01e8, B:132:0x0335), top: B:229:0x01cb, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01f1 A[Catch: all -> 0x048a, TryCatch #3 {all -> 0x048a, blocks: (B:73:0x01cb, B:76:0x01e3, B:82:0x01f4, B:83:0x01f8, B:85:0x020c, B:87:0x0210, B:90:0x0219, B:91:0x0223, B:92:0x0224, B:94:0x022a, B:96:0x0236, B:98:0x024c, B:100:0x0252, B:101:0x025b, B:122:0x02e8, B:124:0x02ef, B:125:0x02f1, B:127:0x0303, B:128:0x0308, B:131:0x0327, B:133:0x0343, B:137:0x034b, B:138:0x034e, B:145:0x0357, B:146:0x0370, B:173:0x03bc, B:176:0x03d2, B:188:0x0420, B:178:0x03d8, B:180:0x03ea, B:181:0x03ef, B:183:0x03ff, B:185:0x0419, B:190:0x0422, B:192:0x0426, B:194:0x042c, B:195:0x0438, B:197:0x044a, B:198:0x044f, B:159:0x0384, B:160:0x0397, B:166:0x03a1, B:167:0x03b6, B:102:0x0267, B:104:0x026d, B:106:0x0273, B:108:0x027f, B:120:0x02db, B:110:0x0287, B:112:0x028d, B:114:0x0299, B:116:0x02af, B:118:0x02c5, B:81:0x01f1, B:77:0x01e8, B:132:0x0335), top: B:229:0x01cb, inners: #2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void doDecode(com.facebook.imagepipeline.image.EncodedImage r42, int r43) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1173
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC1887610z6y.doDecode(com.facebook.imagepipeline.image.EncodedImage, int):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1887610z6y(C1887780z7F c1887780z7F, Consumer<CloseableReference<CloseableImage>> consumer, final ProducerContext producerContext, final boolean z, final int i) {
        super(consumer);
        this.LJI = c1887780z7F;
        this.LJFF = new AtomicBoolean(true);
        this.mProducerContext = producerContext;
        this.LIZJ = producerContext.getListener();
        ImageDecodeOptions imageDecodeOptions = producerContext.getImageRequest().getImageDecodeOptions();
        this.LIZLLL = imageDecodeOptions;
        this.LJ = false;
        final Priority priority = producerContext.getPriority();
        this.mJobScheduler = new JobScheduler(c1887780z7F.mExecutor, new AbstractC1887700z77(priority) { // from class: X.0z73
            @Override // X.InterfaceC1887920z7T
            public void run(EncodedImage encodedImage, int i2) throws Throwable {
                if (encodedImage != null) {
                    this.LIZLLL.setDecodeStatus(encodedImage, i2);
                    if (this.LIZLLL.LJI.mDownsampleEnabled && !AbstractC1887410z6e.statusHasFlag(i2, 16)) {
                        ImageRequest imageRequest = producerContext.getImageRequest();
                        if (this.LIZLLL.LJI.mDownsampleEnabledForNetwork || !UriUtil.isNetworkUri(imageRequest.getSourceUri())) {
                            ResizeOptions resizeOptions = imageRequest.getResizeOptions();
                            if (resizeOptions == null) {
                                AbstractC1887720z79.getStrategy();
                            }
                            if (imageRequest.getSampleSize() != -1) {
                                encodedImage.setSampleSize(imageRequest.getSampleSize());
                            } else {
                                encodedImage.setSampleSize(C1887880z7P.determineSampleSize(imageRequest.getRotationOptions(), resizeOptions, encodedImage, i));
                            }
                        }
                    }
                    this.LIZLLL.doDecode(encodedImage, i2);
                }
            }
        }, imageDecodeOptions.minDecodeIntervalMs);
        producerContext.addCallbacks(new C1887250z6O() { // from class: X.0z6z
            @Override // X.InterfaceC1885640z3n
            public void onCancellationRequested() {
                if (z) {
                    this.LIZIZ.handleCancellation();
                }
            }

            @Override // X.C1887250z6O, X.InterfaceC1885640z3n
            public void onIsIntermediateResultExpectedChanged() {
                if (this.LIZIZ.mProducerContext.isIntermediateResultExpected()) {
                    this.LIZIZ.mJobScheduler.scheduleJob();
                }
            }
        });
    }

    public final ImmutableMap LIZIZ(CloseableImage closeableImage, long j, QualityInfo qualityInfo, boolean z, String str, String str2, String str3, String str4, boolean z2, Rect rect, boolean z3, int i, long j2, long j3, int i2, boolean z4, int i3, long j4, long j5, String str5) {
        Object obj;
        Object obj2;
        String strValueOf;
        Object obj3;
        Object obj4;
        String strName;
        String str6;
        if (!this.LIZJ.requiresExtraMap(this.mProducerContext.getId())) {
            return null;
        }
        String strValueOf2 = String.valueOf(j);
        String strValueOf3 = String.valueOf(qualityInfo.isOfGoodEnoughQuality());
        String strValueOf4 = String.valueOf(z);
        boolean z5 = closeableImage instanceof CloseableStaticBitmap;
        String str7 = ProfileManager.VERSION;
        if (z5) {
            Bitmap underlyingBitmap = ((CloseableBitmap) closeableImage).getUnderlyingBitmap();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(underlyingBitmap.getWidth());
            sb.append("x");
            sb.append(underlyingBitmap.getHeight());
            String strRelease = StringBuilderCache.release(sb);
            HashMap map = new HashMap(24);
            if (!z4) {
                obj3 = "0";
            } else {
                obj3 = ProfileManager.VERSION;
            }
            map.put("preview_used", obj3);
            map.put("preview_algo", String.valueOf(i3));
            map.put("preview_hash_decode_duration", String.valueOf(j4));
            map.put("preview_duration", String.valueOf(SystemClock.uptimeMillis() - j5));
            map.put("preview_error", str5);
            map.put("bitmapSize", strRelease);
            map.put("queueTime", strValueOf2);
            map.put("hasGoodQuality", strValueOf3);
            map.put("isFinal", strValueOf4);
            map.put("encodedImageSize", str2);
            map.put("imageFormat", str);
            map.put("requestedImageSize", str3);
            map.put("sampleSize", str4);
            map.put("bitmapRamSize", String.valueOf(BitmapUtil.getSizeInBytes(underlyingBitmap)));
            if (!z2) {
                obj4 = "0";
            } else {
                obj4 = ProfileManager.VERSION;
            }
            map.put("isCrop", obj4);
            Bitmap.Config config = underlyingBitmap.getConfig();
            if (config == null) {
                strName = "unknown";
            } else {
                strName = config.name();
            }
            map.put("extra_bitmap_config", strName);
            if (!z3) {
                str7 = "0";
            }
            map.put("heic_sys_first", str7);
            map.put("heic_custom_decoder", String.valueOf(i));
            if (i2 != 0) {
                map.put("heic_decode_error", String.valueOf(i2));
            }
            if (rect != null) {
                map.put("regionToDecode", rect.flattenToString());
            }
            map.put("imageCount", String.valueOf(closeableImage.getImageCount()));
            int width = underlyingBitmap.getWidth();
            int height = underlyingBitmap.getHeight();
            ArrayList arrayList = new ArrayList();
            Random random = new Random();
            Random random2 = new Random();
            int pixelsToPick = ImagePipelineConfig.getDefaultImageRequestConfig().getPixelsToPick();
            if (C2399681Iq3.isTracing()) {
                C2399681Iq3.beginSection("DecodeProducer#getColors");
            }
            for (int i4 = 0; i4 < pixelsToPick; i4++) {
                if (Build.VERSION.SDK_INT >= 26 && underlyingBitmap.getConfig() != Bitmap.Config.HARDWARE) {
                    arrayList.add(Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_getPixel(underlyingBitmap, random.nextInt(width), random2.nextInt(height))));
                }
            }
            if (C2399681Iq3.isTracing()) {
                C2399681Iq3.endSection();
            }
            Iterator it = arrayList.iterator();
            while (true) {
                if (it.hasNext()) {
                    if (((Integer) it.next()).intValue() != -1) {
                        Iterator it2 = arrayList.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                if (((Integer) it2.next()).intValue() != -16777216) {
                                    Iterator it3 = arrayList.iterator();
                                    while (true) {
                                        if (it3.hasNext()) {
                                            if (((Integer) it3.next()).intValue() != 0) {
                                                str6 = LiveAudienceAvatarConfig.DEFAULT;
                                                break;
                                            }
                                        } else {
                                            str6 = "transparent_suspected";
                                            break;
                                        }
                                    }
                                }
                            } else {
                                str6 = "black_suspected";
                                break;
                            }
                        }
                    }
                } else {
                    str6 = "white_suspected";
                    break;
                }
            }
            map.put("imageQuality", str6);
            if (j2 != -1) {
                map.put("thumb_decode_duration", String.valueOf(j2));
                map.put("thumb_file_size", String.valueOf(j3));
            }
            return ImmutableMap.copyOf((Map) map);
        }
        HashMap map2 = new HashMap(20);
        if (!z4) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        map2.put("preview_used", obj);
        map2.put("preview_algo", String.valueOf(i3));
        map2.put("preview_hash_decode_duration", String.valueOf(j4));
        map2.put("preview_decode_end", String.valueOf(j5));
        map2.put("preview_duration", String.valueOf(SystemClock.uptimeMillis() - j5));
        map2.put("preview_error", str5);
        map2.put("queueTime", strValueOf2);
        map2.put("hasGoodQuality", strValueOf3);
        map2.put("isFinal", strValueOf4);
        map2.put("encodedImageSize", str2);
        map2.put("imageFormat", str);
        map2.put("requestedImageSize", str3);
        map2.put("sampleSize", str4);
        if (!z2) {
            obj2 = "0";
        } else {
            obj2 = ProfileManager.VERSION;
        }
        map2.put("isCrop", obj2);
        if (!z3) {
            str7 = "0";
        }
        map2.put("heic_sys_first", str7);
        map2.put("heic_custom_decoder", String.valueOf(i));
        if (i2 != 0) {
            map2.put("heic_decode_error", String.valueOf(i2));
        }
        if (rect != null) {
            map2.put("regionToDecode", rect.flattenToString());
        }
        if (closeableImage == null) {
            strValueOf = GeckoXAdapter.INVALID_BUCKET_ID;
        } else {
            strValueOf = String.valueOf(closeableImage.getImageCount());
        }
        map2.put("imageCount", strValueOf);
        map2.put("imageQuality", "not_static_image");
        return ImmutableMap.copyOf((Map) map2);
    }
}
