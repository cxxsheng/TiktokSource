package X;

import X.InterfaceC970420bFd;
import Y.ACallableS410S0100000_23;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.applog.TeaAgent;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.common.repo.IMallSearchAPi;
import com.ss.android.ugc.aweme.search.common.repo.SearchRepo;
import com.ss.android.ugc.aweme.util.CountDownTimer;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* renamed from: X.0h84, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1196370h84 implements ByteXGenericLifecycleObserver {
    public static volatile CountDownTimer f;
    public static final C1196370h84 a = new C1196370h84();
    public static final SimpleDateFormat b = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault());
    public static final HashMap<String, Long> c = new HashMap<>();
    public static final HashMap<String, C1196330h80> d = MapsKt__MapsKt.hashMapOf(new Pair("search_goods", new C1196330h80()));
    public static final HashMap<String, C1196360h83> e = new HashMap<>();
    public static final Map<Integer, C1196490h8G> g = new LinkedHashMap();

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            reset$search_ecommerce_release();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void reset$search_ecommerce_release() {
        CountDownTimer countDownTimer = f;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        f = null;
    }

    public final boolean LJII(Integer num) {
        if (num != null) {
            if (num.intValue() == 200 || num.intValue() == 201 || num.intValue() == 400) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final C1214390hb8 LIZIZ(String str) {
        String curUserId;
        User curUser;
        String serverDeviceId = TeaAgent.getServerDeviceId();
        IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
        String nickname = null;
        if (iAccountUserServiceUserService != null) {
            curUserId = iAccountUserServiceUserService.getCurUserId();
        } else {
            curUserId = null;
        }
        IAccountUserService iAccountUserServiceUserService2 = AccountProxyService.userService();
        if (iAccountUserServiceUserService2 != null && (curUser = iAccountUserServiceUserService2.getCurUser()) != null) {
            nickname = curUser.getNickname();
        }
        return new C1214390hb8(str, serverDeviceId, curUserId, nickname, String.valueOf(AppContextManager.INSTANCE.getUpdateVersionCode()));
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x002c A[PHI: r0
      0x002c: PHI (r0v4 java.lang.String) = (r0v3 java.lang.String), (r0v8 java.lang.String) binds: [B:16:0x0029, B:9:0x0016] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LIZJ(java.lang.String r4) {
        /*
            r3 = this;
            java.lang.String r2 = ""
            if (r4 == 0) goto L19
            java.util.HashMap<java.lang.String, X.0h83> r1 = X.C1196370h84.e
            boolean r0 = r1.containsKey(r4)
            if (r0 == 0) goto L19
            java.lang.Object r0 = r1.get(r4)
            X.0h83 r0 = (X.C1196360h83) r0
            if (r0 == 0) goto L18
            java.lang.String r0 = r0.LIZ
            if (r0 != 0) goto L2c
        L18:
            return r2
        L19:
            X.0gfN r0 = X.C1178580gfN.LIZ
            com.ss.android.ugc.aweme.search.mob.ISearchCommonMobParamProvider r0 = r0.LIZ()
            if (r0 == 0) goto L18
            com.ss.android.ugc.aweme.search.mob.SearchCommonMobParam r0 = r0.LIZ()
            if (r0 == 0) goto L18
            java.lang.String r0 = r0.LIZ
            if (r0 != 0) goto L2c
            return r2
        L2c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1196370h84.LIZJ(java.lang.String):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x002c A[PHI: r0
      0x002c: PHI (r0v4 java.lang.String) = (r0v3 java.lang.String), (r0v8 java.lang.String) binds: [B:16:0x0029, B:9:0x0016] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LIZLLL(java.lang.String r4) {
        /*
            r3 = this;
            java.lang.String r2 = ""
            if (r4 == 0) goto L19
            java.util.HashMap<java.lang.String, X.0h83> r1 = X.C1196370h84.e
            boolean r0 = r1.containsKey(r4)
            if (r0 == 0) goto L19
            java.lang.Object r0 = r1.get(r4)
            X.0h83 r0 = (X.C1196360h83) r0
            if (r0 == 0) goto L18
            java.lang.String r0 = r0.LIZIZ
            if (r0 != 0) goto L2c
        L18:
            return r2
        L19:
            X.0gfN r0 = X.C1178580gfN.LIZ
            com.ss.android.ugc.aweme.search.mob.ISearchCommonMobParamProvider r0 = r0.LIZ()
            if (r0 == 0) goto L18
            com.ss.android.ugc.aweme.search.mob.SearchCommonMobParam r0 = r0.LIZ()
            if (r0 == 0) goto L18
            java.lang.String r0 = r0.LIZIZ
            if (r0 != 0) goto L2c
            return r2
        L2c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1196370h84.LIZLLL(java.lang.String):java.lang.String");
    }

    public final String LJ(String str) {
        if (str == null) {
            return "";
        }
        HashMap<String, Long> map = c;
        if (map.containsKey(str)) {
            try {
                String str2 = b.format(map.get(str));
                Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
                return str2;
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sea.com.res.rib.ecs26", "gsti", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return "";
    }

    public final void LJFF(String str, String str2, boolean z) {
        String str3;
        AbstractC621880OKp<C1196410h88> abstractC621880OKp = new AbstractC621880OKp<C1196410h88>() { // from class: X.0h88
        };
        abstractC621880OKp.LIZJ("log_pb", C1972707hK.LIZ.LJFF(LIZJ(str2)));
        abstractC621880OKp.LIZJ("impr_id", LIZJ(str2));
        abstractC621880OKp.LIZJ("search_id", LIZJ(str2));
        abstractC621880OKp.LIZJ("search_keyword", LIZLLL(str2));
        if (str2 == null) {
            str2 = "goods";
        }
        abstractC621880OKp.LIZJ("search_type", str2);
        abstractC621880OKp.LIZJ("enter_from", str);
        if (z) {
            str3 = "h5_page";
        } else {
            str3 = "pop_up";
        }
        abstractC621880OKp.LIZJ("survey_style_type", str3);
        for (Map.Entry<String, String> entry : abstractC621880OKp.LIZIZ.entrySet()) {
            abstractC621880OKp.LIZJ(entry.getKey(), entry.getValue());
        }
        abstractC621880OKp.LIZLLL();
    }

    public final void LIZ(final String str, String str2, final InterfaceC970420bFd interfaceC970420bFd, final LifecycleOwner lifecycleOwner, C1196380h85 c1196380h85) throws Throwable {
        String str3;
        final long jCurrentTimeMillis = System.currentTimeMillis();
        IMallSearchAPi iMallSearchAPi = SearchRepo.LIZLLL;
        Observable<C1196470h8E> surveyInfoFromEcommerce = null;
        String str4 = null;
        if (iMallSearchAPi != null) {
            String strLIZJ = LIZJ(str2);
            if (str2 == null) {
                str2 = "";
            }
            if (c1196380h85 != null) {
                str3 = c1196380h85.LIZ;
                str4 = c1196380h85.LIZIZ;
            } else {
                str3 = null;
            }
            surveyInfoFromEcommerce = iMallSearchAPi.getSurveyInfoFromEcommerce(strLIZJ, str2, str3, str4);
        }
        Single.fromObservable(surveyInfoFromEcommerce).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<C1196470h8E>() { // from class: X.0h8B
            @Override // io.reactivex.SingleObserver
            public final void onSubscribe(Disposable d2) {
                Intrinsics.checkNotNullParameter(d2, "d");
            }

            @Override // io.reactivex.SingleObserver
            public final void onError(Throwable e2) {
                Intrinsics.checkNotNullParameter(e2, "e");
                Task.call(new ACallableS410S0100000_23(interfaceC970420bFd, 19), Task.UI_THREAD_EXECUTOR);
            }

            /* JADX WARN: Type inference failed for: r8v1, types: [X.0h8C] */
            @Override // io.reactivex.SingleObserver
            public final void onSuccess(C1196470h8E c1196470h8E) {
                C1196460h8D c1196460h8DLIZ;
                final Integer numLIZ;
                C1196330h80 c1196330h80;
                C1196460h8D c1196460h8DLIZ2;
                C1196470h8E surveyResponse = c1196470h8E;
                Intrinsics.checkNotNullParameter(surveyResponse, "surveyResponse");
                C1196480h8F c1196480h8FLIZ = surveyResponse.LIZ();
                if (c1196480h8FLIZ != null && (c1196460h8DLIZ = c1196480h8FLIZ.LIZ()) != null) {
                    long j = jCurrentTimeMillis;
                    String str5 = str;
                    LifecycleOwner lifecycleOwner2 = lifecycleOwner;
                    final InterfaceC970420bFd interfaceC970420bFd2 = interfaceC970420bFd;
                    final String strLIZJ2 = c1196460h8DLIZ.LIZJ();
                    if (strLIZJ2 != null && strLIZJ2.length() != 0) {
                        C1196370h84.c.put(strLIZJ2, Long.valueOf(j));
                        final int iLIZIZ = c1196460h8DLIZ.LIZIZ();
                        C1196370h84 c1196370h84 = C1196370h84.a;
                        C1196480h8F c1196480h8FLIZ2 = surveyResponse.LIZ();
                        if (c1196480h8FLIZ2 != null && (c1196460h8DLIZ2 = c1196480h8FLIZ2.LIZ()) != null) {
                            numLIZ = c1196460h8DLIZ2.LIZ();
                        } else {
                            numLIZ = null;
                        }
                        final Function0<Unit> function0 = new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.search.common.result.ribbon.ECSearchFeelGoodUtils$getFeelGood$1$onSuccess$1$2
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Unit invoke() {
                                final InterfaceC970420bFd interfaceC970420bFd3 = interfaceC970420bFd2;
                                final String str6 = strLIZJ2;
                                final int i = iLIZIZ;
                                Task.call(new Callable() { // from class: X.0bFc
                                    @Override // java.util.concurrent.Callable
                                    public final Object call() {
                                        try {
                                            interfaceC970420bFd3.LIZ(true, str6, i, null);
                                            return Unit.INSTANCE;
                                        } catch (Exception e2) {
                                            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sea.com.res.rib.ECSearchFeelGoodUtils$getFeelGood$1$onSuccess$1$2$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
                                            StringBuilder sb = StringBuilderCache.get();
                                            sb.append("resultCallBackError: ");
                                            sb.append(e2);
                                            StringBuilderCache.release(sb);
                                            return 0;
                                        }
                                    }
                                }, Task.UI_THREAD_EXECUTOR);
                                return Unit.INSTANCE;
                            }
                        };
                        c1196370h84.getClass();
                        if (numLIZ != null) {
                            if (numLIZ.intValue() == 0) {
                                function0.invoke();
                                return;
                            }
                            if (!new IntRange(1, 600).contains(numLIZ.intValue()) || (c1196330h80 = C1196370h84.d.get(str5)) == null) {
                                return;
                            }
                            final String str6 = c1196330h80.LIZ;
                            final String str7 = c1196330h80.LIZIZ;
                            final int iHashCode = lifecycleOwner2.hashCode();
                            Map<Integer, C1196490h8G> map = C1196370h84.g;
                            Integer numValueOf = Integer.valueOf(iHashCode);
                            Intrinsics.checkNotNull(numLIZ);
                            C1196490h8G c1196490h8G = new C1196490h8G(str5, numLIZ.intValue(), new InterfaceC1196510h8I() { // from class: X.0h8C
                                @Override // X.InterfaceC1196510h8I
                                public final void LIZ() {
                                }

                                @Override // X.InterfaceC1196510h8I
                                public final void onStart() {
                                }

                                @Override // X.InterfaceC1196510h8I
                                public final void onFinish() {
                                    C1196370h84.a.LJI(false, Long.valueOf(numLIZ.intValue() * 1000), str6, str7, null, "finish", Long.valueOf(numLIZ.intValue() * 1000));
                                    function0.invoke();
                                }

                                @Override // X.InterfaceC1196510h8I
                                public final void LIZIZ(long j2) {
                                    C1196370h84.a.LJI(false, Long.valueOf(numLIZ.intValue() * 1000), str6, str7, "page_destroy", "cancel", Long.valueOf((numLIZ.intValue() * 1000) - j2));
                                    C1196370h84.g.remove(Integer.valueOf(iHashCode));
                                }
                            });
                            lifecycleOwner2.getLifecycle().addObserver(c1196490h8G);
                            c1196370h84.LJI(true, Long.valueOf(numLIZ.intValue() * 1000), str6, str7, null, null, null);
                            CountDownTimer countDownTimer = c1196490h8G.b;
                            if (countDownTimer != null) {
                                countDownTimer.start();
                            }
                            map.put(numValueOf, c1196490h8G);
                            return;
                        }
                        function0.invoke();
                        return;
                    }
                    Task.call(new ACallableS410S0100000_23(interfaceC970420bFd2, 20), Task.UI_THREAD_EXECUTOR);
                }
            }
        });
    }

    public final void LJI(boolean z, Long l, String str, String str2, String str3, String str4, Long l2) {
        if (z) {
            AbstractC621880OKp<C1196400h87> abstractC621880OKp = new AbstractC621880OKp<C1196400h87>() { // from class: X.0h87
            };
            abstractC621880OKp.LIZJ("column_type", String.valueOf(Long.valueOf(System.currentTimeMillis())));
            abstractC621880OKp.LIZJ("delay_time", String.valueOf(l));
            abstractC621880OKp.LIZJ("search_id", LIZJ(str2));
            if (str2 == null) {
                str2 = "goods";
            }
            abstractC621880OKp.LIZJ("search_keyword", LIZLLL(str2));
            abstractC621880OKp.LIZJ("enter_from", str);
            abstractC621880OKp.LIZLLL();
            return;
        }
        AbstractC621880OKp<C1196390h86> abstractC621880OKp2 = new AbstractC621880OKp<C1196390h86>() { // from class: X.0h86
        };
        abstractC621880OKp2.LIZJ("delay_time", String.valueOf(l));
        abstractC621880OKp2.LIZJ("cancel_type", str3);
        abstractC621880OKp2.LIZJ("end_type", str4);
        abstractC621880OKp2.LIZJ("real_delay_time", String.valueOf(l2));
        abstractC621880OKp2.LIZJ("search_id", LIZJ(str2));
        if (str2 == null) {
            str2 = "goods";
        }
        abstractC621880OKp2.LIZJ("search_keyword", LIZLLL(str2));
        abstractC621880OKp2.LIZJ("enter_from", str);
        abstractC621880OKp2.LIZLLL();
    }
}
