package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.infini.LivePhotoCompileOriginSizeOpt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackSyntheticData;
import com.ss.android.ugc.aweme.wavepublish.infini.strategy.ImagePublishLongSideMaxPixel;
import com.ss.android.ugc.aweme.wavepublish.infini.strategy.ImagePublishResolutionEnable;
import com.ss.android.ugc.aweme.wavepublish.infini.strategy.ImagePublishShortSideMaxPixel;
import com.ss.android.ugc.aweme.wavepublish.infini.strategy.MultiToOneResolutionOpti;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TSR, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TSR {
    public static final Pair<Integer, Integer> LIZIZ(InfiniPackData infiniPackData) {
        Intrinsics.checkNotNullParameter(infiniPackData, "infiniPackData");
        C1G59.LIZJ(C749540TLp.LIZIZ, "InfiniWYSWYGSamplingSize#getImageDownSamplingSize");
        if (((Boolean) ImagePublishResolutionEnable.LIZ.getValue()).booleanValue()) {
            return TuplesKt.to(Integer.valueOf(((Number) ImagePublishLongSideMaxPixel.LIZ.getValue()).intValue()), Integer.valueOf(((Number) ImagePublishShortSideMaxPixel.LIZ.getValue()).intValue()));
        }
        String strLIZJ = C2268221DjV.LIZ().LJJLI().LIZJ();
        InfiniPackSyntheticData syntheticData = infiniPackData.getSyntheticData();
        int previewDrawHeight = syntheticData.getPreviewDrawHeight();
        int[] iArr = {syntheticData.getPreviewDrawWidth(), previewDrawHeight};
        float f = iArr[0] / previewDrawHeight;
        if (Intrinsics.areEqual(strLIZJ, C0SDU.LJI)) {
            if (iArr[0] <= iArr[1]) {
                return TuplesKt.to(1440, Integer.valueOf((int) (1440 / f)));
            }
            return TuplesKt.to(1920, Integer.valueOf((int) (1920 / f)));
        }
        if (Intrinsics.areEqual(strLIZJ, C0SDU.LJFF)) {
            return TuplesKt.to(1440, Integer.valueOf((int) (1440 / f)));
        }
        return TuplesKt.to(1920, 1920);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0074  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final kotlin.Pair<java.lang.Integer, java.lang.Integer> LIZJ(com.ss.android.ugc.aweme.shortvideo.infini.CreationData r6) {
        /*
            java.lang.String r0 = "creationData"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            X.0TLp r1 = X.C749540TLp.LIZIZ
            java.lang.String r0 = "InfiniWYSWYGSamplingSize#getVideoDownSamplingSize"
            X.C1G59.LIZJ(r1, r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "[VideoOutputSizeUtils:getABTestOutputSize] DynamicCompileParam model.publishModel.isEditPageSaveLocal: "
            r1.append(r0)
            com.ss.ugc.aweme.creative.PublishModel r0 = r6.getPublishModel()
            boolean r0 = r0.isEditPageSaveLocal()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C756600TfL.LIZLLL(r0)
            com.ss.android.ugc.aweme.videoquality.meta.VideoQualityCompileParam r0 = X.C756620TfN.LIZ()
            if (r0 == 0) goto L74
            com.ss.android.ugc.aweme.videoquality.meta.VideoQualityCodecParam r0 = r0.getCodec_param()
            if (r0 == 0) goto L72
            java.lang.String r1 = r0.getResolution()
        L37:
            com.ss.ugc.aweme.creative.PublishModel r0 = r6.getPublishModel()
            boolean r0 = r0.isEditPageSaveLocal()
            if (r0 != 0) goto L74
            boolean r0 = com.ss.android.ugc.aweme.utils.StringUtilsKt.isNonNullOrEmpty(r1)
            if (r0 == 0) goto L74
            int[] r2 = X.C704590Rde.LJIIL(r1)
        L4b:
            if (r2 == 0) goto L61
            r0 = 0
            r0 = r2[r0]
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            r0 = 1
            r0 = r2[r0]
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)
            if (r0 != 0) goto L71
        L61:
            r0 = 1080(0x438, float:1.513E-42)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            r0 = 1920(0x780, float:2.69E-42)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)
        L71:
            return r0
        L72:
            r1 = 0
            goto L37
        L74:
            int r5 = X.C3163014k.LIZ()
            int r4 = X.C705060ReP.LIZ()
            boolean r3 = X.C0TA7.LJ(r6)
            if (r3 == 0) goto Lb5
            if (r4 < 0) goto Lb5
            r2 = r4
        L85:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "[VideoOutputSizeUtils:getABTestOutputSize] targetIndex: "
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = ", normalIndex: "
            r1.append(r0)
            r1.append(r5)
            java.lang.String r0 = ", hqIndex: "
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = ", isHQEnabled: "
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C756600TfL.LIZLLL(r0)
            int[] r2 = X.C704590Rde.LJ(r2)
            goto L4b
        Lb5:
            r2 = r5
            goto L85
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0TSR.LIZJ(com.ss.android.ugc.aweme.shortvideo.infini.CreationData):kotlin.Pair");
    }

    public static final Pair<Integer, Integer> LIZ(InfiniPackData packData) {
        Object next;
        int rotatedHeight;
        Intrinsics.checkNotNullParameter(packData, "packData");
        List<InfiniClipOriginalData> originDataList = packData.getOriginDataList();
        Object next2 = null;
        if (InfiniPackDataReviewerExtKt.LJJJLZIJ(packData) && ((Boolean) LivePhotoCompileOriginSizeOpt.LIZ.getValue()).booleanValue()) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(originDataList, 10));
            for (InfiniClipOriginalData infiniClipOriginalData : originDataList) {
                arrayList.add(TuplesKt.to(Integer.valueOf(infiniClipOriginalData.getRotatedWidth()), Integer.valueOf(infiniClipOriginalData.getRotatedHeight())));
            }
            Iterator it = arrayList.iterator();
            if (it.hasNext()) {
                next2 = it.next();
                if (it.hasNext()) {
                    Pair pair = (Pair) next2;
                    float fIntValue = ((Number) pair.getSecond()).intValue() / ((Number) pair.getFirst()).intValue();
                    do {
                        Object next3 = it.next();
                        Pair pair2 = (Pair) next3;
                        float fIntValue2 = ((Number) pair2.getSecond()).intValue() / ((Number) pair2.getFirst()).intValue();
                        if (Float.compare(fIntValue, fIntValue2) < 0) {
                            next2 = next3;
                            fIntValue = fIntValue2;
                        }
                    } while (it.hasNext());
                }
            }
            Pair<Integer, Integer> pair3 = (Pair) next2;
            if (pair3 == null) {
                return TuplesKt.to(Integer.valueOf(((InfiniClipOriginalData) CollectionsKt___CollectionsKt.first((List) originDataList)).getRotatedWidth()), Integer.valueOf(((InfiniClipOriginalData) CollectionsKt___CollectionsKt.first((List) originDataList)).getRotatedHeight()));
            }
            return pair3;
        }
        if (originDataList.size() > 1) {
            try {
                if (((Boolean) MultiToOneResolutionOpti.LIZ.getValue()).booleanValue()) {
                    ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(originDataList, 10));
                    for (InfiniClipOriginalData infiniClipOriginalData2 : originDataList) {
                        arrayList2.add(TuplesKt.to(Integer.valueOf(infiniClipOriginalData2.getRotatedWidth()), Integer.valueOf(infiniClipOriginalData2.getRotatedHeight())));
                    }
                    Iterator it2 = arrayList2.iterator();
                    if (!it2.hasNext()) {
                        next = null;
                    } else {
                        next = it2.next();
                        if (it2.hasNext()) {
                            Pair pair4 = (Pair) next;
                            float fIntValue3 = ((Number) pair4.getSecond()).intValue() / ((Number) pair4.getFirst()).intValue();
                            do {
                                Object next4 = it2.next();
                                Pair pair5 = (Pair) next4;
                                float fIntValue4 = ((Number) pair5.getSecond()).intValue() / ((Number) pair5.getFirst()).intValue();
                                if (Float.compare(fIntValue3, fIntValue4) < 0) {
                                    next = next4;
                                    fIntValue3 = fIntValue4;
                                }
                            } while (it2.hasNext());
                        }
                    }
                    Pair pair6 = (Pair) next;
                    if (pair6 == null) {
                        pair6 = TuplesKt.to(Integer.valueOf(((InfiniClipOriginalData) CollectionsKt___CollectionsKt.first((List) originDataList)).getRotatedWidth()), Integer.valueOf(((InfiniClipOriginalData) CollectionsKt___CollectionsKt.first((List) originDataList)).getRotatedHeight()));
                    }
                    float fIntValue5 = ((Number) pair6.getFirst()).intValue() / ((Number) pair6.getSecond()).floatValue();
                    Iterator it3 = arrayList2.iterator();
                    if (it3.hasNext()) {
                        next2 = it3.next();
                        if (it3.hasNext()) {
                            int iIntValue = ((Number) ((Pair) next2).getSecond()).intValue();
                            do {
                                Object next5 = it3.next();
                                int iIntValue2 = ((Number) ((Pair) next5).getSecond()).intValue();
                                if (iIntValue < iIntValue2) {
                                    next2 = next5;
                                    iIntValue = iIntValue2;
                                }
                            } while (it3.hasNext());
                        }
                    }
                    Pair pair7 = (Pair) next2;
                    if (pair7 != null) {
                        rotatedHeight = ((Number) pair7.getSecond()).intValue();
                    } else {
                        rotatedHeight = ((InfiniClipOriginalData) CollectionsKt___CollectionsKt.first((List) originDataList)).getRotatedHeight();
                    }
                    int i = (int) (fIntValue5 * rotatedHeight);
                    if (i != 0 && rotatedHeight != 0) {
                        return TuplesKt.to(Integer.valueOf(i), Integer.valueOf(rotatedHeight));
                    }
                    C756600TfL.LIZJ("getCalculateBaseSize widthBase=" + i + ", heightBase=" + rotatedHeight + ", clipSize=" + arrayList2);
                    return TuplesKt.to(Integer.valueOf(((InfiniClipOriginalData) CollectionsKt___CollectionsKt.first((List) originDataList)).getRotatedWidth()), Integer.valueOf(((InfiniClipOriginalData) CollectionsKt___CollectionsKt.first((List) originDataList)).getRotatedHeight()));
                }
                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(originDataList, 10));
                for (InfiniClipOriginalData infiniClipOriginalData3 : originDataList) {
                    arrayList3.add(TuplesKt.to(Integer.valueOf(infiniClipOriginalData3.getRotatedWidth()), Integer.valueOf(infiniClipOriginalData3.getRotatedHeight())));
                }
                Iterator it4 = arrayList3.iterator();
                if (it4.hasNext()) {
                    next2 = it4.next();
                    if (it4.hasNext()) {
                        Pair pair8 = (Pair) next2;
                        float fIntValue6 = ((Number) pair8.getSecond()).intValue() / ((Number) pair8.getFirst()).intValue();
                        do {
                            Object next6 = it4.next();
                            Pair pair9 = (Pair) next6;
                            float fIntValue7 = ((Number) pair9.getSecond()).intValue() / ((Number) pair9.getFirst()).intValue();
                            if (Float.compare(fIntValue6, fIntValue7) < 0) {
                                next2 = next6;
                                fIntValue6 = fIntValue7;
                            }
                        } while (it4.hasNext());
                    }
                }
                Pair<Integer, Integer> pair10 = (Pair) next2;
                if (pair10 == null) {
                    return TuplesKt.to(Integer.valueOf(((InfiniClipOriginalData) CollectionsKt___CollectionsKt.first((List) originDataList)).getRotatedWidth()), Integer.valueOf(((InfiniClipOriginalData) CollectionsKt___CollectionsKt.first((List) originDataList)).getRotatedHeight()));
                }
                return pair10;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.wa.inf.str.InfiniWYSWYGSamplingSizeKt", "getCalculateBaseSize", "java/lang/Exception", ProfileManager.VERSION);
                return TuplesKt.to(Integer.valueOf(((InfiniClipOriginalData) CollectionsKt___CollectionsKt.first((List) originDataList)).getRotatedWidth()), Integer.valueOf(((InfiniClipOriginalData) CollectionsKt___CollectionsKt.first((List) originDataList)).getRotatedHeight()));
            }
        }
        return TuplesKt.to(Integer.valueOf(((InfiniClipOriginalData) CollectionsKt___CollectionsKt.first((List) originDataList)).getRotatedWidth()), Integer.valueOf(((InfiniClipOriginalData) CollectionsKt___CollectionsKt.first((List) originDataList)).getRotatedHeight()));
    }
}
