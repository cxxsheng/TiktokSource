package X;

import android.view.View;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0utW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1725510utW {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String event, String btm, View view, SessionInfo sessionInfo, Message message) {
        String string;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(btm, "btm");
        try {
            BtmSDK btmSDK = BtmSDK.INSTANCE;
            BtmItemBuilder btmItemBuilder = new BtmItemBuilder(btm, Boolean.FALSE);
            btmItemBuilder.withView(view);
            String strCreateBtmId = btmSDK.createBtmId(btmItemBuilder.build());
            HashMap map = new HashMap();
            String strLIZ = null;
            if (message != null) {
                string = Long.valueOf(message.getSender()).toString();
            } else {
                string = null;
            }
            map.put("from_user", string);
            map.put("btm_id", strCreateBtmId);
            if (message != null && message.isSelf()) {
                if (sessionInfo != null) {
                    strLIZ = sessionInfo.getSingleChatFromUserId();
                }
            } else {
                strLIZ = C0FQE.LIZ();
                strLIZ.toString();
            }
            map.put("to_user", strLIZ);
            C1866710yZG.LJFF(event, map);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.fullscreenemoji.int5.log3.ime8", "lgicar", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
