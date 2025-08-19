package X;

import android.util.ArrayMap;

/* renamed from: X.0JJ4, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0JJ4 {
    public static C477550IhK LIZ(C0JJ3 c0jj3) {
        C477550IhK c477550IhK = new C477550IhK();
        if (c0jj3 == null) {
            return c477550IhK;
        }
        ((ArrayMap) c477550IhK.LIZIZ).put("userId", c0jj3.LJI);
        ((ArrayMap) c477550IhK.LIZIZ).put("nickName", c0jj3.LIZIZ);
        ((ArrayMap) c477550IhK.LIZIZ).put("sessionId", c0jj3.LJIIIIZZ);
        ((ArrayMap) c477550IhK.LIZIZ).put("authInfo", c0jj3.LJIIJ);
        ((ArrayMap) c477550IhK.LIZIZ).put("isVerified", Boolean.valueOf(c0jj3.LJIIIZ));
        ((ArrayMap) c477550IhK.LIZIZ).put("country", c0jj3.LJ);
        ((ArrayMap) c477550IhK.LIZIZ).put("language", c0jj3.LIZLLL);
        c477550IhK.LIZIZ(c0jj3.LIZJ, "gender");
        return c477550IhK;
    }
}
