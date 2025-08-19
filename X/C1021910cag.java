package X;

import android.text.TextUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cag, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1021910cag {
    public String LIZ;
    public String LIZIZ;
    public Boolean LIZJ;
    public String LJFF;
    public String LIZLLL = "";
    public String LJ = "";
    public C999830c14 LJI = new C999830c14();

    public final boolean LIZ() {
        if (!Intrinsics.areEqual(this.LIZJ, Boolean.TRUE) && TextUtils.isEmpty(this.LIZ) && TextUtils.isEmpty(this.LIZIZ)) {
            return true;
        }
        return false;
    }

    public final boolean LIZIZ() {
        if (TextUtils.isEmpty(this.LIZ) && TextUtils.isEmpty(this.LIZIZ) && TextUtils.isEmpty(this.LIZLLL) && TextUtils.isEmpty(this.LJ)) {
            return false;
        }
        return true;
    }
}
