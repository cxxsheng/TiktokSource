package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.emoji.mob.EmojiBusinessMobHelper;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vJJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1741500vJJ {
    public long LIZIZ;
    public long LIZJ;
    public String LJFF;
    public int LIZLLL = -1;
    public int LJ = -1;
    public final long LIZ = System.currentTimeMillis();

    public final void LIZ() {
        this.LIZJ = System.currentTimeMillis();
    }

    public final void LIZJ() {
        this.LIZIZ = System.currentTimeMillis();
    }

    public final void LIZIZ(String event, String str, boolean z) {
        Intrinsics.checkNotNullParameter(event, "event");
        long jCurrentTimeMillis = System.currentTimeMillis();
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        C1849320y7D c1849320y7DLJI = platformAbility.getMobEvent().LJI();
        c1849320y7DLJI.LJIJJLI(this.LIZIZ - this.LIZ, "pre_fetch_cost");
        c1849320y7DLJI.LJIJJLI(this.LIZJ - this.LIZIZ, "network_cost");
        c1849320y7DLJI.LJIJJLI(jCurrentTimeMillis - this.LIZJ, "local_handle_cost");
        c1849320y7DLJI.LJIJJLI(jCurrentTimeMillis - this.LIZ, "total_duration");
        c1849320y7DLJI.LJIL(z ? 1 : 0, "success");
        if (!z && str != null && str.length() != 0) {
            c1849320y7DLJI.LJJIFFI(MiPushCommandMessage.KEY_REASON, str);
        }
        int i = this.LIZLLL;
        if (i > 0) {
            Lazy lazy = EmojiBusinessMobHelper.LIZ;
            c1849320y7DLJI.LJJIFFI("emoji_type", EmojiBusinessMobHelper.LJFF(i, null, Integer.valueOf(this.LJ)));
        }
        if (IMExtensionsKt.isNonNullOrEmpty(this.LJFF)) {
            c1849320y7DLJI.LJJIFFI("request_tag", this.LJFF);
        }
        platformAbility.getMobEvent().onEventV3(event, c1849320y7DLJI.builder());
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this);
        sb.append(", reportMs: ");
        sb.append(jCurrentTimeMillis);
        sb.append(", success: ");
        sb.append(z);
        sb.append(", startQueueMs = ");
        sb.append(this.LIZ);
        sb.append(", startFetchMs = ");
        sb.append(this.LIZIZ);
        sb.append(", finishFetchMs = ");
        sb.append(this.LIZJ);
        sb.append(", ");
        CrashlyticsWrapper.log("ApiFetchReporter", StringBuilderCache.release(sb));
    }
}
