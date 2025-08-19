package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.1B36, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1B36 {
    public C1B37 LIZ = C1B3H.LIZIZ;

    public final void LIZIZ(C1B37 newState) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(newState, "newState");
        try {
            LIZJ(newState);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ml.vi.cha1.mid9.mlr2", "nosta1cha1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("cur_state", Reflection.getOrCreateKotlinClass(this.LIZ.getClass()).getSimpleName());
            eventMapBuilderNewBuilder.appendParam("new_state", Reflection.getOrCreateKotlinClass(newState.getClass()).getSimpleName());
            TrackerAttributionWrapper.mobClickHelperOnEventV3("ml_channel_refresh_state_error", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.ml.video.channel.middleware.MLRefreshStateController", "com.ss.android.ugc.aweme.ml.video.channel.middleware.MLRefreshStateController", "notifyStateChanged", "(Lcom/ss/android/ugc/aweme/ml/video/channel/middleware/MLRefreshState;)V", "0");
            this.LIZ = C1B3H.LIZIZ;
        }
    }

    public final void LIZJ(C1B37 c1b37) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MLRefreshState stateChange: ");
        sb.append(this.LIZ);
        sb.append(" -> ");
        sb.append(c1b37);
        C21331418Td.LIZIZ(StringBuilderCache.release(sb));
        String str = "auto";
        if (Intrinsics.areEqual(c1b37, C1B3I.LIZIZ)) {
            C1B37 c1b372 = this.LIZ;
            if (c1b372 instanceof C1B3E) {
                LIZ("auto", "cancel", c1b37.LIZ);
            } else if (c1b372 instanceof C1B39) {
                Intrinsics.checkNotNull(c1b372, "null cannot be cast to non-null type com.ss.android.ugc.aweme.ml.video.channel.middleware.MLRefreshState.ManualRefresh");
                LIZ(((C1B39) c1b372).LIZIZ, "cancel", c1b37.LIZ);
            }
            this.LIZ = c1b37;
            return;
        }
        String str2 = "success";
        if (c1b37 instanceof C1B3C) {
            C1B37 c1b373 = this.LIZ;
            if (!(c1b373 instanceof C1B3E)) {
                Intrinsics.checkNotNull(c1b373, "null cannot be cast to non-null type com.ss.android.ugc.aweme.ml.video.channel.middleware.MLRefreshState.ManualRefresh");
                str = ((C1B39) c1b373).LIZIZ;
            }
            boolean z = c1b37.LIZ;
            if (!((C1B3C) c1b37).LIZIZ) {
                str2 = "failed";
            }
            LIZ(str, str2, z);
            this.LIZ = C1B3H.LIZIZ;
            return;
        }
        String str3 = "loadmore";
        if (Intrinsics.areEqual(c1b37, C1B3G.LIZIZ)) {
            C1B37 c1b374 = this.LIZ;
            if (c1b374 instanceof C1B3D) {
                LIZ("auto_loadmore", "cancel", c1b37.LIZ);
            } else if (c1b374 instanceof C1B3F) {
                LIZ("loadmore", "cancel", c1b37.LIZ);
            }
            this.LIZ = c1b37;
            return;
        }
        if (c1b37 instanceof C1B3B) {
            if (this.LIZ instanceof C1B3D) {
                str3 = "auto_loadmore";
            }
            boolean z2 = c1b37.LIZ;
            if (!((C1B3B) c1b37).LIZIZ) {
                str2 = "failed";
            }
            LIZ(str3, str2, z2);
            this.LIZ = C1B3H.LIZIZ;
            return;
        }
        this.LIZ = c1b37;
    }

    public static void LIZ(String method, String result, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(result, "result");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_mediumvideo");
        eventMapBuilderNewBuilder.appendParam("refresh_method", method);
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        eventMapBuilderNewBuilder.appendParam("is_cache", str);
        eventMapBuilderNewBuilder.appendParam("refresh_result", result);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("refresh_homepage_mediumvideo", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.ml.video.channel.mob.business.MLChannelCardMobKt", "com.ss.android.ugc.aweme.ml.video.channel.mob.business.MLChannelCardMobKt", "mobRefreshOpt", "(Ljava/lang/String;ZLjava/lang/String;)V", ProfileManager.VERSION);
    }
}
