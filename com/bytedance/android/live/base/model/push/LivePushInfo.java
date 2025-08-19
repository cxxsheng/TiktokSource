package com.bytedance.android.live.base.model.push;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS505S0200000_32;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.ALambdaS969S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class LivePushInfo {
    public static final Companion Companion = new Companion();
    public final LiveCommonPushMessage LIZ;
    public final Map<String, String> LIZIZ;
    public final InnerPushCallback LIZJ;
    public final LivePushViewStyle LIZLLL;

    public interface Env {
        LivePushInfo LIZ();

        Controller getController();
    }

    public static class Callback {
        public Function1<? super Env, Unit> LIZ;
        public Function1<? super Env, Unit> LIZIZ;
        public Function2<? super Env, ? super Boolean, Unit> LIZJ;
        public Function1<? super Env, Unit> LIZLLL;

        public Function1<Env, Unit> LIZ() {
            return this.LIZLLL;
        }

        public Function1<Env, Unit> LIZIZ() {
            return this.LIZIZ;
        }

        public Function2<Env, Boolean, Unit> LIZJ() {
            return this.LIZJ;
        }

        public Function1<Env, Unit> LIZLLL() {
            return this.LIZ;
        }

        public void LJ(Function1<? super Env, Unit> function1) {
            this.LIZ = function1;
        }

        public void setOnCountdownFinish(Function1<? super Env, Unit> function1) {
            this.LIZLLL = function1;
        }

        public void setOnPushClick(Function1<? super Env, Unit> function1) {
            this.LIZIZ = function1;
        }

        public void setOnPushDismiss(Function2<? super Env, ? super Boolean, Unit> function2) {
            this.LIZJ = function2;
        }
    }

    public static class InnerPushCallback extends Callback {
        public Function1<? super Env, Unit> LJ;
        public Function1<? super Env, Unit> LJFF;
        public Function1<? super Env, Unit> LJI;
        public Function2<? super Env, ? super Boolean, Unit> LJII;

        @Override // com.bytedance.android.live.base.model.push.LivePushInfo.Callback
        public final Function1<Env, Unit> LIZ() {
            return this.LJ;
        }

        @Override // com.bytedance.android.live.base.model.push.LivePushInfo.Callback
        public final Function1<Env, Unit> LIZIZ() {
            return this.LJI;
        }

        @Override // com.bytedance.android.live.base.model.push.LivePushInfo.Callback
        public final Function2<Env, Boolean, Unit> LIZJ() {
            return this.LJII;
        }

        @Override // com.bytedance.android.live.base.model.push.LivePushInfo.Callback
        public final Function1<Env, Unit> LIZLLL() {
            return this.LJFF;
        }

        @Override // com.bytedance.android.live.base.model.push.LivePushInfo.Callback
        public final void LJ(Function1<? super Env, Unit> function1) {
            this.LJFF = function1;
        }

        @Override // com.bytedance.android.live.base.model.push.LivePushInfo.Callback
        public final void setOnCountdownFinish(Function1<? super Env, Unit> function1) {
            this.LJ = function1;
        }

        @Override // com.bytedance.android.live.base.model.push.LivePushInfo.Callback
        public final void setOnPushClick(Function1<? super Env, Unit> function1) {
            this.LJI = function1;
        }

        @Override // com.bytedance.android.live.base.model.push.LivePushInfo.Callback
        public final void setOnPushDismiss(Function2<? super Env, ? super Boolean, Unit> function2) {
            this.LJII = function2;
        }

        public InnerPushCallback(Callback callback, ReportAction reportAction) {
            this.LJ = new ALambdaS916S0100000_32(callback, 9);
            this.LJFF = new ALambdaS505S0200000_32(callback, reportAction, 3);
            this.LJI = new ALambdaS505S0200000_32(callback, reportAction, 2);
            this.LJII = new ALambdaS969S0100000_32(callback, 5);
        }
    }

    public final Map<String, String> getLogExtra() {
        return this.LIZIZ;
    }

    public final LiveCommonPushMessage getMsg() {
        return this.LIZ;
    }

    public static final class Builder {
        public final LiveCommonPushMessage LIZ;
        public Function1<? super Callback, Unit> LIZIZ;
        public Function1<? super ReportAction, Unit> LIZJ;
        public final LivePushViewStyle LIZLLL;
        public final Map<String, String> LJ;

        public final LivePushInfo build() {
            return new LivePushInfo(this);
        }

        public final Builder callback(Function1<? super Callback, Unit> callback) {
            Intrinsics.checkNotNullParameter(callback, "callback");
            this.LIZIZ = callback;
            return this;
        }

        public final Builder report(Function1<? super ReportAction, Unit> action) {
            Intrinsics.checkNotNullParameter(action, "action");
            this.LIZJ = action;
            return this;
        }

        public Builder(LiveCommonPushMessage msg) {
            Intrinsics.checkNotNullParameter(msg, "msg");
            this.LIZ = msg;
            this.LIZLLL = LivePushViewStyle.Normal;
            this.LJ = new LinkedHashMap();
        }

        public final Builder appendLogArgs(Pair<String, ? extends Object>... pairs) {
            Intrinsics.checkNotNullParameter(pairs, "pairs");
            for (Pair<String, ? extends Object> pair : pairs) {
                String key = pair.getFirst();
                Object second = pair.getSecond();
                Intrinsics.checkNotNullParameter(key, "key");
                this.LJ.put(key, String.valueOf(second));
            }
            return this;
        }
    }

    public static class ReportAction {
        public Function1<? super LivePushInfo, Unit> LIZ;
        public Function1<? super LivePushInfo, Unit> LIZIZ;

        public void setReportClick(Function1<? super LivePushInfo, Unit> function1) {
            this.LIZIZ = function1;
        }

        public void setReportShow(Function1<? super LivePushInfo, Unit> function1) {
            this.LIZ = function1;
        }
    }

    public static final class Companion {
        public final Builder builder(LiveCommonPushMessage pushMsg) {
            Intrinsics.checkNotNullParameter(pushMsg, "pushMsg");
            return new Builder(pushMsg);
        }
    }

    public LivePushInfo(Builder builder) {
        ReportAction reportAction;
        this.LIZ = builder.LIZ;
        this.LIZIZ = builder.LJ;
        Function1<? super ReportAction, Unit> function1 = builder.LIZJ;
        Callback callback = null;
        if (function1 != null) {
            reportAction = new ReportAction();
            function1.invoke(reportAction);
        } else {
            reportAction = null;
        }
        Function1<? super Callback, Unit> function12 = builder.LIZIZ;
        if (function12 != null) {
            callback = new Callback();
            function12.invoke(callback);
        }
        this.LIZJ = new InnerPushCallback(callback, reportAction);
        this.LIZLLL = builder.LIZLLL;
    }

    public interface Controller {
        void LIZ();

        void LIZIZ(boolean z, boolean z2, Function0<Unit> function0);

        void LIZJ();

        void cancelActionCountdown();

        public static final class DefaultImpls {
            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ void dismiss$default(Controller controller, boolean z, boolean z2, Function0 function0, int i, Object obj) {
                if (obj == null) {
                    if ((i & 1) != 0) {
                        z = false;
                    }
                    if ((i & 2) != 0) {
                        z2 = true;
                    }
                    if ((i & 4) != 0) {
                        function0 = null;
                    }
                    controller.LIZIZ(z, z2, function0);
                    return;
                }
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: dismiss");
            }
        }
    }
}
