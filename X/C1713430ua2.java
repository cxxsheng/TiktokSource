package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.im.consult.IMConsultViewModel;
import com.ss.android.ugc.aweme.im.consult.chat.IMConsultSessionInfo;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.LinkedHashMap;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ua2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1713430ua2 {
    @JvmStatic
    public static IMConsultViewModel LIZJ(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        if (fragment.getActivity() != null && !fragment.isDetached()) {
            return (IMConsultViewModel) ViewModelProviders.of(fragment).get(IMConsultViewModel.class);
        }
        IMLog.LIZJ("detached");
        return null;
    }

    @JvmStatic
    public static void LIZ(String featureName, IMConsultSessionInfo session) {
        String str;
        boolean z;
        Object obj;
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        Intrinsics.checkNotNullParameter(session, "session");
        int i = C1858710yMM.LIZ;
        if (C1858710yMM.LIZ((int) session.getConsultRole())) {
            str = "audience";
        } else {
            str = "manager";
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("enter_from", "live_im");
        String enterMethodForMob = session.getEnterMethodForMob();
        if (enterMethodForMob == null) {
            enterMethodForMob = "";
        }
        linkedHashMap.put("enter_method", enterMethodForMob);
        linkedHashMap.put("user_role", str);
        linkedHashMap.put("function_name", featureName);
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(session.getConversationId());
        if (conversationLJII != null && conversationLJII.isStickTop()) {
            z = true;
        } else {
            z = false;
        }
        String str2 = ProfileManager.VERSION;
        if (!z) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        linkedHashMap.put("is_on_top", obj);
        if (conversationLJII == null || !conversationLJII.isMute()) {
            str2 = "0";
        }
        linkedHashMap.put("is_not_disturb", str2);
        C1866710yZG.LJFF("livesdk_im_function_click", linkedHashMap);
    }

    @JvmStatic
    public static void LIZIZ(String featureName, IMConsultSessionInfo session) {
        String str;
        boolean z;
        Object obj;
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        Intrinsics.checkNotNullParameter(session, "session");
        int i = C1858710yMM.LIZ;
        if (C1858710yMM.LIZ((int) session.getConsultRole())) {
            str = "audience";
        } else {
            str = "manager";
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("enter_from", "live_im");
        String enterMethodForMob = session.getEnterMethodForMob();
        if (enterMethodForMob == null) {
            enterMethodForMob = "";
        }
        linkedHashMap.put("enter_method", enterMethodForMob);
        linkedHashMap.put("user_role", str);
        linkedHashMap.put("function_name", featureName);
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(session.getConversationId());
        if (conversationLJII != null && conversationLJII.isStickTop()) {
            z = true;
        } else {
            z = false;
        }
        String str2 = ProfileManager.VERSION;
        if (!z) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        linkedHashMap.put("is_on_top", obj);
        if (conversationLJII == null || !conversationLJII.isMute()) {
            str2 = "0";
        }
        linkedHashMap.put("is_not_disturb", str2);
        C1866710yZG.LJFF("livesdk_im_function_show", linkedHashMap);
    }
}
