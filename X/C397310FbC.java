package X;

import android.content.res.Resources;
import android.text.TextUtils;
import android.widget.TextView;
import com.bytedance.im.core.model.Member;
import com.bytedance.memoryx.StringBuilderCache;
import com.common.utils.UExKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FbC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C397310FbC {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final List LIZ(String str, List list, boolean z) {
        String lowerCase;
        String strLIZJ;
        String alias;
        String nickName;
        String contactName;
        String uniqueId;
        String contactName2;
        String contactNameInitial;
        String contactName3;
        String contactNamePinyin;
        String nickName2;
        String nickNameInitial;
        String nickName3;
        String nickNamePinyin;
        String alias2;
        String alias3;
        String alias4;
        String alias5;
        String strLIZJ2;
        String remarkInitial;
        String strLIZJ3;
        String remarkPinyin;
        ArrayList arrayList = new ArrayList();
        int i = 0;
        if (list != null && !list.isEmpty() && str != null && str.length() != 0) {
            while (true) {
                if (i < str.length()) {
                    if (C194978119x.LJIIIZ(str.charAt(i))) {
                        String strLJ = C194978119x.LJ(str);
                        Intrinsics.checkNotNullExpressionValue(strLJ, "hanziToPinyin(...)");
                        lowerCase = strLJ.toLowerCase();
                        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                        break;
                    }
                    i++;
                } else {
                    lowerCase = str;
                    break;
                }
            }
            String lowerCase2 = str.toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            Iterator it = list.iterator();
            while (it.hasNext()) {
                IMMember iMMember = (IMMember) it.next();
                IMUser imUser = iMMember.getImUser();
                String uniqueId2 = null;
                if (imUser != null) {
                    strLIZJ = UExKt.LIZJ(imUser);
                } else {
                    strLIZJ = null;
                }
                if (!TextUtils.isEmpty(strLIZJ)) {
                    C397360FbH c397360FbHLJFF = C397360FbH.LJFF();
                    IMUser imUser2 = iMMember.getImUser();
                    if (imUser2 != null) {
                        strLIZJ2 = UExKt.LIZJ(imUser2);
                    } else {
                        strLIZJ2 = null;
                    }
                    c397360FbHLJFF.getClass();
                    if (!C397360FbH.LIZ(strLIZJ2, lowerCase2)) {
                        C397360FbH c397360FbHLJFF2 = C397360FbH.LJFF();
                        IMUser imUser3 = iMMember.getImUser();
                        if (imUser3 != null) {
                            remarkInitial = imUser3.getRemarkInitial();
                        } else {
                            remarkInitial = null;
                        }
                        c397360FbHLJFF2.getClass();
                        if (!C397360FbH.LIZ(remarkInitial, lowerCase2)) {
                            C397360FbH c397360FbHLJFF3 = C397360FbH.LJFF();
                            IMUser imUser4 = iMMember.getImUser();
                            if (imUser4 != null) {
                                strLIZJ3 = UExKt.LIZJ(imUser4);
                            } else {
                                strLIZJ3 = null;
                            }
                            IMUser imUser5 = iMMember.getImUser();
                            if (imUser5 != null) {
                                remarkPinyin = imUser5.getRemarkPinyin();
                            } else {
                                remarkPinyin = null;
                            }
                            c397360FbHLJFF3.getClass();
                            if (C397360FbH.LIZIZ(strLIZJ3, remarkPinyin, lowerCase2, lowerCase)) {
                            }
                        }
                    }
                    IMUser imUser6 = iMMember.getImUser();
                    if (imUser6 != null) {
                        imUser6.setSearchType(5);
                    }
                    arrayList.add(iMMember);
                }
                Member member = iMMember.getMember();
                if (member != null) {
                    alias = member.getAlias();
                } else {
                    alias = null;
                }
                if (!TextUtils.isEmpty(alias)) {
                    C397360FbH c397360FbHLJFF4 = C397360FbH.LJFF();
                    Member member2 = iMMember.getMember();
                    if (member2 != null) {
                        alias2 = member2.getAlias();
                    } else {
                        alias2 = null;
                    }
                    c397360FbHLJFF4.getClass();
                    if (!C397360FbH.LIZ(alias2, lowerCase2)) {
                        C397360FbH c397360FbHLJFF5 = C397360FbH.LJFF();
                        Member member3 = iMMember.getMember();
                        if (member3 != null) {
                            alias3 = member3.getAlias();
                        } else {
                            alias3 = null;
                        }
                        c397360FbHLJFF5.getClass();
                        if (!C397360FbH.LIZ(alias3, lowerCase2)) {
                            C397360FbH c397360FbHLJFF6 = C397360FbH.LJFF();
                            Member member4 = iMMember.getMember();
                            if (member4 != null) {
                                alias4 = member4.getAlias();
                            } else {
                                alias4 = null;
                            }
                            Member member5 = iMMember.getMember();
                            if (member5 != null) {
                                alias5 = member5.getAlias();
                            } else {
                                alias5 = null;
                            }
                            c397360FbHLJFF6.getClass();
                            if (C397360FbH.LIZIZ(alias4, alias5, lowerCase2, lowerCase)) {
                            }
                        }
                    }
                    IMUser imUser7 = iMMember.getImUser();
                    if (imUser7 != null) {
                        imUser7.setSearchType(4);
                    }
                    arrayList.add(iMMember);
                }
                IMUser imUser8 = iMMember.getImUser();
                if (imUser8 != null) {
                    nickName = imUser8.getNickName();
                } else {
                    nickName = null;
                }
                if (!TextUtils.isEmpty(nickName)) {
                    C397360FbH c397360FbHLJFF7 = C397360FbH.LJFF();
                    IMUser imUser9 = iMMember.getImUser();
                    if (imUser9 != null) {
                        nickName2 = imUser9.getNickName();
                    } else {
                        nickName2 = null;
                    }
                    c397360FbHLJFF7.getClass();
                    if (!C397360FbH.LIZ(nickName2, lowerCase2)) {
                        C397360FbH c397360FbHLJFF8 = C397360FbH.LJFF();
                        IMUser imUser10 = iMMember.getImUser();
                        if (imUser10 != null) {
                            nickNameInitial = imUser10.getNickNameInitial();
                        } else {
                            nickNameInitial = null;
                        }
                        c397360FbHLJFF8.getClass();
                        if (!C397360FbH.LIZ(nickNameInitial, lowerCase2)) {
                            C397360FbH c397360FbHLJFF9 = C397360FbH.LJFF();
                            IMUser imUser11 = iMMember.getImUser();
                            if (imUser11 != null) {
                                nickName3 = imUser11.getNickName();
                            } else {
                                nickName3 = null;
                            }
                            IMUser imUser12 = iMMember.getImUser();
                            if (imUser12 != null) {
                                nickNamePinyin = imUser12.getNickNamePinyin();
                            } else {
                                nickNamePinyin = null;
                            }
                            c397360FbHLJFF9.getClass();
                            if (C397360FbH.LIZIZ(nickName3, nickNamePinyin, lowerCase2, lowerCase)) {
                            }
                        }
                    }
                    IMUser imUser13 = iMMember.getImUser();
                    if (imUser13 != null) {
                        imUser13.setSearchType(3);
                    }
                    arrayList.add(iMMember);
                }
                IMUser imUser14 = iMMember.getImUser();
                if (imUser14 != null) {
                    contactName = imUser14.getContactName();
                } else {
                    contactName = null;
                }
                if (!TextUtils.isEmpty(contactName)) {
                    C397360FbH c397360FbHLJFF10 = C397360FbH.LJFF();
                    IMUser imUser15 = iMMember.getImUser();
                    if (imUser15 != null) {
                        contactName2 = imUser15.getContactName();
                    } else {
                        contactName2 = null;
                    }
                    c397360FbHLJFF10.getClass();
                    if (!C397360FbH.LIZ(contactName2, lowerCase2)) {
                        C397360FbH c397360FbHLJFF11 = C397360FbH.LJFF();
                        IMUser imUser16 = iMMember.getImUser();
                        if (imUser16 != null) {
                            contactNameInitial = imUser16.getContactNameInitial();
                        } else {
                            contactNameInitial = null;
                        }
                        c397360FbHLJFF11.getClass();
                        if (!C397360FbH.LIZ(contactNameInitial, lowerCase2)) {
                            C397360FbH c397360FbHLJFF12 = C397360FbH.LJFF();
                            IMUser imUser17 = iMMember.getImUser();
                            if (imUser17 != null) {
                                contactName3 = imUser17.getContactName();
                            } else {
                                contactName3 = null;
                            }
                            IMUser imUser18 = iMMember.getImUser();
                            if (imUser18 != null) {
                                contactNamePinyin = imUser18.getContactNamePinyin();
                            } else {
                                contactNamePinyin = null;
                            }
                            c397360FbHLJFF12.getClass();
                            if (C397360FbH.LIZIZ(contactName3, contactNamePinyin, lowerCase2, lowerCase)) {
                            }
                        }
                    }
                    IMUser imUser19 = iMMember.getImUser();
                    if (imUser19 != null) {
                        imUser19.setSearchType(2);
                    }
                    arrayList.add(iMMember);
                }
                IMUser imUser20 = iMMember.getImUser();
                if (imUser20 != null) {
                    uniqueId = imUser20.getUniqueId();
                } else {
                    uniqueId = null;
                }
                if (!TextUtils.isEmpty(uniqueId)) {
                    C397360FbH c397360FbHLJFF13 = C397360FbH.LJFF();
                    IMUser imUser21 = iMMember.getImUser();
                    if (imUser21 != null) {
                        uniqueId2 = imUser21.getUniqueId();
                    }
                    c397360FbHLJFF13.getClass();
                    if (C397360FbH.LIZ(uniqueId2, lowerCase2)) {
                        IMUser imUser22 = iMMember.getImUser();
                        if (imUser22 != null) {
                            imUser22.setSearchType(1);
                        }
                        arrayList.add(iMMember);
                    }
                } else {
                    C397360FbH c397360FbHLJFF14 = C397360FbH.LJFF();
                    IMUser imUser23 = iMMember.getImUser();
                    if (imUser23 != null) {
                        uniqueId2 = imUser23.getShortId();
                    }
                    c397360FbHLJFF14.getClass();
                    if (C397360FbH.LIZ(uniqueId2, lowerCase2)) {
                        IMUser imUser24 = iMMember.getImUser();
                        if (imUser24 != null) {
                            imUser24.setSearchType(1);
                        }
                        arrayList.add(iMMember);
                    }
                }
            }
        }
        if (z && (!arrayList.isEmpty())) {
            CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList, new Comparator() { // from class: X.0FbD
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    IMUser imUser25;
                    IMMember iMMember2 = (IMMember) obj;
                    IMMember iMMember3 = (IMMember) obj2;
                    IMUser imUser26 = null;
                    if (iMMember2 != null) {
                        imUser25 = iMMember2.getImUser();
                    } else {
                        imUser25 = null;
                    }
                    if (iMMember3 != null) {
                        imUser26 = iMMember3.getImUser();
                    }
                    if (imUser25 == null) {
                        if (imUser26 == null) {
                            return 0;
                        }
                        return -1;
                    }
                    if (imUser26 == null) {
                        return 1;
                    }
                    return Integer.compare(imUser26.getSearchType(), imUser25.getSearchType());
                }
            });
        }
        return arrayList;
    }

    public static void LIZJ(TextView textView, IMMember imMember, String keyword, String str) {
        boolean z;
        String strLIZIZ;
        String nickName;
        String nickNamePinyin;
        String strLIZJ;
        String remarkPinyin;
        Intrinsics.checkNotNullParameter(textView, "textView");
        Intrinsics.checkNotNullParameter(imMember, "imMember");
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        if (keyword.length() == 0) {
            textView.setText(C1729700v0H.LJIIIIZZ(imMember, str));
            return;
        }
        Pair pairLJIJJLI = C1729700v0H.LJIJJLI(imMember, str);
        String str2 = (String) pairLJIJJLI.getFirst();
        int iIntValue = ((Number) pairLJIJJLI.getSecond()).intValue();
        IMUser imUser = imMember.getImUser();
        if (imUser != null && imUser.getSearchType() == 5) {
            z = true;
        } else {
            z = false;
        }
        String nickNameInitial = null;
        if (z && C579200Mgt.LJ(iIntValue)) {
            IMUser imUser2 = imMember.getImUser();
            if (imUser2 != null) {
                strLIZJ = UExKt.LIZJ(imUser2);
            } else {
                strLIZJ = null;
            }
            IMUser imUser3 = imMember.getImUser();
            if (imUser3 != null) {
                remarkPinyin = imUser3.getRemarkPinyin();
            } else {
                remarkPinyin = null;
            }
            IMUser imUser4 = imMember.getImUser();
            if (imUser4 != null) {
                nickNameInitial = imUser4.getRemarkInitial();
            }
            strLIZIZ = C194978119x.LIZIZ(strLIZJ, remarkPinyin, nickNameInitial, keyword);
            Intrinsics.checkNotNullExpressionValue(strLIZIZ, "convertPinyinToHanzi(...)");
        } else {
            IMUser imUser5 = imMember.getImUser();
            if (imUser5 != null && imUser5.getSearchType() == 4 && iIntValue == 2) {
                Member member = imMember.getMember();
                if (member != null) {
                    nickNameInitial = member.getAlias();
                }
                strLIZIZ = C194978119x.LIZIZ(nickNameInitial, imMember.getAliasPinyin(), imMember.getAliasInitial(), keyword);
                Intrinsics.checkNotNullExpressionValue(strLIZIZ, "convertPinyinToHanzi(...)");
            } else {
                IMUser imUser6 = imMember.getImUser();
                if (imUser6 != null && imUser6.getSearchType() == 3 && iIntValue == 1) {
                    IMUser imUser7 = imMember.getImUser();
                    if (imUser7 != null) {
                        nickName = imUser7.getNickName();
                    } else {
                        nickName = null;
                    }
                    IMUser imUser8 = imMember.getImUser();
                    if (imUser8 != null) {
                        nickNamePinyin = imUser8.getNickNamePinyin();
                    } else {
                        nickNamePinyin = null;
                    }
                    IMUser imUser9 = imMember.getImUser();
                    if (imUser9 != null) {
                        nickNameInitial = imUser9.getNickNameInitial();
                    }
                    strLIZIZ = C194978119x.LIZIZ(nickName, nickNamePinyin, nickNameInitial, keyword);
                    Intrinsics.checkNotNullExpressionValue(strLIZIZ, "convertPinyinToHanzi(...)");
                } else {
                    strLIZIZ = "";
                }
            }
        }
        if (TextUtils.isEmpty(strLIZIZ)) {
            textView.setText(C1729700v0H.LJIIIIZZ(imMember, str));
        } else {
            C398590FdG.LJFF(textView, str2, strLIZIZ, 0, false);
        }
    }

    public static void LIZIZ(TextView textView, IMMember imMember, String keyword, String str) {
        boolean z;
        boolean z2;
        boolean z3;
        String contactName;
        String contactName2;
        String contactNamePinyin;
        String nickName;
        String nickName2;
        String nickNamePinyin;
        String alias;
        Intrinsics.checkNotNullParameter(textView, "textView");
        Intrinsics.checkNotNullParameter(imMember, "imMember");
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        if (keyword.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            textView.setVisibility(8);
            return;
        }
        IMUser imUser = imMember.getImUser();
        if (imUser != null && imUser.getSearchType() == 5) {
            textView.setVisibility(8);
            return;
        }
        IMUser imUser2 = imMember.getImUser();
        if (imUser2 != null && imUser2.getSearchType() == 4) {
            z2 = true;
        } else {
            z2 = false;
        }
        String contactNameInitial = null;
        if (z2) {
            Pair pairLJIJJLI = C1729700v0H.LJIJJLI(imMember, str);
            pairLJIJJLI.getFirst();
            if (C579200Mgt.LJ(((Number) pairLJIJJLI.getSecond()).intValue())) {
                Resources resources = C1740710vI2.LIZJ().getResources();
                Object[] objArr = new Object[1];
                Member member = imMember.getMember();
                if (member != null) {
                    alias = member.getAlias();
                } else {
                    alias = null;
                }
                objArr[0] = alias;
                String string = resources.getString(R.string.__res_0x7f114186, objArr);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                Member member2 = imMember.getMember();
                if (member2 != null) {
                    contactNameInitial = member2.getAlias();
                }
                String strLIZIZ = C194978119x.LIZIZ(contactNameInitial, imMember.getAliasPinyin(), imMember.getAliasInitial(), keyword);
                Intrinsics.checkNotNullExpressionValue(strLIZIZ, "convertPinyinToHanzi(...)");
                C398590FdG.LJFF(textView, string, strLIZIZ, 4, false);
                textView.setVisibility(0);
                return;
            }
            textView.setVisibility(8);
            return;
        }
        IMUser imUser3 = imMember.getImUser();
        if (imUser3 != null && imUser3.getSearchType() == 3) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3) {
            Pair pairLJIJJLI2 = C1729700v0H.LJIJJLI(imMember, str);
            pairLJIJJLI2.getFirst();
            int iIntValue = ((Number) pairLJIJJLI2.getSecond()).intValue();
            if (!C579200Mgt.LJ(iIntValue) && iIntValue != 2) {
                textView.setVisibility(8);
                return;
            }
            Resources resources2 = C1740710vI2.LIZJ().getResources();
            Object[] objArr2 = new Object[1];
            IMUser imUser4 = imMember.getImUser();
            if (imUser4 != null) {
                nickName = imUser4.getNickName();
            } else {
                nickName = null;
            }
            objArr2[0] = nickName;
            String string2 = resources2.getString(R.string.__res_0x7f11453c, objArr2);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            IMUser imUser5 = imMember.getImUser();
            if (imUser5 != null) {
                nickName2 = imUser5.getNickName();
            } else {
                nickName2 = null;
            }
            IMUser imUser6 = imMember.getImUser();
            if (imUser6 != null) {
                nickNamePinyin = imUser6.getNickNamePinyin();
            } else {
                nickNamePinyin = null;
            }
            IMUser imUser7 = imMember.getImUser();
            if (imUser7 != null) {
                contactNameInitial = imUser7.getNickNameInitial();
            }
            String strLIZIZ2 = C194978119x.LIZIZ(nickName2, nickNamePinyin, contactNameInitial, keyword);
            Intrinsics.checkNotNullExpressionValue(strLIZIZ2, "convertPinyinToHanzi(...)");
            C398590FdG.LJFF(textView, string2, strLIZIZ2, 3, false);
            textView.setVisibility(0);
            return;
        }
        IMUser imUser8 = imMember.getImUser();
        if (imUser8 != null && imUser8.getSearchType() == 1) {
            IMUser imUser9 = imMember.getImUser();
            if (imUser9 != null) {
                contactNameInitial = imUser9.getDisplayId();
            }
            String strLJ = C194978119x.LJ(contactNameInitial);
            Intrinsics.checkNotNullExpressionValue(strLJ, "hanziToPinyin(...)");
            String lowerCase = strLJ.toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            String strLIZIZ3 = C194978119x.LIZIZ(contactNameInitial, lowerCase, C194978119x.LJFF(contactNameInitial), keyword);
            Intrinsics.checkNotNullExpressionValue(strLIZIZ3, "convertPinyinToHanzi(...)");
            StringBuilder sb = StringBuilderCache.get();
            sb.append(C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f113a77));
            sb.append(contactNameInitial);
            C398590FdG.LJFF(textView, StringBuilderCache.release(sb), strLIZIZ3, 4, false);
            textView.setVisibility(0);
            return;
        }
        IMUser imUser10 = imMember.getImUser();
        if (imUser10 != null && imUser10.getSearchType() == 2) {
            Resources resources3 = C1740710vI2.LIZJ().getResources();
            Object[] objArr3 = new Object[1];
            IMUser imUser11 = imMember.getImUser();
            if (imUser11 != null) {
                contactName = imUser11.getContactName();
            } else {
                contactName = null;
            }
            objArr3[0] = contactName;
            String string3 = resources3.getString(R.string.__res_0x7f113d86, objArr3);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            IMUser imUser12 = imMember.getImUser();
            if (imUser12 != null) {
                contactName2 = imUser12.getContactName();
            } else {
                contactName2 = null;
            }
            IMUser imUser13 = imMember.getImUser();
            if (imUser13 != null) {
                contactNamePinyin = imUser13.getContactNamePinyin();
            } else {
                contactNamePinyin = null;
            }
            IMUser imUser14 = imMember.getImUser();
            if (imUser14 != null) {
                contactNameInitial = imUser14.getContactNameInitial();
            }
            String strLIZIZ4 = C194978119x.LIZIZ(contactName2, contactNamePinyin, contactNameInitial, keyword);
            Intrinsics.checkNotNullExpressionValue(strLIZIZ4, "convertPinyinToHanzi(...)");
            C398590FdG.LJFF(textView, string3, strLIZIZ4, 6, false);
            textView.setVisibility(0);
            return;
        }
        textView.setVisibility(8);
    }
}
