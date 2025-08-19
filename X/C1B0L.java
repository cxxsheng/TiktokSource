package X;

import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.DeduplicationOptSetting;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1B0L, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1B0L {
    public static final Set<String> LIZ = new LinkedHashSet();
    public static final Set<String> LIZIZ = new LinkedHashSet();
    public static final Set<String> LIZJ = new LinkedHashSet();
    public static final Set<String> LIZLLL = new LinkedHashSet();
    public static final C1B0M<String> LJ = new C1B0M<>(50);
    public static final Keva LJFF = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ml_video_channel_feed_show_ids", 1);
    public static final AtomicBoolean LJI = new AtomicBoolean(false);

    public static void LIZJ() {
        if (!((Boolean) DeduplicationOptSetting.LIZ.getValue()).booleanValue()) {
            return;
        }
        Keva keva = LJFF;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(AccountProxyService.userService().getCurUserId());
        sb.append("_outflow_show_ids");
        keva.storeStringSet(StringBuilderCache.release(sb), CollectionsKt___CollectionsKt.toMutableSet(CollectionsKt___CollectionsKt.toList(LJ.LIZIZ)));
    }

    public static boolean LIZ(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        return LIZJ.contains(id);
    }

    public static void LIZIZ(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        LIZ.add(id);
        LJ.LIZ(id);
    }
}
