package X;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import com.bytedance.android.xferrari.context.XQContext;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0x9g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1812410x9g {
    public static final C1812410x9g LIZ = new C1812410x9g();
    public static final int LIZIZ = R.id._5dl_res_0x7f0acb8b;
    public static final int LIZJ = R.id._5dm_res_0x7f0acb8c;
    public static final int LIZLLL = R.id._5dn_res_0x7f0acb8d;

    public static boolean LIZIZ(View view) {
        if (view != null) {
            return Intrinsics.areEqual(view.getTag(LIZLLL), Boolean.TRUE);
        }
        return false;
    }

    public static void LIZ(View view) {
        boolean zBooleanValue;
        Boolean bool;
        Object tag = view.getTag(LIZIZ);
        Integer num = null;
        if ((tag instanceof Boolean) && (bool = (Boolean) tag) != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = true;
        }
        Object tag2 = view.getTag(LIZJ);
        if (tag2 instanceof Integer) {
            num = (Integer) tag2;
        }
        if (zBooleanValue) {
            if (num != null) {
                num.intValue();
                view.setVisibility(num.intValue());
                return;
            }
            return;
        }
        if (num != null && num.intValue() != 0) {
            view.setVisibility(num.intValue());
        } else {
            C1822360xPj.LJFF(view);
        }
    }

    public static void LIZJ(View view, boolean z) {
        if (view != null) {
            view.setTag(LIZLLL, Boolean.valueOf(z));
        }
    }

    public static void LIZLLL(int i, View view) {
        if (view != null) {
            view.setTag(LIZJ, Integer.valueOf(i));
            LIZ.getClass();
            LIZ(view);
        }
    }

    public static void LJ(View view, boolean z) {
        if (view != null) {
            view.setTag(LIZIZ, Boolean.valueOf(z));
            LIZ.getClass();
            LIZ(view);
        }
    }

    public static void LJFF(C1812410x9g c1812410x9g, int i, View view, boolean z, String str, String roomId, boolean z2, int i2) {
        boolean z3;
        int i3;
        if ((i2 & 4) != 0) {
            z = true;
        }
        if ((i2 & 8) != 0) {
            str = null;
        }
        if ((i2 & 32) != 0) {
            z2 = true;
        }
        if ((i2 & 64) != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        c1812410x9g.getClass();
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        if (view != null) {
            Context contextSecurity = XQContext.INSTANCE.getContextSecurity();
            StringBuilder sb = new StringBuilder();
            if (str != null) {
                sb.append(str);
            }
            if (i != 1) {
                int i4 = R.string.__res_0x7f11b9e4;
                if (i != 2) {
                    if (i == 3) {
                        if (!z) {
                            sb.append(contextSecurity.getResources().getString(R.string.__res_0x7f11b9e2));
                        }
                        Resources resources = contextSecurity.getResources();
                        if (!z2) {
                            i4 = R.string.__res_0x7f11b9e3;
                        }
                        sb.append(resources.getString(i4));
                    }
                } else if (!z) {
                    sb.append(contextSecurity.getResources().getString(R.string.__res_0x7f11b9e2));
                } else {
                    Resources resources2 = contextSecurity.getResources();
                    if (!z2) {
                        i4 = R.string.__res_0x7f11b9e3;
                    }
                    sb.append(resources2.getString(i4));
                }
            } else {
                if (z) {
                    if (z2) {
                        i3 = R.string.__res_0x7f11b9d1;
                    } else {
                        i3 = R.string.__res_0x7f11b9dd;
                    }
                } else {
                    i3 = R.string.__res_0x7f11bb1e;
                }
                sb.append(contextSecurity.getResources().getString(i3));
                if (!z) {
                    sb.append(contextSecurity.getResources().getString(R.string.__res_0x7f11b9e2));
                }
            }
            if (z3) {
                sb.append(contextSecurity.getResources().getString(R.string.__res_0x7f11b9c8));
            }
            view.setContentDescription(sb.toString());
        }
    }
}
