package X;

import android.graphics.RectF;
import com.bytedance.creationkit.domainservice.model.Asset;
import com.bytedance.creationkit.domainservice.model.ILAAfterEffect;
import com.bytedance.creationkit.domainservice.model.ILAC3300;
import com.bytedance.creationkit.domainservice.model.ILAClip128;
import com.bytedance.creationkit.domainservice.model.ILAClip12830M;
import com.bytedance.creationkit.domainservice.model.ILAFace;
import com.bytedance.creationkit.domainservice.model.ILAImageBuffer;
import com.bytedance.creationkit.domainservice.model.ILAScanResult;
import com.bytedance.creationkit.domainservice.model.ILAVidaAES;
import com.bytedance.ilasdk.internal.ILASDKImpl;
import com.bytedance.ilasdk.jni.AERotateMode;
import com.bytedance.ilasdk.jni.AssetMediaType;
import com.bytedance.ilasdk.jni.AssetVector;
import com.bytedance.ilasdk.jni.DecodeImageBuffer;
import com.bytedance.ilasdk.jni.DecodeImageBufferVector;
import com.bytedance.ilasdk.jni.Face;
import com.bytedance.ilasdk.jni.FaceVector;
import com.bytedance.ilasdk.jni.ModelType;
import com.bytedance.ilasdk.jni.Scan;
import com.bytedance.ilasdk.jni.ScanResult;
import com.bytedance.ilasdk.jni.StringScanResultVectorMap;
import com.bytedance.ilasdk.jni.StringVector;
import com.bytedance.ilasdk.jni.Tag;
import com.bytedance.ilasdk.jni.TagType;
import com.bytedance.ilasdk.jni.TagVector;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.0yar, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1867700yar {
    public static final boolean LIZIZ(List<ILAScanResult> list) {
        if (list != null && (!(list instanceof Collection) || !list.isEmpty())) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                List<ILAC3300> c1500 = ((ILAScanResult) it.next()).getC1500();
                if (c1500 != null && !c1500.isEmpty()) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final boolean LIZJ(List<ILAScanResult> list) {
        if (list != null && (!(list instanceof Collection) || !list.isEmpty())) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                List<ILAC3300> c3300 = ((ILAScanResult) it.next()).getC3300();
                if (c3300 != null && !c3300.isEmpty()) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final boolean LIZLLL(List<ILAScanResult> list) {
        if (list != null && (!(list instanceof Collection) || !list.isEmpty())) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                List<ILAC3300> c3300Ext = ((ILAScanResult) it.next()).getC3300Ext();
                if (c3300Ext != null && !c3300Ext.isEmpty()) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final boolean LJ(List<ILAScanResult> list) {
        List<Double> feature;
        if (list == null) {
            return false;
        }
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                ILAClip128 clip128 = ((ILAScanResult) it.next()).getClip128();
                if (clip128 == null || (feature = clip128.getFeature()) == null || feature.isEmpty()) {
                    return false;
                }
            }
        }
        return true;
    }

    public static final boolean LJFF(List<ILAScanResult> list) {
        List<Float> feature;
        if (list == null) {
            return false;
        }
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                ILAClip12830M clip12830M = ((ILAScanResult) it.next()).getClip12830M();
                if (clip12830M == null || (feature = clip12830M.getFeature()) == null || feature.isEmpty()) {
                    return false;
                }
            }
        }
        return true;
    }

    public static final boolean LJI(List<ILAScanResult> list) {
        if (list != null && (!(list instanceof Collection) || !list.isEmpty())) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                List<ILAFace> face = ((ILAScanResult) it.next()).getFace();
                if (face != null && !face.isEmpty()) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final boolean LJII(List<ILAScanResult> list) {
        if (list == null) {
            return false;
        }
        if (!(list instanceof Collection) || !list.isEmpty()) {
            for (ILAScanResult iLAScanResult : list) {
                ILAVidaAES vidaAES = iLAScanResult.getVidaAES();
                if (vidaAES == null || Float.valueOf(vidaAES.getScore()) == null || iLAScanResult.getVidaAES().getScore() == 0.0f) {
                    return false;
                }
            }
        }
        return true;
    }

    public static final boolean LIZ(List<ILAScanResult> list) {
        if (list == null) {
            return false;
        }
        if (!(list instanceof Collection) || !list.isEmpty()) {
            for (ILAScanResult iLAScanResult : list) {
                if (iLAScanResult.getAfterEffect() == null) {
                    return false;
                }
                ILAAfterEffect afterEffect = iLAScanResult.getAfterEffect();
                Intrinsics.checkNotNullParameter(afterEffect, "<this>");
                if (afterEffect.getScore() == 0.0f && afterEffect.getFaceScore() == 0.0f && afterEffect.getQualityScore() == 0.0f && afterEffect.getSharpnessScore() == 0.0f && afterEffect.getMeaningLessScore() == 0.0f && afterEffect.getPortraitScore() == 0.0f) {
                    return false;
                }
            }
        }
        return true;
    }

    public static final List<ILAScanResult> LJIIIIZZ(Asset asset) {
        Intrinsics.checkNotNullParameter(asset, "<this>");
        C1776050wD2.LIZ.getClass();
        List listListOf = CollectionsKt__CollectionsJVMKt.listOf(asset);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listListOf, 10));
        Iterator it = listListOf.iterator();
        while (it.hasNext()) {
            arrayList.add(((Asset) it.next()).getILAId());
        }
        Scan scan = ILASDKImpl.LJIIIIZZ;
        if (scan != null) {
            StringVector stringVector = new StringVector();
            stringVector.addAll(arrayList);
            StringScanResultVectorMap stringScanResultVectorMapQueryScanResult = scan.QueryScanResult(stringVector);
            Intrinsics.checkNotNullExpressionValue(stringScanResultVectorMapQueryScanResult, "checkNotNull(scan).Query…dAll(mediaIds)\n        })");
            AbstractList abstractList = (AbstractList) stringScanResultVectorMapQueryScanResult.get((Object) asset.getILAId());
            if (abstractList == null) {
                return null;
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = abstractList.iterator();
            while (it2.hasNext()) {
                ILAScanResult iLAScanResultLJIIJ = LJIIJ((ScanResult) it2.next());
                if (iLAScanResultLJIIJ != null) {
                    arrayList2.add(iLAScanResultLJIIJ);
                }
            }
            return arrayList2;
        }
        "Required value was null.".toString();
        throw new IllegalStateException("Required value was null.");
    }

    public static final AssetVector LJIIIZ(List<? extends Asset> list) {
        AssetMediaType assetMediaType;
        AERotateMode aERotateMode;
        Integer numValueOf;
        AERotateMode aERotateMode2;
        Intrinsics.checkNotNullParameter(list, "<this>");
        AssetVector assetVector = new AssetVector();
        for (Asset asset : list) {
            Intrinsics.checkNotNullParameter(asset, "<this>");
            com.bytedance.ilasdk.jni.Asset asset2 = new com.bytedance.ilasdk.jni.Asset();
            asset2.setAsset_id_(asset.getILAId());
            asset2.setWidth_(asset.getWidth());
            asset2.setHeight_(asset.getHeight());
            if (asset.isVideo()) {
                assetMediaType = AssetMediaType.kAssetTypeVideo;
            } else {
                assetMediaType = AssetMediaType.kAssetTypeImage;
            }
            asset2.setMedia_type_(assetMediaType);
            asset2.setCreate_time_ms_(asset.getCreationTime());
            asset2.setDuration_ms_(asset.getVideoDuration());
            asset2.setSource_(asset.getResourcePath());
            int orientation = asset.getOrientation();
            if (orientation != 0) {
                if (orientation != 90) {
                    if (orientation != 180) {
                        if (orientation != 270) {
                            aERotateMode = AERotateMode.ROTATE_CW_0;
                        } else {
                            aERotateMode = AERotateMode.ROTATE_CW_270;
                        }
                    } else {
                        aERotateMode = AERotateMode.ROTATE_CW_180;
                    }
                } else {
                    aERotateMode = AERotateMode.ROTATE_CW_90;
                }
            } else {
                aERotateMode = AERotateMode.ROTATE_CW_0;
            }
            asset2.setRotate_mode_(aERotateMode);
            List<ILAImageBuffer> decodeImageBuffers = asset.getDecodeImageBuffers();
            if (decodeImageBuffers != null && !decodeImageBuffers.isEmpty()) {
                DecodeImageBufferVector decodeImageBufferVector = new DecodeImageBufferVector();
                List<ILAImageBuffer> decodeImageBuffers2 = asset.getDecodeImageBuffers();
                Intrinsics.checkNotNullExpressionValue(decodeImageBuffers2, "decodeImageBuffers");
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(decodeImageBuffers2, 10));
                for (ILAImageBuffer iLAImageBuffer : decodeImageBuffers2) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("add decodeImageBuffer ");
                    sb.append(iLAImageBuffer.getWidth());
                    sb.append('*');
                    sb.append(iLAImageBuffer.getHeight());
                    sb.append(",size:");
                    byte[] data = iLAImageBuffer.getData();
                    if (data == null) {
                        numValueOf = null;
                    } else {
                        numValueOf = Integer.valueOf(data.length);
                    }
                    sb.append(numValueOf);
                    C1874860ymP.LIZJ("ILAFeatureExtractor", StringBuilderCache.release(sb));
                    DecodeImageBuffer decodeImageBuffer = new DecodeImageBuffer();
                    decodeImageBuffer.setWidth_(iLAImageBuffer.getWidth());
                    decodeImageBuffer.setHeight_(iLAImageBuffer.getHeight());
                    decodeImageBuffer.setFrame_(iLAImageBuffer.getFrame());
                    decodeImageBuffer.setFormat_(iLAImageBuffer.getFormat());
                    decodeImageBuffer.setData(iLAImageBuffer.getData());
                    decodeImageBuffer.setFlipMode_(iLAImageBuffer.getFlipMode());
                    int rotate = iLAImageBuffer.getRotate();
                    if (rotate != 0) {
                        if (rotate != 90) {
                            if (rotate != 180) {
                                if (rotate != 270) {
                                    aERotateMode2 = AERotateMode.ROTATE_CW_0;
                                } else {
                                    aERotateMode2 = AERotateMode.ROTATE_CW_270;
                                }
                            } else {
                                aERotateMode2 = AERotateMode.ROTATE_CW_180;
                            }
                        } else {
                            aERotateMode2 = AERotateMode.ROTATE_CW_90;
                        }
                    } else {
                        aERotateMode2 = AERotateMode.ROTATE_CW_0;
                    }
                    decodeImageBuffer.setRotateMode_(aERotateMode2);
                    arrayList.add(decodeImageBuffer);
                }
                decodeImageBufferVector.addAll(arrayList);
                asset2.setBuffer_(decodeImageBufferVector);
            }
            assetVector.add(asset2);
        }
        return assetVector;
    }

    public static final ILAScanResult LJIIJ(ScanResult scanResult) {
        long jLongValue;
        long jLongValue2;
        long jLongValue3;
        if (scanResult == null) {
            return null;
        }
        C1776050wD2.LIZ.getClass();
        ModelType modelType = ModelType.kNodeHubClip128;
        Intrinsics.checkNotNullParameter(modelType, "modelType");
        Scan scan = ILASDKImpl.LJIIIIZZ;
        if (scan != null) {
            String strQueryModelVersion = scan.QueryModelVersion(modelType);
            Intrinsics.checkNotNullExpressionValue(strQueryModelVersion, "checkNotNull(scan).QueryModelVersion(modelType)");
            String asset_id_ = scanResult.getAsset_id_();
            Intrinsics.checkNotNullExpressionValue(asset_id_, "this.asset_id_");
            long frame_ = scanResult.getFrame_();
            ILAClip128 iLAClip128 = new ILAClip128(new ArrayList(scanResult.getClip128_normal_()), scanResult.getFrame_(), strQueryModelVersion);
            TagVector tags_ = scanResult.getTags_();
            Intrinsics.checkNotNullExpressionValue(tags_, "this.tags_");
            ArrayList arrayList = new ArrayList();
            Iterator<Tag> it = tags_.iterator();
            while (it.hasNext()) {
                Tag next = it.next();
                if (next.getType_() == TagType.kTagTypeC300) {
                    arrayList.add(next);
                }
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                Tag tag = (Tag) it2.next();
                String tag_id_ = tag.getTag_id_();
                Intrinsics.checkNotNullExpressionValue(tag_id_, "it.tag_id_");
                Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(tag_id_);
                if (longOrNull == null) {
                    jLongValue3 = 0;
                } else {
                    jLongValue3 = longOrNull.longValue();
                }
                arrayList2.add(new ILAC3300(jLongValue3, tag.getTag_name_(), 300, tag.getTag_prob_()));
            }
            FaceVector faces_ = scanResult.getFaces_();
            Intrinsics.checkNotNullExpressionValue(faces_, "this.faces_");
            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(faces_, 10));
            Iterator<Face> it3 = faces_.iterator();
            while (it3.hasNext()) {
                Face next2 = it3.next();
                arrayList3.add(new ILAFace(next2.getFrame_(), new RectF(next2.getLeft_(), next2.getTop_(), next2.getRight_(), next2.getBottom_()), next2.getAge_(), next2.getScore_(), next2.getBoy_prob_(), next2.GetFaceRect().getX(), next2.GetFaceRect().getY(), next2.GetFaceRect().getWidth(), next2.GetFaceRect().getHeight(), next2.GetProportion()));
            }
            ILAClip12830M iLAClip12830M = new ILAClip12830M(new ArrayList(scanResult.getClip128_30m_normal_()), scanResult.getFrame_(), strQueryModelVersion);
            ILAVidaAES iLAVidaAES = new ILAVidaAES(scanResult.getVida_score_());
            ILAAfterEffect iLAAfterEffect = new ILAAfterEffect(scanResult.getScore_(), scanResult.getFace_score_(), scanResult.getQuality_score_(), scanResult.getSharpness_score_(), scanResult.getMeanless_score_(), scanResult.getPortrait_score_());
            TagVector tags_2 = scanResult.getTags_();
            Intrinsics.checkNotNullExpressionValue(tags_2, "this.tags_");
            ArrayList arrayList4 = new ArrayList();
            Iterator<Tag> it4 = tags_2.iterator();
            while (it4.hasNext()) {
                Tag next3 = it4.next();
                if (next3.getType_() == TagType.kTagTypeC300Ext) {
                    arrayList4.add(next3);
                }
            }
            ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList4, 10));
            Iterator it5 = arrayList4.iterator();
            while (it5.hasNext()) {
                Tag tag2 = (Tag) it5.next();
                String tag_id_2 = tag2.getTag_id_();
                Intrinsics.checkNotNullExpressionValue(tag_id_2, "it.tag_id_");
                Long longOrNull2 = StringsKt__StringNumberConversionsKt.toLongOrNull(tag_id_2);
                if (longOrNull2 == null) {
                    jLongValue2 = 0;
                } else {
                    jLongValue2 = longOrNull2.longValue();
                }
                arrayList5.add(new ILAC3300(jLongValue2, tag2.getTag_name_(), 300, tag2.getTag_prob_()));
            }
            TagVector tags_3 = scanResult.getTags_();
            Intrinsics.checkNotNullExpressionValue(tags_3, "this.tags_");
            ArrayList arrayList6 = new ArrayList();
            Iterator<Tag> it6 = tags_3.iterator();
            while (it6.hasNext()) {
                Tag next4 = it6.next();
                if (next4.getType_() == TagType.kTagTypeC1500) {
                    arrayList6.add(next4);
                }
            }
            ArrayList arrayList7 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList6, 10));
            Iterator it7 = arrayList6.iterator();
            while (it7.hasNext()) {
                Tag tag3 = (Tag) it7.next();
                String tag_id_3 = tag3.getTag_id_();
                Intrinsics.checkNotNullExpressionValue(tag_id_3, "it.tag_id_");
                Long longOrNull3 = StringsKt__StringNumberConversionsKt.toLongOrNull(tag_id_3);
                if (longOrNull3 == null) {
                    jLongValue = 0;
                } else {
                    jLongValue = longOrNull3.longValue();
                }
                arrayList7.add(new ILAC3300(jLongValue, tag3.getTag_name_(), 7, tag3.getTag_prob_()));
            }
            return new ILAScanResult(asset_id_, frame_, iLAClip128, arrayList2, arrayList3, iLAClip12830M, iLAVidaAES, iLAAfterEffect, arrayList5, arrayList7);
        }
        "Required value was null.".toString();
        throw new IllegalStateException("Required value was null.");
    }
}
