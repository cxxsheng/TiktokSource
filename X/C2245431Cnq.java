package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.friendactive.ScenarioSayHelloContent;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Cnq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2245431Cnq {
    public static ScenarioSayHelloContent LIZ(InnerPushMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
        try {
            ScenarioSayHelloContent scenarioSayHelloContent = (ScenarioSayHelloContent) GsonUtil.LJ(ScenarioSayHelloContent.class, message.getExtraStr());
            if (scenarioSayHelloContent == null) {
                return null;
            }
            scenarioSayHelloContent.setTitle(message.getTitle());
            scenarioSayHelloContent.setContent(message.getText());
            scenarioSayHelloContent.setInnerPushMessage(message);
            return scenarioSayHelloContent;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.no.leg.fri1.sce10", "obtcon2", "java/lang/Exception", ProfileManager.VERSION);
            C559630LqQ.LJI(e, false, false, 14);
            return null;
        }
    }
}
