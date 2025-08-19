package X;

import O.O;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ilasdk.jni.AERotateMode;
import com.bytedance.ilasdk.jni.Asset;
import com.bytedance.ilasdk.jni.AssetMediaType;
import com.bytedance.ilasdk.jni.MomentConfig;
import com.bytedance.ilasdk.jni.MomentConfigVector;
import com.bytedance.ilasdk.jni.MomentOrderType;
import com.bytedance.ilasdk.jni.MomentTimeDuration;
import com.bytedance.ilasdk.jni.MomentTimeDurationVector;
import com.bytedance.ilasdk.jni.MomentType;
import com.bytedance.ilasdk.jni.TagType;
import com.bytedance.ilasdk.jni.TagWeight;
import com.bytedance.ilasdk.jni.TagWeightVector;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.memories.data.pastmemory.aggregate.AlbumType;
import com.ss.android.ugc.aweme.memories.data.pastmemory.aggregate.SortKey;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.LocalData;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.AggregateTagWeight;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QaF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C677000QaF {
    public static final String LIZIZ(Calendar calendar) {
        Intrinsics.checkNotNullParameter(calendar, "<this>");
        new StringBuilder();
        String strC = O.C(Integer.valueOf(calendar.get(1)), Constants.ACCEPT_TIME_SEPARATOR_SERVER, C677030QaI.LJFF(calendar.get(2) + 1), Constants.ACCEPT_TIME_SEPARATOR_SERVER, C677030QaI.LJFF(calendar.get(5)));
        Intrinsics.checkNotNullExpressionValue(strC, "toString(...)");
        return strC;
    }

    public static final MomentOrderType LIZJ(C676990QaE c676990QaE) {
        Intrinsics.checkNotNullParameter(c676990QaE, "<this>");
        List<AggregateTagWeight> list = c676990QaE.LJIIJ;
        if (list != null && !list.isEmpty()) {
            return MomentOrderType.MomentOrderTypeVIDA;
        }
        if (Intrinsics.areEqual(c676990QaE.LJII.get(SortKey.AssetCreateTime), Boolean.TRUE)) {
            return MomentOrderType.MomentOrderTypeASC;
        }
        return MomentOrderType.MomentOrderTypeDefault;
    }

    public static final MomentConfigVector LIZ(C676990QaE c676990QaE) {
        boolean z;
        MomentType momentType;
        Intrinsics.checkNotNullParameter(c676990QaE, "<this>");
        MomentConfigVector momentConfigVector = new MomentConfigVector();
        MomentOrderType momentOrderTypeLIZJ = LIZJ(c676990QaE);
        Calendar calendar = Calendar.getInstance();
        MomentTimeDurationVector momentTimeDurationVector = new MomentTimeDurationVector();
        ArrayList<Pair<Long, Long>> arrayList = c676990QaE.LIZ;
        if (arrayList != null) {
            Iterator<Pair<Long, Long>> it = arrayList.iterator();
            while (it.hasNext()) {
                Pair<Long, Long> next = it.next();
                long jLongValue = next.getFirst().longValue();
                long jLongValue2 = next.getSecond().longValue() - 1;
                calendar.setTimeInMillis(jLongValue * 1000);
                Intrinsics.checkNotNull(calendar);
                String strLIZIZ = LIZIZ(calendar);
                calendar.setTimeInMillis(jLongValue2 * 1000);
                String strLIZIZ2 = LIZIZ(calendar);
                C1776240wDL c1776240wDL = C1776240wDL.LIZJ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[buildMomentTimeDurationVector] startTime:");
                sb.append(strLIZIZ);
                sb.append(" endTime:");
                sb.append(strLIZIZ2);
                c1776240wDL.LIZ(StringBuilderCache.release(sb));
                MomentTimeDuration momentTimeDuration = new MomentTimeDuration();
                momentTimeDuration.setStart_(strLIZIZ);
                momentTimeDuration.setEnd_(strLIZIZ2);
                momentTimeDurationVector.add(momentTimeDuration);
            }
        }
        String str = c676990QaE.LJI;
        MomentConfig momentConfig = new MomentConfig(momentTimeDurationVector, str, str, momentOrderTypeLIZJ);
        momentConfig.setMoment_key_(c676990QaE.LJI);
        if (c676990QaE.LJFF == AlbumType.AnnualMemories) {
            momentType = MomentType.MomentTypePastYearMemory;
        } else {
            List<AggregateTagWeight> list = c676990QaE.LJIIJ;
            if (list != null && !list.isEmpty()) {
                z = false;
            } else {
                z = true;
            }
            Object objLIZ = C23659098s.LIZ(Boolean.valueOf(!z), MomentType.MomentTypeTagVidaWeight);
            MomentType momentType2 = MomentType.MomentTypeDefault;
            if (objLIZ == null) {
                objLIZ = momentType2;
            }
            momentType = (MomentType) objLIZ;
        }
        momentConfig.setMoment_type_(momentType);
        momentConfig.setMin_asset_(0);
        momentConfig.setMerge_aggregate_(true);
        Integer num = c676990QaE.LJIIIZ;
        if (num != null) {
            momentConfig.setMax_asset_(num.intValue());
        }
        Integer num2 = c676990QaE.LJIIJJI;
        if (num2 != null) {
            momentConfig.setGroup_month_step_(num2.intValue());
        }
        momentConfig.setSimilarity_threshold_(0.86f);
        List<AggregateTagWeight> listEmptyList = c676990QaE.LJIIJ;
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList2 = new ArrayList();
        for (AggregateTagWeight aggregateTagWeight : listEmptyList) {
            Intrinsics.checkNotNullParameter(aggregateTagWeight, "<this>");
            if (aggregateTagWeight.getType() != null && aggregateTagWeight.getId() != null && aggregateTagWeight.getWeight() != null) {
                try {
                    Integer type = aggregateTagWeight.getType();
                    Intrinsics.checkNotNull(type);
                    TagType tagTypeSwigToEnum = TagType.swigToEnum(type.intValue());
                    String id = aggregateTagWeight.getId();
                    Float weight = aggregateTagWeight.getWeight();
                    Intrinsics.checkNotNull(weight);
                    arrayList2.add(new TagWeight(tagTypeSwigToEnum, id, weight.floatValue()));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mem1.ext2.agg5", "tilatagwei", "java/lang/Exception", ProfileManager.VERSION);
                    C1776240wDL.LIZJ.LJII(e);
                }
            }
        }
        if (!arrayList2.isEmpty()) {
            TagWeightVector tagWeightVector = new TagWeightVector();
            tagWeightVector.addAll(arrayList2);
            momentConfig.setTag_weight_list_(tagWeightVector);
        }
        momentConfigVector.add(momentConfig);
        return momentConfigVector;
    }

    public static final LocalData LJ(Asset asset, double d) {
        boolean z;
        Intrinsics.checkNotNullParameter(asset, "<this>");
        AERotateMode rotate_mode_ = asset.getRotate_mode_();
        int width_ = asset.getWidth_();
        int height_ = asset.getHeight_();
        if (rotate_mode_ == AERotateMode.ROTATE_CW_90 || rotate_mode_ == AERotateMode.ROTATE_CW_270) {
            width_ = asset.getHeight_();
            height_ = asset.getWidth_();
        }
        String source_ = asset.getSource_();
        Intrinsics.checkNotNullExpressionValue(source_, "getSource_(...)");
        String string = Uri.fromFile(new File(source_)).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        long create_time_ms_ = asset.getCreate_time_ms_() / 1000;
        long duration_ms_ = asset.getDuration_ms_();
        if (asset.getMedia_type_() == AssetMediaType.kAssetTypeVideo) {
            z = true;
        } else {
            z = false;
        }
        return new LocalData(string, create_time_ms_, duration_ms_, z, width_, height_, d);
    }

    /* JADX WARN: Code restructure failed: missing block: B:86:0x022d, code lost:
    
        r1 = com.bytedance.memoryx.StringBuilderCache.get();
        r1.append(r9.getFileLocalUriPath());
        r1.append(" filter out not in time range");
        X.C1387700m6f.LJ(com.bytedance.memoryx.StringBuilderCache.release(r1));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.bytedance.ilasdk.jni.AssetVector LIZLLL(android.content.Context r21, java.util.List<X.C676990QaE> r22) {
        /*
            Method dump skipped, instructions count: 782
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C677000QaF.LIZLLL(android.content.Context, java.util.List):com.bytedance.ilasdk.jni.AssetVector");
    }
}
