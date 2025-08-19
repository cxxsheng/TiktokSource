package com.aweme.storage.autoclean;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.ClientExpManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey(clientExperiment = true, exposure = true, value = "yz_applib_so_clean")
/* loaded from: classes.dex */
public final class ApplibCleanClientAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((ApplibCleanClientAB$enable$2) new Function0<Boolean>() { // from class: com.aweme.storage.autoclean.ApplibCleanClientAB$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "yz_applib_so_clean", ClientExpManager.yz_applib_so_clean()));
        }
    });
}
