package X;

import android.content.pm.PackageInstaller;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;

/* renamed from: X.11ei, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19594911ei extends PackageInstaller.SessionCallback {
    public int LIZ;
    public C19594711eg LIZIZ;
    public InterfaceC19595411en LIZJ;

    @Override // android.content.pm.PackageInstaller.SessionCallback
    public final void onBadgingChanged(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onBadgingChanged：");
        sb.append(i);
        GameCPLogger.LIZ("CustomInstaller", StringBuilderCache.release(sb));
    }

    @Override // android.content.pm.PackageInstaller.SessionCallback
    public final void onCreated(int i) {
        C19594711eg c19594711eg;
        Map<Integer, Boolean> map;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCreated：");
        sb.append(i);
        sb.append(" curSessionId:");
        sb.append(this.LIZ);
        GameCPLogger.LIZ("CustomInstaller", StringBuilderCache.release(sb));
        int i2 = this.LIZ;
        if (i != i2 && (c19594711eg = this.LIZIZ) != null && (map = c19594711eg.LIZ) != null) {
            map.put(Integer.valueOf(i2), Boolean.TRUE);
        }
    }

    @Override // android.content.pm.PackageInstaller.SessionCallback
    public final void onActiveChanged(int i, boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onActiveChanged：");
        sb.append(i);
        sb.append(" active:");
        sb.append(z);
        GameCPLogger.LIZ("CustomInstaller", StringBuilderCache.release(sb));
    }

    @Override // android.content.pm.PackageInstaller.SessionCallback
    public final void onFinished(int i, boolean z) {
        InterfaceC19595411en interfaceC19595411en;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onFinished：");
        sb.append(i);
        sb.append(" success:");
        sb.append(z);
        GameCPLogger.LIZ("CustomInstaller", StringBuilderCache.release(sb));
        if (i == this.LIZ && (interfaceC19595411en = this.LIZJ) != null) {
            interfaceC19595411en.LIZ(i, z);
        }
    }

    @Override // android.content.pm.PackageInstaller.SessionCallback
    public final void onProgressChanged(int i, float f) {
        C19594711eg c19594711eg;
        Map<Integer, Boolean> map;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onProgressChanged：");
        sb.append(i);
        sb.append(" progress:");
        sb.append(f);
        sb.append(" curSessionId");
        sb.append(this.LIZ);
        GameCPLogger.LIZ("CustomInstaller", StringBuilderCache.release(sb));
        int i2 = this.LIZ;
        if (i == i2 && f > 0.8f && (c19594711eg = this.LIZIZ) != null && (map = c19594711eg.LIZ) != null) {
            map.put(Integer.valueOf(i2), Boolean.TRUE);
        }
    }
}
