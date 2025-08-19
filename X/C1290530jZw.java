package X;

import android.os.Bundle;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jZw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1290530jZw {
    /* JADX WARN: Multi-variable type inference failed */
    public static final <T> void LIZ(Bundle bundle, String key, T t2) {
        Intrinsics.checkNotNullParameter(bundle, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        if (t2 == 0) {
            return;
        }
        if (t2 instanceof Boolean) {
            bundle.putBoolean(key, ((Boolean) t2).booleanValue());
            return;
        }
        if (t2 instanceof String) {
            bundle.putString(key, (String) t2);
            return;
        }
        if (t2 instanceof Integer) {
            bundle.putInt(key, ((Number) t2).intValue());
            return;
        }
        if (t2 instanceof Short) {
            bundle.putShort(key, ((Number) t2).shortValue());
            return;
        }
        if (t2 instanceof Long) {
            bundle.putLong(key, ((Number) t2).longValue());
            return;
        }
        if (t2 instanceof Byte) {
            bundle.putByte(key, ((Number) t2).byteValue());
            return;
        }
        if (t2 instanceof byte[]) {
            bundle.putByteArray(key, (byte[]) t2);
            return;
        }
        if (t2 instanceof Character) {
            bundle.putChar(key, ((Character) t2).charValue());
            return;
        }
        if (t2 instanceof char[]) {
            bundle.putCharArray(key, (char[]) t2);
            return;
        }
        if (t2 instanceof CharSequence) {
            bundle.putCharSequence(key, (CharSequence) t2);
            return;
        }
        if (t2 instanceof Float) {
            bundle.putFloat(key, ((Number) t2).floatValue());
            return;
        }
        if (t2 instanceof Double) {
            bundle.putDouble(key, ((Number) t2).doubleValue());
            return;
        }
        if (t2 instanceof boolean[]) {
            bundle.putBooleanArray(key, (boolean[]) t2);
            return;
        }
        if (t2 instanceof int[]) {
            bundle.putIntArray(key, (int[]) t2);
            return;
        }
        if (t2 instanceof long[]) {
            bundle.putLongArray(key, (long[]) t2);
            return;
        }
        if (t2 instanceof double[]) {
            bundle.putDoubleArray(key, (double[]) t2);
            return;
        }
        if (t2 instanceof Parcelable) {
            bundle.putParcelable(key, (Parcelable) t2);
            return;
        }
        if (t2 instanceof Serializable) {
            bundle.putSerializable(key, (Serializable) t2);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Type of property ");
        sb.append(key);
        sb.append(" is not supported");
        throw new IllegalStateException(StringBuilderCache.release(sb));
    }
}
