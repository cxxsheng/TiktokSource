package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Szs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C743850Szs extends C1783510wP4 {
    public static final C743850Szs LIZJ = new C743850Szs();

    public C743850Szs() {
        super(C418520GMl.LIZIZ, "");
    }

    public final void LJIIL(String funcName, String msg) {
        Intrinsics.checkNotNullParameter(funcName, "funcName");
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append("TextTemplateEffectHelper");
        sb.append(':');
        sb.append(funcName);
        sb.append("] ");
        sb.append(msg);
        LIZ(StringBuilderCache.release(sb));
    }

    public final void LJIILIIL(String tag, String funcName, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(funcName, "funcName");
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(tag);
        sb.append(':');
        sb.append(funcName);
        sb.append("] ");
        sb.append(msg);
        StringBuilderCache.release(sb);
        LIZJ();
    }

    public final void LJIILJJIL(String tag, String funcName, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(funcName, "funcName");
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(tag);
        sb.append(':');
        sb.append(funcName);
        sb.append("] ");
        sb.append(msg);
        LJ(StringBuilderCache.release(sb));
    }

    public final void LJIILL(String tag, String funcName, Throwable th) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(funcName, "funcName");
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(tag);
        sb.append(':');
        sb.append(funcName);
        sb.append(']');
        LJI(StringBuilderCache.release(sb), th);
    }

    public final void LJIILLIIL(String tag, String funcName, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(funcName, "funcName");
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(tag);
        sb.append(':');
        sb.append(funcName);
        sb.append("] ");
        sb.append(msg);
        LJIIJ(StringBuilderCache.release(sb));
    }
}
