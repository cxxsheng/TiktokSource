package X;

import X.C0GHI;
import X.C1374160lkp;
import X.C1G59;
import X.C532740Ko9;
import X.C754210TbU;
import X.C754230TbW;
import X.C754240TbX;
import X.C754250TbY;
import X.InterfaceC754260TbZ;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.property.EnableOpenImageQualityReport;
import com.ss.android.ugc.aweme.shortvideo.UploadImageConfig;
import com.ss.android.ugc.aweme.shortvideo.UploadSettingConfig;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.upload.UploadException;
import com.ss.bduploader.BDImageInfo;
import com.ss.bduploader.BDImageUploader;
import com.ss.bduploader.BDImageUploaderAbstractListener;
import com.ss.bduploader.BDImageUploaderListener;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS337S0300000_18;
import kotlin.jvm.internal.ALambdaS955S0100000_18;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TbW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C754230TbW {
    public static final /* synthetic */ int LJIIJJI = 0;
    public final List<String> LIZ;
    public final UploadImageConfig LIZIZ;
    public final UploadSettingConfig LIZJ;
    public final String LIZLLL;
    public final InterfaceC754260TbZ LJ;
    public final VideoPublishEditModel LJFF;
    public final Map<String, Integer> LJI;
    public final Map<String, BDImageInfo> LJII;
    public final C754240TbX LJIIIIZZ;
    public final Object LJIIIZ;
    public final HashSet<BDImageUploader> LJIIJ;

    public final void LIZJ() {
        if (this.LIZ.isEmpty()) {
            Throwable th = new Throwable();
            CreativeMonitorExperiment creativeMonitorExperiment = CreativeMonitorExperiment.LIZ;
            EnsureManager.ensureNotReachHere(th, "ImageListUploader empty imagePaths");
            InterfaceC754260TbZ interfaceC754260TbZ = this.LJ;
            UploadException.Companion.getClass();
            interfaceC754260TbZ.LIZ(new C754220TbV(C753890Tay.LIZ(null, "ImageListUploader empty imagePaths")));
            return;
        }
        LIZLLL(LIZ(0));
    }

    public final void LIZIZ(BDImageUploader bDImageUploader) {
        synchronized (this.LJIIIZ) {
            this.LJIIJ.remove(bDImageUploader);
        }
        bDImageUploader.close();
    }

    public final C754250TbY LIZ(int i) {
        return new C754250TbY(i, Math.min(i + 10, this.LIZ.size()) - i);
    }

    public final void LIZLLL(final C754250TbY c754250TbY) {
        try {
            final BDImageUploader bDImageUploaderLJ = C21442218oz.LJ(this.LIZIZ, this.LIZJ, this.LIZLLL);
            try {
                try {
                    List<String> list = this.LIZ;
                    int i = c754250TbY.LIZ;
                    final String[] strArr = (String[]) list.subList(i, c754250TbY.LIZIZ + i).toArray(new String[0]);
                    if (EnableOpenImageQualityReport.LIZ()) {
                        bDImageUploaderLJ.setProcessActionType(2);
                        bDImageUploaderLJ.setEnableCommitUpload(2);
                        bDImageUploaderLJ.setAbstractListener(new BDImageUploaderAbstractListener() { // from class: X.0Tb5
                            @Override // com.ss.bduploader.BDImageUploaderAbstractListener
                            public final String getStringFromExtern(int i2) {
                                return C754310Tbe.LIZ(this.LIZ.LJFF, ArraysKt___ArraysKt.toList(strArr));
                            }
                        });
                    }
                    bDImageUploaderLJ.setListener(new BDImageUploaderListener() { // from class: com.ss.android.ugc.aweme.shortvideo.publisher.imagegroup.ConcurrentImageListUploader$startUpload$uploadImageListUseBDUploader$2
                        @Override // com.ss.bduploader.BDImageUploaderListener
                        public final int imageUploadCheckNetState(int i2, int i3) {
                            return C532740Ko9.LIZIZ("ImageListUploader");
                        }

                        @Override // com.ss.bduploader.BDImageUploaderListener
                        public final void onLog(int i2, int i3, String str) {
                            C1G59.LJIILJJIL(C0GHI.LIZIZ, "ttmn", str);
                        }

                        @Override // com.ss.bduploader.BDImageUploaderListener
                        public final void onNotify(int i2, final long j, BDImageInfo bDImageInfo) {
                            if (i2 != 0) {
                                if (i2 != 1) {
                                    if (i2 != 3) {
                                        if (i2 != 122) {
                                            if (i2 != 6) {
                                                if (i2 == 7) {
                                                    C754230TbW c754230TbW = this.LIZ;
                                                    BDImageUploader bDImageUploader = bDImageUploaderLJ;
                                                    LIZ(bDImageInfo, c754230TbW, bDImageUploader, c754250TbY, "ImageFail", new ALambdaS337S0300000_18(c754230TbW, bDImageUploader, bDImageInfo, 0));
                                                    C1374160lkp.LIZJ();
                                                    return;
                                                }
                                                return;
                                            }
                                            C754230TbW c754230TbW2 = this.LIZ;
                                            LIZ(bDImageInfo, c754230TbW2, bDImageUploaderLJ, c754250TbY, "ImageComplete", new ALambdaS955S0100000_18(c754230TbW2, 8));
                                            C1374160lkp.LIZJ();
                                            return;
                                        }
                                        if (!EnableOpenImageQualityReport.LIZ()) {
                                            return;
                                        }
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append(this.LIZ.LIZLLL);
                                        sb.append(" one group complete from:");
                                        sb.append(c754250TbY.LIZ);
                                        sb.append(" size:");
                                        sb.append(c754250TbY.LIZIZ);
                                        String msg = StringBuilderCache.release(sb);
                                        Intrinsics.checkNotNullParameter(msg, "msg");
                                        C754250TbY c754250TbY2 = c754250TbY;
                                        if (c754250TbY2.LIZ + c754250TbY2.LIZIZ >= this.LIZ.LIZ.size()) {
                                            C754230TbW c754230TbW3 = this.LIZ;
                                            c754230TbW3.LJ.LIZ(new C754210TbU(c754230TbW3.LJII));
                                        } else {
                                            C754230TbW c754230TbW4 = this.LIZ;
                                            C754250TbY c754250TbY3 = c754250TbY;
                                            c754230TbW4.LIZLLL(c754230TbW4.LIZ(c754250TbY3.LIZ + c754250TbY3.LIZIZ));
                                        }
                                        C1374160lkp.LIZJ();
                                        return;
                                    }
                                    this.LIZ.LIZIZ(bDImageUploaderLJ);
                                    return;
                                }
                                final C754230TbW c754230TbW5 = this.LIZ;
                                LIZ(bDImageInfo, c754230TbW5, bDImageUploaderLJ, c754250TbY, "ImageProgress", new Function2<Integer, BDImageInfo, Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.publisher.imagegroup.ConcurrentImageListUploader$startUpload$uploadImageListUseBDUploader$2$onNotify$3
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(2);
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Unit invoke(Integer num, BDImageInfo bDImageInfo2) {
                                        final int iIntValue = num.intValue();
                                        Intrinsics.checkNotNullParameter(bDImageInfo2, "<unused var>");
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append(c754230TbW5.LIZLLL);
                                        sb2.append(" index:");
                                        sb2.append(iIntValue);
                                        sb2.append(" progress: ");
                                        sb2.append((int) j);
                                        String msg2 = StringBuilderCache.release(sb2);
                                        Intrinsics.checkNotNullParameter(msg2, "msg");
                                        final C754230TbW c754230TbW6 = c754230TbW5;
                                        C754240TbX c754240TbX = c754230TbW6.LJIIIIZZ;
                                        final long j2 = j;
                                        C754240TbX.LIZ(c754240TbX, new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.publisher.imagegroup.ConcurrentImageListUploader$startUpload$uploadImageListUseBDUploader$2$onNotify$3.1
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(0);
                                            }

                                            @Override // kotlin.jvm.functions.Function0
                                            public /* bridge */ /* synthetic */ Unit invoke() {
                                                C754230TbW c754230TbW7 = c754230TbW6;
                                                InterfaceC754260TbZ interfaceC754260TbZ = c754230TbW7.LJ;
                                                int i3 = iIntValue;
                                                c754230TbW7.LJI.put(c754230TbW7.LIZ.get(i3), Integer.valueOf((int) j2));
                                                Iterator it = ((LinkedHashMap) c754230TbW7.LJI).values().iterator();
                                                int iIntValue2 = 0;
                                                while (it.hasNext()) {
                                                    iIntValue2 += ((Number) it.next()).intValue();
                                                }
                                                interfaceC754260TbZ.onProgress(iIntValue2 / c754230TbW7.LIZ.size());
                                                return Unit.INSTANCE;
                                            }
                                        });
                                        return Unit.INSTANCE;
                                    }
                                });
                                return;
                            }
                            if (!EnableOpenImageQualityReport.LIZ()) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append(this.LIZ.LIZLLL);
                                sb2.append(" one group complete from:");
                                sb2.append(c754250TbY.LIZ);
                                sb2.append(" size:");
                                sb2.append(c754250TbY.LIZIZ);
                                String msg2 = StringBuilderCache.release(sb2);
                                Intrinsics.checkNotNullParameter(msg2, "msg");
                                this.LIZ.LIZIZ(bDImageUploaderLJ);
                                C754250TbY c754250TbY4 = c754250TbY;
                                if (c754250TbY4.LIZ + c754250TbY4.LIZIZ >= this.LIZ.LIZ.size()) {
                                    C754230TbW c754230TbW6 = this.LIZ;
                                    c754230TbW6.LJ.LIZ(new C754210TbU(c754230TbW6.LJII));
                                } else {
                                    C754230TbW c754230TbW7 = this.LIZ;
                                    C754250TbY c754250TbY5 = c754250TbY;
                                    c754230TbW7.LIZLLL(c754230TbW7.LIZ(c754250TbY5.LIZ + c754250TbY5.LIZIZ));
                                }
                                C1374160lkp.LIZJ();
                                return;
                            }
                            this.LIZ.LIZIZ(bDImageUploaderLJ);
                        }

                        public static final void LIZ(BDImageInfo bDImageInfo, C754230TbW c754230TbW, BDImageUploader bDImageUploader, C754250TbY c754250TbY2, String str, Function2<? super Integer, ? super BDImageInfo, Unit> function2) {
                            if (bDImageInfo == null) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append(str);
                                sb.append(" and Null info ");
                                sb.append(c754230TbW.LIZLLL);
                                String strRelease = StringBuilderCache.release(sb);
                                Throwable th = new Throwable();
                                CreativeMonitorExperiment creativeMonitorExperiment = CreativeMonitorExperiment.LIZ;
                                EnsureManager.ensureNotReachHere(th, strRelease);
                                c754230TbW.LIZIZ(bDImageUploader);
                                C754230TbW.LJ(c754230TbW, bDImageInfo, strRelease);
                                return;
                            }
                            function2.invoke(Integer.valueOf(c754250TbY2.LIZ + bDImageInfo.mFileIndex), bDImageInfo);
                        }
                    });
                    bDImageUploaderLJ.setFilePath(c754250TbY.LIZIZ, strArr);
                    bDImageUploaderLJ.start();
                    synchronized (this.LJIIIZ) {
                        this.LJIIJ.add(bDImageUploaderLJ);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.pub6.ima5.con50", "stupl5imliusebdupl", "java/lang/Exception", ProfileManager.VERSION);
                    LIZIZ(bDImageUploaderLJ);
                    throw e;
                }
            } catch (Throwable th) {
                synchronized (this.LJIIIZ) {
                    this.LJIIJ.add(bDImageUploaderLJ);
                    throw th;
                }
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sho.pub6.ima5.con50", "stupl5imliusebdupl", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.LIZLLL);
            sb.append(' ');
            String message = e2.getMessage();
            if (message == null) {
                message = "init crash";
            }
            sb.append(message);
            LJ(this, null, StringBuilderCache.release(sb));
        }
    }

    public static final void LJ(C754230TbW c754230TbW, BDImageInfo bDImageInfo, String str) {
        InterfaceC754260TbZ interfaceC754260TbZ = c754230TbW.LJ;
        UploadException.Companion.getClass();
        interfaceC754260TbZ.LIZ(new C754220TbV(C753890Tay.LIZ(bDImageInfo, str)));
    }

    public /* synthetic */ C754230TbW(List list, UploadImageConfig uploadImageConfig, UploadSettingConfig uploadSettingConfig, String str, InterfaceC754260TbZ interfaceC754260TbZ) {
        this(list, uploadImageConfig, uploadSettingConfig, str, interfaceC754260TbZ, null);
    }

    public C754230TbW(List<String> imagePaths, UploadImageConfig imageConfig, UploadSettingConfig settingConfig, String uploadScene, InterfaceC754260TbZ callback, VideoPublishEditModel videoPublishEditModel) {
        Intrinsics.checkNotNullParameter(imagePaths, "imagePaths");
        Intrinsics.checkNotNullParameter(imageConfig, "imageConfig");
        Intrinsics.checkNotNullParameter(settingConfig, "settingConfig");
        Intrinsics.checkNotNullParameter(uploadScene, "uploadScene");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ = imagePaths;
        this.LIZIZ = imageConfig;
        this.LIZJ = settingConfig;
        this.LIZLLL = uploadScene;
        this.LJ = callback;
        this.LJFF = videoPublishEditModel;
        this.LJI = new LinkedHashMap();
        this.LJII = new LinkedHashMap();
        this.LJIIIIZZ = new C754240TbX();
        this.LJIIIZ = new Object();
        this.LJIIJ = new HashSet<>();
    }
}
