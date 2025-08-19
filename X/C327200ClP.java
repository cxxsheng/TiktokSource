package X;

import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.shopping.anchorv4.params.AnchorV4Param;
import com.bytedance.android.shopping.anchorv4.params.V4NativeParams;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0ClP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C327200ClP {
    public static JSONObject LIZIZ(AnchorV4VM anchorV4VM) {
        V4NativeParams nativeParams;
        Intrinsics.checkNotNullParameter(anchorV4VM, "anchorV4VM");
        AnchorV4Param anchorV4Param = anchorV4VM.e;
        if (anchorV4Param != null && (nativeParams = anchorV4Param.getNativeParams()) != null) {
            return nativeParams.getTaskRequestParams();
        }
        return null;
    }

    public static void LIZ(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("Detail");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pdp_pendant ");
        sb.append(message);
        eCLoggerTag.i(StringBuilderCache.release(sb));
    }
}
