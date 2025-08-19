package X;

import com.ss.android.ugc.aweme.data.CreationModel;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tnv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C761920Tnv {
    public final AtomicBoolean LIZ = new AtomicBoolean(false);
    public final ConcurrentHashMap<Class<?>, CreationModel.Holder<?>> LIZIZ = new ConcurrentHashMap<>();

    public final <T> void LIZ(Class<T> clazz, T t2) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        C761930Tnw.LIZ(this.LIZIZ, clazz).LIZ(t2);
    }
}
