package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.friendactive.FriendActiveContent;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Cnv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2245481Cnv {
    public static FriendActiveContent LIZ(InnerPushMessage message) {
        String strValueOf;
        Long lValueOf;
        Intrinsics.checkNotNullParameter(message, "message");
        try {
            FriendActiveContent friendActiveContent = (FriendActiveContent) GsonUtil.LJ(FriendActiveContent.class, message.getExtraStr());
            if (friendActiveContent == null) {
                return null;
            }
            friendActiveContent.setTitle(message.getTitle());
            friendActiveContent.setContent(message.getText());
            friendActiveContent.setImageUrl(message.getImageUrl());
            friendActiveContent.setInnerPushMessage(message);
            try {
                String timestamp = friendActiveContent.getTimestamp();
                if (timestamp != null) {
                    lValueOf = Long.valueOf(Long.parseLong(timestamp));
                } else {
                    lValueOf = null;
                }
                strValueOf = String.valueOf(C0G0D.LJII(lValueOf) * 1000);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.no.leg.fri1.fri8", "obtcon2", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                strValueOf = String.valueOf(System.currentTimeMillis());
            }
            friendActiveContent.setTimestamp(strValueOf);
            return friendActiveContent;
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.sd.no.leg.fri1.fri8", "obtcon2", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.logException(e2);
            return null;
        }
    }
}
