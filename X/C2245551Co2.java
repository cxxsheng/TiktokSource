package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.friendactive.ScenarioSayHelloContent;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.innerpush.api.handler.IMCBaseInnerPushHandler;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMessage;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.ALambdaS73S1300000_48;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Co2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2245551Co2 extends IMCBaseInnerPushHandler {
    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.InnerPushHandler
    public final String businessType() {
        return "holiday_greeting";
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.InnerPushHandler
    public final void showAssembleInnerPush(List<InnerPushMessage> messages) {
        Intrinsics.checkNotNullParameter(messages, "messages");
        Iterator<T> it = messages.iterator();
        while (it.hasNext()) {
            showInnerPush((InnerPushMessage) it.next());
        }
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.handler.InnerPushHandler
    public final void showInnerPush(InnerPushMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showInnerPush ");
        sb.append(message);
        sb.append(" message.extraStr ");
        sb.append(message.getExtraStr());
        IMLog.LIZ(StringBuilderCache.release(sb));
        try {
            ScenarioSayHelloContent.Companion.getClass();
            ScenarioSayHelloContent scenarioSayHelloContentLIZ = C2245431Cnq.LIZ(message);
            if (scenarioSayHelloContentLIZ != null) {
                LIZIZ(scenarioSayHelloContentLIZ, message, message.getBusinessType());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.no.leg.hol3.hol4", "sinnpus", "java/lang/Exception", ProfileManager.VERSION);
            C559630LqQ.LJI(e, false, false, 14);
        }
    }

    public final void LIZIZ(ScenarioSayHelloContent scenarioSayHelloContent, InnerPushMessage innerPushMessage, String str) {
        C0FF8 c0ff8 = new C0FF8();
        c0ff8.LIZ.LIZ = "";
        c0ff8.LIZ.LIZIZ = scenarioSayHelloContent.getFromSecUid();
        c0ff8.LIZ.LJ = "HolidayWishPushHandler";
        c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB_NET);
        IMUserRepository.LJIILJJIL(c0ff8.LIZ, new ALambdaS73S1300000_48(this, str, scenarioSayHelloContent, innerPushMessage, 6));
    }
}
