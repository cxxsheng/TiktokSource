package cn.ever.cloud.android.runtime;

import cn.ever.cloud.android.config.ExtDepend;
import com.tt.miniapphost.AppbrandHostConstants;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class RuntimeExtManager {
    public static final Companion Companion = new Companion();
    public final ExtDepend extDepend;

    public static final class Companion {
    }

    @DebugMetadata(c = "cn.ever.cloud.android.runtime.RuntimeExtManager", f = "RuntimeExtManager.kt", i = {0}, l = {24}, m = "getPreviewBase64", n = {AppbrandHostConstants.Schema_RESERVED_FIELD.PATH}, s = {"L$0"})
    /* renamed from: cn.ever.cloud.android.runtime.RuntimeExtManager$getPreviewBase64$1, reason: invalid class name */
    public static final class AnonymousClass1 extends ContinuationImpl {
        public Object L$0;
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RuntimeExtManager.this.getPreviewBase64(null, 0, this);
        }
    }

    public RuntimeExtManager(ExtDepend extDepend) {
        Intrinsics.checkNotNullParameter(extDepend, "extDepend");
        this.extDepend = extDepend;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getPreviewBase64(java.lang.String r8, int r9, kotlin.coroutines.Continuation<? super java.lang.String> r10) {
        /*
            r7 = this;
            boolean r0 = r10 instanceof cn.ever.cloud.android.runtime.RuntimeExtManager.AnonymousClass1
            if (r0 == 0) goto L27
            r6 = r10
            cn.ever.cloud.android.runtime.RuntimeExtManager$getPreviewBase64$1 r6 = (cn.ever.cloud.android.runtime.RuntimeExtManager.AnonymousClass1) r6
            int r2 = r6.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L27
            int r2 = r2 - r1
            r6.label = r2
        L12:
            java.lang.Object r3 = r6.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r6.label
            r5 = 0
            java.lang.String r4 = "RuntimeExtManager"
            r1 = 1
            if (r0 == 0) goto L35
            if (r0 != r1) goto L2d
            java.lang.Object r8 = r6.L$0
            java.lang.String r8 = (java.lang.String) r8
            goto L45
        L27:
            cn.ever.cloud.android.runtime.RuntimeExtManager$getPreviewBase64$1 r6 = new cn.ever.cloud.android.runtime.RuntimeExtManager$getPreviewBase64$1
            r6.<init>(r10)
            goto L12
        L2d:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L35:
            kotlin.ResultKt.throwOnFailure(r3)
            cn.ever.cloud.android.config.ExtDepend r0 = r7.extDepend     // Catch: java.lang.Throwable -> L4b
            r6.L$0 = r8     // Catch: java.lang.Throwable -> L4b
            r6.label = r1     // Catch: java.lang.Throwable -> L4b
            java.lang.Object r3 = r0.getThumbnailInfo(r8, r9, r6)     // Catch: java.lang.Throwable -> L4b
            if (r3 != r2) goto L48
            return r2
        L45:
            kotlin.ResultKt.throwOnFailure(r3)     // Catch: java.lang.Throwable -> L4b
        L48:
            cn.ever.cloud.android.entity.ThumbnailInfo r3 = (cn.ever.cloud.android.entity.ThumbnailInfo) r3     // Catch: java.lang.Throwable -> L4b
            goto L66
        L4b:
            r3 = move-exception
            cn.ever.cloud.utils.LogHelper r2 = cn.ever.cloud.utils.LogHelper.INSTANCE
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "get thumbnail info occur error, "
            r1.append(r0)
            java.lang.String r0 = r3.getMessage()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.e(r4, r0)
            r3 = r5
        L66:
            if (r3 == 0) goto L96
            cn.ever.cloud.utils.LogHelper r2 = cn.ever.cloud.utils.LogHelper.INSTANCE
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "get thumbnail info, path: "
            r1.append(r0)
            r1.append(r8)
            java.lang.String r0 = ", resolution: "
            r1.append(r0)
            java.lang.String r0 = r3.getResolution()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.i(r4, r0)
            java.nio.ByteBuffer r0 = r3.getThumbnail()
            byte[] r1 = r0.array()
            r0 = 2
            java.lang.String r5 = android.util.Base64.encodeToString(r1, r0)
        L96:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.ever.cloud.android.runtime.RuntimeExtManager.getPreviewBase64(java.lang.String, int, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
