package X;

import com.ss.android.ugc.aweme.emoji.base.BaseEmoji;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.local.LocaleBusinessUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vGo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1739950vGo {
    public static final /* synthetic */ int LIZ = 0;

    public static List LIZ(List list) {
        String language;
        Intrinsics.checkNotNullParameter(list, "<this>");
        ArrayList arrayList = new ArrayList(8);
        Locale currentLocale = LocaleBusinessUtils.getCurrentLocale();
        if (currentLocale == null || (language = currentLocale.getLanguage()) == null) {
            language = "";
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Emoji emoji = (Emoji) it.next();
            if (emoji != null) {
                BaseEmoji baseEmoji = new BaseEmoji();
                baseEmoji.LIZJ = C1739600vGF.LIZJ(emoji, language);
                baseEmoji.LIZLLL = emoji;
                baseEmoji.LJIIIIZZ = "click_favorite_recommend_emoji_panel";
                arrayList.add(baseEmoji);
            }
        }
        return arrayList;
    }
}
