package X;

import android.graphics.Bitmap;
import com.bytedance.framwork.core.sdkmonitor.MonitorNetUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.draft.DraftMonitorLog;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.DataTransferHelperKt;
import com.ss.android.ugc.aweme.mvtheme.MvCreateVideoData;
import com.ss.android.ugc.aweme.mvtheme.MvNetFileBean;
import com.ss.android.ugc.aweme.mvtheme.MvSourceItemInfo;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.android.vesdk.VEUtils;
import com.ss.ugc.aweme.creative.MVModel;
import com.ss.ugc.aweme.creative.NetFileBean;
import java.io.File;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0TWi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C752330TWi {
    public static MVModel LIZ(MVModel mVModel, AwemeDraft awemeDraft) throws Throwable {
        List<String> arrayList;
        boolean z;
        String strRelease;
        FileInputStream fileInputStreamLIZIZ;
        VEUtils.Resolution resolution;
        Intrinsics.checkNotNullParameter(awemeDraft, "awemeDraft");
        if (mVModel != null) {
            MvCreateVideoData mvCreateVideoData = mVModel.getMvCreateVideoData();
            if (mvCreateVideoData != null) {
                mVModel.setTemplateType(mvCreateVideoData.mvType);
                List<String> arrayList2 = mvCreateVideoData.musicIds;
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList<>();
                }
                mVModel.setMusicIds(arrayList2);
                mVModel.setUseRgbaMode(Boolean.valueOf(mvCreateVideoData.isUseRGBAMode));
                mVModel.setRgbaModeResRatio(mvCreateVideoData.resRatio);
                ArrayList<MvSourceItemInfo> sourceItemList = mvCreateVideoData.sourceItemList;
                Intrinsics.checkNotNullExpressionValue(sourceItemList, "sourceItemList");
                mVModel.setSourceItemList(sourceItemList);
                ArrayList<String> selectMediaList = mvCreateVideoData.selectMediaList;
                Intrinsics.checkNotNullExpressionValue(selectMediaList, "selectMediaList");
                mVModel.setSelectMediaList(selectMediaList);
                ArrayList<String> selectMediaList2 = mvCreateVideoData.selectMediaList;
                Intrinsics.checkNotNullExpressionValue(selectMediaList2, "selectMediaList");
                mVModel.setSelectSrcMediaList(selectMediaList2);
                ArrayList<String> photoToSave = mvCreateVideoData.photoToSave;
                Intrinsics.checkNotNullExpressionValue(photoToSave, "photoToSave");
                mVModel.setPhotoToSave(photoToSave);
                mVModel.setMvVideoCover(mvCreateVideoData.videoCoverImgPath);
                mVModel.setMvVideoCoverStartTime(Integer.valueOf(mvCreateVideoData.videoCoverStartTime));
                mVModel.setMvContactVideoPath(mvCreateVideoData.contactVideoPath);
                mVModel.setMvAutoSaveToast(mvCreateVideoData.mvAutoSaveToast);
                mVModel.setMvVideoResUnzipPath(mvCreateVideoData.mvResUnzipPath);
                mVModel.setUploadSticker(Boolean.valueOf(mvCreateVideoData.isUploadSticker));
                mVModel.setBeatMv(mvCreateVideoData.isBeatMv);
                mVModel.setBeatMvBitInfo(mvCreateVideoData.beatMvInfo);
                mVModel.setRedPacketMv(mvCreateVideoData.isRedPacketMv);
                mVModel.setBirthdayBlessMvParam(mvCreateVideoData.birthdayBlessMvParam);
                ArrayList<MvNetFileBean> arrayList3 = mvCreateVideoData.newMaskFileData;
                if (arrayList3 != null && !arrayList3.isEmpty() && 0 == 0) {
                    ArrayList<MvNetFileBean> newMaskFileData = mvCreateVideoData.newMaskFileData;
                    Intrinsics.checkNotNullExpressionValue(newMaskFileData, "newMaskFileData");
                    ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(newMaskFileData, 10));
                    Iterator<MvNetFileBean> it = newMaskFileData.iterator();
                    while (it.hasNext()) {
                        MvNetFileBean next = it.next();
                        Intrinsics.checkNotNull(next);
                        arrayList4.add(DataTransferHelperKt.LJI(next));
                    }
                    mVModel.setServerMaterialData(CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList4));
                }
                ArrayList arrayList5 = new ArrayList();
                if (mvCreateVideoData.isUseRGBAMode) {
                    ArrayList<MvSourceItemInfo> arrayList6 = mvCreateVideoData.sourceItemList;
                    if (arrayList6 != null && !arrayList6.isEmpty()) {
                        z = false;
                    } else {
                        z = true;
                    }
                    int i = 2;
                    if (z) {
                        Iterator<String> it2 = mvCreateVideoData.selectMediaList.iterator();
                        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                        while (it2.hasNext()) {
                            String next2 = it2.next();
                            int i2 = mvCreateVideoData.resRatio;
                            if (next2 != null && next2.length() != 0) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("sofina transformRGBAToJpeg: jpegPath = ");
                                sb.append(next2);
                                sb.append(" file exist = ");
                                sb.append(new File(next2).exists());
                                DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb));
                                if (StringsKt__StringsJVMKt.endsWith$default(next2, "rgba", false, i, null) && new File(next2).exists()) {
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    String strSubstring = next2.substring(0, StringsKt__StringsKt.lastIndexOf$default((CharSequence) next2, ".", 0, false, 6, (Object) null));
                                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                                    sb2.append(strSubstring);
                                    sb2.append(".jpeg");
                                    String strRelease2 = StringBuilderCache.release(sb2);
                                    if (i2 == 1) {
                                        resolution = VEUtils.Resolution.RES_1080P;
                                    } else {
                                        resolution = VEUtils.Resolution.RES_720P;
                                    }
                                    if (VEUtils.ConvertRGBAToIMG(next2, strRelease2, resolution, VEUtils.ImgType.Img_jpeg) == 0) {
                                        next2 = strRelease2;
                                        StringBuilder sb3 = StringBuilderCache.get();
                                        sb3.append("sofina transformRGBAToJpeg: add jpegPath = ");
                                        sb3.append(next2);
                                        DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb3));
                                        if (next2 == null) {
                                        }
                                    }
                                } else {
                                    StringBuilder sb32 = StringBuilderCache.get();
                                    sb32.append("sofina transformRGBAToJpeg: add jpegPath = ");
                                    sb32.append(next2);
                                    DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb32));
                                    if (next2 == null && next2.length() != 0) {
                                        arrayList5.add(next2);
                                    }
                                }
                            }
                            i = 2;
                        }
                    } else {
                        Iterator<MvSourceItemInfo> it3 = mvCreateVideoData.sourceItemList.iterator();
                        Intrinsics.checkNotNullExpressionValue(it3, "iterator(...)");
                        while (it3.hasNext()) {
                            MvSourceItemInfo next3 = it3.next();
                            String source = next3.getSource();
                            int width = next3.getWidth();
                            int height = next3.getHeight();
                            if (source != null && source.length() != 0) {
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("sofina transformRGBAToJpeg: jpegPath = ");
                                sb4.append(source);
                                sb4.append(" file exist = ");
                                sb4.append(new File(source).exists());
                                DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb4));
                                if (StringsKt__StringsJVMKt.endsWith$default(source, "rgba", false, 2, null) && new File(source).exists()) {
                                    StringBuilder sb5 = StringBuilderCache.get();
                                    String strSubstring2 = source.substring(0, StringsKt__StringsKt.lastIndexOf$default((CharSequence) source, ".", 0, false, 6, (Object) null));
                                    Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                                    sb5.append(strSubstring2);
                                    sb5.append(".jpeg");
                                    strRelease = StringBuilderCache.release(sb5);
                                    try {
                                        fileInputStreamLIZIZ = C766030TuY.LIZIZ(new File(source));
                                        try {
                                            byte[] byteArray = MonitorNetUtil.toByteArray(fileInputStreamLIZIZ);
                                            FileUtils.LIZLLL(fileInputStreamLIZIZ);
                                            Intrinsics.checkNotNull(byteArray);
                                            C540660L2f.LJII(100, Bitmap.CompressFormat.PNG, C766020TuX.LIZ(width, height, byteArray), new File(strRelease));
                                            if (new File(strRelease).exists()) {
                                                StringBuilder sb6 = StringBuilderCache.get();
                                                sb6.append("sofina transformRGBAToJpeg: add jpegPath = ");
                                                sb6.append(strRelease);
                                                DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb6));
                                                if (strRelease == null) {
                                                }
                                            }
                                        } catch (Throwable th) {
                                            th = th;
                                            FileUtils.LIZLLL(fileInputStreamLIZIZ);
                                            throw th;
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        fileInputStreamLIZIZ = null;
                                    }
                                } else {
                                    strRelease = source;
                                    StringBuilder sb62 = StringBuilderCache.get();
                                    sb62.append("sofina transformRGBAToJpeg: add jpegPath = ");
                                    sb62.append(strRelease);
                                    DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb62));
                                    if (strRelease == null && strRelease.length() != 0) {
                                        arrayList5.add(strRelease);
                                    }
                                }
                            }
                        }
                    }
                }
                if (arrayList5.isEmpty()) {
                    arrayList5 = new ArrayList();
                    List<MvSourceItemInfo> sourceItemList2 = mVModel.getSourceItemList();
                    if (sourceItemList2 != null && !sourceItemList2.isEmpty()) {
                        for (MvSourceItemInfo mvSourceItemInfo : mVModel.getSourceItemList()) {
                            if (!Intrinsics.areEqual(mvSourceItemInfo.getType(), "audio")) {
                                arrayList5.add(mvSourceItemInfo.getSource());
                            }
                        }
                    } else {
                        arrayList5.addAll(mVModel.getSelectMediaList());
                    }
                }
                ArrayList arrayList7 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList5, 10));
                Iterator it4 = arrayList5.iterator();
                while (it4.hasNext()) {
                    arrayList7.add(C0TXE.LIZLLL(C755520Tdb.LIZIZ(awemeDraft), (String) it4.next()));
                }
                mVModel.setMaterials(CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList7));
                List<String> localAlgorithmMaterials = mVModel.getLocalAlgorithmMaterials();
                ArrayList arrayList8 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(localAlgorithmMaterials, 10));
                Iterator<T> it5 = localAlgorithmMaterials.iterator();
                while (it5.hasNext()) {
                    arrayList8.add(C0TXE.LIZLLL(C755520Tdb.LIZIZ(awemeDraft), (String) it5.next()));
                }
                mVModel.setLocalAlgorithmMaterials(CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList8));
                String[] strArr = mvCreateVideoData.mvExtraInfo;
                if (strArr == null || (arrayList = ArraysKt___ArraysKt.toMutableList(strArr)) == null) {
                    arrayList = new ArrayList<>();
                }
                mVModel.setMvExtraInfo(arrayList);
            }
            for (NetFileBean netFileBean : mVModel.getServerMaterialData()) {
                String sourceMaterialPath = netFileBean.getSourceMaterialPath();
                if (sourceMaterialPath != null && sourceMaterialPath.length() != 0) {
                    String strLIZIZ = C755520Tdb.LIZIZ(awemeDraft);
                    String sourceMaterialPath2 = netFileBean.getSourceMaterialPath();
                    Intrinsics.checkNotNull(sourceMaterialPath2);
                    netFileBean.setSourceMaterialPath(C0TXE.LIZLLL(strLIZIZ, sourceMaterialPath2));
                }
                String serverMaterialPath = netFileBean.getServerMaterialPath();
                if (serverMaterialPath != null && serverMaterialPath.length() != 0) {
                    String strLIZIZ2 = C755520Tdb.LIZIZ(awemeDraft);
                    String serverMaterialPath2 = netFileBean.getServerMaterialPath();
                    Intrinsics.checkNotNull(serverMaterialPath2);
                    netFileBean.setServerMaterialPath(C0TXE.LIZLLL(strLIZIZ2, serverMaterialPath2));
                }
            }
            return mVModel;
        }
        return null;
    }
}
