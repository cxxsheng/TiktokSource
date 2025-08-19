package X;

import android.app.Activity;
import android.app.Application;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.im.core.model.Message;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.IMMsgPublishConfigSetting;
import com.ss.android.ugc.aweme.im.abtest.IMPetAIMsgPublishExp;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS308S0300000_34;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uUM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1709910uUM {
    public static final /* synthetic */ int LIZ = 0;

    public static int LIZ(SessionInfo sessionInfo) {
        if (sessionInfo != null && sessionInfo.isSingleChat() && !sessionInfo.isFormatChat()) {
            return IMPetAIMsgPublishExp.LIZ().LIZLLL();
        }
        Integer numLJIIL = IMMsgPublishConfigSetting.LIZJ().LJIIL();
        if (numLJIIL != null) {
            return numLJIIL.intValue();
        }
        return 20;
    }

    public static String LIZIZ(SessionInfo sessionInfo) {
        int iIntValue;
        Application application = PlatformAbility.LIZIZ.getApplication().getApplication();
        if (sessionInfo != null && sessionInfo.isSingleChat() && !sessionInfo.isFormatChat()) {
            int iLIZLLL = IMPetAIMsgPublishExp.LIZ().LIZLLL();
            String strLJ = IMPetAIMsgPublishExp.LIZ().LJ();
            if (strLJ == null) {
                String string = application.getString(R.string.__res_0x7f1144fa, Integer.valueOf(iLIZLLL));
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                return string;
            }
            return strLJ;
        }
        Integer numLJIIL = IMMsgPublishConfigSetting.LIZJ().LJIIL();
        if (numLJIIL != null) {
            iIntValue = numLJIIL.intValue();
        } else {
            iIntValue = 20;
        }
        String strLJIILIIL = IMMsgPublishConfigSetting.LIZJ().LJIILIIL();
        if (strLJIILIIL == null) {
            String string2 = application.getString(R.string.__res_0x7f1144fa, Integer.valueOf(iIntValue));
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            return string2;
        }
        return strLJIILIIL;
    }

    public static boolean LIZJ(Message msg, C1702460uIL c1702460uIL, Integer num) {
        Map<String, List<Integer>> map;
        List<Integer> list;
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (c1702460uIL == null || !c1702460uIL.LIZ || (((map = c1702460uIL.LIZJ) != null && (list = map.get(String.valueOf(msg.getMsgType()))) != null && CollectionsKt___CollectionsKt.contains(list, num)) || C1709040uSx.LJIILL(msg))) {
            return false;
        }
        return true;
    }

    public static void LIZLLL(String conversationId, List msgList, SessionInfo sessionInfo) {
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(msgList, "msgList");
        Activity validTopActivity = ActivityStack.getValidTopActivity();
        ALambdaS308S0300000_34 aLambdaS308S0300000_34 = new ALambdaS308S0300000_34(msgList, (List<Message>) validTopActivity, (Activity) sessionInfo, (SessionInfo) 22);
        if (msgList.isEmpty()) {
            IMLog2.LIZJ(IMModuleTag.GROUP_MSG_PUBLISH, "enterPublishPreviewPage, msgList is empty");
            DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
            Intrinsics.checkNotNull(validTopActivity);
            DuxToastV2.makeShowSystemToast$default(duxToastV2, validTopActivity, validTopActivity.getString(R.string.__res_0x7f1144e6), null, null, 0, false, null, false, 252, null);
            return;
        }
        aLambdaS308S0300000_34.invoke();
    }
}
