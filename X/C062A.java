package X;

import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.062A, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C062A {
    /* JADX WARN: Multi-variable type inference failed */
    public static int LIZIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("broadcast_long_press_tip_show_times");
        sb.append(((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr());
        T tLIZ = new PluginProperty(StringBuilderCache.release(sb), 0).LIZ();
        Intrinsics.checkNotNullExpressionValue(tLIZ, "getValue(...)");
        return ((Number) tLIZ).intValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean LIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(key);
        sb.append(((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr());
        T tLIZ = new PluginProperty(StringBuilderCache.release(sb), Boolean.FALSE).LIZ();
        Intrinsics.checkNotNullExpressionValue(tLIZ, "getValue(...)");
        return ((Boolean) tLIZ).booleanValue();
    }

    public static void LIZJ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(key);
        sb.append(((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr());
        String strRelease = StringBuilderCache.release(sb);
        Boolean bool = Boolean.TRUE;
        C289910BHu.LJ(new PluginProperty(strRelease, bool), bool);
    }

    public static void LIZLLL(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("broadcast_long_press_tip_show_times");
        sb.append(((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr());
        C289910BHu.LJ(new PluginProperty(StringBuilderCache.release(sb), Integer.valueOf(i)), Integer.valueOf(i));
    }
}
