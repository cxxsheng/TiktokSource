package cn.ever.cloud.sdk;

import cn.ever.cloud.android.config.ExtDepend;

/* loaded from: classes5.dex */
public final class UserSdkProxy$buildSdkComponent$extDepend$1 implements ExtDepend {
    public final /* synthetic */ UserSdkProxy this$0;

    public UserSdkProxy$buildSdkComponent$extDepend$1(UserSdkProxy userSdkProxy) {
        this.this$0 = userSdkProxy;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x004f  */
    @Override // cn.ever.cloud.android.config.ExtDepend
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object getThumbnailInfo(java.lang.String r6, int r7, kotlin.coroutines.Continuation<? super cn.ever.cloud.android.entity.ThumbnailInfo> r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof cn.ever.cloud.sdk.UserSdkProxy$buildSdkComponent$extDepend$1$getThumbnailInfo$1
            if (r0 == 0) goto L4f
            r4 = r8
            cn.ever.cloud.sdk.UserSdkProxy$buildSdkComponent$extDepend$1$getThumbnailInfo$1 r4 = (cn.ever.cloud.sdk.UserSdkProxy$buildSdkComponent$extDepend$1$getThumbnailInfo$1) r4
            int r2 = r4.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L4f
            int r2 = r2 - r1
            r4.label = r2
        L12:
            java.lang.Object r1 = r4.result
            java.lang.Object r3 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r4.label
            r2 = 1
            if (r0 == 0) goto L2b
            if (r0 != r2) goto L55
            kotlin.ResultKt.throwOnFailure(r1)
        L22:
            cn.ever.cloud.sdk.entity.EcThumbnailInfo r1 = (cn.ever.cloud.sdk.entity.EcThumbnailInfo) r1
            if (r1 == 0) goto L5d
            cn.ever.cloud.android.entity.ThumbnailInfo r0 = cn.ever.cloud.sdk.mapper.MapperKt.toThumbnailInfo(r1)
            return r0
        L2b:
            kotlin.ResultKt.throwOnFailure(r1)
            cn.ever.cloud.sdk.UserSdkProxy r0 = r5.this$0
            cn.ever.cloud.sdk.DependConfig r0 = r0.dependConfig
            cn.ever.cloud.sdk.depend.ExtDelegate r1 = r0.getExtDelegate()
            if (r7 == r2) goto L4d
            r0 = 2
            if (r7 == r0) goto L42
            r0 = 3
            if (r7 == r0) goto L4d
            r0 = 4
            if (r7 == r0) goto L4d
            r0 = 0
        L42:
            if (r1 == 0) goto L5d
            r4.label = r2
            java.lang.Object r1 = r1.getThumbnailInfoByPath(r6, r0, r4)
            if (r1 != r3) goto L22
            return r3
        L4d:
            r0 = 1
            goto L42
        L4f:
            cn.ever.cloud.sdk.UserSdkProxy$buildSdkComponent$extDepend$1$getThumbnailInfo$1 r4 = new cn.ever.cloud.sdk.UserSdkProxy$buildSdkComponent$extDepend$1$getThumbnailInfo$1
            r4.<init>(r5, r8)
            goto L12
        L55:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L5d:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.ever.cloud.sdk.UserSdkProxy$buildSdkComponent$extDepend$1.getThumbnailInfo(java.lang.String, int, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
