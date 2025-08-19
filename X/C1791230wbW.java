package X;

import android.content.SharedPreferences;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wbW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1791230wbW {
    public static final float LIZ(SharedPreferences sharedPreferences, String key) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        float fFloatValue = 0.0f;
        Float fValueOf = Float.valueOf(0.0f);
        if (fValueOf != null) {
            fFloatValue = fValueOf.floatValue();
        }
        return sharedPreferences.getFloat(key, fFloatValue);
    }

    public static final int LIZIZ(SharedPreferences sharedPreferences, String key) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        int iIntValue = 0;
        Integer num = 0;
        if (num != null) {
            iIntValue = num.intValue();
        }
        return sharedPreferences.getInt(key, iIntValue);
    }

    public static final long LIZJ(SharedPreferences sharedPreferences, String key) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        long jLongValue = 0;
        Long l = 0L;
        if (l != null) {
            jLongValue = l.longValue();
        }
        return sharedPreferences.getLong(key, jLongValue);
    }

    public static final String LIZLLL(SharedPreferences sharedPreferences, String key) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        String string = sharedPreferences.getString(key, "");
        if (string == null) {
            return "";
        }
        return string;
    }

    public static final Set<String> LJ(SharedPreferences sharedPreferences, String key, Set<String> defaultValue) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        return sharedPreferences.getStringSet(key, defaultValue);
    }

    public static final boolean LJFF(SharedPreferences sharedPreferences, String key, boolean z) {
        boolean zBooleanValue;
        Intrinsics.checkNotNullParameter(sharedPreferences, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Boolean boolValueOf = Boolean.valueOf(z);
        if (boolValueOf != null) {
            zBooleanValue = boolValueOf.booleanValue();
        } else {
            zBooleanValue = false;
        }
        return sharedPreferences.getBoolean(key, zBooleanValue);
    }

    public static final void LJII(SharedPreferences sharedPreferences, String key, String value) {
        Intrinsics.checkNotNullParameter(sharedPreferences, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putString(key, value);
        editorEdit.apply();
    }

    public static final void LJI(SharedPreferences sharedPreferences, int i, String key) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(sharedPreferences, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        Integer numValueOf = Integer.valueOf(i);
        if (numValueOf != null) {
            iIntValue = numValueOf.intValue();
        } else {
            iIntValue = 0;
        }
        editorEdit.putInt(key, iIntValue);
        editorEdit.apply();
    }

    public static final void LJIIIIZZ(SharedPreferences sharedPreferences, String key, boolean z) {
        boolean zBooleanValue;
        Intrinsics.checkNotNullParameter(sharedPreferences, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        Boolean boolValueOf = Boolean.valueOf(z);
        if (boolValueOf != null) {
            zBooleanValue = boolValueOf.booleanValue();
        } else {
            zBooleanValue = false;
        }
        editorEdit.putBoolean(key, zBooleanValue);
        editorEdit.apply();
    }
}
