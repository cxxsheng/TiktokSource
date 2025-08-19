package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.IMGroupChainsSettings;
import com.ss.android.ugc.aweme.im.sdk.chat.model.GroupChainsContent;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0Mkx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C581720Mkx {
    public static final String LIZJ(GroupChainsContent groupChainsContent) {
        String string;
        StringBuilder sb = new StringBuilder();
        String chainsAdditionInfo = groupChainsContent.getChainsAdditionInfo();
        if (chainsAdditionInfo != null) {
            string = StringsKt__StringsKt.trim((CharSequence) chainsAdditionInfo).toString();
        } else {
            string = null;
        }
        LIZ(sb, string, "\n");
        String string2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        return string2;
    }

    public static String LJFF(GroupChainsContent groupChainsContent) {
        Intrinsics.checkNotNullParameter(groupChainsContent, "<this>");
        return new Regex("\n").replace(new Regex("\r").replace(LJ(groupChainsContent, -1), " "), " ");
    }

    public static final String LIZLLL(GroupChainsContent groupChainsContent) {
        String string;
        StringBuilder sb = new StringBuilder();
        String chainsDescription = groupChainsContent.getChainsDescription();
        String string2 = null;
        if (chainsDescription != null) {
            string = StringsKt__StringsKt.trim((CharSequence) chainsDescription).toString();
        } else {
            string = null;
        }
        LIZ(sb, string, "\n");
        if (StringExtKt.isNotNullOrEmpty(groupChainsContent.getChainsExample())) {
            String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f1140b4);
            Intrinsics.checkNotNullExpressionValue(strLJFF, "getString(...)");
            Object[] objArr = new Object[1];
            String chainsExample = groupChainsContent.getChainsExample();
            if (chainsExample != null) {
                string2 = StringsKt__StringsKt.trim((CharSequence) chainsExample).toString();
            }
            objArr[0] = string2;
            String str = String.format(strLJFF, Arrays.copyOf(objArr, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            LIZ(sb, str, "\n");
        }
        String string3 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
        return string3;
    }

    public static final boolean LJI(C1731270v2o c1731270v2o) {
        boolean z;
        Intrinsics.checkNotNullParameter(c1731270v2o, "<this>");
        long serverTime = PlatformAbility.LIZIZ.getSpecAct().getServerTime();
        long jLIZJ = serverTime - c1731270v2o.LIZJ();
        int iIntValue = ((Number) IMGroupChainsSettings.LIZLLL.getValue()).intValue();
        if (c1731270v2o.LIZJ() > 0 && jLIZJ > iIntValue) {
            z = true;
        } else {
            z = false;
        }
        IMModuleTag iMModuleTag = IMModuleTag.GROUP_CHAINS;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isExpired : ");
        sb.append(z);
        sb.append("  chains_id: ");
        sb.append(c1731270v2o.LIZIZ());
        sb.append(" duration: ");
        sb.append(jLIZJ);
        sb.append(" expireTime:");
        sb.append(iIntValue);
        sb.append(" serverTime : ");
        sb.append(serverTime);
        sb.append(" lastUpdateTime : ");
        sb.append(c1731270v2o.LIZJ());
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        return z;
    }

    public static final String LJ(GroupChainsContent groupChainsContent, int i) {
        Intrinsics.checkNotNullParameter(groupChainsContent, "<this>");
        StringBuilder sb = new StringBuilder();
        String strLIZLLL = LIZLLL(groupChainsContent);
        String strLIZIZ = LIZIZ(groupChainsContent, false, null, i, 3);
        String strLIZJ = LIZJ(groupChainsContent);
        LIZ(sb, strLIZLLL, "\n\n");
        LIZ(sb, strLIZIZ, "\n\n");
        LIZ(sb, strLIZJ, "\n\n");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static final void LIZ(StringBuilder sb, String str, String str2) {
        if (str != null && str.length() != 0) {
            if (sb.length() > 0) {
                sb.append(str2);
            }
            sb.append(str);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00dd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZIZ(com.ss.android.ugc.aweme.im.sdk.chat.model.GroupChainsContent r9, boolean r10, java.lang.String r11, int r12, int r13) {
        /*
            r0 = r13 & 1
            r8 = 0
            if (r0 == 0) goto L6
            r10 = 0
        L6:
            r0 = r13 & 2
            if (r0 == 0) goto Lc
            java.lang.String r11 = ""
        Lc:
            r0 = r13 & 4
            if (r0 == 0) goto L11
            r12 = -1
        L11:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.util.List r7 = r9.getChainsEntryList()
            if (r7 == 0) goto Lc9
            r4 = 0
            if (r10 == 0) goto La3
            int r1 = r7.size()
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.im.abtest.IMGroupChainsSettings.LJ
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            if (r1 <= r0) goto La3
            java.util.Iterator r2 = r7.iterator()
        L35:
            boolean r0 = r2.hasNext()
            r6 = 1
            if (r0 == 0) goto La3
            java.lang.Object r1 = r2.next()
            r0 = r1
            com.ss.android.ugc.aweme.im.sdk.chat.model.GroupChainsItem r0 = (com.ss.android.ugc.aweme.im.sdk.chat.model.GroupChainsItem) r0
            java.lang.String r0 = r0.getUid()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r11)
            r0 = r0 ^ 1
            if (r0 == 0) goto L35
            if (r1 == 0) goto La3
            java.util.Iterator r2 = r7.iterator()
        L55:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto La3
            java.lang.Object r1 = r2.next()
            r0 = r1
            com.ss.android.ugc.aweme.im.sdk.chat.model.GroupChainsItem r0 = (com.ss.android.ugc.aweme.im.sdk.chat.model.GroupChainsItem) r0
            java.lang.String r0 = r0.getUid()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r11)
            if (r0 == 0) goto L55
            if (r1 == 0) goto La3
            java.lang.String r0 = "$_FOLD_$"
            r5.append(r0)
        L73:
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Iterator r2 = r7.iterator()
        L7c:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto Ld3
            java.lang.Object r1 = r2.next()
            r0 = r1
            com.ss.android.ugc.aweme.im.sdk.chat.model.GroupChainsItem r0 = (com.ss.android.ugc.aweme.im.sdk.chat.model.GroupChainsItem) r0
            java.lang.String r0 = r0.getText()
            if (r0 == 0) goto La1
            java.lang.CharSequence r0 = kotlin.text.StringsKt.trim(r0)
            java.lang.String r0 = r0.toString()
        L97:
            boolean r0 = com.ss.android.ugc.aweme.utils.StringExtKt.isNotNullOrEmpty(r0)
            if (r0 == 0) goto L7c
            r3.add(r1)
            goto L7c
        La1:
            r0 = r4
            goto L97
        La3:
            r6 = 0
            goto L73
        La5:
            java.lang.StringBuilder r4 = com.bytedance.memoryx.StringBuilderCache.get()
            r4.append(r1)
            java.lang.String r0 = ". "
            r4.append(r0)
            java.lang.String r0 = r2.getText()
            r4.append(r0)
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r4)
            java.lang.String r0 = "\n"
            LIZ(r5, r2, r0)
            if (r12 <= 0) goto Lf6
            int r0 = r5.length()
            if (r0 < r12) goto Lf6
        Lc9:
            java.lang.String r1 = r5.toString()
            java.lang.String r0 = "toString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            return r1
        Ld3:
            java.util.Iterator r3 = r3.iterator()
        Ld7:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto Lc9
            java.lang.Object r2 = r3.next()
            int r1 = r8 + 1
            if (r8 >= 0) goto Le8
            kotlin.collections.CollectionsKt.throwIndexOverflow()
        Le8:
            com.ss.android.ugc.aweme.im.sdk.chat.model.GroupChainsItem r2 = (com.ss.android.ugc.aweme.im.sdk.chat.model.GroupChainsItem) r2
            if (r6 == 0) goto La5
            java.lang.String r0 = r2.getUid()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r11)
            if (r0 != 0) goto La5
        Lf6:
            r8 = r1
            goto Ld7
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C581720Mkx.LIZIZ(com.ss.android.ugc.aweme.im.sdk.chat.model.GroupChainsContent, boolean, java.lang.String, int, int):java.lang.String");
    }
}
