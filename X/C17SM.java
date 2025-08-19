package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* renamed from: X.17SM, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17SM {
    public static final C21095417a9 LIZJ = new InterfaceC21095917aE<C17SM>() { // from class: X.17a9
        @Override // X.InterfaceC21095917aE
        public final boolean LIZ() {
            return true;
        }

        @Override // X.InterfaceC21095917aE
        public final boolean LIZIZ(KClass<?> type) {
            Intrinsics.checkNotNullParameter(type, "type");
            return Intrinsics.areEqual(Reflection.getOrCreateKotlinClass(C17SM.class), type);
        }

        @Override // X.InterfaceC21095917aE
        public final JsonObject LIZJ(Object obj, C21095717aC c21095717aC) {
            return C21095617aB.LIZ(obj, c21095717aC);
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
            C17SM obj2 = (C17SM) obj;
            Intrinsics.checkNotNullParameter(c1643250skq, "<this>");
            Intrinsics.checkNotNullParameter(obj2, "obj");
            Intrinsics.checkNotNullParameter(context, "context");
            c1643250skq.LIZLLL(1, obj2.LIZ());
            Object objLIZIZ = obj2.LIZIZ();
            if (objLIZIZ instanceof byte[]) {
                c1643250skq.LIZIZ(2, (byte[]) objLIZIZ);
                return;
            }
            if (objLIZIZ == null) {
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("unknown type of params ");
            sb.append(objLIZIZ);
            String strRelease = StringBuilderCache.release(sb);
            strRelease.toString();
            throw new IllegalStateException(strRelease);
        }
    };

    @SerializedName("interface_id")
    public String LIZ = "";

    @SerializedName("params")
    public Object LIZIZ;

    public final String LIZ() {
        return this.LIZ;
    }

    public final Object LIZIZ() {
        return this.LIZIZ;
    }

    public final void LIZJ() {
        this.LIZ = "webcast.revenue.biz.luckyBox.LuckyBoxDataService";
    }

    public final void LIZLLL(Object obj) {
        this.LIZIZ = obj;
    }
}
