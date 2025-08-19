package X;

import android.content.Context;
import android.text.SpannableString;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ContentWithAwemeState;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ImBulletViewContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.RichTextInfo;
import java.util.Arrays;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.0v5S, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1732910v5S {
    public static String LIZLLL(int i, Context context, String str) {
        try {
            String string = PlatformAbility.LIZIZ.getBrand().getString(context.getString(i), (Map<String, String>) null);
            if (string == null) {
                string = context.getString(i);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            }
            String str2 = String.format(string, Arrays.copyOf(new Object[]{str}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            return str2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bu.cha.msgcell.vh.sha.sha37", "gstr", "java/lang/Throwable", ProfileManager.VERSION);
            C559630LqQ.LJI(th, false, false, 14);
            String string2 = context.getString(i, str);
            Intrinsics.checkNotNull(string2);
            return string2;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x01c6, code lost:
    
        if (r13 == null) goto L120;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x01c8, code lost:
    
        r8 = r13.getUser();
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x01cc, code lost:
    
        r9 = r11.getString(com.ss.android.ugc.aweme.R.string.__res_0x7f114460, r11);
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r9, "getString(...)");
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x01db, code lost:
    
        if (r13 == null) goto L118;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x01dd, code lost:
    
        r12 = java.lang.Boolean.valueOf(r13.isStory());
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x01e9, code lost:
    
        return LIZJ(r11, r8, r9, 7, r11, r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x01ea, code lost:
    
        r8 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0060, code lost:
    
        if (r4.equals("102") == false) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0097, code lost:
    
        if (r4.equals("100") == false) goto L29;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.CharSequence LIZ(android.content.Context r11, com.bytedance.im.core.model.Message r12, com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent r13) {
        /*
            Method dump skipped, instructions count: 502
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1732910v5S.LIZ(android.content.Context, com.bytedance.im.core.model.Message, com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent):java.lang.CharSequence");
    }

    public static CharSequence LIZIZ(Context context, Message message, ContentWithAwemeState contentWithAwemeState) {
        String authorNickName;
        String authorUid;
        Boolean boolValueOf;
        Integer intOrNull;
        int i;
        String authorNickName2;
        if (message == null) {
            return "";
        }
        if (contentWithAwemeState == null || (authorNickName = contentWithAwemeState.getAuthorNickName()) == null) {
            authorNickName = "";
        }
        if ((contentWithAwemeState instanceof ImBulletViewContent) && ((authorNickName2 = ((ImBulletViewContent) contentWithAwemeState).getAuthorNickName()) == null || authorNickName2.length() == 0)) {
            String string = context.getString(R.string.__res_0x7f114466);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        if (contentWithAwemeState != null) {
            authorUid = contentWithAwemeState.getAuthorUid();
            boolValueOf = Boolean.valueOf(contentWithAwemeState.getNeedMobError());
        } else {
            authorUid = null;
            boolValueOf = null;
        }
        C1732790v5G.LIZ.getClass();
        String strLIZLLL = C1732790v5G.LIZLLL(message);
        if (strLIZLLL == null || (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(strLIZLLL)) == null) {
            return "";
        }
        if (intOrNull.intValue() == 80) {
            String string2 = context.getString(R.string.__res_0x7f11446a, authorNickName);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            return LIZJ(context, authorUid, string2, 6, authorNickName, boolValueOf);
        }
        if (intOrNull.intValue() == 20) {
            String string3 = context.getString(R.string.__res_0x7f11446d);
            Intrinsics.checkNotNull(string3);
            return string3;
        }
        if (intOrNull.intValue() == 40) {
            String string4 = context.getString(R.string.__res_0x7f114466);
            Intrinsics.checkNotNull(string4);
            return string4;
        }
        if (intOrNull.intValue() == 30) {
            String string5 = context.getString(R.string.__res_0x7f114466);
            Intrinsics.checkNotNull(string5);
            return string5;
        }
        if (intOrNull.intValue() == 70) {
            String string6 = context.getString(R.string.__res_0x7f11446b, authorNickName);
            Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
            return LIZJ(context, authorUid, string6, 7, authorNickName, boolValueOf);
        }
        if (intOrNull.intValue() == 50) {
            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
            String strLJ = platformAbility.getPrivacy().LJ(authorNickName);
            boolean zNeedChangeMutualFollowText = platformAbility.getPrivacy().needChangeMutualFollowText();
            if (strLJ == null) {
                if (zNeedChangeMutualFollowText) {
                    i = R.string.__res_0x7f114471;
                } else {
                    i = R.string.__res_0x7f11446c;
                }
                strLJ = context.getString(i, authorNickName);
                Intrinsics.checkNotNullExpressionValue(strLJ, "getString(...)");
            }
            return LIZJ(context, authorUid, strLJ, 7, authorNickName, boolValueOf);
        }
        if (intOrNull.intValue() == 101) {
            String strLJIIJ = PlatformAbility.LIZIZ.getPrivacy().LJIIJ(authorNickName);
            if (strLJIIJ == null) {
                strLJIIJ = context.getString(R.string.__res_0x7f11446f, authorNickName);
                Intrinsics.checkNotNullExpressionValue(strLJIIJ, "getString(...)");
            }
            return LIZJ(context, authorUid, strLJIIJ, 7, authorNickName, boolValueOf);
        }
        if (intOrNull.intValue() == 60) {
            String string7 = context.getString(R.string.__res_0x7f114473, authorNickName);
            Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
            return LIZJ(context, authorUid, string7, 2, authorNickName, boolValueOf);
        }
        if (intOrNull.intValue() == 90) {
            return LIZJ(context, authorUid, PlatformAbility.LIZIZ.getBrand().getString(LIZLLL(R.string.__res_0x7f114475, context, authorNickName), (Map<String, String>) null), 0, authorNickName, boolValueOf);
        }
        if (intOrNull.intValue() != 102 && intOrNull.intValue() != 100) {
            return "";
        }
        String string8 = context.getString(R.string.__res_0x7f114472, authorNickName);
        Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
        return LIZJ(context, authorUid, string8, 7, authorNickName, boolValueOf);
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01cc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static kotlin.Pair LJ(android.content.Context r17, com.bytedance.im.core.model.Message r18, com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent r19) {
        /*
            Method dump skipped, instructions count: 631
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1732910v5S.LJ(android.content.Context, com.bytedance.im.core.model.Message, com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent):kotlin.Pair");
    }

    public static SpannableString LIZJ(Context context, String str, String str2, int i, String str3, Boolean bool) {
        boolean zBooleanValue;
        if (str != null) {
            Pair[] pairArr = new Pair[2];
            pairArr[0] = TuplesKt.to("uid", str);
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                zBooleanValue = false;
            }
            pairArr[1] = TuplesKt.to("need_mob_error", String.valueOf(zBooleanValue));
            return C1717520ugd.LIZIZ(context, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060198), str2, CollectionsKt__CollectionsKt.arrayListOf(new RichTextInfo(MapsKt__MapsKt.hashMapOf(pairArr), 1, i, str3.length() + 2), new RichTextInfo(MapsKt__MapsKt.hashMapOf(TuplesKt.to("font_weight", ProfileManager.VERSION)), 2, i, str3.length() + 2)));
        }
        return new SpannableString(str2);
    }
}
