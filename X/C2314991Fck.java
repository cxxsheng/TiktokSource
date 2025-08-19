package X;

import com.ss.ugc.effectplatform.EffectConfig;
import com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener;
import com.ss.ugc.effectplatform.model.ExceptionResult;
import com.ss.ugc.effectplatform.model.net.PreloadResponse;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Fck, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2314991Fck implements IEffectPlatformBaseListener<PreloadResponse> {
    public final C2314651FcC LIZ;
    public final /* synthetic */ EffectConfig LIZIZ;
    public final /* synthetic */ String LIZJ;

    /* JADX WARN: Removed duplicated region for block: B:16:0x0066  */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.1Fcl] */
    @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onSuccess(com.ss.ugc.effectplatform.model.net.PreloadResponse r10) {
        /*
            r9 = this;
            com.ss.ugc.effectplatform.model.net.PreloadResponse r10 = (com.ss.ugc.effectplatform.model.net.PreloadResponse) r10
            java.lang.String r0 = "response"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            X.1FfV<java.lang.String, java.lang.Long> r3 = X.C2315551Fde.LIZIZ
            java.lang.String r2 = r9.LIZJ
            long r0 = java.lang.System.currentTimeMillis()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            r3.put(r2, r0)
            com.ss.ugc.effectplatform.model.net.PreloadResponseModel r6 = r10.getData()
            if (r6 == 0) goto L65
            com.ss.ugc.effectplatform.EffectConfig r5 = r9.LIZIZ
            java.lang.String r4 = r9.LIZJ
            java.util.List r0 = r6.getPreload_resource_list()
            if (r0 == 0) goto L36
            X.1FcC r2 = r9.LIZ
            int r1 = r0.size()
            r2.getClass()
            X.0weV r0 = new X.0weV
            r0.<init>(r1)
            r2.LJFF = r0
        L36:
            java.lang.Long r0 = r6.getProtection_period()
            r7 = 0
            if (r0 == 0) goto L66
            long r2 = r0.longValue()
            int r0 = (r2 > r7 ? 1 : (r2 == r7 ? 0 : -1))
            if (r0 <= 0) goto L66
            r0 = 1000(0x3e8, float:1.401E-42)
            long r0 = (long) r0
            long r2 = r2 * r0
        L4a:
            X.C2315551Fde.LIZJ = r2
            com.ss.ugc.effectplatform.task.PreloadDeleteTask r3 = new com.ss.ugc.effectplatform.task.PreloadDeleteTask
            com.ss.ugc.effectplatform.model.net.DeleteCmd r2 = r6.getDelete_cmd()
            java.lang.String r1 = X.C2316971Ffw.LIZ()
            X.1Fcl r0 = new X.1Fcl
            r0.<init>()
            r3.<init>(r5, r2, r1, r0)
            X.1FfH r0 = r5.LJJIIZ
            if (r0 == 0) goto L65
            r0.LIZ(r3)
        L65:
            return
        L66:
            r2 = 3600000(0x36ee80, double:1.7786363E-317)
            goto L4a
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2314991Fck.onSuccess(java.lang.Object):void");
    }

    @Override // com.ss.ugc.effectplatform.listener.IEffectPlatformBaseListener
    public final void onFail(PreloadResponse preloadResponse, ExceptionResult exception) {
        Intrinsics.checkNotNullParameter(exception, "exception");
    }

    public C2314991Fck(EffectConfig effectConfig, String str) {
        this.LIZIZ = effectConfig;
        this.LIZJ = str;
        this.LIZ = new C2314651FcC(effectConfig, str);
    }
}
