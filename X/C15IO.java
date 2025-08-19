package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;

/* renamed from: X.15IO, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15IO {
    public static final /* synthetic */ int LIZ = 0;

    public static Keva LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("push_show_frequency_control_name");
        sb.append(PlatformAbility.LIZIZ.getAccount().getCurUserId());
        return Keva.getRepo(StringBuilderCache.release(sb));
    }

    public static void LIZIZ(boolean z) {
        long jLongValue;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Long lLIZIZ = ((C20433714qi) C1730050v0q.LIZ()).LIZIZ();
        if (lLIZIZ != null) {
            jLongValue = lLIZIZ.longValue();
        } else {
            jLongValue = 0;
        }
        String strLJIIJJI = GsonUtil.LJIIJJI(new C15IP(jCurrentTimeMillis + jLongValue, z));
        Keva kevaLIZ = LIZ();
        if (kevaLIZ != null) {
            kevaLIZ.storeString("push_show_frequency_control_key", strLJIIJJI);
        }
    }
}
