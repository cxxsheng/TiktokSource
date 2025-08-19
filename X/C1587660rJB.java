package X;

import android.text.Spannable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.message.IBaseLiveMessage;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.monitor.SafetyGuard;
import com.bytedance.android.livesdk.interactivity.textmessage.render.TextMessageSpanAction;
import com.bytedance.android.livesdkapi.depend.live.MessageSceneType;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0rJB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1587660rJB {
    public static int LIZ(int i) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(C1621630sBy.LJI().getResources(), i);
    }

    public static Spannable LIZIZ(int i, String str) {
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new ForegroundColorSpan(i), 0, spannableString.length(), 18);
        return spannableString;
    }

    public static Spannable LJFF(IBaseUser iBaseUser, int i) {
        if (iBaseUser != null && !TextUtils.isEmpty(C1587960rJf.LIZIZ(iBaseUser))) {
            StringBuilder sb = StringBuilderCache.get();
            String strLIZIZ = null;
            if (TextUtils.isEmpty(null)) {
                strLIZIZ = C1587960rJf.LIZIZ(iBaseUser);
            }
            sb.append(strLIZIZ);
            sb.append("：");
            String strRelease = StringBuilderCache.release(sb);
            if (TextUtils.isEmpty(strRelease)) {
                return C1596160rWt.LIZ;
            }
            ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(i);
            SpannableString spannableString = new SpannableString(strRelease);
            spannableString.setSpan(foregroundColorSpan, 0, strRelease.length(), 33);
            return spannableString;
        }
        return C1596160rWt.LIZ;
    }

    public static AbstractC1587520rIx LJI(IBaseLiveMessage iBaseLiveMessage, MessageSceneType messageSceneType, IRoom iRoom) {
        try {
            return LJII(iBaseLiveMessage, messageSceneType, iRoom);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.tex6.mo.tex48", "gteme", "java/lang/Exception", ProfileManager.VERSION);
            SafetyGuard.ensureNotReachHere("TextMessageHelper error", e);
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x01ba, code lost:
    
        r4.getLabelV2().add(0, r3);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.AbstractC1587520rIx LJII(final com.bytedance.android.live.base.model.message.IBaseLiveMessage r11, final com.bytedance.android.livesdkapi.depend.live.MessageSceneType r12, com.bytedance.android.livesdkapi.depend.model.live.IRoom r13) {
        /*
            Method dump skipped, instructions count: 666
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1587660rJB.LJII(com.bytedance.android.live.base.model.message.IBaseLiveMessage, com.bytedance.android.livesdkapi.depend.live.MessageSceneType, com.bytedance.android.livesdkapi.depend.model.live.IRoom):X.0rIx");
    }

    public static Spannable LIZJ(IBaseUser iBaseUser, String str, String str2, int i, int i2, String str3) {
        return LIZLLL(iBaseUser, str, str2, i, i2, str3, null);
    }

    public static Spannable LJ(IBaseUser iBaseUser, String str, String str2, int i, int i2, String str3) {
        if (iBaseUser != null && !TextUtils.isEmpty(C1587960rJf.LIZIZ(iBaseUser)) && !TextUtils.isEmpty(str2)) {
            if (TextUtils.isEmpty(str3)) {
                str3 = C1587960rJf.LIZIZ(iBaseUser);
            }
            if (TextUtils.isEmpty(str3)) {
                return C1596160rWt.LIZ;
            }
            ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(i);
            ForegroundColorSpan foregroundColorSpan2 = new ForegroundColorSpan(i2);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str3);
            sb.append(str);
            sb.append(str2);
            SpannableString spannableString = new SpannableString(StringBuilderCache.release(sb));
            spannableString.setSpan(foregroundColorSpan, 0, str3.length(), 33);
            spannableString.setSpan(foregroundColorSpan2, str3.length(), spannableString.length(), 18);
            return spannableString;
        }
        return C1596160rWt.LIZ;
    }

    public static Spannable LIZLLL(IBaseUser iBaseUser, String str, String str2, int i, int i2, String str3, TextMessageSpanAction textMessageSpanAction) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str2);
        if (iBaseUser != null && !TextUtils.isEmpty(spannableStringBuilder)) {
            if (TextUtils.isEmpty(str3)) {
                str3 = C1587960rJf.LIZIZ(iBaseUser);
            }
            if (TextUtils.isEmpty(str3)) {
                return C1596160rWt.LIZ;
            }
            ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(i);
            ForegroundColorSpan foregroundColorSpan2 = new ForegroundColorSpan(i2);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str3);
            sb.append(str);
            sb.append((Object) spannableStringBuilder);
            SpannableString spannableString = new SpannableString(StringBuilderCache.release(sb));
            spannableString.setSpan(foregroundColorSpan, 0, str3.length() + 1, 33);
            spannableString.setSpan(foregroundColorSpan2, str3.length() + 1, spannableString.length(), 18);
            if (textMessageSpanAction == null) {
                return spannableString;
            }
            spannableString.setSpan(new C1218330hhU(textMessageSpanAction), str3.length() + 1, spannableString.length(), 18);
            return spannableString;
        }
        return C1596160rWt.LIZ;
    }
}
