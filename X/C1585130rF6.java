package X;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ImageSpan;
import com.GlobalProxyLancet;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IMiddleWareHostEmoji;
import com.bytedance.android.livehostapi.business.model.emoji.BaseEmoji;
import com.bytedance.android.livesdk.interactivity.service.emoji.model.EmojiUriModel;
import com.bytedance.android.livesdk.interactivity.service.emoji.model.EmojiUriNode;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rF6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1585130rF6 {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final List<C1585140rF7> LJ(CharSequence charSequence) {
        List<C1585140rF7> listLIZIZ = C1585110rF4.LIZ().LIZIZ.LIZIZ(charSequence);
        Intrinsics.checkNotNullExpressionValue(listLIZIZ, "getEmojiIndexList(...)");
        return listLIZIZ;
    }

    @JvmStatic
    public static final String LIZ(String content) {
        int i;
        int i2;
        Intrinsics.checkNotNullParameter(content, "content");
        Iterator it = ((ArrayList) LJ(content)).iterator();
        while (true) {
            i = 14;
            if (!it.hasNext()) {
                break;
            }
            C1585140rF7 c1585140rF7 = (C1585140rF7) it.next();
            if (c1585140rF7.LIZJ > 14 && 14 >= (i2 = c1585140rF7.LIZIZ)) {
                i = i2;
                break;
            }
        }
        String strSubstring = content.substring(0, Math.min(i, content.length()));
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    @JvmStatic
    public static final boolean LIZIZ(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                ArrayList arrayList = new ArrayList();
                Pattern patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("(?:[\\uD83C\\uDF00-\\uD83D\\uDDFF]|[\\uD83E\\uDD00-\\uD83E\\uDDFF]|[\\uD83D\\uDE00-\\uD83D\\uDE4F]|[\\uD83D\\uDE80-\\uD83D\\uDEFF]|[\\u2600-\\u26FF]\\uFE0F?|[\\u2700-\\u27BF]\\uFE0F?|\\u24C2\\uFE0F?|[\\uD83C\\uDDE6-\\uD83C\\uDDFF]{1,2}|[\\uD83C\\uDD70\\uD83C\\uDD71\\uD83C\\uDD7E\\uD83C\\uDD7F\\uD83C\\uDD8E\\uD83C\\uDD91-\\uD83C\\uDD9A]\\uFE0F?|[\\u0023\\u002A\\u0030-\\u0039]\\uFE0F?\\u20E3|[\\u2194-\\u2199\\u21A9-\\u21AA]\\uFE0F?|[\\u2B05-\\u2B07\\u2B1B\\u2B1C\\u2B50\\u2B55]\\uFE0F?|[\\u2934\\u2935]\\uFE0F?|[\\u3030\\u303D]\\uFE0F?|[\\u3297\\u3299]\\uFE0F?|[\\uD83C\\uDE01\\uD83C\\uDE02\\uD83C\\uDE1A\\uD83C\\uDE2F\\uD83C\\uDE32-\\uD83C\\uDE3A\\uD83C\\uDE50\\uD83C\\uDE51]\\uFE0F?|[\\u203C\\u2049]\\uFE0F?|[\\u25AA\\u25AB\\u25B6\\u25C0\\u25FB-\\u25FE]\\uFE0F?|[\\u00A9\\u00AE]\\uFE0F?|[\\u2122\\u2139]\\uFE0F?|\\uD83C\\uDC04\\uFE0F?|\\uD83C\\uDCCF\\uFE0F?|[\\u231A\\u231B\\u2328\\u23CF\\u23E9-\\u23F3\\u23F8-\\u23FA]\\uFE0F?)");
                Intrinsics.checkNotNullExpressionValue(patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile, "compile(...)");
                Matcher matcher = patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile.matcher(str);
                Intrinsics.checkNotNullExpressionValue(matcher, "matcher(...)");
                while (matcher.find()) {
                    arrayList.add(matcher.group());
                    if (arrayList.size() > 3) {
                        return false;
                    }
                }
                int size = arrayList.size();
                int length = 0;
                for (int i = 0; i < size; i++) {
                    length += ((String) arrayList.get(i)).length();
                }
                Intrinsics.checkNotNull(str);
                if (length == str.length()) {
                    if (arrayList.size() <= 3) {
                        return true;
                    }
                } else {
                    Pattern patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("(\\[)([^\\[\\]]+)(])");
                    Intrinsics.checkNotNullExpressionValue(patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile2, "compile(...)");
                    Matcher matcher2 = patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile2.matcher(str);
                    Intrinsics.checkNotNullExpressionValue(matcher2, "matcher(...)");
                    while (matcher2.find()) {
                        String strGroup = matcher2.group();
                        Intrinsics.checkNotNullExpressionValue(strGroup, "group(...)");
                        if (((IMiddleWareHostEmoji) ServiceManager.LJIIJ(IMiddleWareHostEmoji.class)).getRealDrawable(strGroup) != null) {
                            arrayList.add(strGroup);
                            if (arrayList.size() > 3) {
                                return false;
                            }
                        }
                    }
                    int size2 = arrayList.size();
                    int length2 = 0;
                    for (int i2 = 0; i2 < size2; i2++) {
                        length2 += ((String) arrayList.get(i2)).length();
                    }
                    if (length2 == str.length() && arrayList.size() <= 3) {
                        return true;
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.se.em.ut.CharacterUtil", "isEmojiOnly", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return false;
    }

    @JvmStatic
    public static final void LIZLLL(Spannable spannable) {
        String localFilePath;
        EmojiUriModel emojiUriModel;
        C1585120rF5 c1585120rF5 = C1585110rF4.LIZ().LIZIZ;
        c1585120rF5.getClass();
        ArrayList arrayList = new ArrayList();
        try {
            Matcher matcher = C1585120rF5.LIZIZ.matcher(spannable);
            while (matcher.find()) {
                String strGroup = matcher.group();
                int iStart = matcher.start();
                int iEnd = matcher.end();
                List<BaseEmoji> list = c1585120rF5.LIZ;
                if (list == null || list.isEmpty()) {
                    c1585120rF5.LIZ = ((IMiddleWareHostEmoji) ServiceManager.getService(IMiddleWareHostEmoji.class)).loadAllBaseEmoji();
                }
                List<BaseEmoji> list2 = c1585120rF5.LIZ;
                if (list2 != null && !list2.isEmpty()) {
                    for (BaseEmoji baseEmoji : list2) {
                        if (TextUtils.equals(baseEmoji.getDescription(), strGroup)) {
                            int iconId = baseEmoji.getIconId();
                            String localFilePath2 = baseEmoji.getLocalFilePath();
                            if (iconId > 0) {
                                emojiUriModel = new EmojiUriModel(iconId, localFilePath2, strGroup);
                            } else if (localFilePath2 != null) {
                                if (localFilePath2.startsWith("file://") && !localFilePath2.startsWith("file:///")) {
                                    localFilePath2 = localFilePath2.replace("file://", "file:///");
                                }
                                emojiUriModel = new EmojiUriModel(iconId, localFilePath2, strGroup);
                            }
                            arrayList.add(new EmojiUriNode(emojiUriModel, iStart, iEnd));
                            break;
                        }
                    }
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.se.em.eng.hos10", "gemurili", "java/lang/Exception", ProfileManager.VERSION);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            EmojiUriNode emojiUriNode = (EmojiUriNode) it.next();
            EmojiUriModel emojiUri = emojiUriNode.getEmojiUri();
            if (emojiUri != null) {
                int startIndex = emojiUriNode.getStartIndex();
                int endIndex = emojiUriNode.getEndIndex();
                if (spannable != null && spannable.length() != 0 && startIndex >= 0 && startIndex <= spannable.length() && startIndex <= endIndex && endIndex <= spannable.length()) {
                    if (emojiUri.getLocalFilePath() != null && emojiUri.getLocalFilePath().startsWith("file://")) {
                        localFilePath = emojiUri.getLocalFilePath();
                    } else if (emojiUri.getIconId() > 0) {
                        localFilePath = String.format(Locale.CHINESE, "%s%d", "res://", Integer.valueOf(emojiUri.getIconId()));
                    }
                    if (localFilePath != null) {
                        spannable.setSpan(new ImageSpan(new ColorDrawable(), localFilePath), startIndex, endIndex, 33);
                    }
                }
            }
        }
    }

    @JvmStatic
    public static final void LJFF(SpannableString spannableString, int i) {
        C1585110rF4.LIZ().LIZIZ(spannableString, i);
    }

    @JvmStatic
    public static final SpannableString LJI(CharSequence charSequence, float f) {
        return C1585110rF4.LIZ().LIZJ(charSequence, f);
    }

    @JvmStatic
    public static final void LIZJ(Spannable spannable, int i) {
        Iterator it = ((ArrayList) C1585110rF4.LIZ().LIZIZ.LIZIZ(spannable)).iterator();
        while (it.hasNext()) {
            C1585140rF7 c1585140rF7 = (C1585140rF7) it.next();
            Drawable drawable = c1585140rF7.LIZ;
            if (drawable != null) {
                C1585120rF5.LIZ(spannable, drawable, c1585140rF7.LIZIZ, c1585140rF7.LIZJ, i, i, null);
            }
        }
    }
}
