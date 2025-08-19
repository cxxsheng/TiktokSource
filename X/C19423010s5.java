package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10s5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19423010s5 {
    public static final int LIZLLL = C163700dE.LIZJ;
    public static final int LJ = C163700dE.LIZIZ;
    public static final int LJFF = 1;
    public static String LJI = AccountProxyService.userService().getCurUserId();
    public static C19423010s5 LJII;
    public final Set<String> LIZ;
    public String LIZIZ;
    public final Keva LIZJ;

    public C19423010s5() {
        new LinkedHashSet();
        this.LIZ = new LinkedHashSet();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ReduceRecommendNewKeva");
        sb.append(LJI);
        Keva repo = Keva.getRepo(StringBuilderCache.release(sb));
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        this.LIZJ = repo;
    }

    public final boolean LIZ() {
        if (this.LIZJ.getInt(new SimpleDateFormat("yyyy-MM-dd").format(Calendar.getInstance().getTime()), 0) >= LJFF || this.LIZJ.getInt("SHOWN_TIMES", 0) >= LJ || LIZJ() < C163700dE.LIZ) {
            return false;
        }
        this.LIZIZ = "2";
        return true;
    }

    public final void LIZIZ() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.LIZJ.contains("FIRST_SHOW_DIALOG") && jCurrentTimeMillis > this.LIZJ.getLong("FIRST_SHOW_DIALOG", 0L) + TimeUnit.SECONDS.toMillis(LIZLLL)) {
            LJ();
        }
    }

    public final int LIZJ() {
        String str = new SimpleDateFormat("yyyy-MM-dd").format(Calendar.getInstance().getTime());
        Keva keva = this.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TODAY_DISLIKE_TIMES");
        sb.append(str);
        return keva.getInt(StringBuilderCache.release(sb), 0);
    }

    public final int LIZLLL() {
        String str = new SimpleDateFormat("yyyy-MM-dd").format(Calendar.getInstance().getTime());
        Keva keva = this.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TODAY_MOB_TIMES");
        sb.append(str);
        return keva.getInt(StringBuilderCache.release(sb), 0);
    }

    public final void LJFF() {
        String str = new SimpleDateFormat("yyyy-MM-dd").format(Calendar.getInstance().getTime());
        Keva keva = this.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TODAY_DISLIKE_TIMES");
        sb.append(str);
        keva.storeInt(StringBuilderCache.release(sb), LIZJ() + 1);
    }

    public final void LJ() {
        this.LIZJ.erase("SKIP_TIMES");
        this.LIZJ.erase("SHOWN_TIMES");
        this.LIZJ.erase("CONTINUOUS_CLOSE_DIALOG");
        this.LIZJ.erase("FIRST_SHOW_DIALOG");
        this.LIZJ.erase("TODAY_DISLIKE_TIMES");
        this.LIZJ.erase("TODAY_FOLLOW_TIMES");
        this.LIZJ.erase("TODAY_MOB_TIMES");
        this.LIZJ.erase("REDUCE_RECOMMEND_TIMES");
        String str = new SimpleDateFormat("yyyy-MM-dd").format(Calendar.getInstance().getTime());
        this.LIZJ.erase(str);
        Keva keva = this.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TODAY_DISLIKE_TIMES");
        sb.append(str);
        keva.erase(StringBuilderCache.release(sb));
    }

    public final void LJI(String str) {
        if (str != null && !this.LIZ.contains(str)) {
            this.LIZ.add(str);
            String str2 = new SimpleDateFormat("yyyy-MM-dd").format(Calendar.getInstance().getTime());
            Keva keva = this.LIZJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("TODAY_FOLLOW_TIMES");
            sb.append(str2);
            String strRelease = StringBuilderCache.release(sb);
            String str3 = new SimpleDateFormat("yyyy-MM-dd").format(Calendar.getInstance().getTime());
            Keva keva2 = this.LIZJ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("TODAY_FOLLOW_TIMES");
            sb2.append(str3);
            keva.storeInt(strRelease, keva2.getInt(StringBuilderCache.release(sb2), 0) + 1);
            this.LIZJ.storeInt(new SimpleDateFormat("yyyy-MM-dd").format(Calendar.getInstance().getTime()), LJFF);
        }
    }
}
