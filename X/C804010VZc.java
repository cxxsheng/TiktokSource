package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0VZc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C804010VZc {
    public final long LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final long LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final String LJII;
    public final String LJIIIIZZ;
    public final C461850Hx6 LJIIIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LoginInfo{time=");
        sb.append(this.LIZ);
        sb.append("\n, type=");
        sb.append(this.LIZIZ);
        sb.append("\n, info='");
        sb.append(this.LIZJ);
        sb.append('\'');
        sb.append("\n, uid=");
        sb.append(this.LIZLLL);
        sb.append("\n, secUid='");
        sb.append(this.LJ);
        sb.append('\'');
        sb.append("\n, avatarUrl='");
        sb.append(this.LJFF);
        sb.append('\'');
        sb.append("\n, screenName='");
        sb.append(this.LJI);
        sb.append('\'');
        sb.append("\n, platformAvatarUrl='");
        sb.append(this.LJII);
        sb.append('\'');
        sb.append("\n, platformScreenName='");
        sb.append(this.LJIIIIZZ);
        sb.append('\'');
        sb.append("\n, ext=");
        sb.append(this.LJIIIZ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C804010VZc(long j, int i, String str, long j2, String str2, String str3, String str4, String str5, String str6, C461850Hx6 c461850Hx6) {
        this.LIZ = j;
        this.LIZIZ = i;
        this.LIZJ = str;
        this.LIZLLL = j2;
        this.LJ = str2;
        this.LJFF = str3;
        this.LJI = str4;
        this.LJII = str5;
        this.LJIIIIZZ = str6;
        this.LJIIIZ = c461850Hx6;
    }
}
