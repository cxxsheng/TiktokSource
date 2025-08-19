package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.common.utils.UExKt;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMAbAIChatFoundationSetting;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserExtKt;
import com.ss.android.ugc.aweme.im.search.utils.SearchUtils;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0y7Z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1849540y7Z {
    public static final ConcurrentHashMap<String, IMUser> LIZ = new ConcurrentHashMap<>();

    public static List LIZJ() {
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DROP TABLE IF EXISTS ");
        sb.append("fts_contact_index_table");
        arrayList.add(StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("DROP TABLE IF EXISTS ");
        sb2.append("fts_contact_index_table");
        sb2.append("_content");
        arrayList.add(StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("DROP TABLE IF EXISTS ");
        sb3.append("fts_contact_index_table");
        sb3.append("_docsize");
        arrayList.add(StringBuilderCache.release(sb3));
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("DROP TABLE IF EXISTS ");
        sb4.append("fts_contact_index_table");
        sb4.append("_segdir");
        arrayList.add(StringBuilderCache.release(sb4));
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("DROP TABLE IF EXISTS ");
        sb5.append("fts_contact_index_table");
        sb5.append("_segments");
        arrayList.add(StringBuilderCache.release(sb5));
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("DROP TABLE IF EXISTS ");
        sb6.append("fts_contact_index_table");
        sb6.append("_stat");
        arrayList.add(StringBuilderCache.release(sb6));
        arrayList.add("CREATE VIRTUAL TABLE IF NOT EXISTS fts_contact_index_table USING fts4(tokenize=mmicu,fts_remark_name,fts_nick_name,fts_dy_id);");
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0204 A[EDGE_INSN: B:79:0x0204->B:59:0x0204 BREAK  A[LOOP:0: B:3:0x000a->B:81:?], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJII() {
        /*
            Method dump skipped, instructions count: 560
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1849540y7Z.LJII():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0114  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.List LJFF(java.lang.String r14) {
        /*
            Method dump skipped, instructions count: 435
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1849540y7Z.LJFF(java.lang.String):java.util.List");
    }

    @JvmStatic
    public static final boolean LIZ(String str, List list) {
        if (list == null || str == null) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (StringsKt__StringsJVMKt.startsWith((String) it.next(), str, true)) {
                return true;
            }
        }
        return false;
    }

    public static int LJIIIIZZ(C1857240yJz c1857240yJz, String str) {
        IMUser iMUser;
        String strLIZJ;
        IMUser iMUser2;
        IMUser iMUser3;
        IMConversation iMConversation;
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        int i = c1857240yJz.LJFF;
        if (i == 0 ? (iMUser = c1857240yJz.LJI) == null || (strLIZJ = UExKt.LIZJ(iMUser)) == null : i == 1 ? (iMUser2 = c1857240yJz.LJI) == null || (strLIZJ = iMUser2.getNickName()) == null : i == 2 ? (iMUser3 = c1857240yJz.LJI) == null || (strLIZJ = iMUser3.getUniqueId()) == null : i == 3 || i != 4 || (iMConversation = c1857240yJz.LJII) == null || (strLIZJ = iMConversation.getConversationName()) == null) {
            strLIZJ = "";
        }
        Intrinsics.checkNotNull(str);
        int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) strLIZJ, str, 0, false, 6, (Object) null);
        if (iIndexOf$default == 0) {
            if (C194978119x.LJIIIZ(str.charAt(0))) {
                return -1;
            }
        } else if (iIndexOf$default <= -1) {
            try {
                String strSubstring = str.substring(0);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                String lowerCase = strSubstring.toLowerCase();
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                ArrayList arrayList = new ArrayList();
                AbstractC2405611Izc.LIZ(0, lowerCase, arrayList, new ArrayList());
                if (!arrayList.isEmpty()) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        int iLIZJ = C1849300y7B.LIZJ(strLIZJ, 0, (ArrayList) it.next());
                        if (iLIZJ >= 0) {
                            return iLIZJ;
                        }
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sea.con29.fts", "upos", "java/lang/Exception", ProfileManager.VERSION);
                C559630LqQ.LJI(e, false, false, 14);
            }
            return c1857240yJz.LJIIJJI;
        }
        return iIndexOf$default;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00a1 A[PHI: r4
      0x00a1: PHI (r4v5 java.lang.Iterable) = (r4v3 java.lang.Iterable), (r4v7 java.lang.Iterable) binds: [B:21:0x007c, B:19:0x0076] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.List LIZIZ(java.util.ArrayList r8, boolean r9) {
        /*
            Method dump skipped, instructions count: 317
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1849540y7Z.LIZIZ(java.util.ArrayList, boolean):java.util.List");
    }

    public static boolean LJI(IMUser iMUser, boolean z, Conversation conversation) {
        if (z && ConversationExtKt.LLJJJIL(iMUser) && IMAbAIChatFoundationSetting.LIZ()) {
            return true;
        }
        if (conversation == null) {
            if (IMUserExtKt.LJFF(iMUser, false) && C1754270vdu.LJ().isBlockSingleFormatChat()) {
                return true;
            }
            return false;
        }
        return C1754270vdu.LJ().shouldBlockFormatEntry(conversation);
    }

    public static void LIZLLL(C20446014sh c20446014sh, int i, int i2) {
        SearchUtils.LJIIIZ("FTSContactDao onUpgrade oldVersion = " + i + ", newVersion = " + i2);
        if (i <= 19) {
            Iterator it = ((ArrayList) LIZJ()).iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                if (c20446014sh != null) {
                    c20446014sh.execSQL(str);
                }
            }
            Iterator it2 = new ArrayList().iterator();
            while (it2.hasNext()) {
                String str2 = (String) it2.next();
                if (c20446014sh != null) {
                    c20446014sh.execSQL(str2);
                }
            }
        } else if (i > 29) {
            return;
        }
        if (c20446014sh != null) {
            try {
                c20446014sh.execSQL("drop trigger user_bu");
                c20446014sh.execSQL("drop trigger user_bd");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sea.con29.fts", "oupg", "java/lang/Exception", ProfileManager.VERSION);
                IMLog.e(e);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01cd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.List LJ(java.lang.String r17, boolean r18, boolean r19, boolean r20, int r21) {
        /*
            Method dump skipped, instructions count: 519
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1849540y7Z.LJ(java.lang.String, boolean, boolean, boolean, int):java.util.List");
    }
}
