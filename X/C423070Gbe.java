package X;

import com.ss.android.ugc.aweme.shortvideo.model.AICreationModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Gbe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C423070Gbe {
    public static final boolean LIZ(AICreationModel aICreationModel) {
        Intrinsics.checkNotNullParameter(aICreationModel, "<this>");
        if (!Intrinsics.areEqual(aICreationModel.getAiCreationEnterFrom(), "aicreation_record_enter_from_inspire") && !Intrinsics.areEqual(aICreationModel.getAiCreationEnterFrom(), "aigc_create_page")) {
            return false;
        }
        return true;
    }
}
