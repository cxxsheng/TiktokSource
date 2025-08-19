package X;

import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FRK, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FRK {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public static Keva LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mate_list_page_");
        sb.append(AccountProxyService.userService().getCurUserId());
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo(StringBuilderCache.release(sb), 1);
    }

    public C0FRK(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZ = scene;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hint_show_count_");
        sb.append(scene);
        this.LIZIZ = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("hint_close_count_");
        sb2.append(scene);
        this.LIZJ = StringBuilderCache.release(sb2);
    }
}
