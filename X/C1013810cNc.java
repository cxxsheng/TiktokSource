package X;

import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cNc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1013810cNc extends AbstractC1013820cNd<Boolean> {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Boolean, java.lang.Object] */
    @Override // X.AbstractC1013820cNd
    public final Boolean LIZIZ(Object value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (!(value instanceof Boolean)) {
            return super.LIZIZ(value);
        }
        return value;
    }

    @Override // X.AbstractC1013820cNd
    public final Boolean LIZJ(String string) {
        Intrinsics.checkNotNullParameter(string, "string");
        int iHashCode = string.hashCode();
        if (iHashCode != 48) {
            if (iHashCode != 49) {
                if (iHashCode != 3569038) {
                    if (iHashCode != 97196323 || !string.equals("false")) {
                        return null;
                    }
                } else if (!string.equals("true")) {
                    return null;
                }
            } else if (!string.equals(ProfileManager.VERSION)) {
                return null;
            }
            return Boolean.TRUE;
        }
        if (!string.equals("0")) {
            return null;
        }
        return Boolean.FALSE;
    }

    public C1013810cNc(Bundle data, String key, Boolean bool) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(key, "key");
        LIZ(data, key, bool);
    }
}
