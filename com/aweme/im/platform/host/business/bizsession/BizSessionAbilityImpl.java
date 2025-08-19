package com.aweme.im.platform.host.business.bizsession;

import X.C1F6H;
import X.C1F6I;
import android.content.Context;
import android.os.SystemClock;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.im.service.sessionlist.IEcommerceSessionService;
import com.ss.android.ugc.aweme.im.service.sessionlist.IFlowSessionService;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS130S1200000_50;
import kotlin.jvm.internal.ALambdaS174S1100000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class BizSessionAbilityImpl implements C1F6I {
    public static final BizSessionAbilityImpl LIZ = new BizSessionAbilityImpl();

    @Override // X.C1F6I
    public final <T> Class<T> LIZIZ() {
        return IEcommerceSessionService.class;
    }

    @Override // X.C1F6I
    public final <T> Class<T> LIZJ() {
        return IFlowSessionService.class;
    }

    @Override // X.C1F6I
    public final <CLS> void LIZ(Class<CLS> clazz, Function1<? super CLS, Unit> onLoadDone) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(onLoadDone, "onLoadDone");
        String strLIZ = PlatformAbility.LIZIZ.getPlugin().LIZ(clazz);
        C1F6H c1f6h = new C1F6H(clazz, strLIZ);
        if (strLIZ != null && strLIZ.length() > 0) {
            ServiceManagerExt.loadPlugin(strLIZ, null).then(new ALambdaS130S1200000_50(strLIZ, (String) onLoadDone, c1f6h, (C1F6H) 0)).onFailure(new ALambdaS174S1100000_50(strLIZ, (String) onLoadDone, 0));
            return;
        }
        IMLog iMLog = IMLog.LIZ;
        String simpleName = clazz.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        onLoadDone.invoke((Object) ServiceManagerExt.getOrNull(clazz));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("name = ");
        sb.append(simpleName);
        sb.append(", apiTime = ");
        sb.append(SystemClock.elapsedRealtime() - jElapsedRealtime);
        IMLog.LIZ(StringBuilderCache.release(sb));
    }

    @Override // X.C1F6I
    public final void LIZLLL(Context context, Object obj, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (obj instanceof IEcommerceSessionService) {
            ((IEcommerceSessionService) obj).showPrivacyDialog(context, str);
        }
    }
}
