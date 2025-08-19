package X;

import android.content.Context;
import android.net.Uri;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.dispatch.utils.DispatchLogUtil;
import com.bytedance.android.livesdk.schema.interfaces.IBaseCallbackSchemaHandler;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06pl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1770206pl {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Context context, final String path, String params, final IBaseCallbackSchemaHandler.SchemaCallback outerCallback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(outerCallback, "outerCallback");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sslocal");
        sb.append("://");
        sb.append("webcast_dispatch");
        sb.append('/');
        sb.append(path);
        sb.append('?');
        sb.append(params);
        ((IRoomService) ServiceManager.LJIIJ(IRoomService.class)).actionHandler().handle(context, Uri.parse(StringBuilderCache.release(sb)), new IBaseCallbackSchemaHandler.SchemaCallback<String>() { // from class: X.074z
            @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseCallbackSchemaHandler.SchemaCallback
            public final void onComplete() {
                IBaseCallbackSchemaHandler.SchemaCallback<String> schemaCallback = outerCallback;
                if (schemaCallback != null) {
                    schemaCallback.onComplete();
                }
            }

            @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseCallbackSchemaHandler.SchemaCallback
            public final void onFailure(Throwable th) {
                IBaseCallbackSchemaHandler.SchemaCallback<String> schemaCallback = outerCallback;
                if (schemaCallback != null) {
                    schemaCallback.onFailure(th);
                }
                Lazy lazy = DispatchLogUtil.LIZ;
                DispatchLogUtil.LJFF(9, path, null);
            }

            @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseCallbackSchemaHandler.SchemaCallback
            public final void onSuccess(Integer num, String response) {
                Intrinsics.checkNotNullParameter(response, "response");
                IBaseCallbackSchemaHandler.SchemaCallback<String> schemaCallback = outerCallback;
                if (schemaCallback != null) {
                    schemaCallback.onSuccess(num, response);
                }
                Lazy lazy = DispatchLogUtil.LIZ;
                DispatchLogUtil.LJFF(7, path, null);
            }
        });
    }
}
