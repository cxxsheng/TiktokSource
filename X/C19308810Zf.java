package X;

import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.profile.util.ProfileSchemaKey;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.10Zf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19308810Zf {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(JSONObject logExtra, C19290610Sf c19290610Sf, C19348710g6 c19348710g6) {
        String str;
        Intrinsics.checkNotNullParameter(logExtra, "logExtra");
        IIMService iIMService = IMProxy.get();
        if (iIMService != null && iIMService.getExperimentService().LJJIJIL()) {
            String str2 = null;
            if (c19348710g6 != null) {
                str = c19348710g6.LJJLIIIJLJLI;
            } else {
                str = null;
            }
            logExtra.put("previous_chat_type", str);
            if (c19290610Sf != null) {
                logExtra.put("previous_conversation_id", c19290610Sf.LIZLLL(ProfileSchemaKey.CONVERSATION_ID));
            }
            if (c19348710g6 != null) {
                str2 = c19348710g6.LJJLIIIJL;
            }
            logExtra.put("previous_group_category", str2);
        }
    }
}
