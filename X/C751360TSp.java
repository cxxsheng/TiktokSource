package X;

import android.content.Context;
import android.database.Cursor;
import android.graphics.BitmapFactory;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModelExtensionKt;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasExtra;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasSegment;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasVideoData;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.images.HDRInfo;
import com.ss.android.ugc.aweme.images.ImageAlbumData;
import com.ss.android.ugc.aweme.images.ImageEditBean;
import com.ss.android.ugc.aweme.images.ImageFilterInfo;
import com.ss.android.ugc.aweme.images.ImageStickerInfo;
import com.ss.android.ugc.aweme.images.ImagesBizModel;
import com.ss.android.ugc.aweme.images.OriginalImageInfo;
import com.ss.android.ugc.aweme.images.PreviewImageInfo;
import com.ss.android.ugc.aweme.services.social.composer.slabs.ImageBizData;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.model.ImageExtraBizModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.utils.FileMetaInfoQueryManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TSp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C751360TSp {
    public static final boolean LJII(String str) {
        try {
            Uri uri = Uri.parse(str);
            if (!uri.isAbsolute()) {
                return false;
            }
            if (!uri.isHierarchical()) {
                return false;
            }
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.ga.ed.ima4", "isuri", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }

    public static final void LJIIIZ(String str) {
        C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("needTransferCanvasToImage toastReason: ");
        sb.append(str);
        C1G59.LJIILIIL(c1776250wDM, StringBuilderCache.release(sb));
    }

    public static final String LJ(Context context, Uri uri) throws IllegalArgumentException {
        Cursor cursorLJFF = new C1EA9(context, uri, new String[]{"_data"}, null, null, null).LJFF();
        Intrinsics.checkNotNull(cursorLJFF);
        int columnIndexOrThrow = cursorLJFF.getColumnIndexOrThrow("_data");
        cursorLJFF.moveToFirst();
        String string = cursorLJFF.getString(columnIndexOrThrow);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        cursorLJFF.close();
        return string;
    }

    public static final String LJFF(Context context, VideoPublishEditModel videoPublishEditModel) {
        CanvasVideoData canvasVideoData = videoPublishEditModel.canvasVideoData;
        Intrinsics.checkNotNull(canvasVideoData);
        List<CanvasSegment> sourceInfo = canvasVideoData.getSourceInfo();
        Intrinsics.checkNotNull(sourceInfo);
        String sourcePath = sourceInfo.get(0).getSourcePath();
        if (LJII(sourcePath)) {
            try {
                Uri uri = Uri.parse(sourcePath);
                Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                sourcePath = LJ(context, uri);
                return sourcePath;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.ima4", "gsopat", "java/lang/Exception", ProfileManager.VERSION);
                CreativeMonitorExperiment creativeMonitorExperiment = CreativeMonitorExperiment.LIZ;
                CrashlyticsWrapper.logException(e);
            }
        }
        return sourcePath;
    }

    public static final String LJI(Context context, String str) {
        if (LJII(str)) {
            try {
                Uri uri = Uri.parse(str);
                Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                str = LJ(context, uri);
                return str;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.ima4", "gsopat", "java/lang/Exception", ProfileManager.VERSION);
                CreativeMonitorExperiment creativeMonitorExperiment = CreativeMonitorExperiment.LIZ;
                CrashlyticsWrapper.logException(e);
            }
        }
        return str;
    }

    public static final Pair<Integer, Integer> LIZLLL(Context context, VideoPublishEditModel model) {
        List<CanvasSegment> sourceInfo;
        CanvasVideoData canvasVideoData;
        List<CanvasSegment> sourceInfo2;
        CanvasVideoData canvasVideoData2;
        CanvasVideoData canvasVideoData3;
        CanvasExtra extra;
        CanvasExtra extra2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(model, "model");
        CanvasVideoData canvasVideoData4 = model.canvasVideoData;
        if (canvasVideoData4 != null) {
            sourceInfo = canvasVideoData4.getSourceInfo();
        } else {
            sourceInfo = null;
        }
        if (C410370FwG.LIZ(sourceInfo) || (canvasVideoData = model.canvasVideoData) == null || (sourceInfo2 = canvasVideoData.getSourceInfo()) == null || sourceInfo2.size() != 1 || (((canvasVideoData2 = model.canvasVideoData) != null && (extra2 = canvasVideoData2.getExtra()) != null && extra2.getCanvasType() == 1) || ((canvasVideoData3 = model.canvasVideoData) != null && (extra = canvasVideoData3.getExtra()) != null && extra.getCanvasType() == 2))) {
            return new Pair<>(0, 0);
        }
        CanvasVideoData canvasVideoData5 = model.canvasVideoData;
        Intrinsics.checkNotNull(canvasVideoData5);
        List<CanvasSegment> sourceInfo3 = canvasVideoData5.getSourceInfo();
        Intrinsics.checkNotNull(sourceInfo3);
        String sourcePath = sourceInfo3.get(0).getSourcePath();
        if (LJII(sourcePath)) {
            try {
                Uri uri = Uri.parse(sourcePath);
                Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                sourcePath = LJ(context, uri);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.ima4", "gcan2phsi", "java/lang/Exception", ProfileManager.VERSION);
                C1G59.LJIIIZ(C1776250wDM.LIZIZ, e);
                return new Pair<>(0, 0);
            }
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(sourcePath, options);
        return new Pair<>(Integer.valueOf(options.outWidth), Integer.valueOf(options.outHeight));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x02e2  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x02fc  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0306  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009f  */
    /* JADX WARN: Type inference failed for: r0v81, types: [T, java.lang.Boolean] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean LJIIIIZZ(com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r10, boolean r11) {
        /*
            Method dump skipped, instructions count: 824
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C751360TSp.LJIIIIZZ(com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel, boolean):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0313  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0349  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x034f  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0357  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x038c  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x03d7  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x03e7  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x03e9  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0435 A[EXC_TOP_SPLITTER, PHI: r2 r7
      0x0435: PHI (r2v32 'th' java.lang.Throwable) = (r2v34 'th' java.lang.Throwable), (r2v38 'th' java.lang.Throwable) binds: [B:197:0x0433, B:190:0x042c] A[DONT_GENERATE, DONT_INLINE]
      0x0435: PHI (r7v10 ??) = (r7v11 ??), (r7v14 ??) binds: [B:197:0x0433, B:190:0x042c] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r12v0, types: [android.graphics.Bitmap, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v10, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v14, types: [java.io.FileOutputStream, java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r7v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LJIIJ(android.content.Context r29, com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel r30) {
        /*
            Method dump skipped, instructions count: 1087
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C751360TSp.LJIIJ(android.content.Context, com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel):void");
    }

    public static ImageAlbumData LIZJ(Context context, List images, Pair size) {
        String string;
        String enName;
        float fFloatValue;
        String resId;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(images, "images");
        Intrinsics.checkNotNullParameter(size, "size");
        ArrayList arrayList = new ArrayList();
        Iterator it = images.iterator();
        while (true) {
            List<String> mentionUser = null;
            if (it.hasNext()) {
                C542160L7z c542160L7z = (C542160L7z) it.next();
                String strLJI = LJI(context, c542160L7z.LIZ);
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(strLJI, options);
                FileMetaInfoQueryManager.LJ(14, strLJI);
                ArrayList arrayList2 = new ArrayList();
                List<? extends StickerItemModel> list = c542160L7z.LIZJ;
                if (list != null) {
                    for (StickerItemModel stickerItemModel : list) {
                        int i = stickerItemModel.type;
                        if (i != 0 && i != 11) {
                            stickerItemModel.currentOffsetX *= ((Number) size.getFirst()).floatValue();
                            stickerItemModel.currentOffsetY *= ((Number) size.getSecond()).floatValue();
                        }
                        int i2 = stickerItemModel.type;
                        if (i2 == 2) {
                            arrayList2.add(C734120SkB.LIZJ(stickerItemModel));
                        } else {
                            if (i2 == 11) {
                                stickerItemModel.initWidth = stickerItemModel.w * ((Number) size.getFirst()).floatValue();
                                stickerItemModel.initHeight = stickerItemModel.h * ((Number) size.getSecond()).floatValue();
                            }
                            arrayList2.add(C734120SkB.LIZ(stickerItemModel));
                        }
                    }
                }
                int i3 = options.outWidth;
                int i4 = options.outHeight;
                String str = c542160L7z.LIZIZ;
                OriginalImageInfo originalImageInfo = new OriginalImageInfo(strLJI, i3, i4, 1.0f, str, str);
                FilterBean filterBean = c542160L7z.LIZLLL;
                String str2 = "";
                if (filterBean == null || (string = Integer.valueOf(filterBean.getId()).toString()) == null) {
                    string = "";
                }
                FilterBean filterBean2 = c542160L7z.LIZLLL;
                if (filterBean2 == null || (enName = filterBean2.getEnName()) == null) {
                    enName = "";
                }
                FilterBean filterBean3 = c542160L7z.LIZLLL;
                if (filterBean3 != null && (resId = filterBean3.getResId()) != null) {
                    str2 = resId;
                }
                Float f = c542160L7z.LJ;
                if (f != null) {
                    fFloatValue = f.floatValue();
                } else {
                    fFloatValue = 0.0f;
                }
                ImageFilterInfo imageFilterInfo = new ImageFilterInfo(string, enName, str2, fFloatValue, null, "");
                HDRInfo hDRInfo = new HDRInfo(false);
                ArrayList arrayListLIZ = C567970M9g.LIZ(arrayList2);
                if (arrayListLIZ == null) {
                    arrayListLIZ = new ArrayList();
                }
                ImageStickerInfo imageStickerInfo = new ImageStickerInfo(arrayListLIZ);
                ImageBizData imageBizData = c542160L7z.LJFF;
                if (imageBizData != null) {
                    mentionUser = imageBizData.getMentionUser();
                }
                arrayList.add(new ImageEditBean(originalImageInfo, imageFilterInfo, hDRInfo, imageStickerInfo, 0, 0, null, "", new PreviewImageInfo(null, false, null, false, null), null, new ImageExtraBizModel(mentionUser), null, null));
            } else {
                ImagesBizModel imagesBizModel = new ImagesBizModel();
                imagesBizModel.setDisableAddImages(false);
                return new ImageAlbumData(arrayList, null, null, imagesBizModel);
            }
        }
    }

    public static final ImageStickerInfo LIZIZ(int i, int i2, VideoPublishEditModel model, List list) {
        int width;
        int height;
        CanvasExtra extra;
        CanvasExtra extra2;
        Intrinsics.checkNotNullParameter(model, "model");
        if (C410370FwG.LIZ(list)) {
            return new ImageStickerInfo(new ArrayList());
        }
        ArrayList arrayList = new ArrayList(list);
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            StickerItemModel stickerItemModel = (StickerItemModel) it.next();
            if (stickerItemModel.type == 2) {
                Intrinsics.checkNotNull(stickerItemModel);
                arrayList2.add(C734120SkB.LIZJ(stickerItemModel));
            } else {
                Intrinsics.checkNotNull(stickerItemModel);
                Lazy lazy = StickerItemModelExtensionKt.LIZ;
                int i3 = stickerItemModel.type;
                if (i3 == 0 || i3 == 11 || i3 == 10) {
                    CanvasVideoData canvasVideoData = model.canvasVideoData;
                    if (canvasVideoData != null && !canvasVideoData.getNeedExpandVideoSize()) {
                        float f = stickerItemModel.currentOffsetY;
                        if (i != 0 && i2 != 0) {
                            CanvasVideoData canvasVideoData2 = model.canvasVideoData;
                            if (canvasVideoData2 != null && (extra2 = canvasVideoData2.getExtra()) != null) {
                                width = extra2.getWidth();
                            } else {
                                width = i;
                            }
                            CanvasVideoData canvasVideoData3 = model.canvasVideoData;
                            if (canvasVideoData3 != null && (extra = canvasVideoData3.getExtra()) != null) {
                                height = extra.getHeight();
                            } else {
                                height = i2;
                            }
                            f = ((height * f) - ((height - r3) / 2.0f)) / ((width * i2) / i);
                        }
                        stickerItemModel.currentOffsetY = f;
                    }
                    arrayList2.add(C734120SkB.LIZ(stickerItemModel));
                }
            }
        }
        ArrayList arrayListLIZ = C567970M9g.LIZ(arrayList2);
        if (arrayListLIZ == null) {
            arrayListLIZ = new ArrayList();
        }
        return new ImageStickerInfo(arrayListLIZ);
    }

    public static final ImageAlbumData LIZ(Context context, List<C542160L7z> images, Pair<Integer, Integer> size, boolean z, Map<Integer, ? extends List<String>> map, List<String> list, Boolean bool) {
        boolean zBooleanValue;
        String string;
        String enName;
        float fFloatValue;
        List<String> mentionUser;
        String resId;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(images, "images");
        Intrinsics.checkNotNullParameter(size, "size");
        ArrayList arrayList = new ArrayList();
        for (C542160L7z c542160L7z : images) {
            String strLJI = LJI(context, c542160L7z.LIZ);
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(strLJI, options);
            FileMetaInfoQueryManager.LJ(14, strLJI);
            ArrayList arrayList2 = new ArrayList();
            List<? extends StickerItemModel> list2 = c542160L7z.LIZJ;
            if (list2 != null) {
                for (StickerItemModel stickerItemModel : list2) {
                    int i = stickerItemModel.type;
                    if (i != 0 && i != 11) {
                        stickerItemModel.currentOffsetX *= size.getFirst().floatValue();
                        stickerItemModel.currentOffsetY *= size.getSecond().floatValue();
                    }
                    int i2 = stickerItemModel.type;
                    if (i2 == 2) {
                        arrayList2.add(C734120SkB.LIZJ(stickerItemModel));
                    } else {
                        if (i2 == 11) {
                            stickerItemModel.initWidth = stickerItemModel.w * size.getFirst().floatValue();
                            stickerItemModel.initHeight = stickerItemModel.h * size.getSecond().floatValue();
                        }
                        arrayList2.add(C734120SkB.LIZ(stickerItemModel));
                    }
                }
            }
            OriginalImageInfo originalImageInfo = new OriginalImageInfo(strLJI, options.outWidth, options.outHeight, 1.0f, c542160L7z.LIZIZ, strLJI);
            FilterBean filterBean = c542160L7z.LIZLLL;
            String str = "";
            if (filterBean == null || (string = Integer.valueOf(filterBean.getId()).toString()) == null) {
                string = "";
            }
            FilterBean filterBean2 = c542160L7z.LIZLLL;
            if (filterBean2 == null || (enName = filterBean2.getEnName()) == null) {
                enName = "";
            }
            FilterBean filterBean3 = c542160L7z.LIZLLL;
            if (filterBean3 != null && (resId = filterBean3.getResId()) != null) {
                str = resId;
            }
            Float f = c542160L7z.LJ;
            if (f != null) {
                fFloatValue = f.floatValue();
            } else {
                fFloatValue = 0.0f;
            }
            ImageFilterInfo imageFilterInfo = new ImageFilterInfo(string, enName, str, fFloatValue, null, "");
            HDRInfo hDRInfo = new HDRInfo(z);
            ArrayList arrayListLIZ = C567970M9g.LIZ(arrayList2);
            if (arrayListLIZ == null) {
                arrayListLIZ = new ArrayList();
            }
            ImageStickerInfo imageStickerInfo = new ImageStickerInfo(arrayListLIZ);
            ImageBizData imageBizData = c542160L7z.LJFF;
            if (imageBizData != null) {
                mentionUser = imageBizData.getMentionUser();
            } else {
                mentionUser = null;
            }
            arrayList.add(new ImageEditBean(originalImageInfo, imageFilterInfo, hDRInfo, imageStickerInfo, 0, 0, null, "", new PreviewImageInfo(null, false, null, false, null), null, new ImageExtraBizModel(mentionUser), null, null));
        }
        ImagesBizModel imagesBizModel = new ImagesBizModel();
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        imagesBizModel.setDisableAddImages(zBooleanValue);
        return new ImageAlbumData(arrayList, map, list, imagesBizModel);
    }
}
