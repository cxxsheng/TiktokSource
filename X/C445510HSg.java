package X;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;

/* renamed from: X.0HSg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C445510HSg<T extends Parcelable> implements Parcelable.Creator<T> {
    public final Class<T> LIZ;
    public Constructor<T> LIZIZ;

    public C445510HSg(Class<T> cls) {
        this.LIZ = cls;
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        return (Parcelable[]) Array.newInstance((Class<?>) this.LIZ, i);
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        if (this.LIZIZ == null) {
            try {
                this.LIZIZ = this.LIZ.getConstructor(Parcel.class);
            } catch (NoSuchMethodException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.parcel.ru.ReflectCreator", "cfpar3", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("The class must have a no-argument constructor: ");
                sb.append(this.LIZ);
                throw new IllegalArgumentException(StringBuilderCache.release(sb), e);
            }
        }
        try {
            return this.LIZIZ.newInstance(parcel);
        } catch (IllegalAccessException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.parcel.ru.ReflectCreator", "cfpar3", "java/lang/IllegalAccessException", ProfileManager.VERSION);
            throw new RuntimeException("error occurred when invoke newInstance", e2);
        } catch (InstantiationException e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.parcel.ru.ReflectCreator", "cfpar3", "java/lang/InstantiationException", ProfileManager.VERSION);
            throw new RuntimeException("error occurred when invoke newInstance", e3);
        } catch (InvocationTargetException e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.parcel.ru.ReflectCreator", "cfpar3", "java/lang/reflect/InvocationTargetException", ProfileManager.VERSION);
            throw new RuntimeException("error occurred when invoke newInstance", e4);
        }
    }
}
