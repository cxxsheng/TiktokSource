package com.bytedance.android.ec.core.imagex.opt;

import X.C02YU;
import X.C969310bDq;
import X.C969320bDr;
import X.C969330bDs;
import X.C974030bLS;
import com.bytedance.android.ec.core.utils.GsonHelper;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.internal.LinkedTreeMap;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final /* synthetic */ class ImageXModifyConfig$special$$inlined$lazyOptMultiHostSettingsOrNull$1$2 extends AdaptedFunctionReference implements Function2<LinkedTreeMap<String, Object>, Continuation<? super Unit>, Object>, SuspendFunction {
    public ImageXModifyConfig$special$$inlined$lazyOptMultiHostSettingsOrNull$1$2(Object obj) {
        super(2, obj, C974030bLS.class, "onConfigReady", "onConfigReady(Lcom/google/gson/internal/LinkedTreeMap;)V", 4);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(LinkedTreeMap<String, Object> linkedTreeMap, Continuation<? super Unit> continuation) {
        List listLIZ;
        String strLIZ;
        C974030bLS c974030bLS = (C974030bLS) this.receiver;
        c974030bLS.d = true;
        Gson gson = GsonHelper.get();
        Object objFromJson = GsonProtectorUtils.fromJson(gson, GsonProtectorUtils.toJson(gson, linkedTreeMap), c974030bLS.a);
        Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
        C969320bDr c969320bDr = (C969320bDr) objFromJson;
        Intrinsics.checkNotNullParameter(c969320bDr, "<this>");
        HashMap map = new HashMap();
        if (c969320bDr.LIZJ() != null) {
            for (C969330bDs c969330bDs : c969320bDr.LIZJ()) {
                List<String> listLIZIZ = c969330bDs.LIZIZ();
                if (listLIZIZ == null && ((strLIZ = c969330bDs.LIZ()) == null || (listLIZIZ = CollectionsKt__CollectionsJVMKt.listOf(strLIZ)) == null)) {
                    listLIZIZ = CollectionsKt__CollectionsKt.emptyList();
                }
                for (String str : listLIZIZ) {
                    List listLIZJ = c969330bDs.LIZJ();
                    if (listLIZJ != null && (listLIZ = C02YU.LIZ(listLIZJ)) != null) {
                        List list = (List) map.get(str);
                        if (list != null && !list.isEmpty()) {
                            map.put(str, CollectionsKt___CollectionsKt.plus((Collection) list, (Iterable) listLIZ));
                        } else {
                            map.put(str, listLIZ);
                        }
                    }
                }
            }
        }
        c974030bLS.c = new C969310bDq<>(map, C02YU.LIZ(c969320bDr.LIZIZ()), C02YU.LIZ(c969320bDr.LIZ()));
        return Unit.INSTANCE;
    }
}
