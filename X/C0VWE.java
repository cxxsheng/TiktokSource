package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0VWE, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VWE {
    public static final /* synthetic */ int LJIILIIL = 0;
    public final String LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final String LJII;
    public final String LJIIIIZZ;
    public final String LJIIIZ;
    public final String LJIIJ;
    public final String LJIIJJI;
    public final Lazy LJIIL;

    public final int LIZ() {
        return LJ().getInt(this.LJIIIZ, 0);
    }

    public final int LIZIZ() {
        return LJ().getInt(this.LJIIJ, 0);
    }

    public final int LIZJ() {
        return LJ().getInt(this.LJ, 0);
    }

    public final int LIZLLL() {
        return LJ().getInt(this.LIZLLL, 0);
    }

    public final Keva LJ() {
        return (Keva) this.LJIIL.getValue();
    }

    public final int LJI() {
        return LJ().getInt(this.LIZJ, 0);
    }

    public final long LJFF() {
        if (LJ().contains(this.LJI)) {
            return LJ().getLong(this.LJI, 0L);
        }
        return UnitUtils.day2Mill(LJ().getInt(this.LJFF, 0));
    }

    public final void LJIIIIZZ(int i) {
        LJ().storeInt(this.LJIIJ, i);
    }

    public final void LJIIIZ(int i) {
        LJ().storeInt(this.LJ, i);
    }

    public final void LJIIJ(int i) {
        LJ().storeInt(this.LIZLLL, i);
    }

    public final void LJIIJJI(long j) {
        LJ().storeLong(this.LJIIIIZZ, j);
    }

    public final void LJIIL(long j) {
        LJ().storeLong(this.LJI, j);
    }

    public final void LJIILIIL(int i) {
        LJ().storeInt(this.LIZJ, i);
    }

    public final void LJIILL(boolean z) {
        if (LJFF() == 0) {
            LJIILIIL(LJI() + 1);
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        LJIIJ(LIZLLL() + 1);
        LJIIIZ(LIZJ() + 1);
        if (z) {
            LJIIIIZZ(LIZIZ() + 1);
            LJIIJJI(jCurrentTimeMillis);
        }
        LJIILJJIL(this, CollectionsKt___CollectionsKt.plus((Collection) LJII(this), (Iterable) CollectionsKt__CollectionsJVMKt.listOf(Long.valueOf(jCurrentTimeMillis))));
        LJIIL(jCurrentTimeMillis);
    }

    public static List LJII(C0VWE c0vwe) {
        boolean z;
        List listListOf;
        String string;
        Object objCreateFailure;
        c0vwe.getClass();
        String str = "";
        String string2 = c0vwe.LJ().getString(c0vwe.LJIIJJI, "");
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        boolean z2 = true;
        if (string2.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            String string3 = c0vwe.LJ().getString(c0vwe.LJIIJJI, "");
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            listListOf = StringsKt__StringsKt.split$default((CharSequence) string3, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
        } else {
            Long lValueOf = Long.valueOf(c0vwe.LJFF());
            if (lValueOf.longValue() <= 0) {
                z2 = false;
            }
            if (!z2) {
                lValueOf = null;
            }
            if (lValueOf != null && (string = lValueOf.toString()) != null) {
                str = string;
            }
            listListOf = CollectionsKt__CollectionsJVMKt.listOf(str);
        }
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listListOf, 10));
        Iterator it = listListOf.iterator();
        while (it.hasNext()) {
            try {
                objCreateFailure = Long.valueOf(Long.parseLong((String) it.next()));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ac.mo.log47", "gtili", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            arrayList.add(objCreateFailure);
        }
        return CollectionsKt___CollectionsKt.filterNotNull(arrayList);
    }

    public static void LJIILJJIL(C0VWE c0vwe, List list) {
        c0vwe.getClass();
        Intrinsics.checkNotNullParameter(list, "list");
        c0vwe.LJ().storeString(c0vwe.LJIIJJI, CollectionsKt___CollectionsKt.joinToString$default(list, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
    }

    public C0VWE(String repoName, String type) {
        Intrinsics.checkNotNullParameter(repoName, "repoName");
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = repoName;
        this.LIZIZ = UserPublishActiveness.INVALID_VALUE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_");
        sb.append(type);
        sb.append("_period_times_");
        sb.append(repoName);
        this.LIZJ = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("key_");
        sb2.append(type);
        sb2.append("_show_counts_in_period_");
        sb2.append(repoName);
        this.LIZLLL = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("key_");
        sb3.append(type);
        sb3.append("_history_show_times_");
        sb3.append(repoName);
        this.LJ = StringBuilderCache.release(sb3);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("key_last_show_day_");
        sb4.append(repoName);
        this.LJFF = StringBuilderCache.release(sb4);
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("key_last_show_time_");
        sb5.append(repoName);
        this.LJI = StringBuilderCache.release(sb5);
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("key_last_fail_time_");
        sb6.append(repoName);
        this.LJII = StringBuilderCache.release(sb6);
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append("key_last_no_operation_time_");
        sb7.append(repoName);
        this.LJIIIIZZ = StringBuilderCache.release(sb7);
        StringBuilder sb8 = StringBuilderCache.get();
        sb8.append("key_current_fail_count_");
        sb8.append(repoName);
        this.LJIIIZ = StringBuilderCache.release(sb8);
        StringBuilder sb9 = StringBuilderCache.get();
        sb9.append("key_current_no_operation_count_");
        sb9.append(repoName);
        this.LJIIJ = StringBuilderCache.release(sb9);
        StringBuilder sb10 = StringBuilderCache.get();
        sb10.append("key_show_time_list_");
        sb10.append(repoName);
        this.LJIIJJI = StringBuilderCache.release(sb10);
        this.LJIIL = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new ALambdaS850S0100000_19(this, 379));
    }
}
