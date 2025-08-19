package X;

import android.os.Build;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.recommend.RecommendFrameResult;
import com.ss.android.ugc.aweme.shortvideo.model.ExtractFramesModel;
import com.ss.android.ugc.aweme.shortvideo.model.FrameItem;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipTrimDecoration;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RvB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C715460RvB {
    public static final /* synthetic */ int LIZ = 0;

    public static C0SHE LIZ(CreationData creationData, InterfaceC756950Tfu infiniProject) {
        String contentUnderstandingKey;
        Pair pair;
        ExtractFramesModel extractFramesModel;
        HashMap<Integer, ArrayList<FrameItem>> framesV1;
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(infiniProject, "infiniProject");
        C709520Rlb c709520Rlb = new C709520Rlb(0);
        c709520Rlb.LIZIZ = CreationReviewerExtKt.LJJIJLIJ(creationData);
        c709520Rlb.LIZ = CreationReviewerExtKt.LJJIL(creationData);
        c709520Rlb.LIZLLL = CreationReviewerExtKt.LJJIJIL(creationData);
        c709520Rlb.LIZJ = creationData.getEditReportModel().getEnterFrom();
        long playDuration = infiniProject.getPlayDuration();
        ArrayList arrayList = new ArrayList();
        if (((ToolUtils.isHuaweiDevice() && Build.VERSION.SDK_INT == 29) || C019K.LIZ()) && (extractFramesModel = creationData.getSafeData().getExtractFramesModel()) != null && (framesV1 = extractFramesModel.getFramesV1()) != null) {
            Iterator<Map.Entry<Integer, ArrayList<FrameItem>>> it = framesV1.entrySet().iterator();
            while (it.hasNext()) {
                ArrayList<FrameItem> value = it.next().getValue();
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(value, 10));
                Iterator<T> it2 = value.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((FrameItem) it2.next()).getPath());
                }
                arrayList.addAll(arrayList2);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        for (InterfaceC741680SwN interfaceC741680SwN : infiniProject.LJJIJLIJ()) {
            ArrayList arrayList4 = new ArrayList();
            for (InterfaceC732090Sgu interfaceC732090Sgu : interfaceC741680SwN.getEditor().LJIIJ().LLJ()) {
                Pair<String, Integer> resourceInfo = interfaceC732090Sgu.getResourceInfo();
                int iIntValue = resourceInfo.getSecond().intValue();
                if (iIntValue != 1 && iIntValue != 3) {
                    pair = TuplesKt.to(0L, 0L);
                } else {
                    ClipTrimDecoration clipTrimDecorationLJJIJ = interfaceC732090Sgu.LJJIJ();
                    pair = TuplesKt.to(Long.valueOf(clipTrimDecorationLJJIJ.getResourceStartTime()), Long.valueOf(clipTrimDecorationLJJIJ.getResourceEndTime()));
                }
                long jLongValue = ((Number) pair.getFirst()).longValue();
                long jLongValue2 = ((Number) pair.getSecond()).longValue();
                Pair<Integer, Integer> pairLJFF = interfaceC732090Sgu.LJFF(true);
                arrayList4.add(new C715470RvC(resourceInfo.getFirst(), jLongValue, jLongValue2, pairLJFF.getFirst().intValue(), pairLJFF.getSecond().intValue()));
            }
            arrayList3.addAll(arrayList4);
        }
        String creationId = creationData.getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = C500380Jd3.LIZ();
        }
        String materialSource = creationData.getEditReportModel().getMaterialSource();
        RecommendFrameResult recommendFrameResult = creationData.getEditorData().getRecommendFrameResult();
        if (recommendFrameResult != null) {
            contentUnderstandingKey = recommendFrameResult.getContentUnderstandingKey();
        } else {
            contentUnderstandingKey = null;
        }
        return new C0SHE(arrayList3, 0L, playDuration, c709520Rlb, creationId, materialSource, arrayList, contentUnderstandingKey);
    }
}
