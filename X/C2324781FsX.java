package X;

import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FsX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2324781FsX {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String subTag, String msg) {
        Intrinsics.checkNotNullParameter(subTag, "subTag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (!ECAppInfoService.INSTANCE.isDebugOrLocalTest()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(subTag);
            sb.append("___");
            sb.append(msg);
            ALog.i("llm_shopping_guide", StringBuilderCache.release(sb));
        }
    }
}
