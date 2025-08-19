package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.TimeZone;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14uu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20459714uu {
    public static Keva LIZ;
    public static long LIZIZ = -1;

    static {
        PlatformAbility.LIZIZ.getAccount().LIZLLL(new InterfaceC19388710mY() { // from class: X.14ut
            @Override // X.InterfaceC19388710mY
            public final void onAccountResult(int i, boolean z, int i2, User user) {
                if (z) {
                    PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                    platformAbility.getAccount().LJIJI();
                    if (i != 1) {
                        platformAbility.getAccount().LJIILLIIL();
                        if (i != 3) {
                            platformAbility.getAccount().LJIIJ();
                            if (i != 2) {
                                return;
                            }
                        }
                    }
                    C20459714uu.LIZ();
                }
            }
        });
        LIZ();
    }

    public static void LIZ() {
        String uid = PlatformAbility.LIZIZ.getAccount().getCurUser().getUid();
        if (uid == null) {
            uid = "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CreatorFeedbackSendControl");
        sb.append(uid);
        Keva repo = Keva.getRepo(StringBuilderCache.release(sb));
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        LIZ = repo;
        LIZIZ = repo.getLong("key_send_timestamp_last", -1L);
    }

    @JvmStatic
    public static final void onCreatorSendThanksEvent() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long rawOffset = jCurrentTimeMillis - ((TimeZone.getDefault().getRawOffset() + jCurrentTimeMillis) % 86400000);
        LIZIZ = rawOffset;
        Keva keva = LIZ;
        if (keva == null) {
            Intrinsics.throwUninitializedPropertyAccessException("kevaRepo");
            keva = null;
        }
        keva.storeLong("key_send_timestamp_last", rawOffset);
    }
}
