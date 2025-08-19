package X;

import android.content.Context;
import android.os.Bundle;
import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04T5, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C04T5 implements C04NF {
    public static final C04T5 LIZ = new C04T5();
    public static final Boolean LIZIZ = C910490Zgy.LIZ.getValue();

    public final boolean LIZ() {
        return LIZIZ.booleanValue();
    }

    public static boolean LIZLLL(Bundle bundle) {
        if (bundle == null || bundle.getInt("live.intent.extra.ITEM_TYPE", 1) != 1) {
            return false;
        }
        return bundle.getBoolean("live.intent.extra.IS_PSEUDO_LIVING", false);
    }

    public final boolean LIZJ(long j, Bundle bundle) {
        return LivePlatformPlayerManager.curRoomPlayer(j, LIZLLL(bundle)).LJL(bundle);
    }

    public final boolean LIZIZ(Context context, long j, Bundle bundle) {
        Intrinsics.checkNotNullParameter(context, "context");
        return LivePlatformPlayerManager.curRoomPlayer(j, LIZLLL(bundle)).LJJLIIIJJI(context, bundle);
    }
}
