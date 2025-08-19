package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Orx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C637020Orx extends C637010Orw {
    public volatile InterfaceC637030Ory LIZJ;

    public C637020Orx() {
        this(AFLambdaS358S0000000_6.get$arr$(259));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C637020Orx(Function1<? super Class<?>, Boolean> isTypeSupported) {
        super(isTypeSupported);
        Intrinsics.checkNotNullParameter(isTypeSupported, "isTypeSupported");
    }

    @Override // X.InterfaceC701290RWa
    public final Class<?> get(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        if (this.LIZJ != null) {
            synchronized (this) {
                if (this.LIZJ != null) {
                    InterfaceC637030Ory interfaceC637030Ory = this.LIZJ;
                    Intrinsics.checkNotNull(interfaceC637030Ory);
                    interfaceC637030Ory.LIZ(this);
                }
                this.LIZJ = null;
            }
        }
        Object obj = ((LinkedHashMap) this.LIZIZ).get(name);
        if (obj != null) {
            return (Class) obj;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unregistered key:");
        sb.append(name);
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalArgumentException(strRelease);
    }
}
