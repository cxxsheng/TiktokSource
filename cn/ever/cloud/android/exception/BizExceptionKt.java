package cn.ever.cloud.android.exception;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* loaded from: classes6.dex */
public final class BizExceptionKt {

    @DebugMetadata(c = "cn.ever.cloud.android.exception.BizExceptionKt", f = "BizException.kt", i = {}, l = {31}, m = "checkException", n = {}, s = {})
    /* renamed from: cn.ever.cloud.android.exception.BizExceptionKt$checkException$1, reason: invalid class name */
    public static final class AnonymousClass1 extends ContinuationImpl {
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BizExceptionKt.checkException(null, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <T> java.lang.Object checkException(kotlin.jvm.functions.Function1<? super kotlin.coroutines.Continuation<? super T>, ? extends java.lang.Object> r5, kotlin.coroutines.Continuation<? super T> r6) throws cn.ever.cloud.android.exception.BizException {
        /*
            boolean r0 = r6 instanceof cn.ever.cloud.android.exception.BizExceptionKt.AnonymousClass1
            if (r0 == 0) goto L20
            r4 = r6
            cn.ever.cloud.android.exception.BizExceptionKt$checkException$1 r4 = (cn.ever.cloud.android.exception.BizExceptionKt.AnonymousClass1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L20
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r3 = r4.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r4.label
            r0 = 1
            if (r1 == 0) goto L32
            if (r1 != r0) goto L2a
            goto L26
        L20:
            cn.ever.cloud.android.exception.BizExceptionKt$checkException$1 r4 = new cn.ever.cloud.android.exception.BizExceptionKt$checkException$1
            r4.<init>(r6)
            goto L12
        L26:
            kotlin.ResultKt.throwOnFailure(r3)     // Catch: java.lang.Throwable -> L3f
            return r3
        L2a:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L32:
            kotlin.ResultKt.throwOnFailure(r3)
            r4.label = r0     // Catch: java.lang.Throwable -> L3f
            java.lang.Object r3 = r5.invoke(r4)     // Catch: java.lang.Throwable -> L3f
            if (r3 != r2) goto L3e
            return r2
        L3e:
            return r3
        L3f:
            r4 = move-exception
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
            cn.ever.cloud.android.exception.BizException r3 = new cn.ever.cloud.android.exception.BizException
            cn.ever.cloud.utils.error.ErrorCode r0 = cn.ever.cloud.utils.error.ErrorCode.CLIENT_OTHER
            int r2 = r0.getCode()
            java.lang.String r0 = r4.getMessage()
            java.lang.String r1 = cn.ever.cloud.utils.KotlinExtKt.getOrDefault(r0)
            java.lang.Throwable r0 = r4.getCause()
            r3.<init>(r2, r1, r0)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.ever.cloud.android.exception.BizExceptionKt.checkException(kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
