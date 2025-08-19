package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.mvtheme.MvCreateVideoData;
import com.ss.android.ugc.aweme.mvtheme.MvNetFileBean;
import com.ss.android.ugc.aweme.mvtheme.MvSourceItemInfo;
import com.ss.android.ugc.aweme.shortvideo.AVUploadMiscInfoStruct;
import com.ss.ugc.aweme.creative.FragmentInfo;
import com.ss.ugc.aweme.creative.MVModel;
import com.ss.ugc.aweme.creative.NetFileBean;
import com.ss.ugc.aweme.creative.PublishModel;
import com.ss.ugc.aweme.creative.ShootModel;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TWk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C752350TWk {
    public static void LIZ(MVModel mVModel, AwemeDraft draft, PublishModel publishModel, ShootModel shootModel) {
        String slideshowMvId;
        float coverTsp;
        boolean zBooleanValue;
        ArrayList<String> arrayList;
        ArrayList<String> arrayList2;
        int iIntValue;
        boolean zBooleanValue2;
        String slideshowMvId2;
        int i;
        Intrinsics.checkNotNullParameter(draft, "draft");
        if (mVModel != null) {
            String mvId = mVModel.getMvId();
            if (mvId != null && mvId.length() != 0) {
                slideshowMvId = mVModel.getMvId();
            } else {
                slideshowMvId = mVModel.getSlideshowMvId();
            }
            mVModel.setMvId(slideshowMvId);
            AVUploadMiscInfoStruct miscInfo = mVModel.getMiscInfo();
            ArrayList<String> arrayList3 = null;
            if (miscInfo == null) {
                String mvId2 = mVModel.getMvId();
                if (mvId2 != null && mvId2.length() != 0) {
                    slideshowMvId2 = mVModel.getMvId();
                } else {
                    slideshowMvId2 = mVModel.getSlideshowMvId();
                }
                if (slideshowMvId2 != null && slideshowMvId2.length() != 0) {
                    miscInfo = new AVUploadMiscInfoStruct();
                    miscInfo.mvThemeId = slideshowMvId2;
                    int iLJJIJIL = draft.LJJIJIL();
                    if (iLJJIJIL != 10 && iLJJIJIL == 1024) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    miscInfo.mvType = i;
                } else {
                    miscInfo = null;
                }
            }
            mVModel.setMiscInfo(miscInfo);
            if (!draft.LLJJJ()) {
                return;
            }
            List<String> materials = mVModel.getMaterials();
            ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(materials, 10));
            Iterator<T> it = materials.iterator();
            while (it.hasNext()) {
                arrayList4.add(C0TXE.LIZJ(C755520Tdb.LIZIZ(draft), (String) it.next()));
            }
            mVModel.setMaterials(CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList4));
            List<String> localAlgorithmMaterials = mVModel.getLocalAlgorithmMaterials();
            ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(localAlgorithmMaterials, 10));
            Iterator<T> it2 = localAlgorithmMaterials.iterator();
            while (it2.hasNext()) {
                arrayList5.add(C0TXE.LIZJ(C755520Tdb.LIZIZ(draft), (String) it2.next()));
            }
            mVModel.setLocalAlgorithmMaterials(CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList5));
            String strLIZ = C766030TuY.LIZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strLIZ);
            sb.append(File.separator);
            sb.append(C542850LAq.LJII(".mp4"));
            mVModel.setMvContactVideoPath(StringBuilderCache.release(sb));
            for (NetFileBean netFileBean : mVModel.getServerMaterialData()) {
                String sourceMaterialPath = netFileBean.getSourceMaterialPath();
                if (sourceMaterialPath != null && sourceMaterialPath.length() != 0) {
                    String strLIZIZ = C755520Tdb.LIZIZ(draft);
                    String sourceMaterialPath2 = netFileBean.getSourceMaterialPath();
                    Intrinsics.checkNotNull(sourceMaterialPath2);
                    netFileBean.setSourceMaterialPath(C0TXE.LIZJ(strLIZIZ, sourceMaterialPath2));
                }
                String serverMaterialPath = netFileBean.getServerMaterialPath();
                if (serverMaterialPath != null && serverMaterialPath.length() != 0) {
                    String strLIZIZ2 = C755520Tdb.LIZIZ(draft);
                    String serverMaterialPath2 = netFileBean.getServerMaterialPath();
                    Intrinsics.checkNotNull(serverMaterialPath2);
                    netFileBean.setServerMaterialPath(C0TXE.LIZJ(strLIZIZ2, serverMaterialPath2));
                }
            }
            float coverTsp2 = 0.0f;
            if (publishModel != null) {
                coverTsp = publishModel.getCoverTsp();
            } else {
                coverTsp = 0.0f;
            }
            String concatPath = mVModel.getMvContactVideoPath();
            Intrinsics.checkNotNull(concatPath);
            Integer numValueOf = Integer.valueOf((int) (coverTsp * 1000));
            String mvId3 = mVModel.getMvId();
            Intrinsics.checkNotNullParameter(concatPath, "concatPath");
            MvCreateVideoData mvCreateVideoData = new MvCreateVideoData();
            mvCreateVideoData.mvType = mVModel.getTemplateType();
            mvCreateVideoData.mvId = mvId3;
            mvCreateVideoData.musicIds = mVModel.getMusicIds();
            Boolean boolIsUseRgbaMode = mVModel.isUseRgbaMode();
            if (boolIsUseRgbaMode != null) {
                zBooleanValue = boolIsUseRgbaMode.booleanValue();
            } else {
                zBooleanValue = false;
            }
            mvCreateVideoData.isUseRGBAMode = zBooleanValue;
            mvCreateVideoData.mvResUnzipPath = mVModel.getMvVideoResUnzipPath();
            mvCreateVideoData.beatMvInfo = mVModel.getBeatMvBitInfo();
            mvCreateVideoData.isBeatMv = mVModel.isBeatMv();
            mvCreateVideoData.birthdayBlessMvParam = mVModel.getBirthdayBlessMvParam();
            mvCreateVideoData.isRedPacketMv = mVModel.isRedPacketMv();
            mvCreateVideoData.mvAutoSaveToast = mVModel.getMvAutoSaveToast();
            mvCreateVideoData.localAlgorithmMaterials = new ArrayList<>(mVModel.getLocalAlgorithmMaterials());
            if (!mVModel.getSelectMediaList().isEmpty()) {
                arrayList = new ArrayList<>(mVModel.getSelectMediaList());
            } else {
                List<String> materials2 = mVModel.getMaterials();
                if (materials2 instanceof ArrayList) {
                    arrayList = (ArrayList) materials2;
                } else {
                    arrayList = null;
                }
            }
            mvCreateVideoData.selectMediaList = arrayList;
            if (!mVModel.getSelectSrcMediaList().isEmpty()) {
                arrayList2 = new ArrayList<>(mVModel.getSelectSrcMediaList());
            } else {
                List<String> materials3 = mVModel.getMaterials();
                if (materials3 instanceof ArrayList) {
                    arrayList2 = (ArrayList) materials3;
                } else {
                    arrayList2 = null;
                }
            }
            mvCreateVideoData.srcSelectMediaList = arrayList2;
            String mvContactVideoPath = mVModel.getMvContactVideoPath();
            if (mvContactVideoPath != null) {
                concatPath = mvContactVideoPath;
            }
            mvCreateVideoData.contactVideoPath = concatPath;
            mvCreateVideoData.photoToSave = new ArrayList<>(mVModel.getPhotoToSave());
            mvCreateVideoData.sourceItemList = new ArrayList<>(mVModel.getSourceItemList());
            List<NetFileBean> serverMaterialData = mVModel.getServerMaterialData();
            ArrayList arrayList6 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(serverMaterialData, 10));
            Iterator<T> it3 = serverMaterialData.iterator();
            while (true) {
                String str = "";
                if (!it3.hasNext()) {
                    break;
                }
                NetFileBean netFileBean2 = (NetFileBean) it3.next();
                Intrinsics.checkNotNullParameter(netFileBean2, "<this>");
                String sourceMaterialPath3 = netFileBean2.getSourceMaterialPath();
                if (sourceMaterialPath3 == null) {
                    sourceMaterialPath3 = "";
                }
                String algorithm = netFileBean2.getAlgorithm();
                if (algorithm == null) {
                    algorithm = "";
                }
                String jsonParams = netFileBean2.getJsonParams();
                if (jsonParams == null) {
                    jsonParams = "";
                }
                String serverMaterialPath3 = netFileBean2.getServerMaterialPath();
                if (serverMaterialPath3 != null) {
                    str = serverMaterialPath3;
                }
                arrayList6.add(new MvNetFileBean(sourceMaterialPath3, algorithm, str, jsonParams));
            }
            mvCreateVideoData.newMaskFileData = new ArrayList<>(arrayList6);
            String mvVideoCover = mVModel.getMvVideoCover();
            if (mvVideoCover == null) {
                if (publishModel != null) {
                    mvVideoCover = publishModel.getCoverImagePath();
                } else {
                    mvVideoCover = null;
                }
            }
            mvCreateVideoData.videoCoverImgPath = mvVideoCover;
            Integer mvVideoCoverStartTime = mVModel.getMvVideoCoverStartTime();
            if (mvVideoCoverStartTime != null) {
                iIntValue = mvVideoCoverStartTime.intValue();
            } else if (numValueOf != null) {
                iIntValue = numValueOf.intValue();
            } else {
                if (publishModel != null) {
                    coverTsp2 = publishModel.getCoverTsp();
                }
                iIntValue = (int) coverTsp2;
            }
            mvCreateVideoData.videoCoverStartTime = iIntValue;
            Boolean boolIsUploadSticker = mVModel.isUploadSticker();
            if (boolIsUploadSticker != null) {
                zBooleanValue2 = boolIsUploadSticker.booleanValue();
            } else if (shootModel != null) {
                Iterator<T> it4 = shootModel.getSegment().iterator();
                while (it4.hasNext()) {
                    if (((FragmentInfo) it4.next()).isUseUploadSticker()) {
                        zBooleanValue2 = true;
                        break;
                    }
                }
                zBooleanValue2 = false;
            } else {
                zBooleanValue2 = false;
            }
            mvCreateVideoData.isUploadSticker = zBooleanValue2;
            ArrayList<MvSourceItemInfo> arrayList7 = new ArrayList<>();
            for (String str2 : mVModel.getMaterials()) {
                MvSourceItemInfo mvSourceItemInfo = new MvSourceItemInfo("");
                mvSourceItemInfo.setSource(str2);
                mvSourceItemInfo.setType("image");
                arrayList7.add(mvSourceItemInfo);
            }
            if (true ^ mVModel.getSourceItemList().isEmpty()) {
                arrayList7 = new ArrayList<>(mVModel.getSourceItemList());
            }
            mvCreateVideoData.sourceItemList = arrayList7;
            mvCreateVideoData.mvExtraInfo = (String[]) mVModel.getMvExtraInfo().toArray(new String[0]);
            mVModel.setMvCreateVideoData(mvCreateVideoData);
            MvCreateVideoData mvCreateVideoData2 = mVModel.getMvCreateVideoData();
            if (mvCreateVideoData2 != null) {
                MvCreateVideoData mvCreateVideoData3 = mVModel.getMvCreateVideoData();
                if (mvCreateVideoData3 != null) {
                    arrayList3 = mvCreateVideoData3.selectMediaList;
                }
                mvCreateVideoData2.srcSelectMediaList = arrayList3;
            }
            MvCreateVideoData mvCreateVideoData4 = mVModel.getMvCreateVideoData();
            if (mvCreateVideoData4 != null) {
                mvCreateVideoData4.contactVideoPath = mVModel.getMvContactVideoPath();
            }
            if (mVModel.getMvCreateVideoData() != null) {
                C701960RYp c701960RYp = new C701960RYp(0, 0, 0L);
                MvCreateVideoData mvCreateVideoData5 = mVModel.getMvCreateVideoData();
                Intrinsics.checkNotNull(mvCreateVideoData5);
                draft.LLLLLLLLL(c701960RYp.LIZ(mvCreateVideoData5));
            }
        }
    }
}
