package X;

import android.graphics.Rect;
import android.os.Build;
import android.view.accessibility.AccessibilityWindowInfo;

/* renamed from: X.1Bnm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2219911Bnm {
    public final Object LIZ;

    public final int hashCode() {
        Object obj = this.LIZ;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public C2219911Bnm() {
        if (Build.VERSION.SDK_INT >= 30) {
            this.LIZ = C2219941Bnp.LIZ();
        } else {
            this.LIZ = null;
        }
    }

    public final String toString() {
        String str;
        boolean z;
        long jLIZIZ;
        C2219801Bnb c2219801Bnb;
        StringBuilder sb = new StringBuilder("AccessibilityWindowInfo[id=");
        Rect rect = new Rect();
        C2219921Bnn.LIZ((AccessibilityWindowInfo) this.LIZ, rect);
        sb.append(C2219921Bnn.LIZLLL((AccessibilityWindowInfo) this.LIZ));
        sb.append(", type=");
        int iLJII = C2219921Bnn.LJII((AccessibilityWindowInfo) this.LIZ);
        boolean z2 = true;
        if (iLJII != 1) {
            if (iLJII != 2) {
                if (iLJII != 3) {
                    if (iLJII != 4) {
                        str = "<UNKNOWN>";
                    } else {
                        str = "TYPE_ACCESSIBILITY_OVERLAY";
                    }
                } else {
                    str = "TYPE_SYSTEM";
                }
            } else {
                str = "TYPE_INPUT_METHOD";
            }
        } else {
            str = "TYPE_APPLICATION";
        }
        sb.append(str);
        sb.append(", layer=");
        sb.append(C2219921Bnn.LJ((AccessibilityWindowInfo) this.LIZ));
        sb.append(", bounds=");
        sb.append(rect);
        sb.append(", focused=");
        sb.append(C2219921Bnn.LJIIJ((AccessibilityWindowInfo) this.LIZ));
        sb.append(", active=");
        sb.append(C2219921Bnn.LJIIIZ((AccessibilityWindowInfo) this.LIZ));
        sb.append(", hasParent=");
        AccessibilityWindowInfo accessibilityWindowInfoLJFF = C2219921Bnn.LJFF((AccessibilityWindowInfo) this.LIZ);
        if (accessibilityWindowInfoLJFF != null) {
            new C2219911Bnm(accessibilityWindowInfoLJFF);
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append(", hasChildren=");
        if (C2219921Bnn.LIZJ((AccessibilityWindowInfo) this.LIZ) <= 0) {
            z2 = false;
        }
        sb.append(z2);
        sb.append(", transitionTime=");
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            jLIZIZ = C2219931Bno.LIZIZ((AccessibilityWindowInfo) this.LIZ);
        } else {
            jLIZIZ = 0;
        }
        sb.append(jLIZIZ);
        sb.append(", locales=");
        if (i >= 34) {
            c2219801Bnb = new C2219801Bnb(new C2219861Bnh(C2219931Bno.LIZ((AccessibilityWindowInfo) this.LIZ)));
        } else {
            c2219801Bnb = C2219801Bnb.LIZIZ;
        }
        sb.append(c2219801Bnb);
        sb.append(']');
        return sb.toString();
    }

    public C2219911Bnm(Object obj) {
        this.LIZ = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C2219911Bnm)) {
            return false;
        }
        C2219911Bnm c2219911Bnm = (C2219911Bnm) obj;
        Object obj2 = this.LIZ;
        if (obj2 == null) {
            if (c2219911Bnm.LIZ == null) {
                return true;
            }
            return false;
        }
        return obj2.equals(c2219911Bnm.LIZ);
    }
}
