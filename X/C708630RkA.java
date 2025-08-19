package X;

import com.ss.android.ugc.aweme.mvtheme.MvCreateVideoData;
import com.ss.android.ugc.aweme.mvtheme.MvSourceItemInfo;
import com.ss.android.vesdk.VESize;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RkA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C708630RkA {
    public static final List<VESize> LIZ(MvCreateVideoData mvCreateVideoData) {
        Intrinsics.checkNotNullParameter(mvCreateVideoData, "<this>");
        ArrayList<MvSourceItemInfo> sourceItemList = mvCreateVideoData.sourceItemList;
        Intrinsics.checkNotNullExpressionValue(sourceItemList, "sourceItemList");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(sourceItemList, 10));
        Iterator<MvSourceItemInfo> it = sourceItemList.iterator();
        while (it.hasNext()) {
            MvSourceItemInfo next = it.next();
            arrayList.add(new VESize(next.getWidth(), next.getHeight()));
        }
        return arrayList;
    }

    public static final List<String> LIZIZ(MvCreateVideoData mvCreateVideoData) {
        Intrinsics.checkNotNullParameter(mvCreateVideoData, "<this>");
        ArrayList<String> localAlgorithmMaterials = mvCreateVideoData.localAlgorithmMaterials;
        Intrinsics.checkNotNullExpressionValue(localAlgorithmMaterials, "localAlgorithmMaterials");
        if (!localAlgorithmMaterials.isEmpty()) {
            ArrayList<String> arrayList = mvCreateVideoData.localAlgorithmMaterials;
            Intrinsics.checkNotNull(arrayList);
            return arrayList;
        }
        ArrayList<String> selectMediaList = mvCreateVideoData.selectMediaList;
        Intrinsics.checkNotNullExpressionValue(selectMediaList, "selectMediaList");
        if (!selectMediaList.isEmpty()) {
            ArrayList<String> arrayList2 = mvCreateVideoData.selectMediaList;
            Intrinsics.checkNotNull(arrayList2);
            return arrayList2;
        }
        ArrayList<MvSourceItemInfo> sourceItemList = mvCreateVideoData.sourceItemList;
        Intrinsics.checkNotNullExpressionValue(sourceItemList, "sourceItemList");
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(sourceItemList, 10));
        Iterator<MvSourceItemInfo> it = sourceItemList.iterator();
        while (it.hasNext()) {
            arrayList3.add(it.next().getSource());
        }
        return arrayList3;
    }

    public static final List<Pair<String, String>> LIZJ(MvCreateVideoData mvCreateVideoData) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(mvCreateVideoData, "<this>");
        Intrinsics.checkNotNullExpressionValue(mvCreateVideoData.localAlgorithmMaterials, "localAlgorithmMaterials");
        if (!r0.isEmpty()) {
            ArrayList<String> localAlgorithmMaterials = mvCreateVideoData.localAlgorithmMaterials;
            Intrinsics.checkNotNullExpressionValue(localAlgorithmMaterials, "localAlgorithmMaterials");
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(localAlgorithmMaterials, 10));
            Iterator<String> it = localAlgorithmMaterials.iterator();
            while (it.hasNext()) {
                arrayList.add(TuplesKt.to(it.next(), "img"));
            }
        } else {
            Intrinsics.checkNotNullExpressionValue(mvCreateVideoData.selectMediaList, "selectMediaList");
            if (!r0.isEmpty()) {
                ArrayList<String> selectMediaList = mvCreateVideoData.selectMediaList;
                Intrinsics.checkNotNullExpressionValue(selectMediaList, "selectMediaList");
                arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(selectMediaList, 10));
                Iterator<String> it2 = selectMediaList.iterator();
                while (it2.hasNext()) {
                    arrayList.add(TuplesKt.to(it2.next(), "img"));
                }
            } else {
                ArrayList<MvSourceItemInfo> sourceItemList = mvCreateVideoData.sourceItemList;
                Intrinsics.checkNotNullExpressionValue(sourceItemList, "sourceItemList");
                arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(sourceItemList, 10));
                Iterator<MvSourceItemInfo> it3 = sourceItemList.iterator();
                while (it3.hasNext()) {
                    MvSourceItemInfo next = it3.next();
                    String source = next.getSource();
                    String str = "audio";
                    if (!Intrinsics.areEqual("audio", next.getType())) {
                        str = "img";
                    }
                    arrayList.add(TuplesKt.to(source, str));
                }
            }
        }
        return arrayList;
    }
}
