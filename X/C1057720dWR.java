package X;

import androidx.fragment.app.Fragment;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dWR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1057720dWR {
    public final ArrayList<Fragment> LIZ = new ArrayList<>();
    public final ArrayList<Integer> LIZIZ = new ArrayList<>();

    public final int LIZLLL() {
        return this.LIZ.size();
    }

    public final boolean LJI() {
        return this.LIZ.isEmpty();
    }

    public final Fragment LIZIZ(int i) {
        Fragment fragment = this.LIZ.get(i);
        Intrinsics.checkNotNullExpressionValue(fragment, "get(...)");
        return fragment;
    }

    public final int LJFF(int i) {
        return this.LIZIZ.indexOf(Integer.valueOf(i));
    }

    public final Fragment LIZJ(int i) {
        int iIndexOf = this.LIZIZ.indexOf(Integer.valueOf(i));
        if (iIndexOf >= 0) {
            return this.LIZ.get(iIndexOf);
        }
        return null;
    }

    public final int LJ(int i) {
        Integer num = this.LIZIZ.get(i);
        Intrinsics.checkNotNullExpressionValue(num, "get(...)");
        return num.intValue();
    }

    public final void LIZ(int i, Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.LIZ.add(fragment);
        this.LIZIZ.add(Integer.valueOf(i));
    }
}
