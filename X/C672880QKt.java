package X;

import com.bytedance.creationkit.jni.NPDynamicSlotType;
import com.ss.android.ugc.aweme.shortvideo.TemplateSlotHintMainSwitch;
import com.ss.ugc.aweme.pixelplastic.AigcItem;
import com.ss.ugc.aweme.pixelplastic.AigcSlotParams;
import com.ss.ugc.aweme.pixelplastic.MaterialConfig;
import com.ss.ugc.aweme.pixelplastic.PixelRequireMaterial;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QKt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C672880QKt {
    public static final boolean LIZ(PixelRequireMaterial pixelRequireMaterial) {
        List<AigcItem> aigcItems;
        MaterialConfig materialConfig;
        Intrinsics.checkNotNullParameter(pixelRequireMaterial, "<this>");
        if (TemplateSlotHintMainSwitch.LIZ() && (materialConfig = pixelRequireMaterial.getMaterialConfig()) != null) {
            Integer slotType = materialConfig.getSlotType();
            int iOrdinal = NPDynamicSlotType.Image.ordinal();
            if (slotType != null && slotType.intValue() == iOrdinal) {
                return false;
            }
        }
        if (!pixelRequireMaterial.isAigc() || pixelRequireMaterial.isFreezeFrame() || pixelRequireMaterial.getAigci2t()) {
            return true;
        }
        AigcSlotParams aigc = pixelRequireMaterial.getAigc();
        if (aigc != null && (aigcItems = aigc.getAigcItems()) != null && (!aigcItems.isEmpty())) {
            return false;
        }
        pixelRequireMaterial.isAigcType();
        return false;
    }
}
