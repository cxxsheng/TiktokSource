package X;

import com.bytedance.bdp.appbase.base.event.BdpAppEvent;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Bx3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2225661Bx3 extends AbstractC2225651Bx2 {
    public static final AtomicInteger LIZIZ = new AtomicInteger(1);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2225661Bx3(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    public final void reportLiveOpenApiInvoke(String str, String str2, int i, String str3) {
        if (Intrinsics.areEqual(str, "live_open_api")) {
            BdpAppContext context = this.LIZ;
            Intrinsics.checkNotNullExpressionValue(context, "context");
            BdpAppEvent.Builder builder = new BdpAppEvent.Builder("mp_game_api_invoke", context.getAppInfo());
            builder.kv("method", str2);
            builder.kv("error_code", Integer.valueOf(i));
            builder.kv("error_msg", str3);
            builder.build().flush();
        }
    }
}
