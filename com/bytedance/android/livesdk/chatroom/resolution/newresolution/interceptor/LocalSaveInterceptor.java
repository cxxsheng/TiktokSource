package com.bytedance.android.livesdk.chatroom.resolution.newresolution.interceptor;

import X.C0ZXB;
import X.C0ZXH;
import X.C289860BHp;
import androidx.lifecycle.LiveData;
import com.bytedance.android.live.strategy.api.IStrategyService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrl;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;

/* loaded from: classes16.dex */
public final class LocalSaveInterceptor implements C0ZXH {
    public static final Lazy<C289860BHp<Integer>> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(448));
    public static final Lazy<C289860BHp<Integer>> LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(450));
    public static final Lazy<C289860BHp<Integer>> LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(449));
    public static final Lazy<C289860BHp<Integer>> LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(445));
    public static final Lazy<Boolean> LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(446));
    public static final Lazy<C289860BHp<String>> LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(447));

    public static boolean LIZLLL() {
        LiveData factor$default;
        Boolean bool;
        IStrategyService iStrategyService = (IStrategyService) ServiceManager.getService(IStrategyService.class);
        if (iStrategyService != null && (factor$default = IStrategyService.DefaultImpls.getFactor$default(iStrategyService, "resolution_memory_enable", Boolean.TRUE, false, false, 12, null)) != null && (bool = (Boolean) factor$default.getValue()) != null) {
            return bool.booleanValue();
        }
        return true;
    }

    @Override // X.C0ZXH
    public final int LIZIZ(IBaseStreamUrl iBaseStreamUrl, String str) {
        return C0ZXB.LIZ(iBaseStreamUrl, str);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZJ(com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrl r5, int r6) {
        /*
            java.lang.String r0 = "streamUrl"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.util.List r0 = r5.getQualityList()
            r3 = 0
            java.lang.String r4 = ""
            if (r0 == 0) goto L6a
            java.util.Iterator r2 = r0.iterator()
        L12:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L68
            java.lang.Object r1 = r2.next()
            r0 = r1
            com.bytedance.android.livesdkapi.depend.model.live.IQuality r0 = (com.bytedance.android.livesdkapi.depend.model.live.IQuality) r0
            if (r0 == 0) goto L12
            int r0 = r0.getLevel()
            if (r0 != r6) goto L12
        L27:
            com.bytedance.android.livesdkapi.depend.model.live.IQuality r1 = (com.bytedance.android.livesdkapi.depend.model.live.IQuality) r1
            if (r1 == 0) goto L6a
            java.lang.String r1 = r1.getSdkKey()
            if (r1 == 0) goto L6a
        L31:
            int r0 = r1.length()
            if (r0 != 0) goto L6d
            com.bytedance.android.livesdkapi.depend.model.live.ILiveCoreSDKData r0 = r5.getLiveCoreSDKData()
            if (r0 == 0) goto L6c
            java.util.List r0 = r0.getQualityList()
            if (r0 == 0) goto L6c
            java.util.Iterator r2 = r0.iterator()
        L47:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L5d
            java.lang.Object r1 = r2.next()
            r0 = r1
            com.bytedance.android.livesdkapi.depend.model.live.IQuality r0 = (com.bytedance.android.livesdkapi.depend.model.live.IQuality) r0
            if (r0 == 0) goto L47
            int r0 = r0.getLevel()
            if (r0 != r6) goto L47
            r3 = r1
        L5d:
            com.bytedance.android.livesdkapi.depend.model.live.IQuality r3 = (com.bytedance.android.livesdkapi.depend.model.live.IQuality) r3
            if (r3 == 0) goto L6c
            java.lang.String r0 = r3.getSdkKey()
            if (r0 == 0) goto L6c
            return r0
        L68:
            r1 = r3
            goto L27
        L6a:
            r1 = r4
            goto L31
        L6c:
            return r4
        L6d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.resolution.newresolution.interceptor.LocalSaveInterceptor.LIZJ(com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrl, int):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00f1 A[PHI: r1
      0x00f1: PHI (r1v12 com.bytedance.android.livesdkapi.depend.model.live.IQuality) = 
      (r1v10 com.bytedance.android.livesdkapi.depend.model.live.IQuality)
      (r1v16 com.bytedance.android.livesdkapi.depend.model.live.IQuality)
     binds: [B:52:0x00ef, B:38:0x00c2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01b3  */
    @Override // X.C0ZXH
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C0ZUV LIZ(long r8, com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrl r10, java.lang.String r11, java.lang.String r12) {
        /*
            Method dump skipped, instructions count: 590
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.resolution.newresolution.interceptor.LocalSaveInterceptor.LIZ(long, com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrl, java.lang.String, java.lang.String):X.0ZUV");
    }
}
