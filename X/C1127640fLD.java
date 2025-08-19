package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import java.util.List;
import java.util.Set;
import kotlin.collections.ArraysKt___ArraysKt;

/* renamed from: X.0fLD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1127640fLD {
    public static final Keva LIZ;
    public static List<String> LIZIZ;
    public static Set<C1127460fKv> LIZJ;
    public static final String LIZLLL;

    public static Set LIZ() {
        String str = LIZLLL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getAllowanceWhitelist: whitelist=");
        sb.append(LIZIZ);
        ALog.d(str, StringBuilderCache.release(sb));
        return LIZJ;
    }

    static {
        List<String> list;
        Keva repo = Keva.getRepo("pendant_show_page_repo");
        LIZ = repo;
        LIZLLL = "PendantShowPageServiceImpl";
        String[] stringArray = repo.getStringArray("key_showlist", new String[]{"feed_recommend", "feed_follow", "familiar_tab", "video_detail", "search_general", "search_video", "search_live", "feed_nearby"});
        if (stringArray != null) {
            list = ArraysKt___ArraysKt.toList(stringArray);
        } else {
            list = null;
        }
        LIZIZ = list;
        LIZJ = LIZJ(list);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("init, pageWhitelist=");
        sb.append(LIZIZ);
        ALog.d("PendantShowPageServiceImpl", StringBuilderCache.release(sb));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:4:0x000c A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZIZ(java.lang.String r1) {
        /*
            java.lang.String r0 = "pageName"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            int r0 = r1.hashCode()
            switch(r0) {
                case -2144532773: goto L2e;
                case 484140402: goto L23;
                case 703616064: goto L18;
                case 749929307: goto Ld;
                default: goto Lc;
            }
        Lc:
            return r1
        Ld:
            java.lang.String r0 = "feed_recommend"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto Lc
            java.lang.String r1 = "homepage_hot"
            return r1
        L18:
            java.lang.String r0 = "feed_nearby"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto Lc
            java.lang.String r1 = "homepage_fresh"
            return r1
        L23:
            java.lang.String r0 = "feed_follow"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto Lc
            java.lang.String r1 = "homepage_follow"
            return r1
        L2e:
            java.lang.String r0 = "familiar_tab"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto Lc
            java.lang.String r1 = "homepage_familiar"
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1127640fLD.LIZIZ(java.lang.String):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x006b A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.Set LIZJ(java.util.List r13) {
        /*
            Method dump skipped, instructions count: 410
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1127640fLD.LIZJ(java.util.List):java.util.Set");
    }
}
