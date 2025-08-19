package X;

import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.revenue.platform.api.serialize.Json;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.17hC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21139117hC {
    public final String LIZ;
    public final Map<String, Object> LIZIZ;

    public C21139117hC(String url, Map<String, ? extends Object> lynxCreateParams) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(lynxCreateParams, "lynxCreateParams");
        this.LIZ = url;
        this.LIZIZ = lynxCreateParams;
    }

    public final Object LIZ(InterfaceC21139417hF aioInitialRpcInfo, Map<String, C21139217hD> initialPropMap) {
        Object objLIZ;
        Intrinsics.checkNotNullParameter(aioInitialRpcInfo, "aioInitialRpcInfo");
        Intrinsics.checkNotNullParameter(initialPropMap, "initialPropMap");
        String id = aioInitialRpcInfo.getId();
        String str = (String) CollectionsKt___CollectionsKt.last(StringsKt__StringsKt.split$default((CharSequence) id, new char[]{'.'}, false, 0, 6, (Object) null));
        StringBuilder sb = StringBuilderCache.get();
        sb.append('.');
        sb.append(str);
        C21139017hB c21139017hB = new C21139017hB(StringsKt__StringsKt.removeSuffix(id, (CharSequence) StringBuilderCache.release(sb)), str);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC21093617Zr.class);
        if (objLJFF != null) {
            InterfaceC21093617Zr interfaceC21093617Zr = (InterfaceC21093617Zr) objLJFF;
            String str2 = c21139017hB.LIZ;
            String str3 = c21139017hB.LIZIZ;
            JsonObject jsonObject = new JsonObject();
            for (InterfaceC21139517hG interfaceC21139517hG : aioInitialRpcInfo.getParamNames()) {
                String source = interfaceC21139517hG.getSource();
                if (Intrinsics.areEqual(source, "arguments")) {
                    objLIZ = this.LIZIZ.get(interfaceC21139517hG.getValueFrom());
                } else if (Intrinsics.areEqual(source, "constants")) {
                    C21139217hD c21139217hD = (C21139217hD) ((LinkedHashMap) initialPropMap).get(interfaceC21139517hG.getValueFrom());
                    if (c21139217hD != null) {
                        objLIZ = c21139217hD.LIZ();
                    } else {
                        objLIZ = null;
                    }
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("unsupported source : ");
                    sb2.append(interfaceC21139517hG.getSource());
                    throw new IllegalArgumentException(StringBuilderCache.release(sb2));
                }
                String rpcName = interfaceC21139517hG.getRpcName();
                JsonElement jsonTree = GsonProtectorUtils.toJsonTree(Json.getGson(), objLIZ);
                Intrinsics.checkNotNullExpressionValue(jsonTree, "gson.toJsonTree(obj)");
                jsonObject.add(rpcName, jsonTree);
            }
            return interfaceC21093617Zr.LJIJ(str2, str3, jsonObject, this.LIZ, C21069417Qj.LIZ(new C11I3()));
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.container.api.IAioLinkRpcService");
    }
}
