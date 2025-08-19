package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMessage;
import com.ss.android.ugc.aweme.socialnotice.innerpush.SocialInnerPushMessage;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CoL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2245741CoL {
    public static SocialInnerPushMessage LIZ(InnerPushMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
        String extraStr = message.getExtraStr();
        if (extraStr != null) {
            try {
                SocialInnerPushMessage socialInnerPushMessage = (SocialInnerPushMessage) GsonUtil.fromJson(extraStr, SocialInnerPushMessage.class);
                socialInnerPushMessage.setMessage(message);
                return socialInnerPushMessage;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.soc.inn.soc29", "con1", "java/lang/Throwable", ProfileManager.VERSION);
                SocialInnerPushMessage.Companion.getClass();
                SocialInnerPushMessage socialInnerPushMessage2 = new SocialInnerPushMessage();
                socialInnerPushMessage2.setMessage(message);
                return socialInnerPushMessage2;
            }
        }
        SocialInnerPushMessage socialInnerPushMessage3 = new SocialInnerPushMessage();
        socialInnerPushMessage3.setMessage(message);
        return socialInnerPushMessage3;
    }

    public static List LIZIZ(List messages) {
        Intrinsics.checkNotNullParameter(messages, "messages");
        ArrayList arrayList = new ArrayList();
        Iterator it = messages.iterator();
        while (it.hasNext()) {
            arrayList.add(LIZ((InnerPushMessage) it.next()));
        }
        return arrayList;
    }
}
