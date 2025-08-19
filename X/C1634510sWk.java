package X;

import com.bytedance.platform.aio.context.AioCallContext;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sWk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1634510sWk extends AioCallContext {
    public final Map<String, Object> LIZIZ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1634510sWk(Map<String, Object> contents) {
        super(contents);
        Intrinsics.checkNotNullParameter(contents, "contents");
        this.LIZIZ = contents;
    }

    public final <T> void LIZ(AioCallContext.Key<T> key, T value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.LIZIZ.put(key.getName(), value);
    }
}
