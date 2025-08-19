package X;

import Y.AConsumerS100S0100000_13;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.business.desktopfriendpage.IMWidgetManager;
import com.ss.android.ugc.aweme.im.sdk.topk.TopKFriendsManager;
import com.ss.android.ugc.aweme.im.service.IIMMainProxy;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.profile.model.User;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LjL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C555240LjL {
    public final InterfaceC552700LfF LIZ;
    public final Lazy LIZIZ;
    public final ConcurrentHashMap<String, Long> LIZJ;
    public long LIZLLL;
    public Boolean LJ;

    public final void LIZIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("refreshWidgetOnStateChange:");
        sb.append(str);
        IMLog.i(StringBuilderCache.release(sb));
        this.LIZ.LIZIZ(str);
    }

    public final void LIZJ(String secUid) {
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        this.LIZJ.put(secUid, Long.valueOf(System.currentTimeMillis()));
    }

    public final boolean LIZ(String str) {
        long jLongValue;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (str == null) {
            jLongValue = System.currentTimeMillis();
        } else {
            Long l = this.LIZJ.get(str);
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = 0;
            }
        }
        if (jCurrentTimeMillis - jLongValue >= ((Number) this.LIZIZ.getValue()).intValue()) {
            return true;
        }
        return false;
    }

    public C555240LjL(IMWidgetManager iWidgetManager, boolean z) {
        Intrinsics.checkNotNullParameter(iWidgetManager, "iWidgetManager");
        this.LIZ = iWidgetManager;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(237));
        this.LIZJ = new ConcurrentHashMap<>();
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        this.LJ = Boolean.valueOf(platformAbility.getSecurityCompliance().isTeenModeON());
        if (z) {
            platformAbility.getAccount().LJIJJ(new InterfaceC19389010mb() { // from class: X.0LjN
                @Override // X.InterfaceC19389010mb
                public final String getListenerTag() {
                    return "IMFriendsWidgetStateManager";
                }

                @Override // X.InterfaceC19389010mb
                public final void onUserInfoUpdate(User user, User newUser) {
                    Intrinsics.checkNotNullParameter(newUser, "newUser");
                }

                @Override // X.InterfaceC19389010mb
                public final void onUserLogin(User user) {
                    boolean z2 = C194800iF.LIZ;
                    if (!C194800iF.LIZ) {
                        this.a.LIZIZ("user_login");
                    }
                }

                @Override // X.InterfaceC19389010mb
                public final void onUserLogout(User user) {
                    Intrinsics.checkNotNullParameter(user, "user");
                    this.a.LIZIZ("user_logout");
                }

                @Override // X.InterfaceC19389010mb
                public final void onUserSwitched(User oldUser, User newUser) {
                    Intrinsics.checkNotNullParameter(oldUser, "oldUser");
                    Intrinsics.checkNotNullParameter(newUser, "newUser");
                    boolean z2 = C194800iF.LIZ;
                    if (!C194800iF.LIZ) {
                        this.a.LIZIZ("user_change");
                    }
                }
            });
            if (C194800iF.LIZ) {
                TopKFriendsManager.LJFF.observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS100S0100000_13(this, 54));
            }
            platformAbility.getSecurityCompliance().LJ(new InterfaceC2252341Cyz() { // from class: X.0LjM
                @Override // X.InterfaceC2252341Cyz
                public final void onReceiveServerStatus(boolean z2) {
                    String str;
                    if (Intrinsics.areEqual(this.LIZ.LJ, Boolean.valueOf(z2))) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onReceiveServerStatus ignore:");
                        sb.append(z2);
                        IMLog.i(StringBuilderCache.release(sb));
                        return;
                    }
                    this.LIZ.LJ = Boolean.valueOf(z2);
                    if (z2) {
                        str = "teen_mode_on";
                    } else {
                        str = "teen_mode_off";
                    }
                    this.LIZ.LIZIZ(str);
                    IMLog.i("onReceiveServerStatus");
                }

                @Override // X.InterfaceC2252341Cyz
                public final void onTeenModeStatusChange(boolean z2) {
                    String str;
                    if (Intrinsics.areEqual(this.LIZ.LJ, Boolean.valueOf(z2))) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onTeenModeStatusChange ignore:");
                        sb.append(z2);
                        IMLog.i(StringBuilderCache.release(sb));
                        return;
                    }
                    this.LIZ.LJ = Boolean.valueOf(z2);
                    if (z2) {
                        str = "teen_mode_on";
                    } else {
                        str = "teen_mode_off";
                    }
                    this.LIZ.LIZIZ(str);
                    IMLog.i("onReceiveServerStatus");
                }
            }, false);
            IIMMainProxy proxy = C1754270vdu.LIZ().getProxy();
            if (proxy != null) {
                proxy.registerAppStateCallback(new InterfaceC2247141Cqb() { // from class: X.0LjO
                    @Override // X.InterfaceC2247141Cqb
                    public final void onAppEnterForeground() {
                    }

                    @Override // X.InterfaceC2247141Cqb
                    public final void onMainActivityResumed() {
                    }

                    @Override // X.InterfaceC2247141Cqb
                    public final void onAppEnterBackGround() {
                        this.a.LIZIZ("app_background");
                    }
                });
            }
        }
    }
}
