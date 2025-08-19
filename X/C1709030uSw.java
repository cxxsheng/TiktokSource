package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uSw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1709030uSw {
    public static final int LIZ;
    public static final int LIZIZ;

    @JvmStatic
    public static final boolean LIZJ() {
        if ((LIZIZ & 16) == 16) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LIZLLL() {
        if ((LIZ & 8) == 8) {
            return true;
        }
        return false;
    }

    static {
        int i;
        int i2;
        C1866260yYX iMSetting = C1754270vdu.LIZ().getProxy().getIMSetting();
        if (iMSetting != null) {
            i = iMSetting.LJFF;
        } else {
            i = 5;
        }
        LIZ = i;
        if (iMSetting != null) {
            i2 = iMSetting.LJI;
        } else {
            i2 = 3;
        }
        LIZIZ = i2;
    }

    @JvmStatic
    public static final boolean LIZIZ(String str) {
        if (str != null) {
            return LIZ(C1723450uqC.LIZ().LJII(str));
        }
        return false;
    }

    @JvmStatic
    public static final boolean LIZ(Conversation conversation) {
        Map<String, String> ext;
        if (conversation != null) {
            ConversationCoreInfo coreInfo = conversation.getCoreInfo();
            if (coreInfo != null && (ext = coreInfo.getExt()) != null && Intrinsics.areEqual(ProfileManager.VERSION, ext.get("a:s_author_im_supporter"))) {
                return true;
            }
            Map<String, String> localExt = conversation.getLocalExt();
            if (localExt != null && Intrinsics.areEqual(ProfileManager.VERSION, localExt.get("a:s_author_im_supporter"))) {
                return true;
            }
            return false;
        }
        return false;
    }
}
