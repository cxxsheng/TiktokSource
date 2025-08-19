package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0r7M, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public class C1580330r7M implements InterfaceC21212917t6 {
    @Override // X.InterfaceC21212917t6
    public void LIZ(long j) {
    }

    public String LIZIZ() {
        return "SimpleGetResourceResult";
    }

    @Override // X.InterfaceC21212917t6
    public void LIZJ(boolean z) {
    }

    @Override // X.InterfaceC21212917t6
    public void onFailed(Throwable th) {
    }

    @Override // X.InterfaceC21212917t6
    public void LIZLLL(long j, String str) {
        ((InterfaceC1636390sZm) C1486650ogG.LIZJ(InterfaceC1636390sZm.class)).mo306getAssetsManager().fJ(str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("file ");
        sb.append(str);
        sb.append(" update in env: ");
        sb.append(LIZIZ());
        ALogger.d("SimpleGetResourceResult", StringBuilderCache.release(sb));
    }
}
