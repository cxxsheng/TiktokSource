package X;

import android.widget.FrameLayout;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import kotlin.Pair;
import kotlin.TuplesKt;

/* renamed from: X.0O8S, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0O8S {
    public static final /* synthetic */ int LIZ = 0;

    public static int LIZIZ(int i) {
        if (i > 0) {
            return C901203Xj.LIZ(Integer.valueOf(i));
        }
        if (i != -2 && i == -1) {
            return -1;
        }
        return -2;
    }

    public static Pair LIZ(String str, String str2) {
        int i;
        boolean z = false;
        if (str2 != null && str2.length() != 0) {
            str = str2;
        }
        if (str == null || str.length() == 0) {
            z = true;
        }
        float fIntValue = 0.0f;
        int i2 = 80;
        if (z) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
            layoutParams.gravity = 80;
            return TuplesKt.to(layoutParams, Float.valueOf(0.0f));
        }
        C0O8T c0o8t = (C0O8T) GsonProtectorUtils.fromJson(new Gson(), str, C0O8T.class);
        if (c0o8t.LIZJ() != null) {
            i = 8388611;
        } else {
            i = 8388613;
        }
        if (c0o8t.LJ() != null) {
            i2 = 48;
        }
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(LIZIZ(c0o8t.LJFF()), LIZIZ(c0o8t.LIZIZ()));
        layoutParams2.gravity = i | i2;
        if (c0o8t.LIZJ() != null) {
            layoutParams2.leftMargin = C901203Xj.LIZ(c0o8t.LIZJ());
        }
        if (c0o8t.LJ() != null) {
            layoutParams2.topMargin = C901203Xj.LIZ(c0o8t.LJ());
        }
        if (c0o8t.LIZLLL() != null) {
            layoutParams2.rightMargin = C901203Xj.LIZ(c0o8t.LIZLLL());
        }
        if (c0o8t.LIZ() != null) {
            layoutParams2.bottomMargin = C901203Xj.LIZ(c0o8t.LIZ());
        }
        Integer numLJI = c0o8t.LJI();
        if (numLJI != null) {
            fIntValue = numLJI.intValue();
        }
        return TuplesKt.to(layoutParams2, Float.valueOf(fIntValue));
    }
}
