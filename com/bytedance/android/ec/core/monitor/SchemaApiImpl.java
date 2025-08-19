package com.bytedance.android.ec.core.monitor;

import com.bytedance.android.ec.sdk.helper.ECNetworkService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes53.dex */
public final class SchemaApiImpl {
    public static final SchemaApiImpl LIZ = new SchemaApiImpl();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((SchemaApiImpl$api$2) new Function0<SchemaApi>() { // from class: com.bytedance.android.ec.core.monitor.SchemaApiImpl$api$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ SchemaApi invoke() {
            return (SchemaApi) ECNetworkService.INSTANCE.create("https://cloudapi.bytedance.net/faas/services/ttjuyr/invoke", SchemaApi.class);
        }
    });
}
