package X;

import android.os.Bundle;

/* renamed from: X.15gV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20625215gV {
    public final String LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final String LJ;
    public final String[] LJFF;

    public final Bundle LIZ() {
        Bundle bundle = new Bundle();
        bundle.putString("positiveButton", this.LIZ);
        bundle.putString("negativeButton", this.LIZIZ);
        bundle.putString("rationaleMsg", this.LJ);
        bundle.putInt("theme", this.LIZJ);
        bundle.putInt("requestCode", this.LIZLLL);
        bundle.putStringArray("permissions", this.LJFF);
        return bundle;
    }

    public C20625215gV(Bundle bundle) {
        this.LIZ = bundle.getString("positiveButton");
        this.LIZIZ = bundle.getString("negativeButton");
        this.LJ = bundle.getString("rationaleMsg");
        this.LIZJ = bundle.getInt("theme");
        this.LIZLLL = bundle.getInt("requestCode");
        this.LJFF = bundle.getStringArray("permissions");
    }

    public C20625215gV(String str, String str2, String str3, int i, int i2, String[] strArr) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LJ = str3;
        this.LIZJ = i;
        this.LIZLLL = i2;
        this.LJFF = strArr;
    }
}
