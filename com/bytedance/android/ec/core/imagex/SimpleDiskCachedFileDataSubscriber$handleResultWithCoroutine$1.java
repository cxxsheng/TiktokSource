package com.bytedance.android.ec.core.imagex;

import X.AbstractC541290L4q;
import com.facebook.datasource.DataSource;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.android.ec.core.imagex.SimpleDiskCachedFileDataSubscriber$handleResultWithCoroutine$1", f = "ImageExtensions.kt", i = {0, 0, 0}, l = {1132}, m = "invokeSuspend", n = {"cacheKey", "loopCount", "startTimestamp"}, s = {"L$2", "I$0", "J$0"})
/* loaded from: classes5.dex */
public final class SimpleDiskCachedFileDataSubscriber$handleResultWithCoroutine$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ DataSource<Void> $dataSource;
    public int I$0;
    public long J$0;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public final /* synthetic */ AbstractC541290L4q this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SimpleDiskCachedFileDataSubscriber$handleResultWithCoroutine$1(AbstractC541290L4q abstractC541290L4q, DataSource<Void> dataSource, Continuation<? super SimpleDiskCachedFileDataSubscriber$handleResultWithCoroutine$1> continuation) {
        super(2, continuation);
        this.this$0 = abstractC541290L4q;
        this.$dataSource = dataSource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SimpleDiskCachedFileDataSubscriber$handleResultWithCoroutine$1(this.this$0, this.$dataSource, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x003e A[PHI: r3 r4 r6 r7 r8 r10
      0x003e: PHI (r3v4 com.facebook.binaryresource.BinaryResource) = (r3v1 com.facebook.binaryresource.BinaryResource), (r3v6 com.facebook.binaryresource.BinaryResource) binds: [B:9:0x002c, B:19:0x0087] A[DONT_GENERATE, DONT_INLINE]
      0x003e: PHI (r4v2 long) = (r4v1 long), (r4v3 long) binds: [B:9:0x002c, B:19:0x0087] A[DONT_GENERATE, DONT_INLINE]
      0x003e: PHI (r6v2 X.0L4q) = (r6v0 X.0L4q), (r6v3 X.0L4q) binds: [B:9:0x002c, B:19:0x0087] A[DONT_GENERATE, DONT_INLINE]
      0x003e: PHI (r7v2 com.facebook.datasource.DataSource<java.lang.Void>) = (r7v0 com.facebook.datasource.DataSource<java.lang.Void>), (r7v3 com.facebook.datasource.DataSource<java.lang.Void>) binds: [B:9:0x002c, B:19:0x0087] A[DONT_GENERATE, DONT_INLINE]
      0x003e: PHI (r8v1 com.facebook.cache.common.CacheKey) = (r8v0 com.facebook.cache.common.CacheKey), (r8v2 com.facebook.cache.common.CacheKey) binds: [B:9:0x002c, B:19:0x0087] A[DONT_GENERATE, DONT_INLINE]
      0x003e: PHI (r10v1 int) = (r10v0 int), (r10v3 int) binds: [B:9:0x002c, B:19:0x0087] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0040 A[Catch: all -> 0x00b3, TryCatch #0 {all -> 0x00b3, blocks: (B:14:0x005f, B:15:0x0062, B:17:0x0070, B:18:0x007c, B:11:0x0040, B:20:0x0089, B:22:0x008d, B:24:0x0095, B:26:0x009b, B:27:0x009e, B:28:0x00aa, B:29:0x00ae, B:9:0x002c), top: B:35:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0070 A[Catch: all -> 0x00b3, TryCatch #0 {all -> 0x00b3, blocks: (B:14:0x005f, B:15:0x0062, B:17:0x0070, B:18:0x007c, B:11:0x0040, B:20:0x0089, B:22:0x008d, B:24:0x0095, B:26:0x009b, B:27:0x009e, B:28:0x00aa, B:29:0x00ae, B:9:0x002c), top: B:35:0x0008 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x005c -> B:15:0x0062). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r16) {
        /*
            r15 = this;
            java.lang.Object r12 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r15.label
            r9 = 0
            r11 = 1
            if (r0 == 0) goto L25
            if (r0 != r11) goto L1d
            long r4 = r15.J$0
            int r10 = r15.I$0
            java.lang.Object r8 = r15.L$2
            com.facebook.cache.common.CacheKey r8 = (com.facebook.cache.common.CacheKey) r8
            java.lang.Object r7 = r15.L$1
            com.facebook.datasource.DataSource r7 = (com.facebook.datasource.DataSource) r7
            java.lang.Object r6 = r15.L$0
            X.0L4q r6 = (X.AbstractC541290L4q) r6
            goto L5f
        L1d:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L25:
            kotlin.ResultKt.throwOnFailure(r16)
            X.0L4q r6 = r15.this$0
            com.facebook.datasource.DataSource<java.lang.Void> r7 = r15.$dataSource
            com.facebook.imagepipeline.cache.DefaultCacheKeyFactory r2 = com.facebook.imagepipeline.cache.DefaultCacheKeyFactory.getInstance()     // Catch: java.lang.Throwable -> Lb3
            com.facebook.imagepipeline.request.ImageRequest r1 = r6.LIZ     // Catch: java.lang.Throwable -> Lb3
            X.0z4z r0 = r6.LIZIZ     // Catch: java.lang.Throwable -> Lb3
            com.facebook.cache.common.CacheKey r8 = r2.getEncodedCacheKey(r1, r0)     // Catch: java.lang.Throwable -> Lb3
            long r4 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> Lb3
            r3 = r9
            r10 = 0
        L3e:
            if (r3 != 0) goto L89
            int r0 = r10 + 1
            long r2 = (long) r0     // Catch: java.lang.Throwable -> Lb3
            r0 = 10
            long r2 = r2 * r0
            r0 = 50
            long r0 = java.lang.Math.min(r2, r0)     // Catch: java.lang.Throwable -> Lb3
            r15.L$0 = r6     // Catch: java.lang.Throwable -> Lb3
            r15.L$1 = r7     // Catch: java.lang.Throwable -> Lb3
            r15.L$2 = r8     // Catch: java.lang.Throwable -> Lb3
            r15.I$0 = r10     // Catch: java.lang.Throwable -> Lb3
            r15.J$0 = r4     // Catch: java.lang.Throwable -> Lb3
            r15.label = r11     // Catch: java.lang.Throwable -> Lb3
            java.lang.Object r0 = kotlinx.coroutines.DelayKt.delay(r0, r15)     // Catch: java.lang.Throwable -> Lb3
            if (r0 != r12) goto L62
            goto Lb2
        L5f:
            kotlin.ResultKt.throwOnFailure(r16)     // Catch: java.lang.Throwable -> Lb3
        L62:
            com.facebook.imagepipeline.core.ImagePipelineFactory r0 = com.facebook.imagepipeline.core.ImagePipelineFactory.getInstance()     // Catch: java.lang.Throwable -> Lb3
            com.facebook.cache.disk.FileCache r0 = r0.getMainFileCache()     // Catch: java.lang.Throwable -> Lb3
            com.facebook.binaryresource.BinaryResource r3 = r0.getResource(r8)     // Catch: java.lang.Throwable -> Lb3
            if (r3 != 0) goto L7c
            com.facebook.imagepipeline.core.ImagePipelineFactory r0 = com.facebook.imagepipeline.core.ImagePipelineFactory.getInstance()     // Catch: java.lang.Throwable -> Lb3
            com.facebook.cache.disk.FileCache r0 = r0.getSmallImageFileCache()     // Catch: java.lang.Throwable -> Lb3
            com.facebook.binaryresource.BinaryResource r3 = r0.getResource(r8)     // Catch: java.lang.Throwable -> Lb3
        L7c:
            int r10 = r10 + 1
            long r13 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> Lb3
            long r13 = r13 - r4
            r1 = 3000(0xbb8, double:1.482E-320)
            int r0 = (r13 > r1 ? 1 : (r13 == r1 ? 0 : -1))
            if (r0 < 0) goto L3e
        L89:
            boolean r0 = r3 instanceof com.facebook.binaryresource.FileBinaryResource     // Catch: java.lang.Throwable -> Lb3
            if (r0 == 0) goto Lae
            com.facebook.binaryresource.FileBinaryResource r3 = (com.facebook.binaryresource.FileBinaryResource) r3     // Catch: java.lang.Throwable -> Lb3
            java.io.File r1 = r3.getFile()     // Catch: java.lang.Throwable -> Lb3
            if (r1 == 0) goto Laa
            boolean r0 = r1.exists()     // Catch: java.lang.Throwable -> Lb3
            if (r0 == 0) goto Laa
            r6.LIZ(r1)     // Catch: java.lang.Throwable -> Lb3
        L9e:
            boolean r0 = r7.close()     // Catch: java.lang.Throwable -> Lb3
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r0)     // Catch: java.lang.Throwable -> Lb3
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> Lb3
            goto Lc6
        Laa:
            r6.LIZ(r9)     // Catch: java.lang.Throwable -> Lb3
            goto L9e
        Lae:
            r6.LIZ(r9)     // Catch: java.lang.Throwable -> Lb3
            goto L9e
        Lb2:
            return r12
        Lb3:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.e.co.ima2.SimpleDiskCachedFileDataSubscriber$handleResultWithCoroutine$1"
            java.lang.String r0 = "invokeSuspend"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
        Lc6:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.core.imagex.SimpleDiskCachedFileDataSubscriber$handleResultWithCoroutine$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
