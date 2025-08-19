package X;

import com.bytedance.ies.nle.editor_jni.NLEMediaPublicJniJNI;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SMD, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SMD {
    public static final /* synthetic */ int LIZ = 0;

    public static ArrayList LIZ(NLEModel oriModel, NLEModel curModel) {
        Intrinsics.checkNotNullParameter(oriModel, "oriModel");
        Intrinsics.checkNotNullParameter(curModel, "curModel");
        ArrayList arrayListNLEDiffCalculator_diffModel = NLEMediaPublicJniJNI.NLEDiffCalculator_diffModel(NLEModel.LJJJJL(oriModel), oriModel, NLEModel.LJJJJL(curModel), curModel);
        Intrinsics.checkNotNullExpressionValue(arrayListNLEDiffCalculator_diffModel, "diffModel(oriModel, curModel)");
        return arrayListNLEDiffCalculator_diffModel;
    }

    public static ArrayList LIZIZ(ArrayList oriSlots, ArrayList curSlots) {
        Intrinsics.checkNotNullParameter(oriSlots, "oriSlots");
        Intrinsics.checkNotNullParameter(curSlots, "curSlots");
        ArrayList arrayListNLEDiffCalculator_diffNLETrackSlot = NLEMediaPublicJniJNI.NLEDiffCalculator_diffNLETrackSlot(oriSlots, curSlots);
        Intrinsics.checkNotNullExpressionValue(arrayListNLEDiffCalculator_diffNLETrackSlot, "diffNLETrackSlot(oriSlots, curSlots)");
        return arrayListNLEDiffCalculator_diffNLETrackSlot;
    }
}
