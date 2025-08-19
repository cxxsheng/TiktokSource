package com.bytedance.android.gamecp_business_impl.service.commentlynx.utils;

import X.C1034630cvC;
import X.C12IY;
import android.util.LruCache;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import java.util.HashSet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class GamePromoteKeva {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(3));

    public static Keva LIZIZ() {
        return (Keva) LIZ.getValue();
    }

    public static boolean LIZJ(String str) {
        if (str == null) {
            return true;
        }
        String curUserId = AccountProxyService.userService().getCurUserId();
        Keva kevaLIZIZ = LIZIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("comment_close#");
        sb.append(curUserId);
        sb.append('#');
        sb.append(str);
        return kevaLIZIZ.getBoolean(StringBuilderCache.release(sb), false);
    }

    public static boolean LIZLLL(String aid) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        LruCache<String, C1034630cvC> lruCache = C12IY.LIZ;
        HashSet<String> hashSet = C12IY.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(AccountProxyService.userService().getCurUserId());
        sb.append('#');
        sb.append(aid);
        if (hashSet.contains(StringBuilderCache.release(sb))) {
            return false;
        }
        return LIZIZ().getStringSet("comment_has_show", SetsKt__SetsKt.emptySet()).contains(aid);
    }

    public static String LIZ(String str, String str2, boolean z) {
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("show_times_personal_scene#");
            sb.append(str2);
            sb.append('#');
            sb.append(str);
            return StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("show_times_other_scene#");
        sb2.append(str2);
        sb2.append('#');
        sb2.append(str);
        return StringBuilderCache.release(sb2);
    }
}
