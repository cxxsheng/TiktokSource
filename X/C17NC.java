package X;

import X.InterfaceC21248317yo;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.revenue.platform.api.serialize.Json;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17NC, reason: invalid class name */
/* loaded from: classes39.dex */
public abstract class C17NC<P extends InterfaceC21248317yo<P>, R> extends AbstractC667680Q0t<Object, R> {
    public abstract C21247817yj LJIIIIZZ();

    public abstract void LJIIIZ(P p, CallContext callContext);

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public void onTerminate() {
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object params, CallContext callContext) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callContext, "callContext");
        if (params instanceof JsonObject) {
            C21247817yj metaType = LJIIIIZZ();
            JsonElement json = (JsonElement) params;
            Intrinsics.checkNotNullParameter(metaType, "metaType");
            Intrinsics.checkNotNullParameter(json, "json");
            Object objFromJson = GsonProtectorUtils.fromJson(Json.getGson(), json, metaType);
            Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
            LJIIIZ((InterfaceC21248317yo) objFromJson, callContext);
            return;
        }
        if (params instanceof InterfaceC21248317yo) {
            LJIIIZ((InterfaceC21248317yo) params, callContext);
            return;
        }
        throw new IllegalArgumentException("jsb input params is not a valid type, blame lifengji for more help");
    }
}
