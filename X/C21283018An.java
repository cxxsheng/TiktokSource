package X;

import Y.ACallableS10S2100000_43;
import Y.ACallableS26S1100000_43;
import Y.AConsumerS130S0100000_43;
import Y.AFunctionS475S0100000_43;
import android.content.Context;
import com.bytedance.android.live.browser.H5Service$provideCalendarMethod$1;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.android.live.commonui.LivePluginProperties;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.gson.ILiveGsonService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.calendar.CalendarManager;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.TTLiveServiceMiddleware;
import com.bytedance.android.livesdkapi.calendar.ICalendarManager;
import com.bytedance.android.livesdkapi.service.IMiddlewareLiveService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.calendar.ICalendarEventCallback;
import com.bytedance.timon.calendar.ResultCode;
import com.bytedance.timon.calendar.TimonCalendarManager;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS516S0200000_43;
import kotlin.jvm.internal.ALambdaS568S0200000_43;
import kotlin.jvm.internal.ALambdaS874S0100000_43;
import kotlin.jvm.internal.ALambdaS927S0100000_43;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18An, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21283018An extends BaseStatefulMethod<JsonObject, Object> {
    public final InterfaceC21283418Ar a;
    public final CompositeDisposable b;
    public final ICalendarManager c;
    public final Lazy d;

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onTerminate() {
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onDestroy() {
        super.onDestroy();
        this.b.clear();
    }

    public final boolean LJIIIIZZ(Disposable disposable) {
        return this.b.add(disposable);
    }

    public final void LJIIIZ(ICalendarManager.ErrorCode errorCode, JsonElement jsonElement) {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("status_code", Integer.valueOf(errorCode.getValue()));
        if (jsonElement != null) {
            jsonObject.add("data", jsonElement);
        }
        finishWithResult(jsonObject);
    }

    public C21283018An(Context context, H5Service$provideCalendarMethod$1.AnonymousClass1 permissionHandler) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(permissionHandler, "permissionHandler");
        this.a = permissionHandler;
        this.b = new CompositeDisposable();
        IMiddlewareLiveService liveService = TTLiveServiceMiddleware.getLiveService();
        Intrinsics.checkNotNull(liveService);
        this.c = liveService.getCalendarManager(context);
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS874S0100000_43(context, 29));
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(JsonObject jsonObject, CallContext context) {
        String asString;
        final String asString2;
        Single singleFromCallable;
        Single singleFlatMap;
        JsonObject params = jsonObject;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        Gson gson = ((ILiveGsonService) ServiceManager.LJIIJ(ILiveGsonService.class)).get();
        JsonObject asJsonObject = params.get("params").getAsJsonObject();
        String asString3 = params.get("action").getAsString();
        String str = "";
        if (new SettingKey<Boolean>() { // from class: X.080o
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue()) {
            if (asString3 != null) {
                int iHashCode = asString3.hashCode();
                if (iHashCode != -934610812) {
                    if (iHashCode != 96417) {
                        if (iHashCode == 102230 && asString3.equals(FetchV3Method.METHOD_GET)) {
                            Disposable disposableSubscribe = Single.fromCallable(new ACallableS26S1100000_43(this, asJsonObject.get("event_id").getAsString(), 1)).subscribeOn(Schedulers.io()).subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS516S0200000_43(this, gson, 14), 92), new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 93), 92));
                            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
                            LJIIIIZZ(disposableSubscribe);
                            return;
                        }
                    } else if (asString3.equals("add")) {
                        C21282418Ah c21282418Ah = (C21282418Ah) this.d.getValue();
                        Object objFromJson = GsonProtectorUtils.fromJson(gson, (JsonElement) asJsonObject, (Class<Object>) ICalendarManager.EventParams.class);
                        Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                        ICalendarManager.EventParams event = (ICalendarManager.EventParams) objFromJson;
                        InterfaceC21283418Ar handler = this.a;
                        c21282418Ah.getClass();
                        Intrinsics.checkNotNullParameter(event, "event");
                        Intrinsics.checkNotNullParameter(handler, "handler");
                        ALambdaS568S0200000_43 aLambdaS568S0200000_43 = new ALambdaS568S0200000_43(c21282418Ah, event, 9);
                        if (c21282418Ah.LIZ()) {
                            Object objInvoke = aLambdaS568S0200000_43.invoke();
                            Intrinsics.checkNotNull(objInvoke);
                            singleFlatMap = (Single) objInvoke;
                        } else {
                            if (LivePluginProperties.LJIJJLI.LIZ().booleanValue()) {
                                singleFlatMap = Single.error(new Exception("user had denied calendar permission before"));
                            } else {
                                singleFlatMap = handler.LIZ().onErrorReturnItem(new int[]{-1}).observeOn(AndroidSchedulers.mainThread()).flatMap(new AFunctionS475S0100000_43((Function1) new ALambdaS927S0100000_43(aLambdaS568S0200000_43, (Function0<Unit>) 96), 14));
                            }
                            Intrinsics.checkNotNull(singleFlatMap);
                        }
                        Disposable disposableSubscribe2 = singleFlatMap.subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 89), 92), new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 90), 92));
                        Intrinsics.checkNotNullExpressionValue(disposableSubscribe2, "subscribe(...)");
                        LJIIIIZZ(disposableSubscribe2);
                        return;
                    }
                } else if (asString3.equals("remove")) {
                    final String eventId = asJsonObject.get("event_id").getAsString();
                    JsonElement jsonElement = asJsonObject.get("anchor_id");
                    if (jsonElement == null || (asString2 = jsonElement.getAsString()) == null) {
                        asString2 = "";
                    }
                    final C21282418Ah c21282418Ah2 = (C21282418Ah) this.d.getValue();
                    Intrinsics.checkNotNull(eventId);
                    c21282418Ah2.getClass();
                    Intrinsics.checkNotNullParameter(eventId, "eventId");
                    try {
                        if (eventId.length() == 0) {
                            singleFromCallable = Single.fromCallable(new Callable() { // from class: X.18Ao
                                @Override // java.util.concurrent.Callable
                                public final Object call() {
                                    return ICalendarManager.ErrorCode.ArgumentError;
                                }
                            });
                            Intrinsics.checkNotNullExpressionValue(singleFromCallable, "fromCallable(...)");
                        } else if (!c21282418Ah2.LIZ()) {
                            singleFromCallable = Single.fromCallable(new Callable() { // from class: X.18Ap
                                @Override // java.util.concurrent.Callable
                                public final Object call() {
                                    return ICalendarManager.ErrorCode.NoPermission;
                                }
                            });
                            Intrinsics.checkNotNullExpressionValue(singleFromCallable, "fromCallable(...)");
                        } else {
                            singleFromCallable = Single.create(new SingleOnSubscribe() { // from class: X.18Ag
                                @Override // io.reactivex.SingleOnSubscribe
                                public final void subscribe(final SingleEmitter<ICalendarManager.ErrorCode> it) {
                                    Intrinsics.checkNotNullParameter(it, "it");
                                    TimonCalendarManager timonCalendarManager = TimonCalendarManager.INSTANCE;
                                    Context context2 = c21282418Ah2.LIZ;
                                    final String str2 = eventId;
                                    final String str3 = asString2;
                                    timonCalendarManager.deleteEvent(context2, str2, new ICalendarEventCallback() { // from class: X.18Af
                                        @Override // com.bytedance.timon.calendar.ICalendarEventCallback
                                        public final void onResult(boolean z, ResultCode errorCode, String msg) {
                                            Intrinsics.checkNotNullParameter(errorCode, "errorCode");
                                            Intrinsics.checkNotNullParameter(msg, "msg");
                                            if (z) {
                                                MiddlewareLiveLogger.inst().sendLog("livesdk_system_calendar_cancel", MapsKt__MapsKt.mapOf(TuplesKt.to("event_id", str2), TuplesKt.to("anchor_id", str3)), new Object[0]);
                                                it.onSuccess(ICalendarManager.ErrorCode.Success);
                                                return;
                                            }
                                            int i = C21283618At.LIZ[errorCode.ordinal()];
                                            if (i != 1) {
                                                if (i != 2) {
                                                    if (i != 3) {
                                                        if (i != 4) {
                                                            it.onSuccess(ICalendarManager.ErrorCode.Unknown);
                                                            return;
                                                        } else {
                                                            it.onSuccess(ICalendarManager.ErrorCode.NoAccount);
                                                            return;
                                                        }
                                                    }
                                                    it.onSuccess(ICalendarManager.ErrorCode.NoPermission);
                                                    return;
                                                }
                                                it.onSuccess(ICalendarManager.ErrorCode.ArgumentError);
                                                return;
                                            }
                                            it.onSuccess(ICalendarManager.ErrorCode.NotFound);
                                        }
                                    });
                                }
                            });
                            Intrinsics.checkNotNullExpressionValue(singleFromCallable, "create(...)");
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.l.bro1.j.new.liv151", "rem", "java/lang/Throwable", ProfileManager.VERSION);
                        ALogger.throwable(5, "CalendarManager", "failed to add calendar event", th);
                        singleFromCallable = Single.fromCallable(new Callable() { // from class: X.18Aq
                            @Override // java.util.concurrent.Callable
                            public final Object call() {
                                return ICalendarManager.ErrorCode.Unknown;
                            }
                        });
                        Intrinsics.checkNotNullExpressionValue(singleFromCallable, "fromCallable(...)");
                    }
                    Disposable disposableSubscribe3 = singleFromCallable.subscribeOn(Schedulers.io()).subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 91), 92), new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 92), 92));
                    Intrinsics.checkNotNullExpressionValue(disposableSubscribe3, "subscribe(...)");
                    LJIIIIZZ(disposableSubscribe3);
                    return;
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("unknown action ");
            sb.append(asString3);
            finishWithFailure(new IllegalArgumentException(StringBuilderCache.release(sb)));
            return;
        }
        if (asString3 != null) {
            int iHashCode2 = asString3.hashCode();
            if (iHashCode2 != -934610812) {
                if (iHashCode2 != 96417) {
                    if (iHashCode2 == 102230 && asString3.equals(FetchV3Method.METHOD_GET)) {
                        Disposable disposableSubscribe4 = Single.fromCallable(new ACallableS26S1100000_43(this, asJsonObject.get("event_id").getAsString(), 0)).subscribeOn(Schedulers.io()).subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS516S0200000_43(this, gson, 13), 92), new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 88), 92));
                        Intrinsics.checkNotNullExpressionValue(disposableSubscribe4, "subscribe(...)");
                        LJIIIIZZ(disposableSubscribe4);
                        return;
                    }
                } else if (asString3.equals("add")) {
                    ICalendarManager iCalendarManager = this.c;
                    Intrinsics.checkNotNull(iCalendarManager);
                    Object objFromJson2 = GsonProtectorUtils.fromJson(gson, (JsonElement) asJsonObject, (Class<Object>) ICalendarManager.EventParams.class);
                    Intrinsics.checkNotNullExpressionValue(objFromJson2, "fromJson(...)");
                    Disposable disposableSubscribe5 = ((CalendarManager) iCalendarManager).LJIIIIZZ((ICalendarManager.EventParams) objFromJson2, this.a).subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 94), 92), new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 95), 92));
                    Intrinsics.checkNotNullExpressionValue(disposableSubscribe5, "subscribe(...)");
                    LJIIIIZZ(disposableSubscribe5);
                    return;
                }
            } else if (asString3.equals("remove")) {
                String asString4 = asJsonObject.get("event_id").getAsString();
                JsonElement jsonElement2 = asJsonObject.get("anchor_id");
                if (jsonElement2 != null && (asString = jsonElement2.getAsString()) != null) {
                    str = asString;
                }
                Disposable disposableSubscribe6 = Single.fromCallable(new ACallableS10S2100000_43(this, asString4, str, 0)).subscribeOn(Schedulers.io()).subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 86), 92), new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 87), 92));
                Intrinsics.checkNotNullExpressionValue(disposableSubscribe6, "subscribe(...)");
                LJIIIIZZ(disposableSubscribe6);
                return;
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("unknown action ");
        sb2.append(asString3);
        finishWithFailure(new IllegalArgumentException(StringBuilderCache.release(sb2)));
    }
}
