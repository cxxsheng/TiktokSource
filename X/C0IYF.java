package X;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.tasm.LynxBackgroundRuntimeClient;
import com.lynx.tasm.LynxError;

/* renamed from: X.0IYF, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0IYF {
    public static final C0IYH LIZ = new LynxBackgroundRuntimeClient() { // from class: X.0IYH
        @Override // com.lynx.tasm.LynxBackgroundRuntimeClient
        public final void onReceivedError(LynxError lynxError) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onReceivedError : ");
            sb.append(lynxError);
            BdpLogger.e("LynxJsRuntimeCache", StringBuilderCache.release(sb));
        }

        @Override // com.lynx.tasm.LynxBackgroundRuntimeClient
        public final void onModuleMethodInvoked(String str, String str2, int i) {
            if (DebugUtil.DEBUG) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onModuleMethodInvoked: module: ");
                sb.append(str);
                sb.append(" method: ");
                sb.append(str2);
                sb.append(" error_code: ");
                sb.append(i);
                BdpLogger.i("LynxJsRuntimeCache", StringBuilderCache.release(sb));
            }
        }
    };
}
