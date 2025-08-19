package X;

import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0JJ3, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0JJ3 {
    public static final C0JJ3 LJIIJJI = new C0JJ3();
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final boolean LJFF;
    public final String LJI;
    public final String LJII;
    public final String LJIIIIZZ;
    public final boolean LJIIIZ;
    public final String LJIIJ;

    public C0JJ3() {
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UserInfo{avatarUrl='");
        sb.append(this.LIZ);
        sb.append('\'');
        sb.append(", nickName='");
        sb.append(this.LIZIZ);
        sb.append('\'');
        sb.append(", gender='");
        sb.append(this.LIZJ);
        sb.append('\'');
        sb.append(", language='");
        sb.append(this.LIZLLL);
        sb.append('\'');
        sb.append(", country='");
        sb.append(this.LJ);
        sb.append('\'');
        sb.append(", isLogin=");
        sb.append(this.LJFF);
        sb.append(", userId='");
        sb.append(this.LJI);
        sb.append('\'');
        sb.append(", sec_uid='");
        sb.append(this.LJII);
        sb.append('\'');
        sb.append(", sessionId='");
        sb.append(this.LJIIIIZZ);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C0JJ3(Bundle bundle) {
        this.LIZ = bundle.getString("avatarUrl");
        this.LIZIZ = bundle.getString("nickName");
        this.LIZJ = bundle.getString("gender");
        this.LJ = bundle.getString("country");
        this.LJFF = bundle.getBoolean("isLogin");
        this.LIZLLL = bundle.getString("language");
        this.LJIIIIZZ = bundle.getString("sessionId");
        this.LJI = bundle.getString("userId");
        this.LJII = bundle.getString("sec_uid");
        this.LJIIIZ = bundle.getBoolean("isVerified");
        this.LJIIJ = bundle.getString("authInfo");
    }
}
