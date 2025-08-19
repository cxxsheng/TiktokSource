package com.bytedance.android.livesdk.dispatch.instance.generated;

import X.AbstractC1154104Wq;
import X.C1510005ot;
import com.bytedance.android.livesdk.dispatch.instance.impl.SubscribeAnchorInstance;
import com.bytedance.android.livesdk.schema.interfaces.IBaseCallbackSchemaHandler;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS1027S0100000_43;

/* loaded from: classes39.dex */
public final class SubscribeAnchorProxy extends AbstractC1154104Wq {
    public final SubscribeAnchorInstance LIZ = new SubscribeAnchorInstance();
    public final Map<String, Function3<C1510005ot, IBaseCallbackSchemaHandler.SchemaCallback<String>, String, Unit>> LIZIZ = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("subscribePlay", new ALambdaS1027S0100000_43(this, 10)), TuplesKt.to("unsubscribePlay", new ALambdaS1027S0100000_43(this, 11)));
    public final Map<String, Function1<Object, Unit>> LIZJ = new LinkedHashMap();

    @Override // X.AbstractC1154104Wq
    public final Map<String, Function3<C1510005ot, IBaseCallbackSchemaHandler.SchemaCallback<String>, String, Unit>> LIZ() {
        return this.LIZIZ;
    }

    @Override // X.AbstractC1154104Wq
    public final Map<String, Function1<Object, Unit>> LIZIZ() {
        return this.LIZJ;
    }

    @Override // X.AbstractC1154104Wq
    public final void LIZJ() {
        this.LIZ.LIZ.clear();
    }
}
