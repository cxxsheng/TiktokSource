package X;

import android.os.Bundle;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.ui.aidouble.IMRecommendAiDoubleListDialog;
import java.util.HashMap;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CrU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2247691CrU {
    @JvmStatic
    public static IMRecommendAiDoubleListDialog LIZ(String conversationId, String source, HashMap ext) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(ext, "ext");
        IMRecommendAiDoubleListDialog iMRecommendAiDoubleListDialog = new IMRecommendAiDoubleListDialog();
        iMRecommendAiDoubleListDialog.source = source;
        iMRecommendAiDoubleListDialog.extraExt = ext;
        iMRecommendAiDoubleListDialog.conversationId = conversationId;
        iMRecommendAiDoubleListDialog.conversation = C1723450uqC.LIZ().LJII(conversationId);
        iMRecommendAiDoubleListDialog.setArguments(new Bundle());
        return iMRecommendAiDoubleListDialog;
    }
}
