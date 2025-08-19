package com.aweme.storage.autoclean;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("common_expire_auto_clean_applib_opt")
/* loaded from: classes.dex */
public final class CommonExpireAutoCleanApplibOpt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((CommonExpireAutoCleanApplibOpt$expiredDay$2) new Function0<Long>() { // from class: com.aweme.storage.autoclean.CommonExpireAutoCleanApplibOpt$expiredDay$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Long invoke() {
            return Long.valueOf(ABManager.getInstance().getLongValue(true, "common_expire_auto_clean_applib_opt", 31744, -1L));
        }
    });
}
