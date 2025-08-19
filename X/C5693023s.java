package X;

import X.InterfaceC5696023v;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.profile.model.NeedPointStruct;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.util.ProfileYellowPointUtil$updateYellowPointInfo$3;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.023s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5693023s implements InterfaceC5697023w {
    public static final C5693023s LIZ = new C5693023s();
    public static final Keva LIZIZ = Keva.getRepo("users_points_repo");

    public static Map LIZJ() {
        try {
            return (Map) new Gson().fromJson(LIZIZ.getString("users_points_update_records", ""), new TypeToken<Map<String, Map<Integer, Boolean>>>() { // from class: X.01TU
            }.getType());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.uti.pro75", "guse3urec13", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    @Override // X.InterfaceC5697023w
    public final void LIZIZ(final int i) {
        Observable.just("").observeOn(Schedulers.io()).subscribe(new Consumer() { // from class: X.023r
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                User curUser;
                C5693023s c5693023s = C5693023s.LIZ;
                Map mapLIZJ = C5693023s.LIZJ();
                String uid = null;
                if (mapLIZJ != null) {
                    IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
                    if (iAccountUserServiceUserService != null && (curUser = iAccountUserServiceUserService.getCurUser()) != null) {
                        uid = curUser.getUid();
                    }
                    Map map = (Map) mapLIZJ.get(uid);
                    if (map != null) {
                        map.put(Integer.valueOf(i), Boolean.FALSE);
                        C5693023s.LIZIZ.storeString("users_points_update_records", GsonProtectorUtils.toJson(new Gson(), mapLIZJ));
                    }
                }
            }
        }, new Consumer() { // from class: X.023t
            @Override // io.reactivex.functions.Consumer
            public final /* bridge */ /* synthetic */ void accept(Object obj) {
            }
        });
    }

    @Override // X.InterfaceC5697023w
    public final void LIZ(final List list, final C5698023x c5698023x) {
        IAccountUserService iAccountUserServiceUserService;
        User curUser;
        final String uid;
        if (list != null && !list.isEmpty() && (iAccountUserServiceUserService = AccountProxyService.userService()) != null && (curUser = iAccountUserServiceUserService.getCurUser()) != null && (uid = curUser.getUid()) != null) {
            Observable observableObserveOn = Observable.create(new ObservableOnSubscribe() { // from class: X.023q
                @Override // io.reactivex.ObservableOnSubscribe
                public final void subscribe(ObservableEmitter<Boolean> emitter) {
                    Map map;
                    Intrinsics.checkNotNullParameter(emitter, "emitter");
                    try {
                        map = (Map) new Gson().fromJson(C5693023s.LIZIZ.getString("users_points_timestamp_records", ""), new TypeToken<Map<String, Map<Integer, Long>>>() { // from class: X.01TT
                        }.getType());
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.uti.pro75", "guse3tista8rec13", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                    if (map == null) {
                        map = new HashMap();
                    }
                    C5693023s c5693023s = C5693023s.LIZ;
                    Map mapLIZJ = C5693023s.LIZJ();
                    if (mapLIZJ == null) {
                        mapLIZJ = new HashMap();
                    }
                    Map map2 = (Map) map.get(uid);
                    if (map2 == null) {
                        map2 = new HashMap();
                    }
                    Map map3 = (Map) mapLIZJ.get(uid);
                    if (map3 == null) {
                        map3 = new HashMap();
                    }
                    for (NeedPointStruct needPointStruct : list) {
                        if (map2.get(Integer.valueOf(needPointStruct.getPointType())) != null) {
                            Object obj = map2.get(Integer.valueOf(needPointStruct.getPointType()));
                            Intrinsics.checkNotNull(obj);
                            if (((Number) obj).longValue() < needPointStruct.getTimeStamp()) {
                            }
                        }
                        map2.put(Integer.valueOf(needPointStruct.getPointType()), Long.valueOf(needPointStruct.getTimeStamp()));
                        map3.put(Integer.valueOf(needPointStruct.getPointType()), Boolean.TRUE);
                    }
                    map.put(uid, map2);
                    mapLIZJ.put(uid, map3);
                    Keva keva = C5693023s.LIZIZ;
                    keva.storeString("users_points_timestamp_records", GsonProtectorUtils.toJson(new Gson(), map));
                    keva.storeString("users_points_update_records", GsonProtectorUtils.toJson(new Gson(), mapLIZJ));
                    emitter.onNext(Boolean.TRUE);
                    emitter.onComplete();
                }
            }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
            final Function1<Boolean, Unit> function1 = new Function1<Boolean, Unit>() { // from class: com.ss.android.ugc.aweme.profile.util.ProfileYellowPointUtil$updateYellowPointInfo$2
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                    InterfaceC5696023v interfaceC5696023v = c5698023x;
                    if (interfaceC5696023v != null) {
                        interfaceC5696023v.LIZ();
                    }
                    return Unit.INSTANCE;
                }
            };
            Consumer consumer = new Consumer(function1) { // from class: X.023u
                public final /* synthetic */ Function1 a;

                {
                    Intrinsics.checkNotNullParameter(function1, "function");
                    this.a = function1;
                }

                @Override // io.reactivex.functions.Consumer
                public final /* synthetic */ void accept(Object obj) {
                    this.a.invoke(obj);
                }
            };
            final ProfileYellowPointUtil$updateYellowPointInfo$3 profileYellowPointUtil$updateYellowPointInfo$3 = (ProfileYellowPointUtil$updateYellowPointInfo$3) new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.profile.util.ProfileYellowPointUtil$updateYellowPointInfo$3
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                    return Unit.INSTANCE;
                }
            };
            observableObserveOn.subscribe(consumer, new Consumer(profileYellowPointUtil$updateYellowPointInfo$3) { // from class: X.023u
                public final /* synthetic */ Function1 a;

                {
                    Intrinsics.checkNotNullParameter(profileYellowPointUtil$updateYellowPointInfo$3, "function");
                    this.a = profileYellowPointUtil$updateYellowPointInfo$3;
                }

                @Override // io.reactivex.functions.Consumer
                public final /* synthetic */ void accept(Object obj) {
                    this.a.invoke(obj);
                }
            });
        }
    }
}
