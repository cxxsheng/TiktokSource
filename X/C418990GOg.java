package X;

import com.ss.android.ugc.aweme.aicreation.lora.model.AICreationLoraBusinessParams;
import com.ss.android.ugc.aweme.aicreation.lora.model.AICreationLoraCreatePortraitOnly;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GOg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C418990GOg {
    public static final String LIZ(AICreationLoraBusinessParams aICreationLoraBusinessParams) {
        EditReportModel editReportModel;
        String shootWay;
        String str;
        Intrinsics.checkNotNullParameter(aICreationLoraBusinessParams, "<this>");
        AICreationLoraCreatePortraitOnly aICreationLoraCreatePortraitOnly = aICreationLoraBusinessParams.e;
        if (aICreationLoraCreatePortraitOnly == null || (str = aICreationLoraCreatePortraitOnly.b) == null) {
            ShortVideoContext shortVideoContext = aICreationLoraBusinessParams.d;
            if (shortVideoContext == null || (editReportModel = shortVideoContext.getEditReportModel()) == null || (shootWay = editReportModel.getShootWay()) == null) {
                return "direct_shoot";
            }
            return shootWay;
        }
        return str;
    }
}
