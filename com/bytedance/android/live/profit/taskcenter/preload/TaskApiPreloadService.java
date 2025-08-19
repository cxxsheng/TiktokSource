package com.bytedance.android.live.profit.taskcenter.preload;

import X.C07VH;
import X.C1486800ogV;
import X.C1637570sbg;
import X.C1641000shD;
import X.C17N9;
import X.C17Q9;
import X.C17QA;
import X.C17QF;
import X.C17QK;
import X.C17W3;
import X.C460901k4;
import X.C658270Pl8;
import X.C912110Zja;
import X.C945080aal;
import X.InterfaceC1430390nDW;
import X.InterfaceC1486810ogW;
import X.InterfaceC1642330sjM;
import X.InterfaceC1643200skl;
import X.InterfaceC20878216gD;
import X.InterfaceC21093917Zu;
import X.InterfaceC912080ZjX;
import Y.AConsumerS130S0100000_43;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.profit.taskcenter.preload.TaskApiPreloadService;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.ALambdaS19S1100100_25;
import kotlin.jvm.internal.ALambdaS927S0100000_43;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes39.dex */
public final class TaskApiPreloadService implements C17QF, C07VH, C17W3 {
    public final InterfaceC1642330sjM a;
    public final CompositeDisposable b;
    public final C17QA c;
    public Disposable d;
    public boolean e;
    public long f;

    @Override // X.C17W3
    public final void LIZ() {
    }

    @Override // X.C17W3
    public final void LJIILL() {
    }

    @Override // X.C17W3
    public final void onP0WidgetLoaded() {
    }

    @Override // X.C17W3
    public final void onWidgetLoaded() {
    }

    @Override // X.C07VH
    public final void onStop() {
        this.b.clear();
        this.e = true;
        ((InterfaceC1643200skl) C658270Pl8.LIZ(InterfaceC1643200skl.class)).SG0(new C912110Zja(new JSONObject(), new InterfaceC912080ZjX() { // from class: X.17QB
            @Override // X.InterfaceC912080ZjX
            public final void LIZ(AbstractC912070ZjW abstractC912070ZjW) {
            }
        }));
    }

