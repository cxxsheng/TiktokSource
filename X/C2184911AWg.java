package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.incentive_social.sendgold.ui.SendGoldFragment;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;

/* renamed from: X.1AWg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2184911AWg {
    @JvmStatic
    public static SendGoldFragment LIZ(Aweme aweme, C2184901AWf c2184901AWf, String str, String str2, String str3, Function0 function0, InterfaceC2184951AWk interfaceC2184951AWk) {
        SendGoldFragment sendGoldFragment = new SendGoldFragment();
        sendGoldFragment.mAweme = aweme;
        sendGoldFragment.mGiftPanelData = c2184901AWf;
        sendGoldFragment.mEventType = str;
        sendGoldFragment.mReceiveUid = str2;
        sendGoldFragment.mSendType = str3;
        sendGoldFragment.mSendGoldCallback = function0;
        sendGoldFragment.mGiftPanelCallback = interfaceC2184951AWk;
        return sendGoldFragment;
    }
}
