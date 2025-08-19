package X;

import com.bytedance.creationkit.domainservice.model.FeatureInfo;
import com.bytedance.creationkit.domainservice.model.ILAFeatureInfoWrapper;
import com.bytedance.creationkit.domainservice.model.ILAScanResult;
import com.bytedance.creationkit.domainservice.model.MaterialFeatureBean;
import com.bytedance.creationkit.jni.NPFaceFeatureInfo;
import com.bytedance.creationkit.jni.NPFeatureInfo;
import com.bytedance.creationkit.jni.NPScoreFeatureInfo;
import com.ss.android.ttve.model.VEMomentsBimResult;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yoo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1876350yoo {
    public static final boolean LIZ(MaterialFeatureBean materialFeatureBean) {
        List<ILAScanResult> scanResultList;
        Intrinsics.checkNotNullParameter(materialFeatureBean, "<this>");
        ILAFeatureInfoWrapper ilaFeatureInfoWrapper = materialFeatureBean.getIlaFeatureInfoWrapper();
        if (ilaFeatureInfoWrapper == null) {
            scanResultList = null;
        } else {
            scanResultList = ilaFeatureInfoWrapper.getScanResultList();
        }
        return C1867700yar.LIZJ(scanResultList);
    }

    public static final boolean LIZIZ(MaterialFeatureBean materialFeatureBean) {
        List<ILAScanResult> scanResultList;
        Intrinsics.checkNotNullParameter(materialFeatureBean, "<this>");
        ILAFeatureInfoWrapper ilaFeatureInfoWrapper = materialFeatureBean.getIlaFeatureInfoWrapper();
        if (ilaFeatureInfoWrapper == null) {
            scanResultList = null;
        } else {
            scanResultList = ilaFeatureInfoWrapper.getScanResultList();
        }
        return C1867700yar.LJ(scanResultList);
    }

    public static final NPFeatureInfo LIZJ(MaterialFeatureBean materialFeatureBean) {
        VEMomentsBimResult.ScoreInfo[] scoreInfoArr;
        VEMomentsBimResult.FaceFeature[] faceFeatureArr;
        Intrinsics.checkNotNullParameter(materialFeatureBean, "<this>");
        NPFeatureInfo nPFeatureInfo = new NPFeatureInfo();
        FeatureInfo featureInfo = materialFeatureBean.getVeFeatureInfoWrapper().getFeatureInfo();
        int i = 0;
        if (featureInfo != null && (faceFeatureArr = featureInfo.faceFeatures) != null) {
            int length = faceFeatureArr.length;
            int i2 = 0;
            while (i2 < length) {
                VEMomentsBimResult.FaceFeature faceFeature = faceFeatureArr[i2];
                i2++;
                ArrayList<NPFaceFeatureInfo> m_faceFeatureInfos = nPFeatureInfo.getM_faceFeatureInfos();
                NPFaceFeatureInfo nPFaceFeatureInfo = new NPFaceFeatureInfo();
                nPFaceFeatureInfo.setLeft(faceFeature.rect.left);
                nPFaceFeatureInfo.setTop(faceFeature.rect.top);
                nPFaceFeatureInfo.setRight(faceFeature.rect.right);
                nPFaceFeatureInfo.setBottom(faceFeature.rect.bottom);
                m_faceFeatureInfos.add(nPFaceFeatureInfo);
            }
        }
        FeatureInfo featureInfo2 = materialFeatureBean.getVeFeatureInfoWrapper().getFeatureInfo();
        if (featureInfo2 != null && (scoreInfoArr = featureInfo2.scoreInfos) != null) {
            int length2 = scoreInfoArr.length;
            while (i < length2) {
                VEMomentsBimResult.ScoreInfo scoreInfo = scoreInfoArr[i];
                i++;
                ArrayList<NPScoreFeatureInfo> m_scoreFeatureInfos = nPFeatureInfo.getM_scoreFeatureInfos();
                NPScoreFeatureInfo nPScoreFeatureInfo = new NPScoreFeatureInfo();
                nPScoreFeatureInfo.setScore(scoreInfo.score);
                nPScoreFeatureInfo.setTimestamp(scoreInfo.frameTimestamp);
                m_scoreFeatureInfos.add(nPScoreFeatureInfo);
            }
        }
        return nPFeatureInfo;
    }
}