    @Override // X.C07VH
    public final void onStart() {
        boolean zIsFollowing;
        if (C1641000shD.LIZIZ()) {
            if (this.c.LIZJ() == 1) {
                long roomId = this.a.k6().getRoomId();
                String ownerUserIdString = this.a.k6().getOwnerUserIdString();
                Observable<Long> observableTimer = Observable.timer(this.c.LIZ(), TimeUnit.MILLISECONDS);
                C1637570sbg c1637570sbg = RxUtil.LIZ;
                RxUtilKt.LIZIZ(observableTimer.compose(new C945080aal()).subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS19S1100100_25(this, roomId, ownerUserIdString, 0), 143), new AConsumerS130S0100000_43((Function1) AFLambdaS358S0000000_6.get$arr$(181), 143)), this.b);
            } else if (this.c.LIZJ() == 2) {
                if (this.c.LIZIZ() <= 0) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("interval config invalid: ");
                    sb.append(this.c.LIZIZ());
                    ALogger.e("TaskCenterService", StringBuilderCache.release(sb));
                } else {
                    final long roomId2 = this.a.k6().getRoomId();
                    final String ownerUserIdString2 = this.a.k6().getOwnerUserIdString();
                    final JSONObject jSONObject = new JSONObject();
                    IBaseUser owner = this.a.k6().getOwner();
                    if (owner != null) {
                        zIsFollowing = owner.isFollowing();
                    } else {
                        zIsFollowing = false;
                    }
                    C460901k4.LIZ(jSONObject, "is_fans", Boolean.valueOf(zIsFollowing));
                    C460901k4.LIZ(jSONObject, "age_range", Integer.valueOf(this.a.m51().getAgeRange()));
                    C460901k4.LIZ(jSONObject, "gender", Integer.valueOf(this.a.m51().getGender()));
                    C460901k4.LIZ(jSONObject, "device_type", Build.MODEL);
                    C460901k4.LIZ(jSONObject, "city", this.a.m51().getCity());
                    C460901k4.LIZ(jSONObject, "city_level", "");
                    C460901k4.LIZ(jSONObject, "edu_level", "");
                    C460901k4.LIZ(jSONObject, "consume_level", LivePluginProperties.REQUEST_USER_CONSUME_INFO_LEVEL.LIZ());
                    Observable<Long> observableInterval = Observable.interval(this.c.LIZ(), this.c.LIZIZ(), TimeUnit.MILLISECONDS);
                    C1637570sbg c1637570sbg2 = RxUtil.LIZ;
                    Disposable disposableSubscribe = observableInterval.compose(new C945080aal()).subscribe(new AConsumerS130S0100000_43((Function1) new Function1<Long, Unit>() { // from class: com.bytedance.android.live.profit.taskcenter.preload.TaskApiPreloadService$preloadTaskApiByAi$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(Long l) {
                            JSONObject jSONObject2 = jSONObject;
                            final TaskApiPreloadService taskApiPreloadService = this;
                            final long j = roomId2;
                            final String str = ownerUserIdString2;
                            ((InterfaceC1643200skl) C658270Pl8.LIZ(InterfaceC1643200skl.class)).SG0(new C912110Zja(jSONObject2, new InterfaceC912080ZjX() { // from class: X.0ftQ
                                @Override // X.InterfaceC912080ZjX
                                public final void LIZ(AbstractC912070ZjW abstractC912070ZjW) {
                                    boolean zOptBoolean;
                                    int i;
                                    boolean z = abstractC912070ZjW instanceof C912050ZjU;
                                    if (z) {
                                        zOptBoolean = ((C912050ZjU) abstractC912070ZjW).LIZJ.optBoolean("result", false);
                                        if (zOptBoolean) {
                                            taskApiPreloadService.d.dispose();
                                            TaskApiPreloadService taskApiPreloadService2 = taskApiPreloadService;
                                            long j2 = j;
                                            String str2 = str;
                                            Intrinsics.checkNotNull(str2);
                                            taskApiPreloadService2.LIZIZ(j2, str2, "client_ai");
                                            TaskApiPreloadService taskApiPreloadService3 = taskApiPreloadService;
                                            long j3 = j;
                                            String str3 = str;
                                            Intrinsics.checkNotNull(str3);
                                            taskApiPreloadService3.LIZJ(j3, str3, "client_ai");
                                        }
                                    } else {
                                        zOptBoolean = false;
                                    }
                                    TaskApiPreloadService taskApiPreloadService4 = taskApiPreloadService;
                                    if (abstractC912070ZjW != null) {
                                        i = abstractC912070ZjW.LIZIZ;
                                    } else {
                                        i = -9999;
                                    }
                                    taskApiPreloadService4.getClass();
                                    Map<String, String> mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("success", String.valueOf(z)), TuplesKt.to("desc", String.valueOf(zOptBoolean)), TuplesKt.to("code", String.valueOf(i)));
                                    C1148580fsz c1148580fsz = new C1148580fsz();
                                    new C1148680ft9(c1148580fsz.LIZ).LIZIZ(mapMapOf);
                                    C20936016pX c20936016pX = new C20936016pX();
                                    c20936016pX.LIZIZ(LogCommon.ROOM);
                                    c20936016pX.LIZIZ(LogCommon.PAGE_SOURCE_LOG);
                                    ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
                                    RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
                                    ScopeManager.LIZ.getClass();
                                    Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
                                    if (objLJFF != null) {
                                        ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_excitation_panel_preload_clientAI", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
                                        return;
                                    }
                                    throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
                                }
                            }));
                            return Unit.INSTANCE;
                        }
                    }, 143), new AConsumerS130S0100000_43((Function1) AFLambdaS358S0000000_6.get$arr$(180), 143));
                    RxUtilKt.LIZIZ(disposableSubscribe, this.b);
                    Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "bind(...)");
                    this.d = disposableSubscribe;
                }
            }
            this.f = System.currentTimeMillis();
            RxUtilKt.LIZIZ(((InterfaceC21093917Zu) C658270Pl8.LIZ(InterfaceC21093917Zu.class)).registerJsEventSubscriber("webcast.coin_box_pendant.on_click").observeOn(AndroidSchedulers.mainThread()).take(1L).subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 259), 143)), this.b);
        }
    }

    public TaskApiPreloadService(InterfaceC1642330sjM roomDataService) {
        Intrinsics.checkNotNullParameter(roomDataService, "roomDataService");
        this.a = roomDataService;
        this.b = new CompositeDisposable();
        this.c = (C17QA) C17QK.LIZLLL.getValue(null, C17QK.LIZ[2]);
        EmptyDisposable emptyDisposable = EmptyDisposable.INSTANCE;
        Intrinsics.checkNotNullExpressionValue(emptyDisposable, "disposed(...)");
        this.d = emptyDisposable;
        this.e = true;
    }

    public static String LIZLLL(String str) {
        Map<String, String> map;
        String str2;
        C17N9 c17n9LJLJJLL = ((InterfaceC20878216gD) C1486800ogV.LIZ(InterfaceC20878216gD.class)).LJLJJLL(LogCommon.PAGE_SOURCE_LOG);
        if (c17n9LJLJJLL == null || (map = c17n9LJLJJLL.getMap()) == null || (str2 = map.get(str)) == null) {
            return "";
        }
        return str2;
    }

    public final C17Q9 LJFF(JsonObject jsonObject) {
        C17Q9 c17q9 = new C17Q9();
        c17q9.LIZJ(String.valueOf(jsonObject));
        c17q9.LIZLLL(String.valueOf(this.a.k6().getRoomId()));
        c17q9.LIZIZ(this.a.k6().getOwnerUserIdString());
        c17q9.LJFF(((InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class)).getCurrentUserId());
        c17q9.LJ(System.currentTimeMillis());
        return c17q9;
    }

    public final void LIZIZ(long j, String str, String str2) {
        ALogger.i("TaskCenterService", "preload live task api.");
        JSONObject jSONObject = new JSONObject();
        C460901k4.LIZ(jSONObject, "preload_source", str2);
        Observable<JsonObject> liveTask = ((ITaskCenterApi) ((InterfaceC1430390nDW) C658270Pl8.LIZ(InterfaceC1430390nDW.class)).getService(ITaskCenterApi.class)).getLiveTask("https://aweme.snssdk.com/aweme/lite/v1/live/get_task_list", "live_task_page", true, j, str, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        RxUtilKt.LIZIZ(liveTask.compose(new C945080aal()).subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 257), 143), new AConsumerS130S0100000_43((Function1) AFLambdaS358S0000000_6.get$arr$(178), 143)), this.b);
    }

    public final void LIZJ(long j, String str, String str2) {
        ALogger.i("TaskCenterService", "preload task center data api.");
        JSONObject jSONObject = new JSONObject();
        C460901k4.LIZ(jSONObject, "enter_method", LIZLLL("enter_method"));
        C460901k4.LIZ(jSONObject, "enter_from_merge", LIZLLL("enter_from_merge"));
        C460901k4.LIZ(jSONObject, "preload_source", str2);
        ITaskCenterApi iTaskCenterApi = (ITaskCenterApi) ((InterfaceC1430390nDW) C658270Pl8.LIZ(InterfaceC1430390nDW.class)).getService(ITaskCenterApi.class);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        Observable<JsonObject> taskCenterData = iTaskCenterApi.getTaskCenterData(j, str, 1, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        RxUtilKt.LIZIZ(taskCenterData.compose(new C945080aal()).subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 258), 143), new AConsumerS130S0100000_43((Function1) AFLambdaS358S0000000_6.get$arr$(179), 143)), this.b);
    }
}
