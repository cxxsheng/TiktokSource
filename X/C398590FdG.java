package X;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.common.utils.UExKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.search.utils.SearchUtils;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FdG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C398590FdG {
    public static final /* synthetic */ int LIZ = 0;

    public static Pair LIZJ(List users) {
        String initialLetter;
        String str;
        Intrinsics.checkNotNullParameter(users, "users");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int size = users.size();
        String str2 = null;
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            IMContact iMContact = (IMContact) users.get(i2);
            if (iMContact instanceof IMUser) {
                initialLetter = ((IMUser) iMContact).getInitialLetter();
            } else if (iMContact instanceof IMMember) {
                initialLetter = ((IMMember) iMContact).getInitialLetter();
            } else {
                initialLetter = "";
            }
            if (!TextUtils.isEmpty(initialLetter)) {
                if (str2 != null && !TextUtils.equals(initialLetter, str2)) {
                    arrayList.add(str2);
                    arrayList2.add(Integer.valueOf(i));
                    i = 1;
                } else {
                    i++;
                }
                if (i2 == users.size() - 1) {
                    if (initialLetter == null) {
                        str = "#";
                    } else {
                        str = initialLetter;
                    }
                    arrayList.add(str);
                    arrayList2.add(Integer.valueOf(i));
                }
                str2 = initialLetter;
            }
        }
        return TuplesKt.to(arrayList, arrayList2);
    }

    public static Pair LJ(IMUser iMUser, boolean z) {
        if (z) {
            Intrinsics.checkNotNullParameter(iMUser, "<this>");
            Pair pairLIZLLL = C579200Mgt.LIZLLL("contact.name.add", iMUser.getUid(), iMUser.getNickName(), null);
            if (pairLIZLLL == null) {
                return TuplesKt.to("", 0);
            }
            return pairLIZLLL;
        }
        return C1729700v0H.LJIJJ(iMUser);
    }

    public static CharSequence LIZLLL(Context context, IMContact contact, String str) throws Resources.NotFoundException {
        String strRelease;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(contact, "contact");
        if (str != null && str.length() != 0) {
            IMUser iMUserLIZJ = C397360FbH.LIZJ(contact, "IMUserUtil-getRemarkNameWithNickName");
            if (iMUserLIZJ == null) {
                return contact.getDisplayName();
            }
            int iIntValue = ((Number) LJ(iMUserLIZJ, false).getSecond()).intValue();
            int searchType = iMUserLIZJ.getSearchType();
            if (searchType != 1) {
                if (searchType == 3 && C579200Mgt.LJ(iIntValue)) {
                    strRelease = C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f11453d, iMUserLIZJ.getNickName());
                    Intrinsics.checkNotNullExpressionValue(strRelease, "getString(...)");
                } else {
                    strRelease = "";
                }
            } else {
                iMUserLIZJ.getDisplayId();
                StringBuilder sb = StringBuilderCache.get();
                sb.append((Object) context.getText(R.string.__res_0x7f1148fb));
                sb.append(' ');
                sb.append(iMUserLIZJ.getDisplayId());
                strRelease = StringBuilderCache.release(sb);
            }
            return SearchUtils.LJIIIIZZ(strRelease, 0, str, UserPublishActiveness.INVALID_VALUE, 0, 96);
        }
        return contact.getDisplayName();
    }

    public static String LIZIZ(Context context, IMContact contact, String str, String str2) throws Resources.NotFoundException {
        Integer num;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(contact, "contact");
        if (contact instanceof IMUser) {
            Context applicationContext = C1740710vI2.LIZJ().getApplicationContext();
            Intrinsics.checkNotNull(applicationContext);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(applicationContext, R.color.__res_0x7f060156);
            CharSequence charSequenceLIZLLL = LIZLLL(applicationContext, contact, str);
            if (charSequenceLIZLLL != null) {
                return charSequenceLIZLLL.toString();
            }
        } else if (contact instanceof IMConversation) {
            Object extra = contact.getExtra("search_hint_uid");
            if (extra == null) {
                return str2;
            }
            C0FF8 c0ff8 = new C0FF8();
            c0ff8.LIZ.LIZ = extra.toString();
            c0ff8.LIZIZ(UserRequestParam.Scene.CACHE);
            UserRequestParam userRequestParam = c0ff8.LIZ;
            userRequestParam.LJ = "bindGroupHint";
            IMUser iMUserLJIILJJIL = IMUserRepository.LJIILJJIL(userRequestParam, null);
            Object extra2 = contact.getExtra("search_hint_type");
            if (extra2 instanceof Integer) {
                num = (Integer) extra2;
            } else {
                num = null;
            }
            if (iMUserLJIILJJIL == null || num == null) {
                return str2;
            }
            CharSequence charSequenceLIZ = LIZ(112, context, iMUserLJIILJJIL, num, str, null, false);
            if (charSequenceLIZ != null) {
                return charSequenceLIZ.toString();
            }
        }
        return null;
    }

    public static void LJFF(TextView textView, String src, String keyword, int i, boolean z) {
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        Intrinsics.checkNotNullParameter(textView, "textView");
        Intrinsics.checkNotNullParameter(src, "src");
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        if (z) {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), R.color.__res_0x7f060156);
        } else {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), R.color.__res_0x7f060180);
        }
        textView.setText(C460050HuC.LIZ(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2, i, src, keyword));
    }

    public static void LJI(DmtTextView textView, IMUser user, String keyword, boolean z, String str, int i) throws Resources.NotFoundException {
        boolean z2;
        if ((i & 32) != 0) {
            z = false;
        }
        Intrinsics.checkNotNullParameter(textView, "textView");
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        if (keyword.length() == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            textView.setVisibility(8);
            return;
        }
        if (user.getSearchType() == 5) {
            textView.setVisibility(8);
            return;
        }
        if (user.getSearchType() == 3) {
            if (C579200Mgt.LJ(((Number) LJ(user, z).getSecond()).intValue())) {
                String string = C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f11453d, user.getNickName());
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String strLIZIZ = C194978119x.LIZIZ(user.getNickName(), user.getNickNamePinyin(), user.getNickNameInitial(), keyword);
                Intrinsics.checkNotNullExpressionValue(strLIZIZ, "convertPinyinToHanzi(...)");
                LJFF(textView, string, strLIZIZ, 3, false);
                textView.setVisibility(0);
                return;
            }
            textView.setVisibility(8);
            return;
        }
        if (user.getSearchType() == 1) {
            String displayId = user.getDisplayId();
            String strLJ = C194978119x.LJ(displayId);
            Intrinsics.checkNotNullExpressionValue(strLJ, "hanziToPinyin(...)");
            String lowerCase = strLJ.toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            String strLIZIZ2 = C194978119x.LIZIZ(displayId, lowerCase, C194978119x.LJFF(displayId), keyword);
            Intrinsics.checkNotNullExpressionValue(strLIZIZ2, "convertPinyinToHanzi(...)");
            StringBuilder sb = StringBuilderCache.get();
            sb.append(C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f113a77));
            sb.append(displayId);
            LJFF(textView, StringBuilderCache.release(sb), strLIZIZ2, 4, false);
            textView.setVisibility(0);
            return;
        }
        if (user.getSearchType() == 2) {
            String string2 = C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f113d86, user.getContactName());
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            String strLIZIZ3 = C194978119x.LIZIZ(user.getContactName(), user.getContactNamePinyin(), user.getContactNameInitial(), keyword);
            Intrinsics.checkNotNullExpressionValue(strLIZIZ3, "convertPinyinToHanzi(...)");
            LJFF(textView, string2, strLIZIZ3, 6, false);
            textView.setVisibility(0);
            return;
        }
        textView.setVisibility(8);
    }

    public static CharSequence LIZ(int i, Context context, IMContact contact, Integer num, String str, String str2, boolean z) {
        int i2;
        int searchType;
        String strLIZIZ;
        boolean z2 = z;
        if ((i & 8) != 0) {
            num = null;
        }
        if ((i & 16) != 0) {
            z2 = false;
        }
        if ((i & 64) != 0) {
            i2 = R.color.__res_0x7f060156;
        } else {
            i2 = 0;
        }
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(contact, "contact");
        if (str != null && str.length() != 0) {
            IMUser iMUserLIZJ = C397360FbH.LIZJ(contact, "IMUserUtil-getRemarkNameWithNickName");
            if (iMUserLIZJ == null) {
                return contact.getDisplayName();
            }
            int iIntValue = ((Number) LJ(iMUserLIZJ, z2).getSecond()).intValue();
            if (num != null) {
                searchType = num.intValue();
            } else {
                searchType = iMUserLIZJ.getSearchType();
            }
            String displayName = contact.getDisplayName();
            if (searchType != 1) {
                if (searchType == 3 && C579200Mgt.LJ(iIntValue)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(iMUserLIZJ.getDisplayName());
                    sb.append((char) 65288);
                    sb.append(iMUserLIZJ.getNickName());
                    sb.append((char) 65289);
                    displayName = StringBuilderCache.release(sb);
                }
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(iMUserLIZJ.getDisplayName());
                sb2.append((char) 65288);
                sb2.append((Object) context.getText(R.string.__res_0x7f1148fb));
                sb2.append(' ');
                sb2.append(iMUserLIZJ.getDisplayId());
                sb2.append((char) 65289);
                displayName = StringBuilderCache.release(sb2);
            }
            if (!ConversationExtKt.LLJJJIL(iMUserLIZJ) || (strLIZIZ = C1708180uRZ.LIZIZ(iMUserLIZJ)) == null) {
                strLIZIZ = displayName;
            }
            return SearchUtils.LJIIIIZZ(strLIZIZ, 0, str, UserPublishActiveness.INVALID_VALUE, i2, 32);
        }
        return contact.getDisplayName();
    }

    public static void LJII(TextView textView, IMUser user, String keyword, boolean z, boolean z2, String str, Boolean bool, TextView textView2) {
        boolean z3;
        String strLIZIZ;
        String strLJIILIIL;
        String strLJIILIIL2;
        Intrinsics.checkNotNullParameter(textView, "textView");
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        if (keyword.length() == 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3) {
            if (z2) {
                strLJIILIIL2 = C1729700v0H.LJIILL(user, true, "contact.name.add", str);
            } else {
                strLJIILIIL2 = C1729700v0H.LJIILIIL(user);
            }
            textView.setText(strLJIILIIL2);
        } else {
            Pair pairLJ = LJ(user, z2);
            String str2 = (String) pairLJ.getFirst();
            int iIntValue = ((Number) pairLJ.getSecond()).intValue();
            if (user.getSearchType() == 5 && C579200Mgt.LJ(iIntValue)) {
                strLIZIZ = C194978119x.LIZIZ(UExKt.LIZJ(user), user.getRemarkPinyin(), user.getRemarkInitial(), keyword);
                Intrinsics.checkNotNullExpressionValue(strLIZIZ, "convertPinyinToHanzi(...)");
            } else if (user.getSearchType() != 3 || iIntValue != 1) {
                strLIZIZ = "";
            } else {
                strLIZIZ = C194978119x.LIZIZ(user.getNickName(), user.getNickNamePinyin(), user.getNickNameInitial(), keyword);
                Intrinsics.checkNotNullExpressionValue(strLIZIZ, "convertPinyinToHanzi(...)");
            }
            if (TextUtils.isEmpty(strLIZIZ)) {
                if (z2) {
                    strLJIILIIL = C1729700v0H.LJIILL(user, true, "contact.name.add", str);
                } else {
                    strLJIILIIL = C1729700v0H.LJIILIIL(user);
                }
                textView.setText(strLJIILIIL);
            } else {
                LJFF(textView, str2, strLIZIZ, 0, z);
            }
        }
        if (Intrinsics.areEqual(bool, Boolean.TRUE) && Intrinsics.areEqual(user.getUidS(), C1857550yKU.LIZIZ())) {
            if (textView2 != null) {
                textView2.setVisibility(0);
                textView2.setText("(自己) ");
                return;
            }
            return;
        }
        if (textView2 == null) {
            return;
        }
        textView2.setVisibility(8);
        textView2.setText("");
    }
}
