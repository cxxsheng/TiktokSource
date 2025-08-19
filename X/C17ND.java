package X;

import X.InterfaceC21248317yo;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.revenue.platform.api.serialize.Json;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17ND, reason: invalid class name */
/* loaded from: classes39.dex */
public abstract class C17ND<P extends InterfaceC21248317yo<P>, R> extends BaseStatelessMethod<Object, R> {
    public abstract C21247817yj LJIIIIZZ();

    public abstract JsonObject LJIIIZ(InterfaceC21248317yo interfaceC21248317yo, CallContext callContext);

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatelessMethod
    public final R invoke(Object params, CallContext callContext) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callContext, "callContext");
        if (params instanceof JsonObject) {
            C21247817yj metaType = LJIIIIZZ();
            JsonElement json = (JsonElement) params;
            Intrinsics.checkNotNullParameter(metaType, "metaType");
            Intrinsics.checkNotNullParameter(json, "json");
            Object objFromJson = GsonProtectorUtils.fromJson(Json.getGson(), json, metaType);
            Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
            return (R) LJIIIZ((InterfaceC21248317yo) objFromJson, callContext);
        }
        if (params instanceof InterfaceC21248317yo) {
            return (R) LJIIIZ((InterfaceC21248317yo) params, callContext);
        }
        throw new IllegalArgumentException("blame lifengji for more help");
    }
}
