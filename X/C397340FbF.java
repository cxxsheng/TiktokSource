package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0FbF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C397340FbF {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "str");
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String lowerCase = str.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        Intrinsics.checkNotNull(str2);
        if (!StringsKt__StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) str2, false, 2, (Object) null)) {
            return false;
        }
        return true;
    }

    public static List LIZIZ(String keyWord, List data) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(keyWord, "keyWord");
        ArrayList arrayList = new ArrayList();
        if (!data.isEmpty() && !TextUtils.isEmpty(keyWord)) {
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
            String lowerCase = keyWord.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            int length = keyWord.length();
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                if (C194978119x.LJIIIZ(keyWord.charAt(i))) {
                    String strLJ = C194978119x.LJ(keyWord);
                    Intrinsics.checkNotNullExpressionValue(strLJ, "hanziToPinyin(...)");
                    Locale locale2 = Locale.getDefault();
                    Intrinsics.checkNotNullExpressionValue(locale2, "getDefault(...)");
                    keyWord = strLJ.toLowerCase(locale2);
                    Intrinsics.checkNotNullExpressionValue(keyWord, "toLowerCase(...)");
                    break;
                }
                i++;
            }
            Iterator it = data.iterator();
            while (it.hasNext()) {
                IMConversation iMConversation = (IMConversation) it.next();
                String strLJFF = C194978119x.LJFF(iMConversation.getConversationName());
                Intrinsics.checkNotNullExpressionValue(strLJFF, "hanziToPinyinInitial(...)");
                Locale locale3 = Locale.getDefault();
                Intrinsics.checkNotNullExpressionValue(locale3, "getDefault(...)");
                String lowerCase2 = strLJFF.toLowerCase(locale3);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                iMConversation.setInitialName(lowerCase2);
                String strLJ2 = C194978119x.LJ(iMConversation.getConversationName());
                Intrinsics.checkNotNullExpressionValue(strLJ2, "hanziToPinyin(...)");
                Locale locale4 = Locale.getDefault();
                Intrinsics.checkNotNullExpressionValue(locale4, "getDefault(...)");
                String lowerCase3 = strLJ2.toLowerCase(locale4);
                Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
                iMConversation.setPinYinName(lowerCase3);
                if (!TextUtils.isEmpty(iMConversation.getConversationName())) {
                    String conversationName = iMConversation.getConversationName();
                    Intrinsics.checkNotNullExpressionValue(conversationName, "getConversationName(...)");
                    if (!LIZ(conversationName, lowerCase)) {
                        String initialName = iMConversation.getInitialName();
                        Intrinsics.checkNotNullExpressionValue(initialName, "getInitialName(...)");
                        if (!LIZ(initialName, lowerCase)) {
                            String conversationName2 = iMConversation.getConversationName();
                            Intrinsics.checkNotNullExpressionValue(conversationName2, "getConversationName(...)");
                            String pinYinName = iMConversation.getPinYinName();
                            Intrinsics.checkNotNullExpressionValue(pinYinName, "getPinYinName(...)");
                            C397360FbH.LJFF().getClass();
                            if (C397360FbH.LIZIZ(conversationName2, pinYinName, lowerCase, keyWord)) {
                            }
                        }
                    }
                    iMConversation.setSearchType(5);
                    arrayList.add(iMConversation);
                }
            }
        }
        return arrayList;
    }
}
