package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.business.chat.feature.fullscreenemoji.magicText.MagicTextConfigSetting;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.regex.Matcher;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0vAS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1736010vAS {
    public static String LIZ(String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        StringBuilder sb = new StringBuilder();
        try {
            Matcher matcher = C1736030vAU.LIZ.matcher(C1736030vAU.LIZIZ.matcher(content).replaceAll(""));
            while (matcher.find()) {
                sb.append(matcher.group(0));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.fullscreenemoji.magicText.mag3", "filemandpun1", "java/lang/Exception", ProfileManager.VERSION);
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        Locale ROOT = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
        String lowerCase = string.toLowerCase(ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return lowerCase;
    }

    public static String LIZIZ(String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        List list = (List) MagicTextConfigSetting.LIZIZ.getValue();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("filterNotContainWords--->filter list ->");
        sb.append(list);
        IMLog.LIZ(StringBuilderCache.release(sb));
        if (list != null && !list.isEmpty()) {
            Iterator it = list.iterator();
            String strReplace$default = content;
            while (it.hasNext()) {
                strReplace$default = StringsKt__StringsJVMKt.replace$default(strReplace$default, (String) it.next(), "", false, 4, (Object) null);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("filterNotContainWords---> input:「");
            sb2.append(content);
            sb2.append("」,    output:「");
            sb2.append(strReplace$default);
            sb2.append((char) 12301);
            IMLog.LIZ(StringBuilderCache.release(sb2));
            return strReplace$default;
        }
        return content;
    }

    public static void LIZJ(String msgText, boolean z) {
        Set<String> set;
        String str;
        Intrinsics.checkNotNullParameter(msgText, "msgText");
        String strLIZ = LIZ(msgText);
        if (strLIZ != null && (set = C1736020vAT.LIZ) != null && set.contains(strLIZ)) {
            InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
            if (z) {
                str = "group";
            } else {
                str = "private";
            }
            C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
            c1849320y7D.LJJIFFI("chat_type", str);
            c1849320y7D.LJJIFFI("effect_keyword", strLIZ);
            C1866710yZG.LJFF("im_effect_text_send", c1849320y7D.builder());
        }
    }
}
