package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;

/* renamed from: X.0HTE, reason: invalid class name */
/* loaded from: classes3.dex */
public class C0HTE {
    public final String LIZ;
    public final int LIZIZ;
    public final int LIZJ;

    public final String toString() {
        String strRelease;
        String strRelease2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Symbol[");
        sb.append(this.LIZ);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        int i = this.LIZIZ;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("STB_??? (");
                    sb2.append(this.LIZIZ);
                    sb2.append(")");
                    strRelease = StringBuilderCache.release(sb2);
                } else {
                    strRelease = "WEAK";
                }
            } else {
                strRelease = "GLOBAL";
            }
        } else {
            strRelease = "LOCAL";
        }
        sb.append(strRelease);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        switch (this.LIZJ) {
            case 0:
                strRelease2 = "NOTYPE";
                break;
            case 1:
                strRelease2 = "OBJECT";
                break;
            case 2:
                strRelease2 = "FUNC";
                break;
            case 3:
                strRelease2 = "SECTION";
                break;
            case 4:
                strRelease2 = "FILE";
                break;
            case 5:
                strRelease2 = "COMMON";
                break;
            case 6:
                strRelease2 = "TLS";
                break;
            default:
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("STT_??? (");
                sb3.append(this.LIZJ);
                sb3.append(")");
                strRelease2 = StringBuilderCache.release(sb3);
                break;
        }
        sb.append(strRelease2);
        sb.append("]");
        return StringBuilderCache.release(sb);
    }

    public C0HTE(String str, int i) {
        this.LIZ = str;
        this.LIZIZ = (i >> 4) & 15;
        this.LIZJ = i & 15;
    }
}
