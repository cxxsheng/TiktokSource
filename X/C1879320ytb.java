package X;

import com.bytedance.creationkit.jni.NPDynamicSlotInfo;
import com.bytedance.creationkit.jni.NPDynamicSlotPreprocessType;
import com.bytedance.creationkit.jni.NPDynamicSlotType;
import com.ss.android.ugc.tools.template.TemplateExtensionKt;
import com.ss.ugc.aweme.pixelplastic.AigcSlotParams;
import com.ss.ugc.aweme.pixelplastic.ItemCrop;
import com.ss.ugc.aweme.pixelplastic.MaterialConfig;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticMob;
import com.ss.ugc.aweme.pixelplastic.PixelRequireMaterial;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ytb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1879320ytb {
    public static final PixelRequireMaterial LIZ(NPDynamicSlotInfo nPDynamicSlotInfo) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(nPDynamicSlotInfo, "<this>");
        int duration = (int) nPDynamicSlotInfo.getDuration();
        boolean needPreprocess = nPDynamicSlotInfo.getNeedPreprocess();
        boolean zContains = nPDynamicSlotInfo.getPreprocessTypeList().contains(NPDynamicSlotPreprocessType.Gameplay);
        boolean zContains2 = nPDynamicSlotInfo.getPreprocessTypeList().contains(NPDynamicSlotPreprocessType.Matting);
        boolean zContains3 = nPDynamicSlotInfo.getPreprocessTypeList().contains(NPDynamicSlotPreprocessType.Rewind);
        boolean zContains4 = nPDynamicSlotInfo.getPreprocessTypeList().contains(NPDynamicSlotPreprocessType.Frozen);
        String reproductionId = nPDynamicSlotInfo.getReproductionId();
        String uuid = nPDynamicSlotInfo.getUUID();
        String mutableSlotId = nPDynamicSlotInfo.getMutableSlotId();
        NPDynamicSlotType slotType = nPDynamicSlotInfo.getSlotType();
        if (slotType != null) {
            numValueOf = Integer.valueOf(slotType.ordinal());
        } else {
            numValueOf = null;
        }
        MaterialConfig materialConfig = new MaterialConfig(numValueOf, Integer.valueOf(nPDynamicSlotInfo.getSlotTypeHint()));
        AigcSlotParams aigcSlotParamsLIZLLL = TemplateExtensionKt.LIZLLL(nPDynamicSlotInfo, 0);
        return new PixelRequireMaterial(duration, needPreprocess, zContains, zContains2, zContains3, reproductionId, uuid, mutableSlotId, TemplateExtensionKt.LIZJ(nPDynamicSlotInfo), aigcSlotParamsLIZLLL, zContains4, nPDynamicSlotInfo.getPreprocessTypeList().contains(NPDynamicSlotPreprocessType.PreAIGCI2T), nPDynamicSlotInfo.getPreprocessTypeList().contains(NPDynamicSlotPreprocessType.PreAIGC), materialConfig, false, false, false, null, null, 0L, new ItemCrop(0.0f, 0.0f, 1.0f, 1.0f), null, C1748690vUu.LIZIZ(nPDynamicSlotInfo.getPreAIGCAsyncRequests()), false, new PixelPlasticMob(false, false, false, false, false));
    }
}
