package X;

import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.utils.DateUtils;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* renamed from: X.0UpK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C788270UpK {
    public final Keva LIZ;
    public final Keva LIZIZ;
    public final Keva LIZJ;
    public long LIZLLL;
    public final Map<String, String> LJ;
    public final Map<String, String> LJFF;

    public C788270UpK() {
        Map<String, ?> all;
        Map<String, ?> all2;
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("today_recommend_history_keva", 1);
        Intrinsics.checkNotNullExpressionValue(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo, "getRepo(...)");
        this.LIZ = kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo;
        Keva repo = Keva.getRepo("yesterday_recommend_history_keva");
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        this.LIZIZ = repo;
        Keva repo2 = Keva.getRepo("timestamp_recommend_history_keva");
        Intrinsics.checkNotNullExpressionValue(repo2, "getRepo(...)");
        this.LIZJ = repo2;
        this.LIZLLL = repo2.getLong("today_timeStamp", Long.MIN_VALUE);
        System.currentTimeMillis();
        if (kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.getAll() == null) {
            all = new LinkedHashMap<>();
        } else {
            all = kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.getAll();
        }
        if (repo.getAll() == null) {
            all2 = new LinkedHashMap<>();
        } else {
            all2 = repo.getAll();
        }
        System.currentTimeMillis();
        Intrinsics.checkNotNull(all, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.String>");
        this.LJ = TypeIntrinsics.asMutableMap(all);
        Intrinsics.checkNotNull(all2, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.String>");
        this.LJFF = TypeIntrinsics.asMutableMap(all2);
    }

    public final void LIZ() {
        System.currentTimeMillis();
        if (this.LIZLLL == Long.MIN_VALUE || this.LJ.isEmpty()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.LIZLLL = jCurrentTimeMillis;
            this.LIZJ.storeLong("today_timeStamp", jCurrentTimeMillis);
        }
        if (DateUtils.isSameDay(this.LIZLLL)) {
            if (this.LJ.size() > 1000) {
                this.LJ.clear();
                this.LIZ.clear();
            }
        } else if (DateUtils.isYesterday(this.LIZLLL)) {
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            this.LIZLLL = jCurrentTimeMillis2;
            this.LIZJ.storeLong("today_timeStamp", jCurrentTimeMillis2);
            this.LJFF.clear();
            this.LJFF.putAll(this.LJ);
            this.LJ.clear();
            this.LIZIZ.clear();
            this.LIZ.clear();
            for (String str : this.LJFF.keySet()) {
                this.LIZIZ.storeString(str, this.LJFF.get(str));
            }
        } else {
            long jCurrentTimeMillis3 = System.currentTimeMillis();
            this.LIZLLL = jCurrentTimeMillis3;
            this.LIZJ.storeLong("today_timeStamp", jCurrentTimeMillis3);
            this.LJFF.clear();
            this.LJ.clear();
            this.LIZIZ.clear();
            this.LIZ.clear();
        }
        System.currentTimeMillis();
    }
}
