package X;

import com.bytedance.common.jato.Jato;
import com.bytedance.common.jato.JatoListener;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;

/* renamed from: X.0zsY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1917110zsY {
    public static volatile boolean LIZ;

    public static final void LIZ() {
        if (Jato.isInited()) {
            return;
        }
        Jato.init(AppContextManager.INSTANCE.getApplicationContext(), false, new JatoListener() { // from class: X.0zsZ
            @Override // com.bytedance.common.jato.JatoListener
            public final void onDebugInfo(String str) {
            }

            @Override // com.bytedance.common.jato.JatoListener
            public final void onErrorInfo(String str, Throwable th) {
            }
        }, ThreadPoolHelper.getIOExecutor());
    }
}
