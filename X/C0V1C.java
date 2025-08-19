package X;

import android.os.Bundle;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0V1C, reason: invalid class name */
/* loaded from: classes13.dex */
public class C0V1C {
    public String LIZ;
    public boolean LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public String LJ;
    public Bundle LJFF;

    public C0V1C() {
        this.LIZ = "";
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AuthorizeErrorResponse{logid='");
        sb.append(this.LIZ);
        sb.append('\'');
        sb.append(", isCancel=");
        sb.append(this.LIZIZ);
        sb.append(", platformErrorCode='");
        sb.append(this.LIZJ);
        sb.append('\'');
        sb.append(", platformErrorMsg='");
        sb.append(this.LIZLLL);
        sb.append('\'');
        sb.append(", platformErrorDetail='");
        sb.append(this.LJ);
        sb.append('\'');
        sb.append(", extras=");
        sb.append(this.LJFF);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C0V1C(String str) {
        this.LIZ = "";
        this.LIZLLL = str;
        this.LIZJ = GeckoXAdapter.INVALID_BUCKET_ID;
    }

    public C0V1C(int i, String str) {
        this.LIZ = "";
        this.LIZJ = String.valueOf(i);
        this.LIZLLL = str;
    }
}
