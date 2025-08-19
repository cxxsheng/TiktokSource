package X;

import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.feed.danmaku.utils.DanmakuArchiveVideoUtil$showArchivePopup$2;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;

/* renamed from: X.0X9d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C848220X9d {
    public static final Keva LIZ;
    public static final C848210X9c LIZIZ;

    static {
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("danmaku_archive_video", 0);
        Intrinsics.checkNotNullExpressionValue(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo, "getRepo(...)");
        LIZ = kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo;
        LIZIZ = new C848210X9c(0);
    }

    public static Object LIZ(FragmentActivity fragmentActivity, boolean z, Continuation continuation) {
        return BuildersKt.withContext(Dispatchers.getMain().getImmediate(), new DanmakuArchiveVideoUtil$showArchivePopup$2(fragmentActivity, z, null), continuation);
    }
}
