package com.bytedance.android.accessibilityLib_Core.processor;

import X.C547500LSn;
import X.C563070Lvy;
import X.C563370LwS;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.bytedance.android.accessibilityLib_Core.config.remote.repo.HttpConfigFileProvider;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.ThreadPoolDispatcherKt;

/* loaded from: classes6.dex */
public final class RemoteConfigProcessor {
    public static final CoroutineScope LIZ = CoroutineScopeKt.CoroutineScope(ThreadPoolDispatcherKt.newSingleThreadContext("RemoteConfigProcessor").plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)).plus(new C547500LSn(CoroutineExceptionHandler.Key)));
    public static final C563070Lvy LIZIZ = new C563070Lvy(new HttpConfigFileProvider());
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(8));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(9));
    public static boolean LJ;

    public static final class InternalHandler extends TransmitHandler {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public InternalHandler(Looper looper) {
            super(looper);
            Intrinsics.checkNotNullParameter(looper, "looper");
        }

        @Override // android.os.Handler
        public final void handleMessage(Message msg) {
            try {
                StackCarrier.replay(msg);
                Intrinsics.checkNotNullParameter(msg, "msg");
                super.handleMessage(msg);
                BuildersKt__Builders_commonKt.async$default(RemoteConfigProcessor.LIZ, null, null, new RemoteConfigProcessor$InternalHandler$handleMessage$1(null), 3, null);
            } finally {
                StackCarrier.restore();
            }
        }
    }

    public static void LIZ(boolean z) {
        BuildersKt__Builders_commonKt.launch$default(LIZ, null, null, new RemoteConfigProcessor$process$1(z, null), 3, null);
        if (!C563370LwS.LIZIZ) {
            ((Handler) LIZLLL.getValue()).sendEmptyMessageDelayed(1, 60000L);
        }
    }
}
