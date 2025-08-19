package X;

import Y.ACallableS405S0100000_18;
import Y.AContinuationS304S0200000_18;
import android.app.Application;
import android.graphics.Bitmap;
import bolts.Task;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasExtra;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasSegment;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasVideoData;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditPreviewInfo;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditVideoSegment;
import com.ss.android.ugc.aweme.shortvideo.edit.model.VideoCutInfo;
import com.ss.android.ugc.aweme.shortvideo.model.ImageTemplateModel;
import com.ss.android.ugc.aweme.sticker.model.BackgroundVideo;
import com.ss.android.ugc.aweme.tools.extract.ExtractFrameConfig;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.android.vesdk.VEUtils;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0TTz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C751720TTz extends C0TU4 {
    public final CanvasVideoData LJFF;
    public final EditPreviewInfo LJI;
    public final ImageTemplateModel LJII;
    public BackgroundVideo LJIIIIZZ;

    @Override // X.C0TU9
    public final String LIZ() {
        CanvasExtra extra;
        CanvasVideoData canvasVideoData = this.LJFF;
        if (canvasVideoData != null && (extra = canvasVideoData.getExtra()) != null && extra.getFromRecordType() == 7) {
            return "extract_moment_video";
        }
        return "extract_bgv";
    }

    @Override // X.C0TU4
    public final List<C0TRS> LIZIZ() {
        ArrayList arrayList;
        List<CanvasSegment> sourceInfo;
        CanvasVideoData canvasVideoData = this.LJFF;
        if (canvasVideoData != null && (sourceInfo = canvasVideoData.getSourceInfo()) != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(sourceInfo, 10));
            Iterator<T> it = sourceInfo.iterator();
            while (it.hasNext()) {
                arrayList.add(((CanvasSegment) it.next()).getSourcePath());
            }
        } else {
            arrayList = null;
        }
        ArrayList<C0TRS> arrayListLIZ = C751570TTk.LIZ(arrayList);
        if (arrayListLIZ == null) {
            return new ArrayList();
        }
        return arrayListLIZ;
    }

    @Override // X.C0TU4
    public final void LJI(C0TUA listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        super.LJI(listener);
        if (!C0TU4.LIZJ()) {
            return;
        }
        Task.callInBackground(new ACallableS405S0100000_18(this, 9)).continueWith(new AContinuationS304S0200000_18(listener, this, 12));
    }

    public final int[] LJIIIIZZ(EditVideoSegment editVideoSegment) {
        int[] iArr;
        int i = 0;
        if (editVideoSegment.getVideoCutInfo() != null) {
            VideoCutInfo videoCutInfo = editVideoSegment.getVideoCutInfo();
            int iLJ = C751570TTk.LJ((int) (videoCutInfo.getEnd() - videoCutInfo.getStart()));
            iArr = new int[iLJ];
            while (i < iLJ) {
                iArr[i] = (int) (videoCutInfo.getStart() + (ExtractFrameConfig.LIZIZ * i));
                i++;
            }
        } else {
            int iLJ2 = C751570TTk.LJ((int) editVideoSegment.getVideoFileInfo().getDuration());
            iArr = new int[iLJ2];
            while (i < iLJ2) {
                iArr[i] = ExtractFrameConfig.LIZIZ * i;
                i++;
            }
        }
        return iArr;
    }

    public final void LJIIIZ(List<String> list) {
        VEUtils.Resolution resolution;
        CanvasExtra extra;
        if (list != null && (!list.isEmpty())) {
            for (String str : list) {
                String strLIZIZ = this.LIZIZ.LIZIZ();
                Intrinsics.checkNotNullExpressionValue(strLIZIZ, "generatePhotoPath(...)");
                if (StringsKt__StringsJVMKt.endsWith$default(str, ".rgba", false, 2, null)) {
                    CanvasVideoData canvasVideoData = this.LJFF;
                    if (canvasVideoData != null && (extra = canvasVideoData.getExtra()) != null && extra.getWidth() == 720) {
                        resolution = VEUtils.Resolution.RES_720P;
                    } else {
                        resolution = VEUtils.Resolution.RES_1080P;
                    }
                    int iConvertRGBAToIMG = VEUtils.ConvertRGBAToIMG(str, strLIZIZ, resolution, VEUtils.ImgType.Img_jpeg);
                    if (iConvertRGBAToIMG != 0) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("CanvasExtractor-");
                        sb.append("error_code:");
                        sb.append(iConvertRGBAToIMG);
                        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                        sb.append("path:");
                        sb.append(str);
                        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                        sb.append("file_exist:");
                        sb.append(FileUtils.LIZJ(str));
                        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                        String strRelease = StringBuilderCache.release(sb);
                        Intrinsics.checkNotNullExpressionValue(strRelease, "toString(...)");
                        InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("CanvasExtractor -> start: saveVideoFrames fail, ");
                        sb2.append(strRelease);
                        interfaceC699930RQuLJFF.e(StringBuilderCache.release(sb2));
                        LJ(iConvertRGBAToIMG, strRelease);
                    } else {
                        LJ(iConvertRGBAToIMG, "");
                    }
                } else {
                    Intrinsics.checkNotNull(str);
                    Bitmap bitmapLIZ = C540660L2f.LIZ(str, ExtractFrameConfig.LIZ);
                    if (bitmapLIZ != null) {
                        C540660L2f.LJII(70, Bitmap.CompressFormat.JPEG, bitmapLIZ, new File(strLIZIZ));
                        InterfaceC699930RQu interfaceC699930RQuLJFF2 = CukaieManifest.LJFF();
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("CanvasExtractor -> start: extract success, save file in:");
                        sb3.append(strLIZIZ);
                        interfaceC699930RQuLJFF2.d(StringBuilderCache.release(sb3));
                    }
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C751720TTz(Application application, CanvasVideoData canvasVideoData, EditPreviewInfo editPreviewInfo, ImageTemplateModel imageTemplateModel) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(editPreviewInfo, "editPreviewInfo");
        this.LJFF = canvasVideoData;
        this.LJI = editPreviewInfo;
        this.LJII = imageTemplateModel;
        this.LJIIIIZZ = null;
    }

    public final void LJIIJ(List<String> list, int[] iArr, String str, int i, int i2) {
        if (list != null && (!list.isEmpty())) {
            int i3 = 0;
            for (String str2 : list) {
                int i4 = i3 + 1;
                int i5 = ExtractFrameConfig.LIZ[0];
                StringBuilder sb = StringBuilderCache.get();
                sb.append(i3);
                sb.append("extract_frame");
                int iSaveVideoFrames = VEUtils.saveVideoFrames(str2, iArr, i5, -1, false, str, StringBuilderCache.release(sb), 1);
                if (iSaveVideoFrames != 0) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("CanvasExtractor-");
                    sb2.append("error_code:");
                    sb2.append(iSaveVideoFrames);
                    sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                    sb2.append("path:");
                    sb2.append(str2);
                    sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                    sb2.append("file_exist:");
                    sb2.append(FileUtils.LIZJ(str2));
                    sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                    sb2.append("video_cnt:");
                    sb2.append(i);
                    sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                    sb2.append("pic_cnt:");
                    sb2.append(i2);
                    String strRelease = StringBuilderCache.release(sb2);
                    Intrinsics.checkNotNullExpressionValue(strRelease, "toString(...)");
                    InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("CanvasExtractor -> start: saveVideoFrames fail, ");
                    sb3.append(strRelease);
                    interfaceC699930RQuLJFF.e(StringBuilderCache.release(sb3));
                    LJ(iSaveVideoFrames, strRelease);
                } else {
                    LJ(iSaveVideoFrames, "");
                }
                i3 = i4;
            }
        }
    }
}
