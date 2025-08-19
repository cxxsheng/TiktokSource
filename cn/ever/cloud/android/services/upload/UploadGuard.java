package cn.ever.cloud.android.services.upload;

import androidx.core.view.MotionEventCompat;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* loaded from: classes6.dex */
public final class UploadGuard {

    /* renamed from: m, reason: collision with root package name */
    public final Mutex f5110m = MutexKt.Mutex$default(false, 1, null);
    public final List<Pair<Object, ReferencedMutex>> innerMutexes = new ArrayList();

    @DebugMetadata(c = "cn.ever.cloud.android.services.upload.UploadGuard", f = "UploadGuard.kt", i = {0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 3, 3, 3, 4, 4, 4}, l = {20, MotionEventCompat.AXIS_GENERIC_4, MotionEventCompat.AXIS_GENERIC_6, 40, 40}, m = "runInGuard", n = {"this", "id", "func", "this", "id", "func", "guardLock", "this", "id", "guardLock", "this", "id", "guardLock", "this", "id", "guardLock"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2"})
    /* renamed from: cn.ever.cloud.android.services.upload.UploadGuard$runInGuard$1, reason: invalid class name */
    public static final class AnonymousClass1 extends ContinuationImpl {
        public Object L$0;
        public Object L$1;
        public Object L$2;
        public Object L$3;
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UploadGuard.this.runInGuard(null, null, this);
        }
    }

    public static final class ReferencedMutex {
        public final Mutex inner;
        public final AtomicInteger innerRefCount;

        public final void acquireAdd() {
            this.innerRefCount.getAndAdd(1);
        }

        public final int getRef() {
            return this.innerRefCount.get();
        }

        public final void releaseSubtract() {
            this.innerRefCount.getAndAdd(-1);
        }

        public final void unlock() {
            Mutex.DefaultImpls.unlock$default(this.inner, null, 1, null);
        }

        public ReferencedMutex(Mutex inner) {
            Intrinsics.checkNotNullParameter(inner, "inner");
            this.inner = inner;
            this.innerRefCount = new AtomicInteger(0);
        }

        public final Object lock(Continuation<? super Unit> continuation) {
            Object objLock$default = Mutex.DefaultImpls.lock$default(this.inner, null, continuation, 1, null);
            if (objLock$default == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return objLock$default;
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(18:0|2|(2:4|(1:6)(1:50))(0)|7|(1:(1:(1:(1:(1:(5:14|15|(1:17)|18|19)(2:51|52))(5:53|60|(1:62)|63|64))(5:20|67|21|56|(1:58)(5:59|60|(0)|63|64)))(6:24|65|45|(1:55)|56|(0)(0)))(1:25))(2:26|(1:28)(1:29))|30|(2:31|(2:33|(1:70)(1:71))(2:69|44))|35|(1:37)(1:43)|(1:39)|40|(1:42)|65|45|(0)|56|(0)(0)|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0115, code lost:
    
        r1 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x012b, code lost:
    
        return r3;
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x012b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x014d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0163 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x016e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final <T> java.lang.Object runInGuard(java.lang.Object r13, kotlin.jvm.functions.Function1<? super kotlin.coroutines.Continuation<? super T>, ? extends java.lang.Object> r14, kotlin.coroutines.Continuation<? super T> r15) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 383
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.ever.cloud.android.services.upload.UploadGuard.runInGuard(java.lang.Object, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
