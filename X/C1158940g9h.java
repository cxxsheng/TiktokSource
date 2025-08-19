package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ug.sdk.luckydog.api.depend.container.callback.IQrScanCallback;

/* renamed from: X.0g9h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1158940g9h implements InterfaceC1159930gBI, IQrScanCallback {
    public final /* synthetic */ C1158820g9V LIZ;
    public final /* synthetic */ InterfaceC1159930gBI LIZIZ;

    public C1158940g9h(C1158820g9V c1158820g9V, InterfaceC1159930gBI interfaceC1159930gBI) {
        this.LIZ = c1158820g9V;
        this.LIZIZ = interfaceC1159930gBI;
    }

    @Override // X.InterfaceC1159930gBI
    public final void onFailed(int i, String str) {
        getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startQrScan() onFailed; errCode = ");
        sb.append(i);
        sb.append(", errMsg = ");
        sb.append(str);
        C1147990fs2.LIZLLL("LuckyCatQrScanConfig", StringBuilderCache.release(sb));
        InterfaceC1159930gBI interfaceC1159930gBI = this.LIZIZ;
        if (interfaceC1159930gBI != null) {
            interfaceC1159930gBI.onFailed(i, str);
        }
    }

    @Override // X.InterfaceC1159930gBI
    public final void onSuccess(boolean z, String str, String str2) {
        getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startQrScan() onSuccess; isNeedJump = ");
        sb.append(z);
        sb.append(", jumpUrl = ");
        sb.append(str);
        sb.append(", scanData = ");
        sb.append(str2);
        sb.append(' ');
        C1147990fs2.LIZLLL("LuckyCatQrScanConfig", StringBuilderCache.release(sb));
        InterfaceC1159930gBI interfaceC1159930gBI = this.LIZIZ;
        if (interfaceC1159930gBI != null) {
            interfaceC1159930gBI.onSuccess(z, str, str2);
        }
    }
}
