package com.bytedance.android.live.openplatform.impl.minigamecommon.lottery;

import X.C1486800ogV;
import X.C1606010rmm;
import X.C1635900sYz;
import X.C17AI;
import X.C17R1;
import X.C21071617Rf;
import X.C21072517Ro;
import X.InterfaceC1162704Zy;
import X.InterfaceC1459970nzE;
import X.InterfaceC1476180oPN;
import X.InterfaceC2350361Gsh;
import Y.AConsumerS117S0100000_30;
import Y.AFunctionS463S0100000_30;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.bytedance.android.annie.util.ThreadUtils;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.openplatform.impl.minigamecommon.lottery.MiniGameLotteryEvent;
import com.bytedance.android.live.profit.lottery.LotteryState;
import com.bytedance.android.live.profit.lottery.ParticipateStatus;
import com.bytedance.android.livehostapi.business.IHostLiveOpenPlatform;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Predicate;
import io.reactivex.subjects.PublishSubject;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public final class MiniGameLotteryEvent {
    public static CompositeDisposable LIZIZ;
    public static Long LIZLLL;
    public static String LJ;
    public static final MiniGameLotteryEvent LIZ = new MiniGameLotteryEvent();
    public static final Map<Long, Pair<Boolean, Boolean>> LIZJ = new LinkedHashMap();

    public static Integer LIZJ(String str) {
        Unit unit;
        if (str == null) {
            return null;
        }
        try {
            JSONArray jSONArrayOptJSONArray = new JSONObject(str).optJSONArray("condition_list");
            if (jSONArrayOptJSONArray != null) {
                int length = jSONArrayOptJSONArray.length();
                int iOptInt = 0;
                for (int i = 0; i < length; i++) {
                    JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArrayOptJSONArray, i);
                    Intrinsics.checkNotNullExpressionValue(jSONObject, "this.getJSONObject(i)");
                    if (jSONObject.optInt("type") == 53) {
                        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("game_play");
                        if (jSONObjectOptJSONObject != null) {
                            iOptInt = jSONObjectOptJSONObject.optInt("play_seconds");
                        }
                        return Integer.valueOf(iOptInt);
                    }
                }
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m1866constructorimpl(unit);
            return null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.o.im.min51.lot1.min75", "gmigalot1con18ti", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return null;
        }
    }

    public static void LIZ(InterfaceC1459970nzE miniAppInstance) {
        PublishSubject publishSubjectLIZ;
        Observable<R> map;
        Disposable disposableSubscribe;
        Intrinsics.checkNotNullParameter(miniAppInstance, "miniAppInstance");
        LIZIZ = new CompositeDisposable();
        C17R1 c17r1LJFF = C1635900sYz.LJFF();
        if (c17r1LJFF != null) {
            InterfaceC1476180oPN value = c17r1LJFF.VH0().getValue();
            if (value != null && (publishSubjectLIZ = value.LIZ()) != null && (map = publishSubjectLIZ.map(new AFunctionS463S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(241), 35))) != 0 && (disposableSubscribe = map.subscribe(new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(242), 430))) != null) {
                RxUtilKt.LIZIZ(disposableSubscribe, LIZIZ);
            }
            Observable<? extends ParticipateStatus> observableOnValueChanged = c17r1LJFF.fr0().onValueChanged();
            final ALambdaS914S0100000_30 aLambdaS914S0100000_30 = new ALambdaS914S0100000_30(c17r1LJFF, 984);
            RxUtilKt.LIZIZ(observableOnValueChanged.filter(new Predicate(aLambdaS914S0100000_30) { // from class: X.0oPM
                public final /* synthetic */ Function1 a;

                {
                    Intrinsics.checkNotNullParameter(aLambdaS914S0100000_30, "function");
                    this.a = aLambdaS914S0100000_30;
                }

                @Override // io.reactivex.functions.Predicate
                public final /* synthetic */ boolean test(Object obj) {
                    return ((Boolean) this.a.invoke(obj)).booleanValue();
                }
            }).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(c17r1LJFF, 985), 430)), LIZIZ);
            RxUtilKt.LIZIZ(c17r1LJFF.Dy().onEvent().subscribe(new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(243), 430)), LIZIZ);
        }
        miniAppInstance.LIZIZ("show_live_lottery_task", new InterfaceC2350361Gsh() { // from class: X.0oPL
            @Override // X.InterfaceC2350361Gsh
            public final Bundle LIZ(Bundle bundle) {
                if (bundle != null) {
                    long j = bundle.getLong("lottery_id");
                    MiniGameLotteryEvent.LIZLLL = Long.valueOf(j);
                    MiniGameLotteryEvent.LIZ.LJ(j, false, false);
                    return null;
                }
                return null;
            }
        });
    }

    public final void LIZIZ(Context context) {
        Map<Long, Pair<Boolean, Boolean>> map;
        Pair pair;
        String str;
        InterfaceC1162704Zy<? extends InterfaceC1476180oPN> interfaceC1162704ZyVH0;
        InterfaceC1476180oPN value;
        LotteryState state;
        C21072517Ro c21072517RoLIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        Long l = LIZLLL;
        synchronized (this) {
            map = LIZJ;
            pair = (Pair) ((LinkedHashMap) map).get(l);
        }
        if (pair != null) {
            boolean zBooleanValue = ((Boolean) pair.getFirst()).booleanValue();
            boolean zBooleanValue2 = ((Boolean) pair.getSecond()).booleanValue();
            if (!zBooleanValue) {
                if (zBooleanValue2) {
                    final String str2 = "已成功参与福袋";
                    AsyncStackHandler.postAtFrontOfQueue(ThreadUtils.LIZ(), new Runnable() { // from class: X.0ZMm
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            ToastUtil.centerToast(str2);
                        }
                    });
                } else {
                    C17R1 c17r1LJFF = C1635900sYz.LJFF();
                    if (c17r1LJFF != null && (interfaceC1162704ZyVH0 = c17r1LJFF.VH0()) != null && (value = interfaceC1162704ZyVH0.getValue()) != null && (state = value.getState()) != null && (c21072517RoLIZ = C21071617Rf.LIZ(state)) != null) {
                        str = c21072517RoLIZ.LJIIIIZZ;
                    } else {
                        str = null;
                    }
                    Integer numLIZJ = LIZJ(str);
                    if (numLIZJ != null) {
                        int iIntValue = numLIZJ.intValue();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("未达成在小游戏停留");
                        sb.append(iIntValue);
                        sb.append('s');
                        final String strRelease = StringBuilderCache.release(sb);
                        AsyncStackHandler.postAtFrontOfQueue(ThreadUtils.LIZ(), new Runnable() { // from class: X.0ZMm
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                ToastUtil.centerToast(strRelease);
                            }
                        });
                    }
                }
            }
        }
        ((LinkedHashMap) map).clear();
        LIZLLL = null;
        CompositeDisposable compositeDisposable = LIZIZ;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
        LIZIZ = null;
        String str3 = LJ;
        if (str3 != null) {
            Uri uri = Uri.parse(str3);
            C17AI c17ai = (C17AI) C1486800ogV.LIZ(C17AI.class);
            Intrinsics.checkNotNull(uri);
            if (c17ai.eY(context, uri, null) == null) {
                ALogger.i("MiniGameLotteryEvent", "exit minigame open failed schema failed");
            }
        }
        LJ = null;
    }

    public static void LIZLLL(String str, JSONObject jSONObject) {
        IHostLiveOpenPlatform iHostLiveOpenPlatformLJIJJ = C1606010rmm.LIZIZ.LJIJJ();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("to_state", str);
            Result.m1866constructorimpl(jSONObject2.put(MiPushMessage.KEY_EXTRA, jSONObject));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.o.im.min51.lot1.min75", "senlot1sta1e", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        iHostLiveOpenPlatformLJIJJ.dispatchMiniGameEvent("live_lottery_state", jSONObject2);
    }

    public final synchronized void LJ(long j, boolean z, boolean z2) {
        LIZJ.put(Long.valueOf(j), new Pair<>(Boolean.valueOf(z), Boolean.valueOf(z2)));
    }
}
