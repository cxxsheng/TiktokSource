package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.aigc.model.ecg.Msg;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RLB, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RLB {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(ThreadMethodProxy.currentThread().getId());
        sb.append('_');
        sb.append(ThreadMethodProxy.currentThread().getName());
        Msg msg2 = new Msg(tag, "on_error", StringBuilderCache.release(sb), System.currentTimeMillis(), 0L, new LinkedHashMap(), "");
        msg2.getExtraMsg().put("error_msg", msg);
        C1G59.LJII(C0RLE.LIZIZ, "AigcEcgLogger", msg2.getMsgJson().toString());
    }
}
