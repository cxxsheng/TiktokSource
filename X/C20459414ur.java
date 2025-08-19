package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14ur, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20459414ur {
    public static Keva LIZ;

    static {
        int i = C01GT.LIZ;
        PlatformAbility.LIZIZ.getAccount().LIZLLL(new InterfaceC19388710mY() { // from class: X.14us
            @Override // X.InterfaceC19388710mY
            public final void onAccountResult(int i2, boolean z, int i3, User user) {
                if (z) {
                    PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                    platformAbility.getAccount().LJIJI();
                    if (i2 != 1) {
                        platformAbility.getAccount().LJIILLIIL();
                        if (i2 != 3) {
                            platformAbility.getAccount().LJIIJ();
                            if (i2 != 2) {
                                return;
                            }
                        }
                    }
                    C20459414ur.LIZ();
                }
            }
        });
        LIZ();
    }

    @JvmStatic
    public static final void onCreatorSendThanksEvent() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Keva keva = LIZ;
        if (keva == null) {
            Intrinsics.throwUninitializedPropertyAccessException("kevaRepo");
            keva = null;
        }
        keva.storeLong("key_creator_send_last", jCurrentTimeMillis);
    }

    public static void LIZ() {
        String uid = PlatformAbility.LIZIZ.getAccount().getCurUser().getUid();
        if (uid == null) {
            uid = "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CreatorFeedbackEntranceControl");
        sb.append(uid);
        Keva repo = Keva.getRepo(StringBuilderCache.release(sb));
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        LIZ = repo;
        Keva keva = null;
        repo.getLong("key_creator_send_last", -1L);
        Keva keva2 = LIZ;
        if (keva2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("kevaRepo");
        } else {
            keva = keva2;
        }
        keva.getLong("key_judge_guide_last", -1L);
    }
}
