package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0Har, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C448060Har {
    public int LIZ;
    public int LIZIZ;
    public String LIZJ;
    public int LIZLLL;
    public String LJ;
    public String LJFF;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AppInfo{aid=");
        sb.append(this.LIZ);
        sb.append(", versionCode=");
        sb.append(this.LIZIZ);
        sb.append(", versionName='");
        sb.append(this.LIZJ);
        sb.append('\'');
        sb.append(", updateVersionCode=");
        sb.append(this.LIZLLL);
        sb.append(", channel='");
        sb.append(this.LJ);
        sb.append('\'');
        sb.append(", appName='");
        sb.append(this.LJFF);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
