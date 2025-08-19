package X;

import android.content.Context;
import android.text.TextUtils;
import java.io.File;

/* renamed from: X.19v5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public class C21734819v5 {
    public Context LIZ;
    public String LIZIZ;
    public String LIZJ;
    public int LIZLLL;
    public InterfaceC21734419v1 LJ;
    public InterfaceC21735419vB LJFF;

    public final C21735119v8 LIZ() {
        String str;
        String str2;
        C21735119v8 c21735119v8 = new C21735119v8();
        Context context = this.LIZ;
        String str3 = null;
        if (context == null) {
            context = null;
        }
        c21735119v8.LIZ = context;
        if (!TextUtils.isEmpty(this.LIZIZ) && new File(this.LIZIZ).exists()) {
            str = this.LIZIZ;
        } else {
            str = null;
        }
        c21735119v8.LIZIZ = str;
        Context context2 = c21735119v8.LIZ;
        if (context2 != null) {
            str2 = context2.getApplicationInfo().sourceDir;
        } else {
            str2 = null;
        }
        String str4 = c21735119v8.LIZIZ;
        if (str4 != null) {
            str2 = str4;
        }
        c21735119v8.LIZIZ = str2;
        if (!TextUtils.isEmpty(null)) {
            new File((String) null).exists();
        }
        if (!TextUtils.isEmpty(this.LIZJ) && new File(this.LIZJ).exists()) {
            str3 = this.LIZJ;
        }
        c21735119v8.LIZJ = str3;
        c21735119v8.LIZLLL = this.LIZLLL;
        c21735119v8.LJ = this.LJ;
        c21735119v8.LJFF = this.LJFF;
        return c21735119v8;
    }
}
