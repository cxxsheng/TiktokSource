package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0VjO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C810070VjO implements Cloneable {
    public final String a;
    public boolean b;
    public String d;
    public String f;
    public String g;
    public long h;
    public long i;
    public long j;
    public long k;
    public long l;

    /* renamed from: m, reason: collision with root package name */
    public String f2348m;
    public String n;
    public String o;
    public String p;
    public long q;
    public long r;
    public String c = "";
    public String e = "";

    /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
    public final C810070VjO clone() {
        return (C810070VjO) super.clone();
    }

    public final void LJFF() {
        this.b = false;
        this.c = "";
        this.d = null;
        this.e = "";
        this.f = "";
        this.i = 0L;
        this.j = 0L;
        this.k = 0L;
        this.h = 0L;
        this.l = 0L;
        this.f2348m = null;
        this.n = null;
        this.o = null;
        this.p = null;
    }

    public final String LIZIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BDAccountPlatformEntity{mName='");
        sb.append(this.a);
        sb.append('\'');
        sb.append(", mPlatformId=");
        sb.append(this.l);
        sb.append(", mAccessToken='");
        sb.append(LIZJ(this.f2348m));
        sb.append('\'');
        sb.append(", mOpenId='");
        sb.append(LIZJ(this.n));
        sb.append('\'');
        sb.append(", mScope='");
        sb.append(this.o);
        sb.append('\'');
        sb.append(", mExpire=");
        sb.append(this.i);
        sb.append("(");
        sb.append(C631990Ojq.LIZ(this.i));
        sb.append("), refreshAt=");
        sb.append(this.q);
        sb.append("(");
        sb.append(C631990Ojq.LIZ(this.q));
        sb.append(")");
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BDAccountPlatformEntity{mName='");
        sb.append(this.a);
        sb.append('\'');
        sb.append(", mLogin=");
        sb.append(this.b);
        sb.append(", mNickname='");
        sb.append(this.c);
        sb.append('\'');
        sb.append(", mAvatar='");
        sb.append(this.d);
        sb.append('\'');
        sb.append(", mPlatformUid='");
        sb.append(this.e);
        sb.append('\'');
        sb.append(", mSecPlatformUid='");
        sb.append(this.f);
        sb.append('\'');
        sb.append(", mCreateTIme='");
        sb.append(this.g);
        sb.append('\'');
        sb.append(", mModifyTime=");
        sb.append(this.h);
        sb.append(", mExpire=");
        sb.append(this.i);
        sb.append("(");
        sb.append(C631990Ojq.LIZ(this.i));
        sb.append("), mExpireIn=");
        sb.append(this.j);
        sb.append(", mUserId=");
        sb.append(this.k);
        sb.append(", mPlatformId=");
        sb.append(this.l);
        sb.append(", mAccessToken='");
        sb.append(this.f2348m);
        sb.append('\'');
        sb.append(", mOpenId='");
        sb.append(this.n);
        sb.append('\'');
        sb.append(", mScope='");
        sb.append(this.o);
        sb.append('\'');
        sb.append(", mExtra='");
        sb.append(this.p);
        sb.append('\'');
        sb.append(", refreshAt=");
        sb.append(this.q);
        sb.append("(");
        sb.append(C631990Ojq.LIZ(this.q));
        sb.append("), refreshTime=");
        sb.append(this.r);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C810070VjO(String str) {
        this.a = str;
    }

    public static String LIZJ(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        if (str.length() <= 12) {
            return "***";
        }
        String strSubstring = str.substring(0, 6);
        String strSubstring2 = str.substring(str.length() - 6);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strSubstring);
        sb.append("***");
        sb.append(strSubstring2);
        return StringBuilderCache.release(sb);
    }
}
