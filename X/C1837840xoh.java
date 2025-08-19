package X;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.sdk.chat.utils.RtcChatCallHelper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xoh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1837840xoh {
    public static boolean LIZ(String schema, String str, String str2) {
        Integer numValueOf;
        String queryParameter;
        Intrinsics.checkNotNullParameter(schema, "schema");
        try {
            queryParameter = Uri.parse(schema).getQueryParameter("voip_type");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.sky3.sc.voi13", "chscena", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (queryParameter != null) {
            numValueOf = Integer.valueOf(Integer.parseInt(queryParameter));
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            if (numValueOf.intValue() == 1) {
                return RtcChatCallHelper.LIZJ(str, str2, "VoipSchema");
            }
            if (numValueOf.intValue() == 2) {
                return RtcChatCallHelper.LIZ(str, str2, "VoipSchema");
            }
        }
        if (RtcChatCallHelper.LIZJ(str, str2, "VoipSchema") || RtcChatCallHelper.LIZ(str, str2, "VoipSchema")) {
            return true;
        }
        return false;
    }
}
