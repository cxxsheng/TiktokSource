package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1BbQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public class C2212251BbQ extends C2212261BbR {
    @Override // X.C2212261BbR
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ServiceInfoWrapper{ip='");
        sb.append(this.LIZ);
        sb.append('\'');
        sb.append(", name='");
        sb.append(this.LIZIZ);
        sb.append('\'');
        sb.append(", type='");
        sb.append(this.LIZJ);
        sb.append('\'');
        sb.append(", port='");
        sb.append(this.LIZLLL);
        sb.append('\'');
        sb.append(", serviceInfo=");
        sb.append(this.LJ);
        sb.append(", wifiP2pDevice=");
        sb.append((Object) null);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
