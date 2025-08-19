package com.bytedance.android.atm.impl.service;

import com.bytedance.android.atm.impl.service.AtmServiceImpl;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.android.atm.impl.service.AtmServiceImpl$formatEncryptedRules$1$result$1", f = "AtmServiceImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
public final class AtmServiceImpl$formatEncryptedRules$1$result$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Map<String, ? extends Object>>, Object> {
    public int label;
    public final /* synthetic */ AtmServiceImpl.C2427711 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AtmServiceImpl$formatEncryptedRules$1$result$1(AtmServiceImpl.C2427711 c2427711, Continuation continuation) {
        super(2, continuation);
        this.this$0 = c2427711;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> completion) {
        Intrinsics.checkNotNullParameter(completion, "completion");
        return new AtmServiceImpl$formatEncryptedRules$1$result$1(this.this$0, completion);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Map<String, ? extends Object>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Not initialized variable reg: 6, insn: 0x009a: MOVE (r5 I:??[OBJECT, ARRAY]) = (r6 I:??[OBJECT, ARRAY]) (LINE:17170586), block:B:45:0x009a */
    /* JADX WARN: Removed duplicated region for block: B:40:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0084  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) throws java.lang.Throwable {
        /*
            r9 = this;
            kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r9.label
            if (r0 != 0) goto Lb1
            kotlin.ResultKt.throwOnFailure(r10)
            com.bytedance.android.atm.impl.service.AtmServiceImpl$formatEncryptedRules$1 r0 = r9.this$0
            java.lang.String r1 = r0.$eventRule
            java.nio.charset.Charset r0 = kotlin.text.Charsets.UTF_8
            if (r1 == 0) goto La9
            byte[] r1 = r1.getBytes(r0)
            java.lang.String r0 = "(this as java.lang.String).getBytes(charset)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            int r0 = r1.length
            r8 = 1
            r2 = 0
            if (r0 != 0) goto L28
            r0 = 1
        L21:
            if (r0 == 0) goto L2a
            java.util.Map r1 = kotlin.collections.MapsKt.emptyMap()
            return r1
        L28:
            r0 = 0
            goto L21
        L2a:
            r5 = 0
            java.io.ByteArrayInputStream r0 = new java.io.ByteArrayInputStream     // Catch: java.lang.Exception -> L59 java.lang.Throwable -> L9c
            r0.<init>(r1)     // Catch: java.lang.Exception -> L59 java.lang.Throwable -> L9c
            java.io.ByteArrayOutputStream r7 = new java.io.ByteArrayOutputStream     // Catch: java.lang.Exception -> L59 java.lang.Throwable -> L9c
            r7.<init>()     // Catch: java.lang.Exception -> L59 java.lang.Throwable -> L9c
            java.util.zip.GZIPInputStream r6 = new java.util.zip.GZIPInputStream     // Catch: java.lang.Throwable -> L54 java.lang.Exception -> L56
            r6.<init>(r0)     // Catch: java.lang.Throwable -> L54 java.lang.Exception -> L56
            r0 = 1024(0x400, float:1.435E-42)
            byte[] r1 = new byte[r0]     // Catch: java.lang.Exception -> L52 java.lang.Throwable -> L99
        L3e:
            int r0 = r6.read(r1)     // Catch: java.lang.Exception -> L52 java.lang.Throwable -> L99
            if (r0 < 0) goto L48
            r7.write(r1, r2, r0)     // Catch: java.lang.Exception -> L52 java.lang.Throwable -> L99
            goto L3e
        L48:
            java.lang.String r0 = "UTF-8"
            java.lang.String r5 = r7.toString(r0)     // Catch: java.lang.Exception -> L52 java.lang.Throwable -> L99
            r6.close()
            goto L71
        L52:
            r4 = move-exception
            goto L5c
        L54:
            r0 = move-exception
            goto L9e
        L56:
            r4 = move-exception
            r6 = r5
            goto L5c
        L59:
            r4 = move-exception
            r7 = r5
            r6 = r5
        L5c:
            java.lang.String r3 = "c.b.a.atm.im.dat.GZipDecodeUtils"
            java.lang.String r2 = "formatEncryptedEventRules"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> L99
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)     // Catch: java.lang.Throwable -> L99
            if (r6 == 0) goto L6f
            r6.close()
        L6f:
            if (r7 == 0) goto L74
        L71:
            r7.close()
        L74:
            if (r5 == 0) goto L7d
            int r0 = r5.length()
            if (r0 == 0) goto L7d
            r8 = 0
        L7d:
            if (r8 == 0) goto L84
            java.util.Map r1 = kotlin.collections.MapsKt.emptyMap()
            return r1
        L84:
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            com.google.gson.Gson r1 = X.C463360HzX.LIZ
            java.lang.Class r0 = r0.getClass()
            java.lang.Object r1 = com.bytedance.mt.protector.impl.GsonProtectorUtils.fromJson(r1, r5, r0)
            java.lang.String r0 = "GsonUtils.getGson().from…n(ruleStr, map.javaClass)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            return r1
        L99:
            r0 = move-exception
            r5 = r6
            goto L9e
        L9c:
            r0 = move-exception
            r7 = r5
        L9e:
            if (r5 == 0) goto La3
            r5.close()
        La3:
            if (r7 == 0) goto La8
            r7.close()
        La8:
            throw r0
        La9:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type java.lang.String"
            r1.<init>(r0)
            throw r1
        Lb1:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.atm.impl.service.AtmServiceImpl$formatEncryptedRules$1$result$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
