package X;

import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.shortvideo.model.SocialModel;
import com.ss.ugc.aweme.social.SocialData;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TGV, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TGV {
    public static SocialData LIZ(AwemeDraft draft) {
        String strLLILLIZIL;
        int iIntValue;
        String strLJJIIZ;
        Integer numLLILLJJLI;
        Intrinsics.checkNotNullParameter(draft, "draft");
        SocialModel socialModel = null;
        SocialData socialData = new SocialData(null, null, 0, null, null, null, null, null);
        C750150TNy c750150TNyLJJJJI = draft.LJJJJI();
        if (c750150TNyLJJJJI != null) {
            strLLILLIZIL = c750150TNyLJJJJI.LLILLIZIL();
        } else {
            strLLILLIZIL = null;
        }
        socialData.setSocialData(strLLILLIZIL);
        C750150TNy c750150TNyLJJJJI2 = draft.LJJJJI();
        if (c750150TNyLJJJJI2 != null) {
            socialModel = c750150TNyLJJJJI2.LJJIJIL;
        }
        socialData.setSocialmodel(socialModel);
        C750150TNy c750150TNyLJJJJI3 = draft.LJJJJI();
        if (c750150TNyLJJJJI3 != null && (numLLILLJJLI = c750150TNyLJJJJI3.LLILLJJLI()) != null) {
            iIntValue = numLLILLJJLI.intValue();
        } else {
            iIntValue = 0;
        }
        socialData.setExtraSocialExpressType(iIntValue);
        C750150TNy c750150TNyLJJJJI4 = draft.LJJJJI();
        if (c750150TNyLJJJJI4 == null || (strLJJIIZ = c750150TNyLJJJJI4.LJJIIZ()) == null) {
            strLJJIIZ = "";
        }
        socialData.setDeliveredMusicId(strLJJIIZ);
        return socialData;
    }
}
