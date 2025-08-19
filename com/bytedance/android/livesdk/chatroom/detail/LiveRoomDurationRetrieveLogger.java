package com.bytedance.android.livesdk.chatroom.detail;

import X.C920980Zxt;
import X.C921010Zxw;
import Y.ACallableS114S0200000_19;
import Y.AConsumerS109S0100000_22;
import android.os.SystemClock;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.AFLambdaS380S0000000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class LiveRoomDurationRetrieveLogger {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(424));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(426));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(427));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(425));
    public static volatile boolean LJ;

    public static C921010Zxw LIZ() {
        Object value = LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (C921010Zxw) value;
    }

    public static Keva LIZIZ() {
        Object value = LIZIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Keva) value;
    }

    public static ConcurrentHashMap LIZJ() {
        return (ConcurrentHashMap) LIZJ.getValue();
    }

    @JvmStatic
    public static final boolean LIZLLL() {
        return LIZ().LIZIZ();
    }

    @JvmStatic
    public static final void LJ() {
        if (LIZLLL()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("logRetrieveLogger  isLoaded: ");
            sb.append(LJ);
            LJI(StringBuilderCache.release(sb));
            if (!LJ) {
                Observable.fromCallable(new Callable() { // from class: X.0Zxu
                    /* JADX WARN: Removed duplicated region for block: B:11:0x006f  */
                    @Override // java.util.concurrent.Callable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final java.lang.Object call() {
                        /*
                            Method dump skipped, instructions count: 454
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.CallableC920990Zxu.call():java.lang.Object");
                    }
                }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS109S0100000_22((Function1) AFLambdaS380S0000000_22.get$arr$(67), 43), new AConsumerS109S0100000_22((Function1) AFLambdaS380S0000000_22.get$arr$(68), 43));
            }
        }
    }

    @JvmStatic
    public static final void LJI(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        ALogger.i("LiveRoomDurationRetrieveLogger", msg);
    }

    @JvmStatic
    public static final void LJIIIIZZ(Long l) {
        if (LIZLLL() && l != null) {
            l.longValue();
            C920980Zxt c920980Zxt = (C920980Zxt) LIZJ().get(l);
            if (c920980Zxt != null && c920980Zxt.LJI) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("tryRemoveRecordIfResumed ");
                sb.append(l);
                sb.append(", roomRetrieveMap.size:");
                sb.append(LIZJ().size());
                LJI(StringBuilderCache.release(sb));
                c920980Zxt.LJI = false;
                LJII(true);
            }
        }
    }

    public static void LJII(boolean z) {
        if (!LJ && !z) {
            ((Observable) LIZLLL.getValue()).subscribe(new AConsumerS109S0100000_22((Function1) AFLambdaS380S0000000_22.get$arr$(71), 43), new AConsumerS109S0100000_22((Function1) AFLambdaS380S0000000_22.get$arr$(72), 43));
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Keva kevaLIZIZ = LIZIZ();
        Collection collectionValues = LIZJ().values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        List mutableList = CollectionsKt___CollectionsKt.toMutableList(collectionValues);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("storeJsonObject ");
        sb.append(mutableList);
        LJI(StringBuilderCache.release(sb));
        try {
            if (LIZ().LJ()) {
                Observable.fromCallable(new ACallableS114S0200000_19(kevaLIZIZ, mutableList, 0)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS109S0100000_22((Function1) AFLambdaS380S0000000_22.get$arr$(69), 43), new AConsumerS109S0100000_22((Function1) AFLambdaS380S0000000_22.get$arr$(70), 43));
            } else if (mutableList == null) {
                kevaLIZIZ.erase("live_room_duration_retrieve_logger_key");
            } else {
                kevaLIZIZ.storeString("live_room_duration_retrieve_logger_key", GsonHelper.get().toJson(mutableList));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.de.liv118", "sto1ret3log1", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("cannot storeGsonObject ");
            sb2.append(List.class.getSimpleName());
            sb2.append(", key=");
            sb2.append("live_room_duration_retrieve_logger_key");
            LJFF(StringBuilderCache.release(sb2), e);
        }
        LJI("storeRetrieveLogger cost " + (SystemClock.elapsedRealtime() - jElapsedRealtime));
    }

    @JvmStatic
    public static final void LJFF(String msg, Throwable e) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(e, "e");
        ALogger.e("LiveRoomDurationRetrieveLogger", msg, e);
    }
}
