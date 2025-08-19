package X;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.platform.aio.channel.js.model.BytesContentType;
import com.bytedance.revenue.platform.api.core.MapKt;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17g8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21132517g8 implements InterfaceC21132817gB<Object, Object> {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC21132817gB
    public final <W> Map<String, String> LIZ(W w) {
        if (w instanceof Throwable) {
            return C21129117fa.LJ((Throwable) w);
        }
        JsonElement jsonTree = GsonProtectorUtils.toJsonTree(C21095217a7.LIZ, w);
        Intrinsics.checkNotNullExpressionValue(jsonTree, "gson.toJsonTree(obj)");
        return MapKt.kmpMapOf(TuplesKt.to("stackTrace", jsonTree.toString()));
    }

    @Override // X.InterfaceC21132817gB
    public final <V> C21132917gC<Object> LIZIZ(V v, BytesContentType preferredContentType) {
        Object objLJ;
        Intrinsics.checkNotNullParameter(preferredContentType, "preferredContentType");
        if (v == null) {
            return new C21132917gC<>(new JsonObject(), BytesContentType.JSON);
        }
        BytesContentType bytesContentType = BytesContentType.PROTOBUF;
        if (preferredContentType == bytesContentType) {
            Intrinsics.checkNotNullParameter(C1641000shD.LIZ, "<this>");
            objLJ = C21095817aD.LJFF(v);
            if (objLJ == null) {
                objLJ = C21095817aD.LJ(v);
            }
        } else {
            objLJ = C21095817aD.LJ(v);
        }
        if (!(objLJ instanceof byte[])) {
            bytesContentType = BytesContentType.JSON;
        }
        return new C21132917gC<>(objLJ, bytesContentType);
    }
}
