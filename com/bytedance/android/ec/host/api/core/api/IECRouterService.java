package com.bytedance.android.ec.host.api.core.api;

import android.content.Context;
import android.net.Uri;

/* loaded from: classes7.dex */
public interface IECRouterService {
    boolean match(Uri uri, boolean z);

    boolean open(Context context, Uri uri, boolean z, boolean z2);

    public static final class DefaultImpls {
        public static /* synthetic */ boolean open$default(IECRouterService iECRouterService, Context context, Uri uri, boolean z, boolean z2, int i, Object obj) {
            if (obj == null) {
                if ((i & 8) != 0) {
                    z2 = false;
                }
                return iECRouterService.open(context, uri, z, z2);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: open");
        }
    }
}
