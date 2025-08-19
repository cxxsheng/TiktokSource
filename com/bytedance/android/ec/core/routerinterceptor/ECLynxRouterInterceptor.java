package com.bytedance.android.ec.core.routerinterceptor;

import android.content.Context;
import android.net.Uri;
import com.bytedance.android.ec.base.router.ECUriUtil;
import com.bytedance.android.ec.base.router.IECRouterInterceptor;
import com.bytedance.android.ec.core.bullet.rifle.ECRifleOpenUtil;
import com.bytedance.android.ec.core.utils.CheckValidBeforeActivityLauncherHelperKt;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECLynxRouterInterceptor implements IECRouterInterceptor {
    @Override // com.bytedance.android.ec.base.router.IECRouterInterceptor
    public final boolean match(Uri uri, boolean z) {
        String strGenUriKey;
        Intrinsics.checkNotNullParameter(uri, "uri");
        if (!z || (strGenUriKey = ECUriUtil.INSTANCE.genUriKey(uri.getHost(), uri.getPath())) == null) {
            return false;
        }
        String string = uri.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        if (!ECRifleOpenUtil.checkIsRifleUrl(string) || !Intrinsics.areEqual(strGenUriKey, "lynxview")) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.ec.base.router.IECRouterInterceptor
    public final boolean open(Context context, Uri uri, boolean z, boolean z2) {
        if (context != null) {
            CheckValidBeforeActivityLauncherHelperKt.tryWaitValidActivityCreated(context, z2, null, new ALambdaS891S0100000_7(uri, 31), AFLambdaS311S0000000_14.get$arr$(17));
            return true;
        }
        return true;
    }
}
