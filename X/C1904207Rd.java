package X;

import android.view.View;
import io.reactivex.disposables.Disposable;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07Rd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public class C1904207Rd extends C1904307Re {
    public static final /* synthetic */ int q = 0;
    public boolean n;
    public Disposable o;
    public boolean p;

    public boolean LIZJ(boolean z) {
        return false;
    }

    public void LJ() {
    }

    public Pair<String, View.OnClickListener> LJI() {
        return null;
    }

    public View.OnClickListener LJII() {
        return null;
    }

    public void LJFF() {
        if (this.p) {
            LJ();
        }
        this.p = false;
    }

    public void LIZLLL(C07RT holder, boolean z) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        this.n = z;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C1904207Rd(boolean z, boolean z2, boolean z3, String title, String str, String str2, int i) {
        boolean z4 = z3;
        boolean z5 = z2;
        boolean z6 = z;
        String description = str;
        description = (i & 2) != 0 ? "" : description;
        z6 = (i & 4) != 0 ? false : z6;
        z5 = (i & 8) != 0 ? false : z5;
        z4 = (i & 16) != 0 ? true : z4;
        String disableToast = (i & 32) == 0 ? str2 : "";
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(disableToast, "disableToast");
        super(z6, title, description, disableToast, z5, z4);
        this.n = z6;
        this.p = true;
    }
}
