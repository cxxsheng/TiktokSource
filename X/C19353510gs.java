package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.framework.storage.util.SceneType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10gs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19353510gs {
    public static final /* synthetic */ int LIZ = 0;

    public static Keva LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetch_basic_user_");
        sb.append(AccountProxyService.userService().getCurSecUserId());
        Keva repo = Keva.getRepo(StringBuilderCache.release(sb));
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        return repo;
    }

    public static boolean LIZIZ(SceneType sceneType) {
        Intrinsics.checkNotNullParameter(sceneType, "sceneType");
        int followerCount = AccountProxyService.userService().getCurUser().getFollowerCount();
        Keva kevaLIZ = LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("history_count_");
        sb.append(sceneType);
        if (kevaLIZ.getInt(StringBuilderCache.release(sb), 0) < followerCount) {
            Keva kevaLIZ2 = LIZ();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("history_count_");
            sb2.append(sceneType);
            kevaLIZ2.storeInt(StringBuilderCache.release(sb2), followerCount);
        }
        Keva kevaLIZ3 = LIZ();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("history_count_");
        sb3.append(sceneType);
        int i = kevaLIZ3.getInt(StringBuilderCache.release(sb3), 0);
        AnonymousClass0119.LIZ.getClass();
        if (i > AnonymousClass0119.LIZIZ) {
            return false;
        }
        return true;
    }

    public static void LIZJ(boolean z, SceneType sceneType, String secUid) {
        Intrinsics.checkNotNullParameter(sceneType, "sceneType");
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetch_basic_user_");
        sb.append(secUid);
        Keva repo = Keva.getRepo(StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("is_last_full_failed_");
        sb2.append(sceneType);
        repo.storeBoolean(StringBuilderCache.release(sb2), z);
    }
}
