package X;

import Y.AComparatorS72S0000000_19;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.homepage.touch.ab.MsgReachSideBarCleanJournalSetting;
import com.ss.android.ugc.aweme.specact.utils.SpecActUtilImpl;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Uvk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C792250Uvk {
    public static final /* synthetic */ int LIZJ = 0;
    public final String LIZ;
    public final Keva LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("message_reach_sidebar_entrance", 1);

    /* JADX WARN: Removed duplicated region for block: B:7:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<X.C786130Uls> LIZ() {
        /*
            r7 = this;
            com.bytedance.keva.Keva r2 = r7.LIZIZ
            java.lang.String r0 = "keva"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            java.lang.String r0 = "badge_show_journal"
            java.lang.String r1 = r7.LIZIZ(r0)
            java.lang.String r0 = ""
            java.lang.String r6 = r2.getString(r1, r0)
            r5 = 0
            if (r6 == 0) goto L1d
            boolean r0 = kotlin.text.StringsKt.isBlank(r6)     // Catch: java.lang.Exception -> L34
            if (r0 != 0) goto L1d
            goto L1f
        L1d:
            r0 = 1
            goto L20
        L1f:
            r0 = 0
        L20:
            if (r0 != 0) goto L53
            X.0Uvm r0 = new X.0Uvm     // Catch: java.lang.Exception -> L34
            r0.<init>()     // Catch: java.lang.Exception -> L34
            com.google.gson.Gson r1 = com.ss.android.ugc.aweme.utils.GsonUtil.getGson()     // Catch: java.lang.Exception -> L34
            java.lang.reflect.Type r0 = r0.getType()     // Catch: java.lang.Exception -> L34
            java.lang.Object r5 = r1.fromJson(r6, r0)     // Catch: java.lang.Exception -> L34
            goto L53
        L34:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.ho.tou.ut.msg10"
            java.lang.String r0 = "gbadsjou"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.String r2 = "can not read or parse data to "
            java.lang.Class<java.util.List> r0 = java.util.List.class
            java.lang.String r1 = r0.getSimpleName()
            java.lang.String r0 = ", content="
            java.lang.String r1 = O.O.C(r2, r1, r0, r6)
            java.lang.String r0 = "CommonKevaUtils"
            com.ss.android.agilelogger.ALog.w(r0, r1, r4)
        L53:
            java.util.List r5 = (java.util.List) r5
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C792250Uvk.LIZ():java.util.List");
    }

    public C792250Uvk(String str) {
        this.LIZ = str;
    }

    public final String LIZIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append(':');
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    public final void LIZJ(List<C786130Uls> list) {
        if (list == null) {
            ALog.i("MsgReachSideBarEntranceCacheUtil", "storeBadgeShowJournal: null");
            this.LIZIZ.erase(LIZIZ("badge_show_journal"));
            return;
        }
        MsgReachSideBarCleanJournalSetting.LIZ.getClass();
        C776880USt c776880USt = (C776880USt) MsgReachSideBarCleanJournalSetting.LIZJ.getValue();
        if (c776880USt == null) {
            c776880USt = new C776880USt(1209600, 10000);
        }
        long serverTime = SpecActUtilImpl.LIZIZ().getServerTime();
        if (serverTime <= 0) {
            serverTime = System.currentTimeMillis() / 1000;
        }
        long jMax = Math.max(0L, serverTime - c776880USt.LIZIZ());
        ArrayList arrayList = new ArrayList();
        for (C786130Uls c786130Uls : list) {
            if (c786130Uls.LIZJ > jMax) {
                arrayList.add(c786130Uls);
            }
        }
        int size = arrayList.size();
        Collection collectionTakeLast = arrayList;
        if (size > c776880USt.LIZ()) {
            collectionTakeLast = CollectionsKt___CollectionsKt.takeLast(CollectionsKt___CollectionsKt.sortedWith(list, new AComparatorS72S0000000_19(36)), c776880USt.LIZ());
        }
        ALog.i("MsgReachSideBarEntranceCacheUtil", "storeBadgeShowJournal: " + collectionTakeLast);
        Keva keva = this.LIZIZ;
        Intrinsics.checkNotNullExpressionValue(keva, "keva");
        String strLIZIZ = LIZIZ("badge_show_journal");
        try {
            if (collectionTakeLast == null) {
                keva.erase(strLIZIZ);
            } else {
                keva.storeString(strLIZIZ, GsonUtil.toJson(collectionTakeLast));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.tou.ut.msg10", "storeBadgeShowJournal$homepage_structure_release", "java/lang/Exception", ProfileManager.VERSION);
            ALog.w("CommonKevaUtils", "can storeGsonObject " + List.class.getSimpleName() + ", key=" + strLIZIZ, e);
        }
    }
}
