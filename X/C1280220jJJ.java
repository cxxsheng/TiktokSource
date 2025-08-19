package X;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.fragment.app.Fragment;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.utils.FragmentBundleDataDelegateKt;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KClass;
import kotlin.reflect.KProperty;

/* renamed from: X.0jJJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1280220jJJ<T> implements ReadWriteProperty<Fragment, T> {
    public final KClass<T> a;
    public final T b;

    public C1280220jJJ(KClass clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        this.a = clazz;
        this.b = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.properties.ReadWriteProperty, kotlin.properties.ReadOnlyProperty
    /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
    public final T getValue(Fragment thisRef, KProperty<?> property) {
        T t2;
        Intrinsics.checkNotNullParameter(thisRef, "thisRef");
        Intrinsics.checkNotNullParameter(property, "property");
        String name = property.getName();
        Bundle arguments = thisRef.getArguments();
        if (arguments != null) {
            KClass<T> kClass = this.a;
            if (Intrinsics.areEqual(kClass, Reflection.getOrCreateKotlinClass(Boolean.TYPE))) {
                t2 = (T) Boolean.valueOf(arguments.getBoolean(name));
            } else if (Intrinsics.areEqual(kClass, Reflection.getOrCreateKotlinClass(String.class))) {
                t2 = (T) arguments.getString(name);
            } else if (Intrinsics.areEqual(kClass, Reflection.getOrCreateKotlinClass(Integer.TYPE))) {
                t2 = (T) Integer.valueOf(arguments.getInt(name));
            } else if (Intrinsics.areEqual(kClass, Reflection.getOrCreateKotlinClass(Short.TYPE))) {
                t2 = (T) Short.valueOf(arguments.getShort(name));
            } else if (Intrinsics.areEqual(kClass, Reflection.getOrCreateKotlinClass(Long.TYPE))) {
                t2 = (T) Long.valueOf(arguments.getLong(name));
            } else if (Intrinsics.areEqual(kClass, Reflection.getOrCreateKotlinClass(Byte.TYPE))) {
                t2 = (T) Byte.valueOf(arguments.getByte(name));
            } else {
                if (Intrinsics.areEqual(kClass, Reflection.getOrCreateKotlinClass(byte[].class))) {
                    T t3 = (T) arguments.getByteArray(name);
                    if (t3 != null) {
                        return t3;
                    }
                    return (T) new byte[0];
                }
                if (Intrinsics.areEqual(kClass, Reflection.getOrCreateKotlinClass(Character.TYPE))) {
                    t2 = (T) Character.valueOf(arguments.getChar(name));
                } else {
                    if (Intrinsics.areEqual(kClass, Reflection.getOrCreateKotlinClass(char[].class))) {
                        T t4 = (T) arguments.getCharArray(name);
                        if (t4 != null) {
                            return t4;
                        }
                        return (T) new char[0];
                    }
                    if (Intrinsics.areEqual(kClass, Reflection.getOrCreateKotlinClass(CharSequence.class))) {
                        t2 = (T) arguments.getCharSequence(name);
                    } else if (Intrinsics.areEqual(kClass, Reflection.getOrCreateKotlinClass(Float.TYPE))) {
                        t2 = (T) Float.valueOf(arguments.getFloat(name));
                    } else if (Intrinsics.areEqual(kClass, Reflection.getOrCreateKotlinClass(Double.TYPE))) {
                        t2 = (T) Double.valueOf(arguments.getDouble(name));
                    } else if (Intrinsics.areEqual(kClass, Reflection.getOrCreateKotlinClass(boolean[].class))) {
                        t2 = (T) arguments.getByteArray(name);
                    } else if (Intrinsics.areEqual(kClass, Reflection.getOrCreateKotlinClass(int[].class))) {
                        t2 = (T) arguments.getIntArray(name);
                    } else if (Intrinsics.areEqual(kClass, Reflection.getOrCreateKotlinClass(long[].class))) {
                        t2 = (T) arguments.getLongArray(name);
                    } else if (Intrinsics.areEqual(kClass, Reflection.getOrCreateKotlinClass(double[].class))) {
                        t2 = (T) arguments.getDoubleArray(name);
                    } else if (Intrinsics.areEqual(kClass, Reflection.getOrCreateKotlinClass(Parcelable.class))) {
                        t2 = (T) arguments.getParcelable(name);
                    } else if (Intrinsics.areEqual(kClass, Reflection.getOrCreateKotlinClass(Serializable.class))) {
                        t2 = (T) arguments.getSerializable(name);
                    } else {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Type of property ");
                        sb.append(name);
                        sb.append(" is not supported");
                        throw new IllegalStateException(StringBuilderCache.release(sb));
                    }
                }
            }
            if (t2 != null) {
                return t2;
            }
        }
        return this.b;
    }

    @Override // kotlin.properties.ReadWriteProperty
    public final /* bridge */ /* synthetic */ void setValue(Fragment fragment, KProperty kProperty, Object obj) {
        LIZIZ(fragment, kProperty, obj);
    }

    public static void LIZIZ(Fragment thisRef, KProperty property, Object obj) {
        Intrinsics.checkNotNullParameter(thisRef, "thisRef");
        Intrinsics.checkNotNullParameter(property, "property");
        Bundle arguments = thisRef.getArguments();
        if (arguments == null) {
            arguments = new Bundle();
            thisRef.setArguments(arguments);
        }
        FragmentBundleDataDelegateKt.put(arguments, property.getName(), obj);
    }
}
