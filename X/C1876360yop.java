package X;

import com.bytedance.creationkit.domainservice.model.Asset;
import com.bytedance.creationkit.domainservice.model.FeatureInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ttve.model.VEMomentsBimResult;
import com.ss.android.vesdk.utils.DigestUtils;
import java.security.NoSuchAlgorithmException;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yop, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1876360yop {
    public static final /* synthetic */ int LIZ = 0;

    public static FeatureInfo LIZ(Asset localAsset, VEMomentsBimResult vEMomentsBimResult) throws NoSuchAlgorithmException {
        List<Long> singleFrameTimestamp;
        Intrinsics.checkNotNullParameter(localAsset, "localAsset");
        byte[] bArr = null;
        if (vEMomentsBimResult == null) {
            return null;
        }
        FeatureInfo featureInfo = new FeatureInfo();
        String localId = localAsset.getLocalId();
        if (localAsset.isVideo() && (singleFrameTimestamp = localAsset.getSingleFrameTimestamp()) != null && !singleFrameTimestamp.isEmpty()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append((Object) localAsset.getLocalId());
            sb.append('_');
            List<Long> singleFrameTimestamp2 = localAsset.getSingleFrameTimestamp();
            Intrinsics.checkNotNullExpressionValue(singleFrameTimestamp2, "localAsset.singleFrameTimestamp");
            sb.append(CollectionsKt___CollectionsKt.joinToString$default(singleFrameTimestamp2, null, null, null, 0, null, null, 63, null));
            localId = DigestUtils.md5Hex(StringBuilderCache.release(sb));
        }
        featureInfo.assetId = localId;
        featureInfo.localPath = localAsset.getResourcePath();
        featureInfo.faceVerifyFeatures = vEMomentsBimResult.faceVerifyFeatures;
        featureInfo.reFrameInfos = vEMomentsBimResult.reFrameInfos;
        featureInfo.isPorn = vEMomentsBimResult.isPorn;
        featureInfo.isLeader = vEMomentsBimResult.isLeader;
        featureInfo.momentTags = vEMomentsBimResult.momentTags;
        featureInfo.faceFeatures = vEMomentsBimResult.faceFeatures;
        featureInfo.totalScoreInfo = vEMomentsBimResult.totalScoreInfo;
        featureInfo.scoreInfos = vEMomentsBimResult.scoreInfos;
        featureInfo.c3Feature = vEMomentsBimResult.c3Feature;
        VEMomentsBimResult.MomentFeature momentFeature = vEMomentsBimResult.similarityFeature;
        if (momentFeature != null) {
            bArr = momentFeature.featureData;
        }
        featureInfo.similarityFeature = bArr;
        featureInfo.takenTime = localAsset.getTakenTime();
        return featureInfo;
    }
}
