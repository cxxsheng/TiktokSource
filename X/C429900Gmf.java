package X;

import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLEPreprocessResource;
import com.bytedance.ies.nle.editor_jni.NLEResourceNode;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.ugc.aweme.pixelplastic.AigcItem;
import com.ss.ugc.aweme.pixelplastic.AigcSlotParams;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Gmf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C429900Gmf {
    public static final void LIZ(NLEModel nLEModel, List slots) {
        Intrinsics.checkNotNullParameter(slots, "slots");
        if (nLEModel == null) {
            return;
        }
        Iterator it = slots.iterator();
        while (it.hasNext()) {
            AigcSlotParams aigcSlotParams = (AigcSlotParams) it.next();
            ArrayList<NLETrack> arrayListLJJLIIIJL = nLEModel.LJJLIIIJL();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
            NLETrack nLETrack = (NLETrack) CollectionsKt___CollectionsKt.getOrNull(arrayListLJJLIIIJL, 0);
            if (nLETrack != null) {
                ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = nLETrack.LJJLIIIJLLLLLLLZ();
                Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ, "getSlots(...)");
                NLETrackSlot nLETrackSlot = (NLETrackSlot) CollectionsKt___CollectionsKt.getOrNull(arrayListLJJLIIIJLLLLLLLZ, aigcSlotParams.getSlotIndex());
                if (nLETrackSlot != null) {
                    ToolsLogBusiness.AigcCore aigcCore = ToolsLogBusiness.AigcCore.INSTANCE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("aigcApply addPreprocessRes ");
                    sb.append(aigcSlotParams);
                    ToolsLogUtil.i(aigcCore, StringBuilderCache.release(sb));
                    List<AigcItem> aigcItems = aigcSlotParams.getAigcItems();
                    if (aigcItems != null) {
                        for (AigcItem aigcItem : aigcItems) {
                            NLEPreprocessResource nLEPreprocessResource = new NLEPreprocessResource();
                            String preAigcID = aigcItem.getPreAigcID();
                            if (preAigcID == null && (preAigcID = aigcItem.getPreAigcPath()) == null) {
                                preAigcID = "";
                            }
                            nLEPreprocessResource.LIZLLL(preAigcID);
                            NLEResourceNode nLEResourceNode = new NLEResourceNode();
                            nLEResourceNode.LJIILJJIL(aigcItem.getPreAigcResult());
                            nLEPreprocessResource.LJ(nLEResourceNode);
                            nLETrackSlot.LJJJIL(nLEPreprocessResource);
                        }
                    }
                }
            }
        }
    }
}
