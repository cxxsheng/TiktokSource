package X;

import android.content.Context;
import android.text.TextUtils;

/* renamed from: X.0HQX, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HQX {
    public final Context LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public InterfaceC444220HNh LIZLLL;
    public C0I4Y LJ;
    public InterfaceC438900H2v LJFF;
    public String LJI;

    public final C0HQW LIZ() {
        if (this.LIZ != null && this.LIZIZ > 0) {
            if (!TextUtils.isEmpty(this.LIZJ) && this.LJ != null) {
                return new C0HQW(this);
            }
            throw new IllegalArgumentException("appName or commonConfig is null!");
        }
        throw new IllegalArgumentException("parameters error: context == null or appId <= 0!");
    }

    public C0HQX(Context context, int i, String str) {
        this.LIZ = context;
        this.LIZIZ = i;
        this.LIZJ = str;
    }
}
