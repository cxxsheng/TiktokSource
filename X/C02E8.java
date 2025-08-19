package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02E8, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02E8 {
    public final String LIZ;
    public final Map<String, Function1<Aweme, Object>> LIZIZ;
    public final String LIZJ;

    public C02E8(Map map) {
        Intrinsics.checkNotNullParameter(map, "map");
        this.LIZ = "ab_repo_cold_boot";
        this.LIZIZ = map;
        this.LIZJ = "first_unread_";
    }

    public final String LIZIZ(String originKey) {
        Intrinsics.checkNotNullParameter(originKey, "originKey");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZJ);
        sb.append(originKey);
        return StringBuilderCache.release(sb);
    }

    public final Object LIZ(Class c, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(c, "c");
        try {
            if (Intrinsics.areEqual(c, String.class)) {
                String string = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo(this.LIZ, 1).getString(LIZIZ(key), "");
                if (string == null) {
                    return null;
                }
                return string;
            }
            if (Intrinsics.areEqual(c, Integer.TYPE)) {
                return Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo(this.LIZ, 1).getInt(LIZIZ(key), 0));
            }
            if (Intrinsics.areEqual(c, Long.TYPE)) {
                return Long.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo(this.LIZ, 1).getLong(LIZIZ(key), 0L));
            }
            if (!Intrinsics.areEqual(c, Boolean.TYPE)) {
                return null;
            }
            return Boolean.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo(this.LIZ, 1).getBoolean(LIZIZ(key), false));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.pla1.bu.exp2.loa.BaseFeedInfoLoader", "gval2", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                return null;
            }
            return objCreateFailure;
        }
    }
}
