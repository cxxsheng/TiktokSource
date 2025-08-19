package X;

import android.text.TextUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vAN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1735960vAN {
    public String LIZ = "";
    public String LIZIZ;

    public final int hashCode() {
        if (!TextUtils.isEmpty(this.LIZIZ)) {
            String str = this.LIZIZ;
            if (str != null) {
                return str.hashCode();
            }
            return 0;
        }
        return this.LIZ.hashCode();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1735960vAN)) {
            return false;
        }
        return Intrinsics.areEqual(this.LIZIZ, ((C1735960vAN) obj).LIZIZ);
    }
}
