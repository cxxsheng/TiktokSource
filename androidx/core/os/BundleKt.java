package androidx.core.os;

import X.C1290540jZx;
import X.C1290550jZy;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import android.util.Size;
import android.util.SizeF;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class BundleKt {
    public static final Bundle bundleOf() {
        return new Bundle(0);
    }

    public static final Bundle bundleOf(Pair<String, ? extends Object>... pairArr) {
        Bundle bundle = new Bundle(pairArr.length);
        for (Pair<String, ? extends Object> pair : pairArr) {
            String first = pair.getFirst();
            Object second = pair.getSecond();
            if (second == null) {
                bundle.putString(first, null);
            } else if (second instanceof Boolean) {
                bundle.putBoolean(first, ((Boolean) second).booleanValue());
            } else if (second instanceof Byte) {
                bundle.putByte(first, ((Number) second).byteValue());
            } else if (second instanceof Character) {
                bundle.putChar(first, ((Character) second).charValue());
            } else if (second instanceof Double) {
                bundle.putDouble(first, ((Number) second).doubleValue());
            } else if (second instanceof Float) {
                bundle.putFloat(first, ((Number) second).floatValue());
            } else if (second instanceof Integer) {
                bundle.putInt(first, ((Number) second).intValue());
            } else if (second instanceof Long) {
                bundle.putLong(first, ((Number) second).longValue());
            } else if (second instanceof Short) {
                bundle.putShort(first, ((Number) second).shortValue());
            } else if (second instanceof Bundle) {
                bundle.putBundle(first, (Bundle) second);
            } else if (second instanceof CharSequence) {
                bundle.putCharSequence(first, (CharSequence) second);
            } else if (second instanceof Parcelable) {
                bundle.putParcelable(first, (Parcelable) second);
            } else if (second instanceof boolean[]) {
                bundle.putBooleanArray(first, (boolean[]) second);
            } else if (second instanceof byte[]) {
                bundle.putByteArray(first, (byte[]) second);
            } else if (second instanceof char[]) {
                bundle.putCharArray(first, (char[]) second);
            } else if (second instanceof double[]) {
                bundle.putDoubleArray(first, (double[]) second);
            } else if (second instanceof float[]) {
                bundle.putFloatArray(first, (float[]) second);
            } else if (second instanceof int[]) {
                bundle.putIntArray(first, (int[]) second);
            } else if (second instanceof long[]) {
                bundle.putLongArray(first, (long[]) second);
            } else if (second instanceof short[]) {
                bundle.putShortArray(first, (short[]) second);
            } else if (second instanceof Object[]) {
                Class<?> componentType = second.getClass().getComponentType();
                Intrinsics.checkNotNull(componentType);
                if (Parcelable.class.isAssignableFrom(componentType)) {
                    Intrinsics.checkNotNull(second, "null cannot be cast to non-null type kotlin.Array<android.os.Parcelable>");
                    bundle.putParcelableArray(first, (Parcelable[]) second);
                } else if (String.class.isAssignableFrom(componentType)) {
                    Intrinsics.checkNotNull(second, "null cannot be cast to non-null type kotlin.Array<kotlin.String>");
                    bundle.putStringArray(first, (String[]) second);
                } else if (CharSequence.class.isAssignableFrom(componentType)) {
                    Intrinsics.checkNotNull(second, "null cannot be cast to non-null type kotlin.Array<kotlin.CharSequence>");
                    bundle.putCharSequenceArray(first, (CharSequence[]) second);
                } else if (Serializable.class.isAssignableFrom(componentType)) {
                    bundle.putSerializable(first, (Serializable) second);
                } else {
                    String canonicalName = componentType.getCanonicalName();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Illegal value array type ");
                    sb.append(canonicalName);
                    sb.append(" for key \"");
                    sb.append(first);
                    sb.append('\"');
                    throw new IllegalArgumentException(StringBuilderCache.release(sb));
                }
            } else if (second instanceof Serializable) {
                bundle.putSerializable(first, (Serializable) second);
            } else if (second instanceof IBinder) {
                C1290550jZy.LIZ(bundle, first, (IBinder) second);
            } else if (second instanceof Size) {
                C1290540jZx.LIZ(bundle, first, (Size) second);
            } else if (second instanceof SizeF) {
                C1290540jZx.LIZIZ(bundle, first, (SizeF) second);
            } else {
                String canonicalName2 = second.getClass().getCanonicalName();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Illegal value type ");
                sb2.append(canonicalName2);
                sb2.append(" for key \"");
                sb2.append(first);
                sb2.append('\"');
                throw new IllegalArgumentException(StringBuilderCache.release(sb2));
            }
        }
        return bundle;
    }
}
