package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;

/* renamed from: X.0Hva, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C460910Hva {
    public static final C460900HvZ LIZ = new C0HYY() { // from class: X.0HvZ
        @Override // X.C0HYY
        public final void LIZ(C0HYA c0hya) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onWakeupResult() called with: result = ");
            sb.append(c0hya);
            CrashlyticsWrapper.log(4, "LaunchGuessHandler", StringBuilderCache.release(sb));
        }
    };
}
