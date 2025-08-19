package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.localize.dependecy.OutAbilityKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EjS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C376950EjS implements InterfaceC377340Ek5 {
    public final String LIZ;

    public C376950EjS(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.LIZ = tag;
    }

    @Override // X.InterfaceC377340Ek5
    public final void LIZ(AbstractC376960EjT module, String msg) {
        Intrinsics.checkNotNullParameter(module, "module");
        Intrinsics.checkNotNullParameter(msg, "msg");
        InterfaceC377150Ejm interfaceC377150EjmLIZ = OutAbilityKt.LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append('<');
        sb.append(this.LIZ);
        sb.append(">-");
        sb.append(module.LIZ);
        sb.append(", ");
        sb.append(msg);
        interfaceC377150EjmLIZ.LIZIZ(StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC377340Ek5
    public final void LIZIZ(AbstractC376960EjT module, String msg) {
        Intrinsics.checkNotNullParameter(module, "module");
        Intrinsics.checkNotNullParameter(msg, "msg");
        InterfaceC377150Ejm interfaceC377150EjmLIZ = OutAbilityKt.LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append('<');
        sb.append(this.LIZ);
        sb.append(">-");
        sb.append(module.LIZ);
        sb.append(", ");
        sb.append(msg);
        interfaceC377150EjmLIZ.LIZIZ(StringBuilderCache.release(sb));
    }
}
