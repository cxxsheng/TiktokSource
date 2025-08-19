package X;

import cn.everphoto.core.cvinfo.cache.DbAssetCVInfo;
import cn.everphoto.core.localmedia.Asset;
import cn.everphoto.model.AssetCVBean;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ttve.model.VEMomentError;
import com.ss.android.ttve.model.VEMomentsBimInputImage;
import com.ss.android.ttve.model.VEMomentsBimInputVideo;
import com.ss.android.ttve.model.VEMomentsBimResult;
import com.ss.android.ttve.model.refactor.VEAlgorithmInitParams;
import com.ss.android.ttve.model.refactor.VEAlgorithmSuperParams;
import com.ss.android.vesdk.VEMomentsAlgorithm;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yor, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1876380yor extends AbstractC1874920ymV implements InterfaceC1876710ypO {
    public final /* synthetic */ C1776100wD7 LIZLLL;

    public C1876380yor(C1776100wD7 c1776100wD7) {
        this.LIZLLL = c1776100wD7;
        VEMomentsAlgorithm vEMomentsAlgorithm = this.LIZIZ;
        VEAlgorithmInitParams vEAlgorithmInitParams = new VEAlgorithmInitParams();
        vEAlgorithmInitParams.initType = VEAlgorithmInitParams.VE_ALGORITHM_INIT_TYPE.TYPE_AI_TEMPLATE;
        vEAlgorithmInitParams.serviceCount = 1;
        VEAlgorithmSuperParams vEAlgorithmSuperParams = new VEAlgorithmSuperParams();
        vEAlgorithmSuperParams.initModelConfig = 301L;
        vEMomentsAlgorithm.initAlgorithm(vEAlgorithmInitParams, vEAlgorithmSuperParams);
    }

    @Override // X.AbstractC1874920ymV
    public final int[] LJ(Asset asset) {
        int videoDuration;
        Intrinsics.checkNotNullParameter(asset, "asset");
        this.LIZLLL.LIZ.LJIIJ();
        ArrayList arrayList = new ArrayList();
        if (asset.getVideoDuration() > 50000) {
            videoDuration = asset.getVideoDuration() / 50;
        } else {
            videoDuration = 1000;
        }
        for (int i = 0; i < asset.getVideoDuration(); i += videoDuration) {
            arrayList.add(Integer.valueOf(i));
        }
        return CollectionsKt___CollectionsKt.toIntArray(arrayList);
    }

    @Override // X.AbstractC1874920ymV
    public final VEMomentsBimResult LIZIZ(VEMomentsBimInputImage input, int i) {
        Intrinsics.checkNotNullParameter(input, "input");
        VEMomentsAlgorithm vEMomentsAlgorithm = this.LIZIZ;
        input.runtimeModelConfig = 45L;
        return vEMomentsAlgorithm.getIntelligentTemplateBimImageInfo(input, i, false);
    }

    @Override // X.AbstractC1874920ymV
    public final VEMomentsBimResult LIZLLL(VEMomentsBimInputVideo input, int i, boolean z) {
        long j;
        Intrinsics.checkNotNullParameter(input, "input");
        VEMomentsAlgorithm vEMomentsAlgorithm = this.LIZIZ;
        if (z) {
            j = 301;
        } else {
            j = 257;
        }
        input.runtimeModelConfig = j;
        return vEMomentsAlgorithm.getIntelligentTemplateBimVideoInfo(input, i, false);
    }

    @Override // X.InterfaceC1876710ypO
    public final AssetCVBean LIZ(Asset asset, int i, long j) throws Throwable {
        VEMomentError vEMomentError;
        long time;
        Intrinsics.checkNotNullParameter(asset, "asset");
        String str = UGCMonitor.TYPE_VIDEO;
        long jCurrentTimeMillis = System.currentTimeMillis();
        int i2 = 1;
        int videoDuration = 0;
        try {
            VEMomentsBimResult vEMomentsBimResultLIZJ = LIZJ(asset, i, j);
            byte[] bArr = null;
            if (vEMomentsBimResultLIZJ != null) {
                if (vEMomentsBimResultLIZJ.error == null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("c3Feature count: ");
                    sb.append(vEMomentsBimResultLIZJ.c3Feature.length);
                    String strRelease = StringBuilderCache.release(sb);
                    InterfaceC1876540yp7 interfaceC1876540yp7 = C1876530yp6.LIZ;
                    if (interfaceC1876540yp7 != null) {
                        if (strRelease == null) {
                            strRelease = "";
                        }
                        interfaceC1876540yp7.i("BIMInfo", strRelease);
                    }
                    if (asset.isImage()) {
                        try {
                            InterfaceC1876480yp1 interfaceC1876480yp1 = C1876470yp0.LIZ;
                            if (interfaceC1876480yp1 != null) {
                                String strLIZLLL = interfaceC1876480yp1.LIZLLL(asset.getResourcePath());
                                if (strLIZLLL != null) {
                                    try {
                                        Date date = ((SimpleDateFormat) this.LIZJ.getValue()).parse(strLIZLLL);
                                        if (date != null) {
                                            time = date.getTime();
                                        } else {
                                            time = 0;
                                        }
                                        asset.setTakenTime(Long.valueOf(time / 1000).longValue());
                                    } catch (Throwable th) {
                                        th = th;
                                        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                                        String strValueOf = String.valueOf(1);
                                        String strValueOf2 = String.valueOf(jCurrentTimeMillis2);
                                        if (!asset.isVideo()) {
                                            str = "image";
                                        }
                                        if (asset.isVideo()) {
                                            videoDuration = asset.getVideoDuration();
                                        }
                                        C1876390yos.LIZ(strValueOf, strValueOf2, str, videoDuration, null, th);
                                        throw th;
                                    }
                                }
                            }
                        } catch (Exception unused) {
                        }
                    }
                }
            } else {
                vEMomentsBimResultLIZJ = null;
            }
            long jCurrentTimeMillis3 = System.currentTimeMillis() - jCurrentTimeMillis;
            if (vEMomentsBimResultLIZJ != null) {
                vEMomentError = vEMomentsBimResultLIZJ.error;
            } else {
                vEMomentError = null;
            }
            if (vEMomentsBimResultLIZJ != null && vEMomentError == null) {
                i2 = 0;
            }
            String strValueOf3 = String.valueOf(i2);
            String strValueOf4 = String.valueOf(jCurrentTimeMillis3);
            if (!asset.isVideo()) {
                str = "image";
            }
            if (asset.isVideo()) {
                videoDuration = asset.getVideoDuration();
            }
            C1876390yos.LIZ(strValueOf3, strValueOf4, str, videoDuration, vEMomentsBimResultLIZJ, null);
            if (vEMomentsBimResultLIZJ == null) {
                return null;
            }
            DbAssetCVInfo dbAssetCVInfo = new DbAssetCVInfo();
            dbAssetCVInfo.assetId = asset.getLocalId();
            dbAssetCVInfo.localPath = asset.getResourcePath();
            dbAssetCVInfo.faceVerifyFeatures = vEMomentsBimResultLIZJ.faceVerifyFeatures;
            dbAssetCVInfo.reFrameInfos = vEMomentsBimResultLIZJ.reFrameInfos;
            dbAssetCVInfo.isPorn = vEMomentsBimResultLIZJ.isPorn;
            dbAssetCVInfo.isLeader = vEMomentsBimResultLIZJ.isLeader;
            dbAssetCVInfo.momentTags = vEMomentsBimResultLIZJ.momentTags;
            dbAssetCVInfo.faceFeatures = vEMomentsBimResultLIZJ.faceFeatures;
            dbAssetCVInfo.totalScoreInfo = vEMomentsBimResultLIZJ.totalScoreInfo;
            dbAssetCVInfo.scoreInfos = vEMomentsBimResultLIZJ.scoreInfos;
            dbAssetCVInfo.c3Feature = vEMomentsBimResultLIZJ.c3Feature;
            VEMomentsBimResult.MomentFeature momentFeature = vEMomentsBimResultLIZJ.similarityFeature;
            if (momentFeature != null) {
                bArr = momentFeature.featureData;
            }
            dbAssetCVInfo.similarityFeature = bArr;
            dbAssetCVInfo.takenTime = asset.getTakenTime();
            return new AssetCVBean(asset, dbAssetCVInfo);
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
