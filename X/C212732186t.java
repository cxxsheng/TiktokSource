package X;

import com.google.common.collect.ImmutableMap;
import com.google.common.reflect.Types;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.Arrays;

/* renamed from: X.186t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public class C212732186t {
    public final ImmutableMap<AnonymousClass1870, Type> LIZ;

    public C212732186t() {
        this.LIZ = ImmutableMap.of();
    }

    public C212732186t(ImmutableMap<AnonymousClass1870, Type> immutableMap) {
        this.LIZ = immutableMap;
    }

    public Type LIZ(TypeVariable typeVariable, AnonymousClass1873 anonymousClass1873) {
        Type type = this.LIZ.get(new AnonymousClass1870(typeVariable));
        if (type == null) {
            Type[] bounds = typeVariable.getBounds();
            if (bounds.length == 0) {
                return typeVariable;
            }
            Type[] typeArrLIZJ = new C212728186p(anonymousClass1873).LIZJ(bounds);
            if (AnonymousClass1872.LIZ && Arrays.equals(bounds, typeArrLIZJ)) {
                return typeVariable;
            }
            return Types.LIZLLL(typeVariable.getGenericDeclaration(), typeVariable.getName(), typeArrLIZJ);
        }
        return new C212728186p(anonymousClass1873).LIZIZ(type);
    }
}
