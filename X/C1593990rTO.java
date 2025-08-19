package X;

import O.O;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.message.IDanmakuRichTextMessage;
import com.bytedance.android.live.base.model.message.ILandscapeAreaCommon;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.interactivity.service.monitor.EventName;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rTO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1593990rTO {
    public static final int LIZJ(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(O.C("#", str));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.ut.bar8", "gtcolint3", "java/lang/Exception", ProfileManager.VERSION);
            return -1;
        }
    }

    public static final boolean LIZLLL(InterfaceC1594020rTR interfaceC1594020rTR) {
        C1950107dg c1950107dg;
        if (interfaceC1594020rTR instanceof C1950107dg) {
            c1950107dg = (C1950107dg) interfaceC1594020rTR;
        } else {
            c1950107dg = null;
        }
        if (c1950107dg == null) {
            return false;
        }
        long chatSource = c1950107dg.a.getChatSource();
        if (chatSource != 9 && chatSource != 10) {
            return false;
        }
        return true;
    }

    public static final void LIZ(C1594010rTQ selfSendInfo, long j) {
        Intrinsics.checkNotNullParameter(selfSendInfo, "selfSendInfo");
        long j2 = selfSendInfo.d;
        if (j2 > 0) {
            long j3 = selfSendInfo.b;
            if (j3 > j2) {
                long j4 = selfSendInfo.e;
                if (j4 > j3 && j > j4 && !Intrinsics.areEqual(selfSendInfo.f, "--default--")) {
                    C1591820rPt.LIZLLL(EventName.ChatSendToShowDelay, MapsKt__MapsKt.mapOf(TuplesKt.to("send_to_show_cost_time", String.valueOf(j - selfSendInfo.d)), TuplesKt.to("api_success_to_show_cost_time", String.valueOf(j - selfSendInfo.e)), TuplesKt.to("api_network_cost_time", String.valueOf(selfSendInfo.e - selfSendInfo.b)), TuplesKt.to("show_area", "danmaku"), TuplesKt.to(PushMessageHelper.MESSAGE_TYPE, selfSendInfo.f)));
                }
            }
        }
    }

    public static final CharSequence LIZIZ(InterfaceC1594020rTR interfaceC1594020rTR, float f) {
        String nickName;
        String nickName2;
        Intrinsics.checkNotNullParameter(interfaceC1594020rTR, "<this>");
        CharSequence chatContent = interfaceC1594020rTR.getChatContent();
        if (interfaceC1594020rTR instanceof IDanmakuRichTextMessage) {
            chatContent = ((IDanmakuRichTextMessage) interfaceC1594020rTR).getRenderSpan();
        }
        SpannableString spannableStringLJI = C1585130rF6.LJI(chatContent, f);
        String str = "";
        if (interfaceC1594020rTR.LIZIZ()) {
            IBaseUser userInfo = interfaceC1594020rTR.getUserInfo();
            if (userInfo != null && (nickName2 = userInfo.getNickName()) != null) {
                str = nickName2;
            }
            if (str.length() >= 12) {
                str = str.subSequence(0, 6) + "..." + str.subSequence(str.length() - 5, str.length());
            }
            Intrinsics.checkNotNull(str);
            return new SpannableStringBuilder(str).append((CharSequence) ": ").append((CharSequence) spannableStringLJI);
        }
        ILandscapeAreaCommon landscapeAreaCommon = interfaceC1594020rTR.getLandscapeAreaCommon();
        if (landscapeAreaCommon != null && landscapeAreaCommon.isShowNickName()) {
            IBaseUser userInfo2 = interfaceC1594020rTR.getUserInfo();
            if (userInfo2 != null && (nickName = userInfo2.getNickName()) != null) {
                str = nickName;
            }
            return new SpannableStringBuilder(str).append((CharSequence) ": ").append((CharSequence) spannableStringLJI);
        }
        return spannableStringLJI;
    }
}
