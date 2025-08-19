package X;

import android.content.Context;
import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0f8k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1119910f8k {
    public static final C1119910f8k LIZ = new C1119910f8k();
    public static boolean LIZIZ;
    public static Keva LIZJ;
    public static Bundle LIZLLL;

    static {
        AccountProxyService.userService().addUserChangeListener(new IAccountUserService.IAccountUserChangeListener() { // from class: X.0f8l
            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final /* synthetic */ AccountListenerParam getListenerParam() {
                return IAccountUserService.IAccountUserChangeListener.CC.$default$getListenerParam(this);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final String getListenerTag() {
                return "CloseFriendsWidgetGuideController";
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserInfoUpdate(User user, User newUser) {
                Intrinsics.checkNotNullParameter(newUser, "newUser");
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserLogin(User user) {
                C1119910f8k.LIZJ = null;
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserLogout(User user) {
                Intrinsics.checkNotNullParameter(user, "user");
                C1119910f8k.LIZJ = null;
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserSwitched(User oldUser, User newUser) {
                Intrinsics.checkNotNullParameter(oldUser, "oldUser");
                Intrinsics.checkNotNullParameter(newUser, "newUser");
                C1119910f8k.LIZJ = null;
            }
        });
    }

    public final Keva LIZ() throws Exception {
        if (LIZJ == null) {
            synchronized (this) {
                if (LIZJ == null) {
                    LIZJ = C02ZP.LIZ.LIZ();
                }
            }
        }
        Keva keva = LIZJ;
        if (keva != null) {
            return keva;
        }
        throw new Exception("won't run");
    }

    public final void LIZIZ(int i) {
        if (C8389039k.LIZ()) {
            C2254441D5r c2254441D5r = C2254441D5r.LJII;
            ((C1D5L) c2254441D5r.LJ.getValue()).trigger();
            C2254451D5s c2254451D5s = C2254451D5s.LJII;
            ((C1D5L) c2254451D5s.LJ.getValue()).trigger();
            if (i != 0) {
                if (i == 1) {
                    ((C1D5L) c2254451D5s.LJFF.getValue()).trigger();
                    return;
                }
                return;
            }
            ((C1D5L) c2254441D5r.LJFF.getValue()).trigger();
            return;
        }
        LIZ().storeLong("close_friends_widget_last_guide_show", System.currentTimeMillis());
    }

    public final boolean LIZJ(Context context, boolean z, String enterFrom, Bundle bundle, int i) {
        boolean zLIZIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        C1119820f8b c1119820f8b = C1119820f8b.LIZ;
        c1119820f8b.getClass();
        if (!C1119820f8b.LIZLLL(context) || !C037Y.LIZ()) {
            return false;
        }
        LIZLLL = bundle;
        if (LIZIZ) {
            C1119880f8h.LIZ("CloseFriendsWidgetGuideController", "showWidgetGuide has exist", null);
            return false;
        }
        if (z) {
            if (!C8389039k.LIZ()) {
                LIZIZ(0);
            }
        } else {
            if (!c1119820f8b.LIZ(context)) {
                if (C8389039k.LIZ()) {
                    if (i == 1) {
                        zLIZIZ = C2254451D5s.LJII.LIZIZ();
                    } else {
                        zLIZIZ = C2254441D5r.LJII.LIZIZ();
                    }
                    if (zLIZIZ) {
                        LIZ.LIZIZ(i);
                    }
                } else {
                    long j = LIZ().getLong("close_friends_widget_last_guide_show", 0L);
                    if (j == 0) {
                        LIZIZ(0);
                    } else {
                        try {
                            if (System.currentTimeMillis() - j > C1119940f8n.LIZ * 24 * 60 * 60 * 1000) {
                                LIZIZ(0);
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.clo.w.gu.clo89", "neesgu", "java/lang/Exception", ProfileManager.VERSION);
                            LIZIZ(0);
                        }
                    }
                }
            }
            C1119880f8h.LIZ("CloseFriendsWidgetGuideController", "showWidgetGuide checkOpenCondition false", null);
            return false;
        }
        Bundle bundle2 = new Bundle();
        if (bundle != null) {
            bundle2.putAll(bundle);
        }
        bundle2.putBoolean("is_force_show", z);
        bundle2.putInt("param_widget_guide_type", i);
        C464620I3t.LIZ(context, bundle2, AppWidgetKey.CLOSE_FRIEND_WIDGET);
        return true;
    }
}
