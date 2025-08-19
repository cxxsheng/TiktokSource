package X;

import android.graphics.Bitmap;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.framwork.core.sdkmonitor.MonitorNetUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ttve.vealgorithm.VEAlgorithm;
import com.ss.android.ttve.vealgorithm.params.VEAlgorithmResult;
import com.ss.android.ttve.vealgorithm.params.VEBachCommonImageParam;
import com.ss.android.ttve.vealgorithm.params.VEBachCommonImageResult;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.infoSticker.customsticker.api.CutoutDataV2;
import com.ss.android.ugc.aweme.infoSticker.customsticker.api.CutoutException;
import com.ss.android.ugc.aweme.infoSticker.customsticker.helper.Location;
import com.ss.android.ugc.aweme.sticker.custom.CustomStickerMobHelper;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.android.vesdk.VERect;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import java.io.File;
import java.io.FileInputStream;
import java.util.ArrayList;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0TuU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C765990TuU<T> implements ObservableOnSubscribe {
    public final /* synthetic */ String LIZ;
    public final /* synthetic */ Integer LIZIZ;
    public final /* synthetic */ Integer LIZJ;
    public final /* synthetic */ VEAlgorithm LIZLLL;
    public final /* synthetic */ String LJ;
    public final /* synthetic */ VEBachCommonImageParam LJFF;
    public final /* synthetic */ long LJI;

    public C765990TuU(long j, VEAlgorithm vEAlgorithm, VEBachCommonImageParam vEBachCommonImageParam, Integer num, Integer num2, String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = num;
        this.LIZJ = num2;
        this.LIZLLL = vEAlgorithm;
        this.LJ = str2;
        this.LJFF = vEBachCommonImageParam;
        this.LJI = j;
    }

    @Override // io.reactivex.ObservableOnSubscribe
    public final void subscribe(final ObservableEmitter<CutoutDataV2> emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        String str = this.LIZ;
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = (T) this.LIZIZ;
        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        objectRef2.element = (T) this.LIZJ;
        final VEAlgorithm vEAlgorithm = this.LIZLLL;
        final long j = this.LJI;
        vEAlgorithm.setProcessListener(new InterfaceC1098730eaa() { // from class: X.0TuV
            @Override // X.InterfaceC1098730eaa
            public final void LIZ(float f, boolean z) throws Throwable {
                VEBachCommonImageResult vEBachCommonImageResult;
                VERect vERect;
                String str2;
                Integer numValueOf;
                Integer numValueOf2;
                Integer numValueOf3;
                Integer numValueOf4;
                C743850Szs c743850Szs = C743850Szs.LIZJ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("process:");
                sb.append(f);
                sb.append(" finished:");
                sb.append(z);
                c743850Szs.LJIILIIL("SaliencyCutout", "algProcess", StringBuilderCache.release(sb));
                if (f >= 1.0f || z) {
                    VEAlgorithmResult result = vEAlgorithm.getResult();
                    FileInputStream fileInputStream = null;
                    if ((result instanceof VEBachCommonImageResult) && (vEBachCommonImageResult = (VEBachCommonImageResult) result) != null) {
                        VEBachCommonImageResult.MattingContent mattingContent = vEBachCommonImageResult.mattingContent;
                        if (mattingContent != null) {
                            vERect = mattingContent.box;
                            str2 = mattingContent.outputPath;
                        } else {
                            vERect = null;
                            str2 = null;
                        }
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("path:");
                        sb2.append(str2);
                        sb2.append(", boxW:");
                        if (vERect != null) {
                            numValueOf = Integer.valueOf(vERect.width);
                        } else {
                            numValueOf = null;
                        }
                        sb2.append(numValueOf);
                        sb2.append(" boxH:");
                        if (vERect != null) {
                            numValueOf2 = Integer.valueOf(vERect.height);
                        } else {
                            numValueOf2 = null;
                        }
                        sb2.append(numValueOf2);
                        sb2.append(" boxX:");
                        if (vERect != null) {
                            numValueOf3 = Integer.valueOf(vERect.x);
                        } else {
                            numValueOf3 = null;
                        }
                        sb2.append(numValueOf3);
                        sb2.append(" boxY:");
                        if (vERect != null) {
                            numValueOf4 = Integer.valueOf(vERect.y);
                        } else {
                            numValueOf4 = null;
                        }
                        sb2.append(numValueOf4);
                        c743850Szs.LJIILIIL("SaliencyCutout", "cutoutResult", StringBuilderCache.release(sb2));
                        C418520GMl tag = C418520GMl.LIZIZ;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("[SaliencyCutout:saliencyCutoutSticker] new get result cost :");
                        sb3.append(System.currentTimeMillis() - j);
                        StringBuilderCache.release(sb3);
                        Intrinsics.checkNotNullParameter(tag, "tag");
                        if (!vEBachCommonImageResult.mattingContent.isValid) {
                            C765990TuU.LIZ(j, emitter, "cutout result invalid!", Boolean.TRUE);
                            return;
                        }
                        if (vERect != null && str2 != null && str2.length() != 0) {
                            try {
                                try {
                                    FileInputStream fileInputStreamLIZIZ = C766030TuY.LIZIZ(new File(str2));
                                    try {
                                        byte[] byteArray = MonitorNetUtil.toByteArray(fileInputStreamLIZIZ);
                                        FileUtils.LIZLLL(fileInputStreamLIZIZ);
                                        if (byteArray == null) {
                                            C765990TuU.LIZ(j, emitter, "rgba data is null", Boolean.FALSE);
                                            return;
                                        }
                                        long jCurrentTimeMillis = System.currentTimeMillis();
                                        Bitmap bitmapLIZ = C766020TuX.LIZ(vERect.width, vERect.height, byteArray);
                                        if (bitmapLIZ != null) {
                                            StringBuilder sb4 = StringBuilderCache.get();
                                            sb4.append("[SaliencyCutout:saliencyCutoutSticker] studio createMyBitmap :");
                                            sb4.append(System.currentTimeMillis() - jCurrentTimeMillis);
                                            StringBuilderCache.release(sb4);
                                        } else {
                                            bitmapLIZ = null;
                                        }
                                        CutoutDataV2 cutoutDataV2 = new CutoutDataV2(bitmapLIZ, new ArrayList(), new Location(vERect.x, vERect.y, vERect.width, vERect.height), objectRef.element, objectRef2.element);
                                        CustomStickerMobHelper.LJIIJJI(true);
                                        StringBuilder sb5 = StringBuilderCache.get();
                                        sb5.append("[SaliencyCutout:saliencyCutoutSticker] new all cost :");
                                        sb5.append(System.currentTimeMillis() - j);
                                        StringBuilderCache.release(sb5);
                                        emitter.onNext(cutoutDataV2);
                                        emitter.onComplete();
                                    } catch (Throwable th) {
                                        th = th;
                                        fileInputStream = fileInputStreamLIZIZ;
                                        FileUtils.LIZLLL(fileInputStream);
                                        throw th;
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.inf2.cus3.cutout.SaliencyImageCutoutHelperKt$handleSaliencyCutout$1$1", "opr", "java/lang/Exception", ProfileManager.VERSION);
                                C743850Szs.LIZJ.LJI("SaliencyCutout", e);
                                long j2 = j;
                                ObservableEmitter<CutoutDataV2> observableEmitter = emitter;
                                String message = e.getMessage();
                                if (message == null) {
                                    message = "";
                                }
                                C765990TuU.LIZ(j2, observableEmitter, message, Boolean.FALSE);
                            }
                        } else {
                            C765990TuU.LIZ(j, emitter, "cutout result invalid! box or path null", Boolean.FALSE);
                        }
                    } else {
                        C765990TuU.LIZ(j, emitter, "result is null!", Boolean.FALSE);
                    }
                }
            }
        });
        VEAlgorithm vEAlgorithm2 = this.LIZLLL;
        final long j2 = this.LJI;
        vEAlgorithm2.setErrorListener(new InterfaceC1098740eab() { // from class: X.0TuW
            @Override // X.InterfaceC1098740eab
            public final void onError(int i, String str2) {
                long j3 = j2;
                ObservableEmitter<CutoutDataV2> observableEmitter = emitter;
                Intrinsics.checkNotNull(str2);
                C765990TuU.LIZ(j3, observableEmitter, str2, Boolean.FALSE);
                C743850Szs c743850Szs = C743850Szs.LIZJ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("errCode:");
                sb.append(i);
                sb.append(" errMsg:");
                sb.append(str2);
                c743850Szs.LJIILJJIL("SaliencyCutout", "algError", StringBuilderCache.release(sb));
            }
        });
        Triple<String, Integer, Integer> tripleLIZ = C765960TuR.LIZ(this.LIZ, this.LJ);
        String first = tripleLIZ.getFirst();
        if (first != null) {
            str = first;
        }
        objectRef.element = (T) tripleLIZ.getSecond();
        objectRef2.element = (T) tripleLIZ.getThird();
        VEAlgorithm vEAlgorithm3 = this.LIZLLL;
        VEBachCommonImageParam vEBachCommonImageParam = this.LJFF;
        vEBachCommonImageParam.path = str;
        vEAlgorithm3.updateParams(vEBachCommonImageParam);
        this.LIZLLL.start();
    }

    public static final void LIZ(long j, ObservableEmitter<CutoutDataV2> observableEmitter, String str, Boolean bool) {
        String string = C2268221DjV.LIZIZ().getString(R.string.__res_0x7f1120ef);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            CustomStickerMobHelper.LJIIJJI(true);
            string = C2268221DjV.LIZIZ().getString(R.string.__res_0x7f1120f0);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        } else {
            CustomStickerMobHelper.LJIIJJI(false);
        }
        C418520GMl c418520GMl = C418520GMl.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[SaliencyCutout:saliencyCutoutSticker] error: ");
        sb.append(str);
        sb.append(" cost :");
        sb.append(System.currentTimeMillis() - j);
        C1G59.LJI(c418520GMl, StringBuilderCache.release(sb));
        observableEmitter.onError(new CutoutException(string, -6, str));
        observableEmitter.onComplete();
    }
}
