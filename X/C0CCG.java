package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0CCG, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0CCG extends C0CCV {
    public final int LIZIZ;
    public final int LIZJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VoiceChatSwitchLayoutFailed(scene=");
        sb.append(this.LIZIZ);
        sb.append(", uiLayout=");
        sb.append(this.LIZJ);
        sb.append(", reqFrom=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0CCG(int i) {
        super("switchLayoutFailed");
        this.LIZIZ = 5;
        this.LIZJ = i;
    }
}
