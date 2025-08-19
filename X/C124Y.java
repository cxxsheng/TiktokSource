package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* renamed from: X.124Y, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C124Y<T> {
    public final Function0<T> LIZ;
    public final Function0<T> LIZIZ;
    public final boolean LIZJ;
    public volatile T LIZLLL;
    public final Object LJ = new Object();

    public final boolean LIZIZ() {
        String str;
        if (this.LIZLLL != null) {
            T t2 = this.LIZLLL;
            if (!(t2 instanceof String) || (str = (String) t2) == null || str.length() != 0) {
                return false;
            }
        }
        return true;
    }

    public final T LIZ(C129V thisRef, KProperty<?> property) {
        T tInvoke;
        Intrinsics.checkNotNullParameter(thisRef, "thisRef");
        Intrinsics.checkNotNullParameter(property, "property");
        if (LIZIZ()) {
            synchronized (this.LJ) {
                if (LIZIZ()) {
                    Function0<T> function0 = this.LIZ;
                    T tInvoke2 = null;
                    if (function0 != null) {
                        tInvoke = function0.invoke();
                    } else {
                        tInvoke = null;
                    }
                    this.LIZLLL = tInvoke;
                    if (LIZIZ()) {
                        Function0<T> function02 = this.LIZIZ;
                        if (function02 != null) {
                            tInvoke2 = function02.invoke();
                        }
                        this.LIZLLL = tInvoke2;
                    }
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getValue() property=");
            sb.append(property.getName());
            sb.append(" value = ");
            sb.append(this.LIZLLL);
            C197347123a.LIZLLL("CloudGameCommonParams", StringBuilderCache.release(sb));
            if (this.LIZJ && LIZIZ()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(property.getName());
                sb2.append("不允许为空，请确认是否在初始化该参数之前使用了");
                C19655911oY.LIZ(new IllegalAccessException(StringBuilderCache.release(sb2)), "云游戏内部数据错误");
            }
        }
        return this.LIZLLL;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C124Y(Function0<? extends T> function0, Function0<? extends T> function02, boolean z) {
        this.LIZ = function0;
        this.LIZIZ = function02;
        this.LIZJ = z;
    }
}
