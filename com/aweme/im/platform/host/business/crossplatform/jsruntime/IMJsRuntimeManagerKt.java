package com.aweme.im.platform.host.business.crossplatform.jsruntime;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.IMGrowthAsyncExtKt;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class IMJsRuntimeManagerKt {
    public static final void LIZ(final Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        final long jCurrentTimeMillis = System.currentTimeMillis();
        if (!IMJsRuntimeSettings.LIZ().LIZLLL()) {
            block.invoke();
            IMModuleTag iMModuleTag = IMModuleTag.HUNTER;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("IMJsRuntime-run on: ");
            sb.append(ThreadMethodProxy.currentThread().getName());
            sb.append(", cost:");
            sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            return;
        }
        IMGrowthAsyncExtKt.LIZLLL(new Function0<Unit>() { // from class: com.aweme.im.platform.host.business.crossplatform.jsruntime.IMJsRuntimeManagerKt$runOnWorkThreadIfNeed$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                IMModuleTag iMModuleTag2 = IMModuleTag.HUNTER;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("IMJsRuntime-run on: ");
                sb2.append(ThreadMethodProxy.currentThread().getName());
                sb2.append(", thread cost:");
                sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
                IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
                block.invoke();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("IMJsRuntime-run on: ");
                sb3.append(ThreadMethodProxy.currentThread().getName());
                sb3.append(", cost:");
                sb3.append(System.currentTimeMillis() - jCurrentTimeMillis);
                IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb3), null);
                return Unit.INSTANCE;
            }
        });
    }
}
