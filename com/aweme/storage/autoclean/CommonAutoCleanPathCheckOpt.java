package com.aweme.storage.autoclean;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("common_auto_clean_expire_dir_check_opt")
/* loaded from: classes.dex */
public final class CommonAutoCleanPathCheckOpt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((CommonAutoCleanPathCheckOpt$opt$2) new Function0<Boolean>() { // from class: com.aweme.storage.autoclean.CommonAutoCleanPathCheckOpt$opt$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            return Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "common_auto_clean_expire_dir_check_opt", 31744, false));
        }
    });
}
