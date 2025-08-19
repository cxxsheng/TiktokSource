package X;

import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* renamed from: X.17SQ, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17SQ {
    public static final C21095517aA LIZJ = new InterfaceC21095917aE<C17SQ>() { // from class: X.17aA
        @Override // X.InterfaceC21095917aE
        public final boolean LIZ() {
            return true;
        }

        @Override // X.InterfaceC21095917aE
        public final boolean LIZIZ(KClass<?> type) {
            Intrinsics.checkNotNullParameter(type, "type");
            return Intrinsics.areEqual(Reflection.getOrCreateKotlinClass(C17SQ.class), type);
        }

        public static JsonObject LJFF(C17SQ c17sq, C21095717aC c21095717aC) {
            return C21095617aB.LIZ(c17sq, c21095717aC);
        }

        @Override // X.InterfaceC21095917aE
        public final /* bridge */ /* synthetic */ JsonObject LIZJ(Object obj, C21095717aC c21095717aC) {
            return LJFF((C17SQ) obj, c21095717aC);
        }

        @Override // X.InterfaceC21095917aE
        public final Object LIZLLL(KClass type, JsonObject jsonObject, C21095717aC context) {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
            Intrinsics.checkNotNullParameter(context, "context");
            return context.LIZ(jsonObject, type);
        }

        @Override // X.InterfaceC21095917aE
        public final void LJ(C1643250skq c1643250skq, Object obj, C21095717aC context) {
            byte[] bArr;
            byte[] bArr2;
            C17SQ obj2 = (C17SQ) obj;
            Intrinsics.checkNotNullParameter(c1643250skq, "<this>");
            Intrinsics.checkNotNullParameter(obj2, "obj");
            Intrinsics.checkNotNullParameter(context, "context");
            Object objLIZIZ = obj2.LIZIZ();
            if ((objLIZIZ instanceof byte[]) && (bArr2 = (byte[]) objLIZIZ) != null) {
                c1643250skq.LIZIZ(1, bArr2);
            }
            Object objLIZ = obj2.LIZ();
            if ((objLIZ instanceof byte[]) && (bArr = (byte[]) objLIZ) != null) {
                c1643250skq.LIZIZ(2, bArr);
            }
        }
    };

    @SerializedName("message")
    public Object LIZ;

    @SerializedName("api")
    public Object LIZIZ;

    public final Object LIZ() {
        return this.LIZIZ;
    }

    public final Object LIZIZ() {
        return this.LIZ;
    }

    public final void LIZJ(Object obj) {
        this.LIZ = obj;
    }
}
