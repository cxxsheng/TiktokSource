package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.138h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C200032138h {
    public String LIZ;
    public int LIZIZ = -1;
    public boolean LIZJ;
    public boolean LIZLLL;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HARConfig{pitayaBusinessName='");
        sb.append(this.LIZ);
        sb.append('\'');
        sb.append(", continuousPredictIntervalMs='");
        sb.append(this.LIZIZ);
        sb.append('\'');
        sb.append(", optSensorRegister='");
        sb.append(this.LIZJ);
        sb.append('\'');
        sb.append(", getScreenStatus='");
        sb.append(false);
        sb.append('\'');
        sb.append(", handleSensorDataInSubThread='");
        sb.append(this.LIZLLL);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
