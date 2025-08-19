package X;

import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.text.Spannable;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Member;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.bean.ImSecurityConfigParam;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.bean.ImSecurityInterventionConfig;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.11A6, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C11A6 {
    public static final int LIZJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        int iMin = Math.min(UIUtils.getScreenWidth(context), UIUtils.getScreenHeight(context));
        AhaUtil.Companion.getClass();
        int iLIZ = C1865690yXc.LIZ(420.0f);
        if (iLIZ <= iMin) {
            return iLIZ;
        }
        if (iMin <= 0) {
            return -1;
        }
        return iMin;
    }

    public static final String LIZLLL(ImSecurityConfigParam imSecurityConfigParam) {
        String strLIZ;
        String strLJ;
        Intrinsics.checkNotNullParameter(imSecurityConfigParam, "<this>");
        String strLIZ2 = imSecurityConfigParam.LIZ();
        boolean z = true;
        if ((strLIZ2 != null && StringsKt__StringsKt.indexOf$default((CharSequence) strLIZ2, "user/profile", 0, false, 6, (Object) null) == -1) || (strLIZ = imSecurityConfigParam.LIZ()) == null || StringsKt__StringsKt.indexOf$default((CharSequence) strLIZ, "open_block", 0, false, 6, (Object) null) != -1) {
            String strLIZ3 = imSecurityConfigParam.LIZ();
            if (strLIZ3 == null || StringsKt__StringsKt.indexOf$default((CharSequence) strLIZ3, "system/phone", 0, false, 6, (Object) null) != -1) {
                z = false;
            }
            if (!z || !IMExtensionsKt.isNonNullOrEmpty(imSecurityConfigParam.LIZIZ()) || (strLJ = C194978119x.LJ(imSecurityConfigParam.LIZIZ())) == null) {
                return "";
            }
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
            String lowerCase = strLJ.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            return lowerCase;
        }
        return "homepage";
    }

    public static final int LJ(ImSecurityInterventionConfig imSecurityInterventionConfig) {
        Intrinsics.checkNotNullParameter(imSecurityInterventionConfig, "<this>");
        Integer numLJIIJ = imSecurityInterventionConfig.LJIIJ();
        if (numLJIIJ != null && numLJIIJ.intValue() == 1 && !Intrinsics.areEqual(imSecurityInterventionConfig.LJ(), Boolean.TRUE)) {
            return 3;
        }
        Integer numLJIIJ2 = imSecurityInterventionConfig.LJIIJ();
        if (numLJIIJ2 != null && numLJIIJ2.intValue() == 2 && !Intrinsics.areEqual(imSecurityInterventionConfig.LJ(), Boolean.TRUE)) {
            return 3;
        }
        Integer numLJIIJ3 = imSecurityInterventionConfig.LJIIJ();
        if (numLJIIJ3 != null) {
            return numLJIIJ3.intValue();
        }
        return -1;
    }

    public static final String LJI(Conversation conversation) {
        String secUid;
        Intrinsics.checkNotNullParameter(conversation, "<this>");
        List<Member> singleChatMembers = conversation.getSingleChatMembers();
        if (singleChatMembers != null && !singleChatMembers.isEmpty()) {
            IMLog.i("sky eye singleChatMembers 不为空，尝试从中获取");
            for (Member member : conversation.getSingleChatMembers()) {
                if (!PlatformAbility.LIZIZ.getAccount().LIZIZ(String.valueOf(member.getUid()))) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("sky eye 从 singleChatMembers中找到 ");
                    sb.append(member.getSecUid());
                    IMLog.i(StringBuilderCache.release(sb));
                    return member.getSecUid();
                }
            }
        }
        if (conversation.isSingleChat()) {
            IMLog.i("sky eye 从 singleChatMembers中没找到，当前会话为私聊，尝试从conversationId获取");
            long jLJ = C1754620veT.LJ(conversation.getConversationId());
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("sky eye 从conversationId获取 uid为 ");
            sb2.append(jLJ);
            sb2.append(" 去获取 sec uid");
            IMLog.i(StringBuilderCache.release(sb2));
            if (jLJ > 0) {
                C0FF8 c0ff8 = new C0FF8();
                c0ff8.LIZ.LIZ = String.valueOf(jLJ);
                c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
                UserRequestParam userRequestParam = c0ff8.LIZ;
                userRequestParam.LJ = "SkyEyeExtension-getSingleChatConversationOppoUserId";
                IMUser iMUserLJJIFFI = IMUserRepository.LJJIFFI(userRequestParam);
                if (iMUserLJJIFFI == null || (secUid = iMUserLJJIFFI.getSecUid()) == null) {
                    secUid = "";
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("sky eye 从conversationId获取 sec uid（");
                sb3.append(secUid);
                sb3.append((char) 65289);
                IMLog.i(StringBuilderCache.release(sb3));
                return secUid;
            }
        }
        IMLog.i("sky eye 没找到对方 uid，返回空");
        return null;
    }

    public static final String LJII(Conversation conversation) {
        Intrinsics.checkNotNullParameter(conversation, "<this>");
        List<Member> singleChatMembers = conversation.getSingleChatMembers();
        if (singleChatMembers != null && !singleChatMembers.isEmpty()) {
            IMLog.i("sky eye singleChatMembers 不为空，尝试从中获取");
            for (Member member : conversation.getSingleChatMembers()) {
                if (!PlatformAbility.LIZIZ.getAccount().LIZIZ(String.valueOf(member.getUid()))) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("sky eye 从 singleChatMembers中找到 ");
                    sb.append(member.getUid());
                    IMLog.i(StringBuilderCache.release(sb));
                    return String.valueOf(member.getUid());
                }
            }
        }
        if (conversation.isSingleChat()) {
            IMLog.i("sky eye 从 singleChatMembers中没找到，当前会话为私聊，尝试从conversationId获取");
            long jLJ = C1754620veT.LJ(conversation.getConversationId());
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("sky eye 从conversationId获取 uid为 ");
            sb2.append(jLJ);
            IMLog.i(StringBuilderCache.release(sb2));
            if (jLJ > 0) {
                return String.valueOf(jLJ);
            }
        }
        IMLog.i("sky eye 没找到对方 uid，返回空");
        return null;
    }

    public static final Spannable LJFF(ImSecurityInterventionConfig imSecurityInterventionConfig, Function1<? super ImSecurityConfigParam, Unit> spanClick) {
        Intrinsics.checkNotNullParameter(imSecurityInterventionConfig, "<this>");
        Intrinsics.checkNotNullParameter(spanClick, "spanClick");
        String strLJIILIIL = imSecurityInterventionConfig.LJIILIIL();
        if (strLJIILIIL == null) {
            strLJIILIIL = "";
        }
        return LIZIZ(imSecurityInterventionConfig, strLJIILIIL, spanClick);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final String LIZ(Context context, Map<String, C11A7> resultMap) throws Resources.NotFoundException {
        boolean z;
        int i;
        int i2;
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(resultMap, "resultMap");
        String string = "";
        if (resultMap.isEmpty()) {
            return "";
        }
        Collection<C11A7> collectionValues = resultMap.values();
        boolean z2 = true;
        if ((collectionValues instanceof Collection) && collectionValues.isEmpty()) {
            z = false;
        } else {
            Iterator<T> it = collectionValues.iterator();
            while (it.hasNext()) {
                if (((C11A7) it.next()).LIZJ) {
                    z = true;
                    break;
                }
            }
            z = false;
        }
        if (z) {
            Collection<C11A7> collectionValues2 = resultMap.values();
            if (!(collectionValues2 instanceof Collection) || !collectionValues2.isEmpty()) {
                Iterator<T> it2 = collectionValues2.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    if (!((C11A7) it2.next()).LIZJ) {
                        z2 = false;
                        break;
                    }
                }
            }
            Resources resources = context.getResources();
            if (z2) {
                i2 = R.string.__res_0x7f114af5;
            } else {
                i2 = R.string.__res_0x7f114af6;
            }
            String string2 = resources.getString(i2);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            return string2;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator<T> it3 = resultMap.entrySet().iterator();
        String string3 = "";
        while (it3.hasNext()) {
            Map.Entry entry = (Map.Entry) it3.next();
            CharSequence charSequence = (CharSequence) entry.getKey();
            if (charSequence != null && charSequence.length() != 0) {
                Uri uri = Uri.parse((String) entry.getKey());
                if (Intrinsics.areEqual(uri.getScheme(), "aweme") && Intrinsics.areEqual(uri.getHost(), "security")) {
                    String path = uri.getPath();
                    if (path != null) {
                        switch (path.hashCode()) {
                            case -206378488:
                                if (!path.equals("/delete_conversation")) {
                                    break;
                                } else {
                                    String string4 = context.getResources().getString(R.string.__res_0x7f114aef);
                                    Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                                    if (((C11A7) entry.getValue()).LIZIZ) {
                                        arrayList.add(string4);
                                        break;
                                    } else {
                                        arrayList2.add(string4);
                                        break;
                                    }
                                }
                            case 1439402430:
                                if (!path.equals("/block")) {
                                    break;
                                } else {
                                    String string5 = context.getResources().getString(R.string.__res_0x7f114aec);
                                    Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                                    if (((C11A7) entry.getValue()).LIZIZ) {
                                        arrayList.add(string5);
                                        break;
                                    } else {
                                        arrayList2.add(string5);
                                        break;
                                    }
                                }
                            case 1456102232:
                                if (!path.equals("/toast")) {
                                }
                                break;
                            case 2123044864:
                                if (!path.equals("/recall")) {
                                    break;
                                } else {
                                    String string6 = context.getResources().getString(R.string.__res_0x7f114af1);
                                    Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
                                    if (((C11A7) entry.getValue()).LIZIZ) {
                                        arrayList.add(string6);
                                        break;
                                    } else {
                                        arrayList2.add(string6);
                                        break;
                                    }
                                }
                        }
                    }
                } else if (StringsKt__StringsKt.contains$default((CharSequence) entry.getKey(), (CharSequence) "report_detail", false, 2, (Object) null)) {
                    string3 = context.getResources().getString(R.string.__res_0x7f114af3);
                    Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                }
            }
        }
        if (arrayList.isEmpty() && arrayList2.isEmpty()) {
            return string3;
        }
        boolean zIsEmpty = arrayList2.isEmpty();
        Resources resources2 = context.getResources();
        if (zIsEmpty) {
            i = R.string.__res_0x7f114af4;
        } else {
            i = R.string.__res_0x7f114af0;
        }
        String string7 = resources2.getString(i);
        Intrinsics.checkNotNull(string7);
        if (!zIsEmpty) {
            arrayList = arrayList2;
        }
        int size = arrayList.size();
        if (size != 0 && size != 1) {
            if (size != 2) {
                string = context.getResources().getString(R.string.__res_0x7f114aed);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            } else {
                string = context.getResources().getString(R.string.__res_0x7f114aeb);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            }
        }
        if (!TextUtils.isEmpty(string3)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(string7);
            sb.append(context.getResources().getString(R.string.__res_0x7f114aee));
            sb.append(string3);
            string7 = StringBuilderCache.release(sb);
        }
        return CollectionsKt___CollectionsKt.joinToString$default(arrayList, string, null, string7, 0, null, null, 58, null);
    }

    public static final Spannable LIZIZ(ImSecurityInterventionConfig imSecurityInterventionConfig, String str, Function1<? super ImSecurityConfigParam, Unit> function1) {
        String strLIZIZ;
        String key;
        String strReplace$default = str;
        List<ImSecurityConfigParam> listLJIIL = imSecurityInterventionConfig.LJIIL();
        if (listLJIIL != null) {
            for (ImSecurityConfigParam imSecurityConfigParam : listLJIIL) {
                if (imSecurityConfigParam != null && (key = imSecurityConfigParam.getKey()) != null) {
                    String strLIZIZ2 = imSecurityConfigParam.LIZIZ();
                    if (strLIZIZ2 == null) {
                        strLIZIZ2 = "";
                    }
                    strReplace$default = StringsKt__StringsJVMKt.replace$default(strReplace$default, key, strLIZIZ2, false, 4, (Object) null);
                }
            }
        }
        Spannable spannableNewSpannable = Spannable.Factory.getInstance().newSpannable(strReplace$default);
        if (listLJIIL != null) {
            int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FE2C55");
            for (ImSecurityConfigParam imSecurityConfigParam2 : listLJIIL) {
                if (imSecurityConfigParam2 != null && (strLIZIZ = imSecurityConfigParam2.LIZIZ()) != null) {
                    for (int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) strReplace$default, strLIZIZ, 0, false, 4, (Object) null); iIndexOf$default != -1; iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) strReplace$default, strLIZIZ, iIndexOf$default + strLIZIZ.length(), false, 4, (Object) null)) {
                        spannableNewSpannable.setSpan(new C2207808e9(imSecurityConfigParam2, iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor, function1), iIndexOf$default, strLIZIZ.length() + iIndexOf$default, 33);
                    }
                }
            }
        }
        Intrinsics.checkNotNull(spannableNewSpannable);
        return spannableNewSpannable;
    }
}
