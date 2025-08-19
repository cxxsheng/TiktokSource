package com.bytedance.android.btm.api;

import android.view.View;

/* loaded from: classes47.dex */
public interface IOnHybridContainerLoadSchemaCallback {
    void registerHybridContainerSchemaPageAsync(String str, View view, String str2, String str3);

    public static final class DefaultImpls {
        public static /* synthetic */ void registerHybridContainerSchemaPageAsync$default(IOnHybridContainerLoadSchemaCallback iOnHybridContainerLoadSchemaCallback, String str, View view, String str2, String str3, int i, Object obj) {
            if (obj == null) {
                if ((i & 4) != 0) {
                    str2 = "";
                }
                if ((i & 8) != 0) {
                    str3 = null;
                }
                iOnHybridContainerLoadSchemaCallback.registerHybridContainerSchemaPageAsync(str, view, str2, str3);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: registerHybridContainerSchemaPageAsync");
        }
    }
}
