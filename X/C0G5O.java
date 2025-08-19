package X;

import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0G5O, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0G5O {
    public static final Keva LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("repo_subtitle", 0);

    public static String LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("key_prompt_publish_");
        sb2.append(C2268221DjV.LIZ().getAccountService().getCurrentSecUserID());
        sb.append(StringBuilderCache.release(sb2));
        sb.append("_choose_slots_type");
        return StringBuilderCache.release(sb);
    }
}
