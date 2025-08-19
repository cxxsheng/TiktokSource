package X;

import android.content.Context;
import android.content.SharedPreferences;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.utils.BdpAppKVUtil;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.account.BdpAccountService;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS65S2100000_11;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0InV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C481380InV {
    @JvmStatic
    public static final SharedPreferences LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String str = ((BdpAccountService) BdpManager.getInst().getService(BdpAccountService.class)).getUserInfo("").userId;
        BdpAppKVUtil bdpAppKVUtil = BdpAppKVUtil.getInstance();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("_SpecificVersionInfo");
        SharedPreferences processSafeSp = bdpAppKVUtil.getProcessSafeSp(context, StringBuilderCache.release(sb));
        Intrinsics.checkNotNullExpressionValue(processSafeSp, "getInstance().getProcess…C_VERSION_INFO_SP_SUFFIX)");
        return processSafeSp;
    }

    @JvmStatic
    public static final void LIZIZ(BdpAppContext bdpAppContext, String str) {
        if (bdpAppContext != null) {
            BdpPool.execute(BdpTask.TaskType.IO, new ALambdaS65S2100000_11(bdpAppContext, "easter_schema", str, 3));
        }
    }
}
