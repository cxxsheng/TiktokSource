package X;

import java.lang.reflect.Field;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HCl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2358121HCl extends AbstractC2358151HCo {
    public final Class<? extends Object> LIZIZ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2358121HCl(Field field, Class type) {
        super(field);
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(field, "field");
        this.LIZIZ = type;
    }
}
