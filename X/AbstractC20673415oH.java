package X;

import android.os.Bundle;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15oH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public abstract class AbstractC20673415oH {
    public final Bundle LIZ = new Bundle();

    public final Serializable LIZIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return this.LIZ.getSerializable(key);
    }

    public final String LIZJ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        String string = this.LIZ.getString(key, "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    public final void LIZLLL(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.LIZ.putString(key, value);
    }

    public final int LIZ(Integer num, String key) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(key, "key");
        Bundle bundle = this.LIZ;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        return bundle.getInt(key, iIntValue);
    }
}
