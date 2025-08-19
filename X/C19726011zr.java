package X;

import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.gamecp.base.cache.LruCache;
import com.bytedance.android.gamecp.base.core.service.IGameCPService;
import com.bytedance.android.gamecp.host_api.model.user.IUser;
import com.bytedance.android.gamecp.host_api.model.user.User;
import com.bytedance.android.gamecp.host_api.service.IHostUserService;
import com.bytedance.android.gamecp.host_api.user.UserChangedCallback;
import com.bytedance.android.gamecp.host_api.user.UserType;
import com.bytedance.android.gamecp_business_api.GameCPManager;
import com.bytedance.android.gamecp_business_impl.service.user.FollowApi;
import com.bytedance.android.gamecp_business_impl.service.user.UserApi;
import com.bytedance.android.livesdkapi.service.gamecp.IGamecpDependService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.processors.PublishProcessor;
import io.reactivex.subjects.PublishSubject;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11zr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19726011zr implements InterfaceC19642211mL {
    public final IHostUserService LIZ;
    public final FollowApi LIZIZ;
    public final UserApi LIZJ;
    public IUser LIZLLL;
    public final LruCache LJ;
    public PublishSubject<IUser> LJFF;
    public final PublishProcessor<C19726611zx> LJI;
    public final PublishSubject<IUser> LJII;
    public final C19726111zs LJIIIIZZ;

    @Override // X.InterfaceC19642211mL
    public final boolean isLogin() {
        return this.LIZ.isLogin();
    }

    @Override // X.InterfaceC19642211mL
    public final IUser getCurrentUser() {
        String id = this.LIZLLL.getId();
        if (id == null || id.length() == 0 || Intrinsics.areEqual(id, "0")) {
            LIZLLL(this.LIZ.getCurrentUser());
        }
        return this.LIZLLL;
    }

    @Override // X.InterfaceC19642211mL
    public final String getCurrentUserId() {
        String id = this.LIZLLL.getId();
        if (id == null || id.length() == 0 || Intrinsics.areEqual(id, "0")) {
            LIZLLL(this.LIZ.getCurrentUser());
        }
        String id2 = this.LIZLLL.getId();
        Intrinsics.checkNotNullExpressionValue(id2, "getId(...)");
        return id2;
    }

    public static FragmentActivity LIZJ(Context context) {
        if (context == null || (context instanceof Application)) {
            return null;
        }
        if (context instanceof FragmentActivity) {
            return (FragmentActivity) context;
        }
        if (!(context instanceof ContextWrapper)) {
            return null;
        }
        return LIZJ(((ContextWrapper) context).getBaseContext());
    }

    public static UserType LJ(long j) {
        com.bytedance.android.live.liveinteract.plantform.model.UserType userTypeTryGetTargetUserType;
        IGamecpDependService iGamecpDependServiceGamecpDependService = LiveOuterService.LLLLLLIL().getLive().gamecpDependService();
        if (iGamecpDependServiceGamecpDependService != null && (userTypeTryGetTargetUserType = iGamecpDependServiceGamecpDependService.tryGetTargetUserType(j)) != null) {
            int i = C0CH7.LIZ[userTypeTryGetTargetUserType.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            return UserType.UNKNOWN;
                        }
                    } else {
                        return UserType.GUEST;
                    }
                } else {
                    return UserType.AUDIENCE;
                }
            } else {
                return UserType.ANCHOR;
            }
        }
        return UserType.UNKNOWN;
    }

    @Override // X.InterfaceC19642211mL
    public final String getSecUserId(String userId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        try {
            IUser iUser = (IUser) this.LJ.LIZIZ(Long.valueOf(Long.parseLong(userId)));
            if (iUser != null) {
                String secUid = iUser.getSecUid();
                if (secUid != null) {
                    return secUid;
                }
            }
            return "";
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.gam3.se.us.use109", "getSecUserId", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return "";
        }
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.11zs] */
    public C19726011zr(IHostUserService userService) {
        Intrinsics.checkNotNullParameter(userService, "userService");
        this.LIZ = userService;
        this.LIZLLL = new C264900AJp();
        this.LJ = new LruCache();
        this.LJI = new PublishProcessor<>();
        PublishSubject<IUser> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.LJII = publishSubjectCreate;
        this.LJIIIIZZ = new InterfaceC19726711zy() { // from class: X.11zs
            @Override // X.InterfaceC19726711zy
            public final void LIZ(Throwable throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                PublishSubject<IUser> publishSubject = this.LIZ.LJFF;
                if (publishSubject != null) {
                    publishSubject.onError(throwable);
                }
                this.LIZ.LJFF = null;
                C19726511zw c19726511zw = new C19726511zw();
                IGameCPService gameCPService = GameCPManager.getGameCPService();
                if (gameCPService != null) {
                    gameCPService.postEvent(c19726511zw);
                }
            }

            @Override // X.InterfaceC19726711zy
            public final void LIZIZ(User user) {
                Intrinsics.checkNotNullParameter(user, "user");
                C19726011zr c19726011zr = this.LIZ;
                PublishSubject<IUser> publishSubject = c19726011zr.LJFF;
                if (publishSubject != null) {
                    c19726011zr.LIZLLL = user;
                    publishSubject.onNext(user);
                    PublishSubject<IUser> publishSubject2 = this.LIZ.LJFF;
                    if (publishSubject2 != null) {
                        publishSubject2.onComplete();
                    }
                    this.LIZ.LJFF = null;
                    C19726511zw c19726511zw = new C19726511zw();
                    c19726511zw.LIZ = user;
                    IGameCPService gameCPService = GameCPManager.getGameCPService();
                    if (gameCPService != null) {
                        gameCPService.postEvent(c19726511zw);
                    }
                    this.LIZ.LJI.onNext(new C19726611zx(user));
                    this.LIZ.LIZLLL(user);
                }
            }
        };
        LIZLLL(userService.getCurrentUser());
        this.LIZJ = (UserApi) C12CK.LIZ().LIZIZ(UserApi.class);
        this.LIZIZ = (FollowApi) C12CK.LIZ().LIZIZ(FollowApi.class);
        userService.registerCurrentUserUpdateListener(new UserChangedCallback() { // from class: X.11zt
            @Override // com.bytedance.android.gamecp.host_api.user.UserChangedCallback
            public final void onUserChanged(boolean z) {
                if (z) {
                    C19726011zr c19726011zr = this.LIZ;
                    c19726011zr.LIZLLL(c19726011zr.LIZ.getCurrentUser());
                } else {
                    this.LIZ.LIZLLL(new C264900AJp());
                    C19726011zr c19726011zr2 = this.LIZ;
                    c19726011zr2.LJI.onNext(new C19726611zx(c19726011zr2.getCurrentUser()));
                }
            }
        });
    }

    public final void LIZLLL(IUser iUser) {
        if (iUser != null) {
            this.LIZLLL = iUser;
            this.LJI.onNext(new C19726611zx(iUser));
            try {
                LruCache lruCache = this.LJ;
                String id = iUser.getId();
                Intrinsics.checkNotNullExpressionValue(id, "getId(...)");
                lruCache.LIZJ(Long.valueOf(Long.parseLong(id)), iUser);
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.gam3.se.us.use109", "setCurrentUser", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            this.LJII.onNext(iUser);
            return;
        }
        this.LIZLLL = new C264900AJp();
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x0148, code lost:
    
        if (r0 != null) goto L55;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0197  */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v4, types: [io.reactivex.Observable] */
    /* JADX WARN: Type inference failed for: r8v2, types: [com.bytedance.android.gamecp_business_impl.service.user.FollowApi] */
    @Override // X.InterfaceC19642211mL
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final io.reactivex.Observable<com.bytedance.android.gamecp.host_api.model.user.FollowPair> LIZ(com.bytedance.android.gamecp.host_api.model.user.FollowParams r25) {
        /*
            Method dump skipped, instructions count: 420
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19726011zr.LIZ(com.bytedance.android.gamecp.host_api.model.user.FollowParams):io.reactivex.Observable");
    }

    @Override // X.InterfaceC19642211mL
    public final Observable<IUser> LIZIZ(Context context, C19604111gC c19604111gC) {
        Observable<IUser> observableObserveOn;
        FragmentActivity fragmentActivityLIZJ = LIZJ(context);
        if (fragmentActivityLIZJ != null) {
            IHostUserService iHostUserService = this.LIZ;
            C19726111zs c19726111zs = this.LJIIIIZZ;
            Intrinsics.checkNotNull(c19604111gC);
            iHostUserService.LJJLIIIIJ(fragmentActivityLIZJ, c19726111zs, c19604111gC.LIZ);
            PublishSubject<IUser> publishSubjectCreate = PublishSubject.create();
            this.LJFF = publishSubjectCreate;
            if (publishSubjectCreate == null || (observableObserveOn = publishSubjectCreate.observeOn(AndroidSchedulers.mainThread())) == null) {
                Observable<IUser> observableEmpty = Observable.empty();
                Intrinsics.checkNotNullExpressionValue(observableEmpty, "empty(...)");
                return observableEmpty;
            }
            return observableObserveOn;
        }
        throw new IllegalArgumentException("Argument \"context\" cannot be transformed to FragmentActivity in UserCenter.login() method. ");
    }
}
