package X;

import java.lang.reflect.Field;
import java.lang.reflect.Type;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HCp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2358161HCp extends AbstractC2358151HCo {
    public final Type LIZIZ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2358161HCp(Field field, Type valueType) {
        super(field);
        Intrinsics.checkNotNullParameter(valueType, "valueType");
        Intrinsics.checkNotNullParameter(field, "field");
        this.LIZIZ = valueType;
    }
}
