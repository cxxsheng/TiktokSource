package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.0vgY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1755910vgY {
    public final Map<String, String> LIZ = new HashMap();
    public final StringBuilder LIZIZ = new StringBuilder();
    public boolean LIZJ = true;

    public final void LIZJ(String str, String str2) {
        ((HashMap) this.LIZ).put(str, str2);
        LIZLLL(str, str2);
    }

    public final void LIZ(float f, String str) {
        Map<String, String> map = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(f);
        sb.append("");
        ((HashMap) map).put(str, StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(f);
        sb2.append("");
        LIZLLL(str, StringBuilderCache.release(sb2));
    }

    public final void LIZIZ(int i, String str) {
        Map<String, String> map = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(i);
        sb.append("");
        ((HashMap) map).put(str, StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(i);
        sb2.append("");
        LIZLLL(str, StringBuilderCache.release(sb2));
    }

    public final void LIZLLL(String str, String str2) {
        if (!this.LIZJ) {
            this.LIZIZ.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        }
        this.LIZIZ.append("\"");
        this.LIZIZ.append(str);
        this.LIZIZ.append("\"");
        this.LIZIZ.append(Constants.COLON_SEPARATOR);
        this.LIZIZ.append("\"");
        this.LIZIZ.append(str2);
        this.LIZIZ.append("\"");
        if (this.LIZJ) {
            this.LIZJ = false;
        }
    }
}
