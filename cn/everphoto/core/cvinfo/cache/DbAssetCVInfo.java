package cn.everphoto.core.cvinfo.cache;

import com.ss.android.ttve.model.VEMomentsBimResult;
import java.util.List;

/* loaded from: classes32.dex */
public class DbAssetCVInfo {
    public String assetId;
    public float[] c3Feature;
    public VEMomentsBimResult.FaceFeature[] faceFeatures;
    public float[][] faceVerifyFeatures;
    public boolean isLeader;
    public boolean isPorn;
    public String localPath;
    public VEMomentsBimResult.MomentTag[] momentTags;
    public List<Integer> peopleIds;
    public VEMomentsBimResult.ReframeInfo[] reFrameInfos;
    public VEMomentsBimResult.ScoreInfo[] scoreInfos;
    public byte[] similarityFeature;
    public int similarityId;
    public long takenTime;
    public VEMomentsBimResult.ScoreInfo totalScoreInfo;
}
