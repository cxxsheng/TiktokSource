package X;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.text.util.Linkify;
import android.util.Pair;
import android.util.Patterns;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.abtest.IMOpenLinkMonitor;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImUrlTextAddBtmExp;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImWebLinkOnlineBuriedAddSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.SendEmailShowOptimizeSetting;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.utils.Constants;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: X.16bU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20848916bU {
    public static final Pattern LIZ;
    public static final Pattern LIZIZ;
    public static final String[] LIZJ;
    public static final String[] LIZLLL;
    public static String LJ;

    static {
        C959730ayO c959730ayO;
        SettingsManager settingsManager = SettingsManager.getInstance();
        C1982607iv c1982607iv = C2004107mO.LIZ;
        C1982607iv c1982607iv2 = (C1982607iv) settingsManager.getValueSafely("im_text_message_pattern", C1982607iv.class, c1982607iv);
        if (c1982607iv2 != null) {
            c1982607iv = c1982607iv2;
        }
        LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(c1982607iv.LIZ());
        try {
            c959730ayO = (C959730ayO) SettingsManager.getInstance().getValue("im_phone_number_pattern", C959730ayO.class);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.ab.imc26", "gva", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        if (c959730ayO == null) {
            c959730ayO = C962680b39.LIZ;
        }
        LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(c959730ayO.LIZ());
        LIZJ = new String[]{"http://", "https://", "rtsp://"};
        LIZLLL = new String[]{"mailto:"};
        LJ = null;
    }

    public static boolean LIZ(String str) {
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(str);
        if (conversationLJII != null) {
            return conversationLJII.isGroupChat();
        }
        return false;
    }

    public static boolean LIZIZ(String str) {
        Pattern pattern;
        if (!SendEmailShowOptimizeSetting.LIZ() || (pattern = (Pattern) SendEmailShowOptimizeSetting.LIZJ.getValue()) == null) {
            pattern = Patterns.EMAIL_ADDRESS;
        }
        try {
            return pattern.matcher(str).find();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.lin1", "haemalin", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    public static boolean LIZJ(String str) {
        try {
            Matcher matcher = LIZIZ.matcher(str);
            Linkify.MatchFilter matchFilter = Linkify.sPhoneNumberMatchFilter;
            while (matcher.find()) {
                if (matchFilter.acceptMatch(str, matcher.start(), matcher.end())) {
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.lin1", "hapholin", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    public static boolean LIZLLL(String str) {
        try {
            Matcher matcher = LIZ.matcher(str);
            Linkify.MatchFilter matchFilter = Linkify.sUrlMatchFilter;
            while (matcher.find()) {
                String strGroup = matcher.group();
                if (!SendEmailShowOptimizeSetting.LIZ() || !LJ(strGroup)) {
                    if (matchFilter.acceptMatch(str, matcher.start(), matcher.end())) {
                        return true;
                    }
                }
            }
            return false;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.lin1", "haurlin", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    public static boolean LJ(String str) {
        Pattern pattern;
        if (str == null || !SendEmailShowOptimizeSetting.LIZ() || (pattern = (Pattern) SendEmailShowOptimizeSetting.LIZJ.getValue()) == null) {
            return false;
        }
        try {
            Matcher matcher = pattern.matcher(str);
            while (matcher.find()) {
                int iStart = matcher.start();
                int iEnd = matcher.end();
                if (iStart == 0 && iEnd == str.length()) {
                    return true;
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.lin1", "ispuremalin", "java/lang/Exception", ProfileManager.VERSION);
        }
        return false;
    }

    public static List<String> LJIIIIZZ(String str) {
        ArrayList arrayList = new ArrayList();
        if (TextUtils.isEmpty(str)) {
            return arrayList;
        }
        if (LIZJ(str)) {
            arrayList.add("phone");
        }
        if (LIZLLL(str)) {
            arrayList.add("url");
        }
        if (LIZIZ(str)) {
            arrayList.add("email");
        }
        return arrayList;
    }

    public static Pair<Boolean, Integer> LJFF(String str) {
        boolean z;
        int i = 0;
        if (str != null && !str.isEmpty()) {
            if (C1744300vNp.LJ && str.length() >= Constants.LIZJ) {
                return new Pair<>(Boolean.FALSE, 0);
            }
            if (str.isEmpty()) {
                return new Pair<>(Boolean.FALSE, 0);
            }
            try {
                Matcher matcher = LIZ.matcher(str);
                Linkify.MatchFilter matchFilter = Linkify.sUrlMatchFilter;
                z = false;
                while (matcher.find()) {
                    try {
                        int iStart = matcher.start();
                        int iEnd = matcher.end();
                        if (matchFilter.acceptMatch(str, iStart, iEnd)) {
                            if (iEnd - iStart == str.length() && i == 0) {
                                z = true;
                            }
                            i++;
                        }
                    } catch (Exception e) {
                        e = e;
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.lin1", "ispurwelin", "java/lang/Exception", ProfileManager.VERSION);
                        return new Pair<>(Boolean.valueOf(z), Integer.valueOf(i));
                    }
                }
            } catch (Exception e2) {
                e = e2;
                z = false;
            }
            return new Pair<>(Boolean.valueOf(z), Integer.valueOf(i));
        }
        return new Pair<>(Boolean.FALSE, 0);
    }

    public static String LJII(String str, String[] strArr) {
        for (int i = 0; i < strArr.length; i++) {
            String str2 = strArr[i];
            if (str.regionMatches(true, 0, str2, 0, str2.length())) {
                String str3 = strArr[i];
                if (str.regionMatches(false, 0, str3, 0, str3.length())) {
                    return str;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strArr[i]);
                sb.append(str.substring(strArr[i].length()));
                return StringBuilderCache.release(sb);
            }
        }
        if (strArr.length <= 0) {
            return str;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strArr[0]);
        sb2.append(str);
        return StringBuilderCache.release(sb2);
    }

    public static void LJI(boolean z, String str, Message message, Map<String, String> map) {
        String str2;
        if (message == null) {
            return;
        }
        if (z) {
            str2 = "group";
        } else {
            str2 = "private";
        }
        String strLJIL = ConversationExtKt.LJIL(C1723450uqC.LIZ().LJII(message.getConversationId()));
        String conversationId = message.getConversationId();
        if (GeckoXAdapter.INVALID_BUCKET_ID.equals(strLJIL) || strLJIL == null) {
            strLJIL = "";
        }
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("chat_type", str2);
        c1849320y7D.LJJIFFI("conversation_id", conversationId);
        c1849320y7D.LJJIFFI("to_user_id", strLJIL);
        c1849320y7D.LJJIFFI("link_type", str);
        if (map != null && !map.isEmpty()) {
            c1849320y7D.LJIIZILJ(map);
        }
        C1866710yZG.LJFF("chat_link_click", c1849320y7D.builder());
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x007c A[Catch: Exception -> 0x00ba, TryCatch #1 {Exception -> 0x00ba, blocks: (B:22:0x0070, B:23:0x0076, B:25:0x007c, B:30:0x0096), top: B:57:0x0070 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00cc A[Catch: Exception -> 0x0103, TryCatch #6 {Exception -> 0x0103, blocks: (B:39:0x00c2, B:40:0x00c6, B:42:0x00cc, B:46:0x00e0), top: B:67:0x00c2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.text.SpannableString LJIIJ(android.widget.TextView r21, java.lang.String r22, java.lang.String r23, int r24, boolean r25) {
        /*
            Method dump skipped, instructions count: 266
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20848916bU.LJIIJ(android.widget.TextView, java.lang.String, java.lang.String, int, boolean):android.text.SpannableString");
    }

    /* JADX WARN: Removed duplicated region for block: B:132:0x00ad A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0173 A[Catch: Exception -> 0x01ca, TryCatch #4 {Exception -> 0x01ca, blocks: (B:95:0x0169, B:96:0x016d, B:98:0x0173, B:101:0x018f, B:104:0x0198, B:103:0x0196), top: B:130:0x0169 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.text.SpannableString LJIIIZ(android.content.Context r33, java.lang.String r34, java.lang.String r35, boolean r36, long r37, com.bytedance.im.core.model.Message r39, boolean r40, java.util.Map<java.lang.String, java.lang.String> r41) {
        /*
            Method dump skipped, instructions count: 467
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20848916bU.LJIIIZ(android.content.Context, java.lang.String, java.lang.String, boolean, long, com.bytedance.im.core.model.Message, boolean, java.util.Map):android.text.SpannableString");
    }

    public static void LJIIJJI(Context context, String str, boolean z, String str2, Message message, View view, Map<String, String> map, String str3) {
        String strCreateJumpSourceBtmToken;
        String str4;
        String str5;
        String str6;
        String str7;
        String string = str3;
        if (context != null && str != null && !str.isEmpty()) {
            if (TextUtils.isEmpty(string)) {
                string = LJII(str, LIZJ);
            }
            if (ImUrlTextAddBtmExp.LIZ()) {
                if ("only_link".equals(str2)) {
                    strCreateJumpSourceBtmToken = BtmSDK.INSTANCE.createJumpSourceBtmToken("a1128.b17614.c770171.d88956", PageFinder.via(view), null);
                } else {
                    strCreateJumpSourceBtmToken = BtmSDK.INSTANCE.createJumpSourceBtmToken("a1128.b17614.c232552.d94940", PageFinder.via(view), null);
                }
            } else {
                strCreateJumpSourceBtmToken = "";
            }
            if (string == null) {
                string = null;
            } else {
                try {
                    if (ImUrlTextAddBtmExp.LIZ()) {
                        Uri uri = Uri.parse(string);
                        Uri.Builder builderBuildUpon = uri.buildUpon();
                        if (!TextUtils.isEmpty(strCreateJumpSourceBtmToken)) {
                            builderBuildUpon.appendQueryParameter("source_btm_token", strCreateJumpSourceBtmToken);
                        }
                        if (string.startsWith("https://dypay.douyin.com/coupon/aweme_v2/voucher/buy")) {
                            builderBuildUpon.clearQuery();
                            for (String str8 : uri.getQueryParameterNames()) {
                                if (TextUtils.equals("enter_from", str8)) {
                                    if (z) {
                                        str6 = "im_group";
                                    } else {
                                        str6 = "im_private";
                                    }
                                    builderBuildUpon.appendQueryParameter("enter_from", str6);
                                } else if (TextUtils.equals("groupon_channel", str8)) {
                                    if (z) {
                                        str7 = "im_group";
                                    } else {
                                        str7 = "im_private";
                                    }
                                    builderBuildUpon.appendQueryParameter("groupon_channel", str7);
                                } else {
                                    builderBuildUpon.appendQueryParameter(str8, uri.getQueryParameter(str8));
                                }
                            }
                        }
                        string = builderBuildUpon.build().toString();
                    } else {
                        Uri uri2 = Uri.parse(string);
                        Uri.Builder builderClearQuery = Uri.parse(string).buildUpon().clearQuery();
                        for (String str9 : uri2.getQueryParameterNames()) {
                            if (TextUtils.equals("enter_from", str9)) {
                                if (z) {
                                    str4 = "im_group";
                                } else {
                                    str4 = "im_private";
                                }
                                builderClearQuery.appendQueryParameter("enter_from", str4);
                            } else if (TextUtils.equals("groupon_channel", str9)) {
                                if (z) {
                                    str5 = "im_group";
                                } else {
                                    str5 = "im_private";
                                }
                                builderClearQuery.appendQueryParameter("groupon_channel", str5);
                            } else {
                                builderClearQuery.appendQueryParameter(str9, uri2.getQueryParameter(str9));
                            }
                        }
                        string = builderClearQuery.build().toString();
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.lin1", "repurpar", "java/lang/Exception", ProfileManager.VERSION);
                    C559630LqQ.LJ(e);
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("??ylq webLinkClickAction jumpUrl = ");
            sb.append(string);
            IMLog.LIZ(StringBuilderCache.release(sb));
            if (IMOpenLinkMonitor.LIZ() && message != null) {
                LJ = message.getLocalExtValue("url_type");
            } else {
                LJ = null;
            }
            C20716815vH.LJ(context, string, view);
            if (((Number) ImWebLinkOnlineBuriedAddSetting.LIZ.getValue()).intValue() == 1) {
                LJI(z, str2, message, map);
                return;
            }
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("??ylq webLinkClickAction context = ");
        sb2.append(context);
        sb2.append(" text = ");
        sb2.append(str);
        sb2.append("isGroupChat = ");
        sb2.append(z);
        IMLog.LIZ(StringBuilderCache.release(sb2));
    }
}
