package X;

import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModel;
import com.ss.ugc.aweme.pixelplastic.PixelPlasticRequestId;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0G8k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C414870G8k {
    public static final PixelPlasticRequestId LIZ(GenericEffectPanelModel genericEffectPanelModel) {
        Integer num;
        Intrinsics.checkNotNullParameter(genericEffectPanelModel, "<this>");
        String effectId = genericEffectPanelModel.getEffectId();
        if (effectId == null || (num = genericEffectPanelModel.LIZLLL) == null) {
            return null;
        }
        return new PixelPlasticRequestId(effectId, Long.valueOf(num.intValue()));
    }
}
